import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.util.*;
import java.util.zip.*;

public class AuditMappings {
    static final Set<String> JAVA_KEYWORDS = Set.of(
        "abstract","assert","boolean","break","byte","case","catch","char","class","const",
        "continue","default","do","double","else","enum","extends","final","finally","float",
        "for","goto","if","implements","import","instanceof","int","interface","long","native",
        "new","package","private","protected","public","return","short","static","strictfp",
        "super","switch","synchronized","this","throw","throws","transient","try","void",
        "volatile","while","true","false","null","_","var","yield","record","sealed","permits"
    );

    static boolean isIllegalIdent(String name) {
        if (name == null || name.isEmpty()) return true;
        if ("<init>".equals(name) || "<clinit>".equals(name)) return false;
        if (JAVA_KEYWORDS.contains(name)) return true;
        if (!Character.isJavaIdentifierStart(name.charAt(0))) return true;
        for (int i = 1; i < name.length(); i++) {
            if (!Character.isJavaIdentifierPart(name.charAt(i))) return true;
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        String jar = "D:/Download/RiseSrc-Clean/work/client-pass3-remapped.jar";
        Properties lang = new Properties();
        Map<String, ClassNode> classes = new LinkedHashMap<>();

        try (ZipFile zf = new ZipFile(jar)) {
            ZipEntry le = zf.getEntry("assets/minecraft/rise/text/en_US.properties");
            if (le != null) {
                try (InputStream is = zf.getInputStream(le)) { lang.load(new InputStreamReader(is, "UTF-8")); }
            }
            var en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) continue;
                ClassNode cn = new ClassNode(Opcodes.ASM9);
                new ClassReader(zf.getInputStream(e).readAllBytes()).accept(cn, ClassReader.SKIP_DEBUG);
                classes.put(cn.name, cn);
            }
        }

        // 1. Modules (@gm)
        System.out.println("=== MODULES (@gm) ===");
        int gmCount = 0;
        for (ClassNode cn : classes.values()) {
            if (cn.visibleAnnotations == null) continue;
            for (AnnotationNode an : cn.visibleAnnotations) {
                if ("Lhackclient/rise/gm;".equals(an.desc)) {
                    gmCount++;
                    String disp = "?";
                    if (an.values != null) {
                        for (int i = 0; i + 1 < an.values.size(); i += 2) {
                            if ("aliases".equals(an.values.get(i)) && an.values.get(i + 1) instanceof List<?> list && !list.isEmpty()) {
                                String k = String.valueOf(list.get(0));
                                disp = lang.getProperty(k, k);
                            }
                        }
                    }
                    if (gmCount <= 30) System.out.println("  MOD " + cn.name + " -> " + disp);
                }
            }
        }
        System.out.println("TOTAL_GM_MODULES=" + gmCount);

        // 2. Modes (extends hackclient/rise/aks)
        System.out.println("=== MODES (extends aks) ===");
        int modeCount = 0;
        for (ClassNode cn : classes.values()) {
            if ("hackclient/rise/aks".equals(cn.superName)) {
                modeCount++;
                if (modeCount <= 20) System.out.println("  MODE " + cn.name + " sig=" + cn.signature);
            }
        }
        System.out.println("TOTAL_MODES=" + modeCount);

        // 3. Commands (extends hackclient/rise/s)
        System.out.println("=== COMMANDS (extends s) ===");
        int cmdCount = 0;
        for (ClassNode cn : classes.values()) {
            if ("hackclient/rise/s".equals(cn.superName)) {
                cmdCount++;
                String annName = "";
                if (cn.visibleAnnotations != null) {
                    for (AnnotationNode an : cn.visibleAnnotations) {
                        if (an.values != null) annName += an.desc + an.values;
                    }
                }
                System.out.println("  CMD " + cn.name + " " + annName);
            }
        }
        System.out.println("TOTAL_CMDS=" + cmdCount);

        // 4. Events (extends hackclient/rise/di or superName implements)
        System.out.println("=== EVENTS (extends di) ===");
        int evCount = 0;
        for (ClassNode cn : classes.values()) {
            if ("hackclient/rise/di".equals(cn.superName) || cn.interfaces.contains("hackclient/rise/di")) {
                evCount++;
                List<String> flds = new ArrayList<>();
                for (FieldNode f : cn.fields) flds.add(f.name + ":" + f.desc);
                System.out.println("  EVT " + cn.name + " fields=" + flds);
            }
        }
        System.out.println("TOTAL_EVTS=" + evCount);

        // 5. Value subclasses (extends hackclient/rise/akt)
        System.out.println("=== VALUES (extends akt) ===");
        for (ClassNode cn : classes.values()) {
            if ("hackclient/rise/akt".equals(cn.superName)) {
                System.out.println("  VAL " + cn.name + " sig=" + cn.signature);
            }
        }

        // 6. Verify MC core candidates by checking methods/fields/superclass
        String[] mcCandidates = {
            "net/minecraft/client/d", "net/minecraft/entity/c", "net/minecraft/entity/r",
            "net/minecraft/entity/player/a", "net/minecraft/client/entity/c",
            "net/minecraft/world/w", "net/minecraft/client/multiplayer/a",
            "net/minecraft/item/d", "net/minecraft/item/co",
            "net/minecraft/util/da", "net/minecraft/util/cm", "net/minecraft/util/db",
            "net/minecraft/client/gui/bp", "net/minecraft/client/gui/cz",
            "net/minecraft/client/gui/b", "net/minecraft/client/gui/c",
            "net/minecraft/network/aj", "net/minecraft/network/f",
            "net/minecraft/block/Block", "net/minecraft/util/AxisAlignedBB"
        };
        System.out.println("=== MC CHECK ===");
        for (String m : mcCandidates) {
            ClassNode cn = classes.get(m);
            if (cn == null) { System.out.println("  MISSING: " + m); continue; }
            String firstStr = "";
            for (MethodNode mn : cn.methods) {
                for (AbstractInsnNode in : mn.instructions) {
                    if (in instanceof LdcInsnNode l && l.cst instanceof String s && s.length() > 3 && s.length() < 40) {
                        firstStr = s; break;
                    }
                }
                if (!firstStr.isEmpty()) break;
            }
            System.out.println("  OK " + m + " super=" + cn.superName + " methods=" + cn.methods.size() + " fields=" + cn.fields.size() + " str=" + firstStr);
        }

        // 7. Remaining illegal classes & non-0OOO illegal members
        System.out.println("=== ILLEGAL IDENTIFIERS REMAINING IN PASS2 ===");
        int illCls = 0, illMemNonPool = 0, illMemPool = 0;
        for (ClassNode cn : classes.values()) {
            for (String seg : cn.name.split("/")) {
                String base = seg.contains("$") ? seg.substring(0, seg.indexOf('$')) : seg;
                if (isIllegalIdent(base)) { illCls++; System.out.println("  ILL_CLS " + cn.name); break; }
            }
            for (FieldNode f : cn.fields) {
                if (isIllegalIdent(f.name)) {
                    if (Character.isDigit(f.name.charAt(0))) illMemPool++;
                    else { illMemNonPool++; System.out.println("  ILL_FLD " + cn.name + "." + f.name + ":" + f.desc); }
                }
            }
            for (MethodNode m : cn.methods) {
                if (isIllegalIdent(m.name)) {
                    if (Character.isDigit(m.name.charAt(0))) illMemPool++;
                    else { illMemNonPool++; System.out.println("  ILL_MTD " + cn.name + "." + m.name + m.desc); }
                }
            }
        }
        System.out.println("ILL_CLS=" + illCls + " ILL_MEM_NONPOOL=" + illMemNonPool + " ILL_MEM_DIGIT=" + illMemPool);
    }
}
