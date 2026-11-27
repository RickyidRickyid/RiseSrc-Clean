import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/**
 * Compares work/client-pass3-remapped.jar (baseline) vs dist/Rise-1.8.9-built.jar (built)
 * to verify zero missing classes, zero missing public/protected Rise members, and valid NestHost/NestMembers.
 */
public class AuditBuiltJar {
    static final Path ROOT = Paths.get("D:/Download/RiseSrc-Clean");
    static final Path BASELINE_JAR = ROOT.resolve("work/client-pass3-remapped.jar");
    static final Path BUILT_JAR = ROOT.resolve("dist/Rise-1.8.9-built.jar");
    static final Path SRC = ROOT.resolve("src/main/java");
    static final Path EXCLUDE_TXT = ROOT.resolve("exclude.txt");
    static final Path EXCLUDE_RUNTIME_TXT = ROOT.resolve("exclude-runtime.txt");

    static Map<String, ClassNode> loadJar(Path jar) throws IOException {
        Map<String, ClassNode> map = new TreeMap<>();
        try (ZipFile zf = new ZipFile(jar.toFile())) {
            var en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class") || "module-info.class".equals(e.getName())) continue;
                ClassNode cn = new ClassNode(Opcodes.ASM9);
                new ClassReader(zf.getInputStream(e).readAllBytes()).accept(cn, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG);
                map.put(cn.name, cn);
            }
        }
        return map;
    }

    static boolean isRiseCore(String internal) {
        return internal.startsWith("hackclient/rise/")
            || internal.startsWith("com/alan/")
            || internal.startsWith("de/florianmichael/");
    }

    static String pkgBucket(String rel) {
        if (rel.startsWith("src/main/java/hackclient/rise/")) return "hackclient/rise";
        if (rel.startsWith("src/main/java/com/alan/")) return "com/alan";
        if (rel.startsWith("src/main/java/de/florianmichael/")) return "de/florianmichael";
        if (rel.startsWith("src/main/java/net/minecraft/")) return "net/minecraft";
        if (rel.startsWith("src/main/java/net/optifine/")) return "net/optifine";
        if (rel.startsWith("src/main/java/rip/vantage/")) return "rip/vantage";
        return "other";
    }

    public static void main(String[] args) throws Exception {
        if (!Files.isRegularFile(BUILT_JAR)) {
            System.err.println("[AuditBuiltJar] Missing built jar: " + BUILT_JAR);
            System.exit(1);
        }
        Map<String, ClassNode> base = loadJar(BASELINE_JAR);
        Map<String, ClassNode> built = loadJar(BUILT_JAR);

        int missingClasses = 0;
        for (String name : base.keySet()) {
            if (!built.containsKey(name)) {
                missingClasses++;
                if (missingClasses <= 30) System.err.println("[MISSING CLASS] " + name);
            }
        }

        int missingFields = 0;
        int missingMethods = 0;
        for (var ent : base.entrySet()) {
            String name = ent.getKey();
            if (!isRiseCore(name)) continue;
            ClassNode bcn = ent.getValue();
            ClassNode ocn = built.get(name);
            if (ocn == null) continue;

            Set<String> builtFields = new HashSet<>();
            for (FieldNode fn : ocn.fields) builtFields.add(fn.name + ":" + fn.desc);
            for (FieldNode fn : bcn.fields) {
                if ((fn.access & (Opcodes.ACC_PUBLIC | Opcodes.ACC_PROTECTED)) == 0) continue;
                if ((fn.access & Opcodes.ACC_SYNTHETIC) != 0) continue;
                if (!builtFields.contains(fn.name + ":" + fn.desc)) {
                    missingFields++;
                    if (missingFields <= 30) System.err.println("[MISSING FIELD] " + name + "." + fn.name + ":" + fn.desc);
                }
            }

            Set<String> builtMethods = new HashSet<>();
            for (MethodNode mn : ocn.methods) builtMethods.add(mn.name + mn.desc);
            for (MethodNode mn : bcn.methods) {
                if ((mn.access & (Opcodes.ACC_PUBLIC | Opcodes.ACC_PROTECTED)) == 0) continue;
                if ((mn.access & (Opcodes.ACC_SYNTHETIC | Opcodes.ACC_BRIDGE)) != 0) continue;
                if (!builtMethods.contains(mn.name + mn.desc)) {
                    missingMethods++;
                    if (missingMethods <= 30) System.err.println("[MISSING METHOD] " + name + "." + mn.name + mn.desc);
                }
            }
        }

        int brokenNests = 0;
        for (ClassNode cn : built.values()) {
            if (cn.nestHostClass != null) {
                ClassNode host = built.get(cn.nestHostClass);
                if (host == null || host.nestMembers == null || !host.nestMembers.contains(cn.name)) {
                    brokenNests++;
                    if (brokenNests <= 30) System.err.println("[BROKEN NESTHOST] " + cn.name + " -> " + cn.nestHostClass);
                }
            }
            if (cn.nestMembers != null) {
                for (String mem : cn.nestMembers) {
                    ClassNode mcn = built.get(mem);
                    if (mcn == null || !cn.name.equals(mcn.nestHostClass)) {
                        brokenNests++;
                        if (brokenNests <= 30) System.err.println("[BROKEN NESTMEMBER] " + cn.name + " -> " + mem);
                    }
                }
            }
        }

        Set<String> excl = new HashSet<>();
        for (Path p : List.of(EXCLUDE_TXT, EXCLUDE_RUNTIME_TXT)) {
            if (Files.isRegularFile(p)) {
                for (String s : Files.readAllLines(p, StandardCharsets.UTF_8)) {
                    s = s.trim().replace('\\', '/');
                    if (!s.isEmpty() && !s.startsWith("#")) excl.add(s);
                }
            }
        }

        Map<String, int[]> pkgCounts = new TreeMap<>(); // [total, compiled, excluded]
        try (var st = Files.walk(SRC)) {
            for (Path p : st.filter(x -> x.toString().endsWith(".java")).sorted().toList()) {
                String rel = ROOT.relativize(p).toString().replace('\\', '/');
                int[] arr = pkgCounts.computeIfAbsent(pkgBucket(rel), k -> new int[3]);
                arr[0]++;
                if (excl.contains(rel)) arr[2]++;
                else arr[1]++;
            }
        }

        System.out.printf("[AuditBuiltJar] baselineClasses=%d, builtClasses=%d%n", base.size(), built.size());
        System.out.printf("[AuditBuiltJar] missingClasses=%d, missingRiseFields=%d, missingRiseMethods=%d, brokenNests=%d%n",
            missingClasses, missingFields, missingMethods, brokenNests);
        System.out.println("=== Source vs Excluded Breakdown ===");
        for (var ent : pkgCounts.entrySet()) {
            int[] a = ent.getValue();
            double pct = a[0] == 0 ? 100.0 : (a[1] * 100.0 / a[0]);
            System.out.printf("  %-18s total=%4d  compiled=%4d  excluded=%3d  (%.2f%% compiled)%n",
                ent.getKey(), a[0], a[1], a[2], pct);
        }

        if (missingClasses > 0 || missingFields > 0 || missingMethods > 0 || brokenNests > 0) {
            System.exit(1);
        }
        System.out.println("[AuditBuiltJar] ALL CHECKS PASSED.");
    }
}
