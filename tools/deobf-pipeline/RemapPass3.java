import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

public class RemapPass3 {
    static final Path ROOT = Paths.get("D:/Download/RiseSrc-Clean");
    static final Path INPUT_JAR = ROOT.resolve("work/client-pass2-clean.jar");
    static final Path LIBS_JAR = ROOT.resolve("libs/libraries-1.0.jar");
    static final Path BOOT_JAR = ROOT.resolve("libs/Rise-1.8.9.jar");
    static final Path OUTPUT_JAR = ROOT.resolve("work/client-pass3-remapped.jar");
    static final Path MAPPINGS_TSV = ROOT.resolve("MAPPINGS.tsv");

    static final Set<String> JNI_PINNED_CLASSES = Set.of(
        "hackclient/rise/a", "hackclient/rise/aeh", "hackclient/rise/aks", "hackclient/rise/am",
        "hackclient/rise/bq", "hackclient/rise/cu", "hackclient/rise/cv", "hackclient/rise/dk",
        "hackclient/rise/do", "hackclient/rise/ej", "hackclient/rise/es", "hackclient/rise/ew", "hackclient/rise/ex",
        "hackclient/rise/fh", "hackclient/rise/ft", "hackclient/rise/gj", "hackclient/rise/gm",
        "hackclient/rise/gn", "hackclient/rise/mp", "hackclient/rise/rk", "hackclient/rise/zg",
        "hackclient/rise/zo",
        "net/minecraft/block/Block", "net/minecraft/block/BlockGrass", "net/minecraft/block/state/IBlockState",
        "net/minecraft/client/d", "net/minecraft/client/entity/c", "net/minecraft/client/gui/bp",
        "net/minecraft/client/multiplayer/f", "net/minecraft/client/multiplayer/j",
        "net/minecraft/client/shader/a", "net/minecraft/util/b", "net/minecraft/util/cv"
    );

    static boolean isJniPinned(String internal) {
        if (internal.startsWith("rip/vantage/") || internal.startsWith("nl/")) return true;
        int dol = internal.indexOf('$');
        String outer = dol >= 0 ? internal.substring(0, dol) : internal;
        return JNI_PINNED_CLASSES.contains(internal) || JNI_PINNED_CLASSES.contains(outer);
    }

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

    static String toPascalCase(String s) {
        StringBuilder sb = new StringBuilder();
        for (String part : s.split("[^A-Za-z0-9]+")) {
            if (part.isEmpty()) continue;
            sb.append(Character.toUpperCase(part.charAt(0)));
            if (part.length() > 1) sb.append(part.substring(1));
        }
        String res = sb.toString();
        if (res.isEmpty()) return "Unnamed";
        if (!Character.isJavaIdentifierStart(res.charAt(0))) res = "_" + res;
        if (JAVA_KEYWORDS.contains(res)) res = res + "_";
        return res;
    }

    static class ClassMeta {
        final String name;
        final String superName;
        final String[] interfaces;
        final boolean isExternal;
        final Set<String> methodKeys = new HashSet<>(); // name + desc
        final Set<String> fieldKeys = new HashSet<>();  // name
        ClassMeta(String n, String s, String[] i, boolean ext) {
            name = n; superName = s; interfaces = i == null ? new String[0] : i; isExternal = ext;
        }
    }

    static final Map<String, ClassMeta> HIERARCHY = new HashMap<>();
    static final Map<String, Set<String>> CHILDREN = new HashMap<>();

    static void indexExternalJar(Path jar) throws IOException {
        if (!Files.isRegularFile(jar)) return;
        try (ZipFile zf = new ZipFile(jar.toFile())) {
            var en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) continue;
                try {
                    ClassNode cn = new ClassNode(Opcodes.ASM9);
                    new ClassReader(zf.getInputStream(e).readAllBytes()).accept(cn, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG);
                    ClassMeta cm = new ClassMeta(cn.name, cn.superName, cn.interfaces.toArray(String[]::new), true);
                    for (MethodNode mn : cn.methods) cm.methodKeys.add(mn.name + mn.desc);
                    for (FieldNode fn : cn.fields) cm.fieldKeys.add(fn.name);
                    HIERARCHY.putIfAbsent(cn.name, cm);
                } catch (Throwable ignored) {}
            }
        }
    }

    static ClassMeta getOrLoadMeta(String internalName) {
        ClassMeta cm = HIERARCHY.get(internalName);
        if (cm != null) return cm;
        try (InputStream is = RemapPass3.class.getResourceAsStream("/" + internalName + ".class")) {
            if (is != null) {
                ClassNode cn = new ClassNode(Opcodes.ASM9);
                new ClassReader(is.readAllBytes()).accept(cn, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG);
                cm = new ClassMeta(cn.name, cn.superName, cn.interfaces.toArray(String[]::new), true);
                for (MethodNode mn : cn.methods) cm.methodKeys.add(mn.name + mn.desc);
                for (FieldNode fn : cn.fields) cm.fieldKeys.add(fn.name);
                HIERARCHY.put(internalName, cm);
                return cm;
            }
        } catch (Throwable ignored) {}
        return null;
    }

    static void registerChildEdge(String child, String parent) {
        if (parent != null) CHILDREN.computeIfAbsent(parent, k -> new HashSet<>()).add(child);
    }

    static Set<String> collectMethodFamily(String owner, String nameAndDesc, boolean[] touchesExternal) {
        Set<String> visitedTypes = new HashSet<>();
        Deque<String> q = new ArrayDeque<>();
        q.add(owner);
        while (!q.isEmpty()) {
            String cur = q.poll();
            if (!visitedTypes.add(cur)) continue;
            ClassMeta cm = getOrLoadMeta(cur);
            if (cm == null) continue;
            if (cm.superName != null) q.add(cm.superName);
            Collections.addAll(q, cm.interfaces);
            Set<String> ch = CHILDREN.get(cur);
            if (ch != null) q.addAll(ch);
        }
        Set<String> family = new LinkedHashSet<>();
        for (String t : visitedTypes) {
            ClassMeta cm = getOrLoadMeta(t);
            if (cm != null && cm.methodKeys.contains(nameAndDesc)) {
                if (cm.isExternal) touchesExternal[0] = true;
                family.add(t + "." + nameAndDesc);
            }
        }
        return family;
    }

    public static void main(String[] args) throws Exception {
        long t0 = System.currentTimeMillis();
        System.out.println("[Remap3] Loading classes and indexing hierarchy...");
        Properties lang = new Properties();
        Map<String, ClassNode> jarClasses = new LinkedHashMap<>();

        try (ZipFile zf = new ZipFile(INPUT_JAR.toFile())) {
            ZipEntry le = zf.getEntry("assets/minecraft/rise/text/en_US.properties");
            if (le != null) {
                try (InputStream is = zf.getInputStream(le)) { lang.load(new InputStreamReader(is, StandardCharsets.UTF_8)); }
            }
            var en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) continue;
                ClassNode cn = new ClassNode(Opcodes.ASM9);
                new ClassReader(zf.getInputStream(e).readAllBytes()).accept(cn, 0);
                jarClasses.put(cn.name, cn);
                ClassMeta cm = new ClassMeta(cn.name, cn.superName, cn.interfaces.toArray(String[]::new), false);
                for (MethodNode mn : cn.methods) cm.methodKeys.add(mn.name + mn.desc);
                for (FieldNode fn : cn.fields) cm.fieldKeys.add(fn.name);
                HIERARCHY.put(cn.name, cm);
            }
        }
        indexExternalJar(LIBS_JAR);
        indexExternalJar(BOOT_JAR);

        for (ClassMeta cm : HIERARCHY.values()) {
            registerChildEdge(cm.name, cm.superName);
            for (String itf : cm.interfaces) registerChildEdge(cm.name, itf);
        }

        // Track used internal class names case-insensitively across jar (for Windows NTFS!)
        Set<String> usedLowerClassNames = new HashSet<>();
        for (String name : jarClasses.keySet()) usedLowerClassNames.add(name.toLowerCase(Locale.ROOT));

        Map<String, String> classMap = new LinkedHashMap<>();

        // Helper to safely allocate a target class name within the same package (preventing Windows case collisions)
        java.util.function.BiConsumer<String, String> assignClass = (orig, desired) -> {
            if (isJniPinned(orig)) return;
            if (classMap.containsKey(orig)) return;
            if (!jarClasses.containsKey(orig)) return;
            if (orig.equals(desired)) return;
            // Temporarily free orig? Careful: another existing unmapped class might share lowercase name; check!
            String candidate = desired;
            int idx = 2;
            while (usedLowerClassNames.contains(candidate.toLowerCase(Locale.ROOT))) {
                candidate = desired + "_" + idx++;
            }
            usedLowerClassNames.add(candidate.toLowerCase(Locale.ROOT));
            classMap.put(orig, candidate);
        };

        // 1. Curated verified core MC 1.8.9 classes
        Map<String, String> curatedMc = new LinkedHashMap<>();
        curatedMc.put("net/minecraft/client/d", "net/minecraft/client/Minecraft");
        curatedMc.put("net/minecraft/entity/c", "net/minecraft/entity/Entity");
        curatedMc.put("net/minecraft/entity/r", "net/minecraft/entity/EntityLivingBase");
        curatedMc.put("net/minecraft/entity/player/a", "net/minecraft/entity/player/EntityPlayer");
        curatedMc.put("net/minecraft/client/entity/c", "net/minecraft/client/entity/EntityPlayerSP");
        curatedMc.put("net/minecraft/world/w", "net/minecraft/world/World");
        curatedMc.put("net/minecraft/client/multiplayer/j", "net/minecraft/client/multiplayer/WorldClient");
        curatedMc.put("net/minecraft/item/d", "net/minecraft/item/Item");
        curatedMc.put("net/minecraft/item/co", "net/minecraft/item/ItemStack");
        curatedMc.put("net/minecraft/util/b", "net/minecraft/util/BlockPos");
        curatedMc.put("net/minecraft/util/da", "net/minecraft/util/Vec3");
        curatedMc.put("net/minecraft/util/db", "net/minecraft/util/Vec3i");
        curatedMc.put("net/minecraft/util/a", "net/minecraft/util/AxisAlignedBB");
        curatedMc.put("net/minecraft/util/cm", "net/minecraft/util/ResourceLocation");
        curatedMc.put("net/minecraft/client/gui/b", "net/minecraft/client/gui/Gui");
        curatedMc.put("net/minecraft/client/gui/bp", "net/minecraft/client/gui/GuiScreen");
        curatedMc.put("net/minecraft/client/gui/c", "net/minecraft/client/gui/GuiButton");
        curatedMc.put("net/minecraft/client/gui/cz", "net/minecraft/client/gui/ScaledResolution");
        curatedMc.put("net/minecraft/network/aj", "net/minecraft/network/Packet");
        curatedMc.put("net/minecraft/network/f", "net/minecraft/network/EnumConnectionState");
        curatedMc.put("net/minecraft/world/gen/structure/do", "net/minecraft/world/gen/structure/StructurePiece_do");
        for (var ent : curatedMc.entrySet()) assignClass.accept(ent.getKey(), ent.getValue());

        // 2. Curated verified Rise core architecture classes
        Map<String, String> curatedRise = new LinkedHashMap<>();
        curatedRise.put("hackclient/rise/a", "hackclient/rise/Rise");
        curatedRise.put("hackclient/rise/gj", "hackclient/rise/Module");
        curatedRise.put("hackclient/rise/gk", "hackclient/rise/Category");
        curatedRise.put("hackclient/rise/gm", "hackclient/rise/ModuleInfo");
        curatedRise.put("hackclient/rise/gn", "hackclient/rise/ModuleManager");
        curatedRise.put("hackclient/rise/di", "hackclient/rise/Event");
        curatedRise.put("hackclient/rise/dk", "hackclient/rise/Listener");
        curatedRise.put("hackclient/rise/dm", "hackclient/rise/EventLink");
        curatedRise.put("hackclient/rise/do", "hackclient/rise/EventBus");
        curatedRise.put("hackclient/rise/akt", "hackclient/rise/Value");
        curatedRise.put("hackclient/rise/aku", "hackclient/rise/BooleanValue");
        curatedRise.put("hackclient/rise/akv", "hackclient/rise/BoundsNumberValue");
        curatedRise.put("hackclient/rise/akx", "hackclient/rise/ColorValue");
        curatedRise.put("hackclient/rise/aky", "hackclient/rise/CurveValue");
        curatedRise.put("hackclient/rise/akz", "hackclient/rise/DragValue");
        curatedRise.put("hackclient/rise/ala", "hackclient/rise/ModeValue");
        curatedRise.put("hackclient/rise/alb", "hackclient/rise/BooleanModeValue");
        curatedRise.put("hackclient/rise/alc", "hackclient/rise/NumberValue");
        curatedRise.put("hackclient/rise/ald", "hackclient/rise/StringValue");
        curatedRise.put("hackclient/rise/aks", "hackclient/rise/Mode");
        curatedRise.put("hackclient/rise/ale", "hackclient/rise/SubMode");
        curatedRise.put("hackclient/rise/s", "hackclient/rise/Command");
        curatedRise.put("hackclient/rise/t", "hackclient/rise/CommandManager");
        curatedRise.put("hackclient/rise/aeh", "hackclient/rise/InstanceAccess");
        curatedRise.put("hackclient/rise/ajf", "hackclient/rise/RenderUtil");
        curatedRise.put("hackclient/rise/afs", "hackclient/rise/ChatUtil");
        curatedRise.put("hackclient/rise/abm", "hackclient/rise/ClickGUI");
        curatedRise.put("hackclient/rise/acv", "hackclient/rise/CommandPalette");
        curatedRise.put("hackclient/rise/agn", "hackclient/rise/RiseFontRenderer");
        curatedRise.put("hackclient/rise/am", "hackclient/rise/Component");
        curatedRise.put("hackclient/rise/al", "hackclient/rise/ComponentManager");
        curatedRise.put("hackclient/rise/akm", "hackclient/rise/Vector2d");
        curatedRise.put("hackclient/rise/akn", "hackclient/rise/Vector2f");
        curatedRise.put("hackclient/rise/akp", "hackclient/rise/Vector3d");
        curatedRise.put("hackclient/rise/ez", "hackclient/rise/ModuleToggleEvent");
        curatedRise.put("hackclient/rise/ey", "hackclient/rise/AttackEvent");
        curatedRise.put("hackclient/rise/es", "hackclient/rise/VantagePacketEvent");
        curatedRise.put("hackclient/rise/fb", "hackclient/rise/ChatInputEvent");
        curatedRise.put("hackclient/rise/fm", "hackclient/rise/ScreenResizeEvent");
        for (var ent : curatedRise.entrySet()) assignClass.accept(ent.getKey(), ent.getValue());

        // 3. All @gm Modules (seed modShortNames even for JNI-pinned modules like WallClimb/mp so their Modes name cleanly)
        Map<String, String> modShortNames = new HashMap<>();
        modShortNames.put("hackclient/rise/mp", "WallClimb");
        for (ClassNode cn : jarClasses.values()) {
            if (!cn.name.startsWith("hackclient/rise/") || cn.visibleAnnotations == null) continue;
            for (AnnotationNode an : cn.visibleAnnotations) {
                if (!"Lhackclient/rise/gm;".equals(an.desc) || an.values == null) continue;
                for (int i = 0; i + 1 < an.values.size(); i += 2) {
                    if ("aliases".equals(an.values.get(i)) && an.values.get(i + 1) instanceof List<?> list && !list.isEmpty()) {
                        String key = String.valueOf(list.get(0));
                        String disp = lang.getProperty(key, key);
                        String pascal = toPascalCase(disp);
                        if ("Unnamed".equals(pascal)) pascal = toPascalCase(cn.name.substring("hackclient/rise/".length()));
                        modShortNames.put(cn.name, pascal);
                        assignClass.accept(cn.name, "hackclient/rise/" + pascal + "Module");
                    }
                }
            }
        }

        // 4. All Mode subclasses (extends aks)
        Map<String, String> modeInstNames = new HashMap<>();
        for (ClassNode cn : jarClasses.values()) {
            for (MethodNode mn : cn.methods) {
                AbstractInsnNode[] arr = mn.instructions.toArray();
                for (int i = 0; i < arr.length; i++) {
                    if (arr[i] instanceof MethodInsnNode mi && mi.getOpcode() == Opcodes.INVOKESPECIAL
                        && "<init>".equals(mi.name) && mi.owner.startsWith("hackclient/rise/")) {
                        ClassNode targetCn = jarClasses.get(mi.owner);
                        if (targetCn != null && "hackclient/rise/aks".equals(targetCn.superName)) {
                            for (int k = i - 1; k >= Math.max(0, i - 10); k--) {
                                if (arr[k] instanceof LdcInsnNode l && l.cst instanceof String s) {
                                    modeInstNames.putIfAbsent(mi.owner, s);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        for (ClassNode cn : jarClasses.values()) {
            if (!"hackclient/rise/aks".equals(cn.superName) || classMap.containsKey(cn.name)) continue;
            String parentShort = "Unknown";
            if (cn.signature != null) {
                int lt = cn.signature.indexOf("Lhackclient/rise/aks<Lhackclient/rise/");
                if (lt >= 0) {
                    int start = lt + "Lhackclient/rise/aks<Lhackclient/rise/".length();
                    int end = cn.signature.indexOf(';', start);
                    if (end > start) {
                        String pInternal = "hackclient/rise/" + cn.signature.substring(start, end);
                        parentShort = modShortNames.getOrDefault(pInternal, toPascalCase(cn.signature.substring(start, end)));
                    }
                }
            }
            String modeRaw = modeInstNames.getOrDefault(cn.name, "");
            String modePart = toPascalCase(modeRaw);
            String origSimple = cn.name.substring("hackclient/rise/".length());
            if ("Unnamed".equals(modePart) || modeRaw.isBlank()) {
                modePart = "Mode_" + (isIllegalIdent(origSimple) ? "kw_" + origSimple : origSimple);
            } else {
                modePart = modePart + "Mode";
            }
            assignClass.accept(cn.name, "hackclient/rise/" + parentShort + "_" + modePart);
        }

        // 5. All Command subclasses (extends s) in hackclient/rise
        for (ClassNode cn : jarClasses.values()) {
            if (!cn.name.startsWith("hackclient/rise/") || !"hackclient/rise/s".equals(cn.superName)) continue;
            String cmdBase = cn.name.substring("hackclient/rise/".length());
            for (MethodNode mn : cn.methods) {
                if (!"<init>".equals(mn.name)) continue;
                for (AbstractInsnNode insn : mn.instructions) {
                    if (insn instanceof LdcInsnNode l && l.cst instanceof String s) {
                        if (s.startsWith("command.") && s.endsWith(".description")) {
                            cmdBase = s.substring("command.".length(), s.length() - ".description".length());
                            break;
                        } else if (s.toLowerCase(Locale.ROOT).contains("spotify")) {
                            cmdBase = "Spotify"; break;
                        }
                    }
                }
            }
            assignClass.accept(cn.name, "hackclient/rise/" + toPascalCase(cmdBase) + "Command");
        }

        // 6. All Event subclasses (extending Event/di) not yet mapped
        Set<String> allEventTypes = new LinkedHashSet<>();
        Deque<String> evQ = new ArrayDeque<>();
        evQ.add("hackclient/rise/di");
        while (!evQ.isEmpty()) {
            String cur = evQ.poll();
            for (String ch : CHILDREN.getOrDefault(cur, Set.of())) {
                if (allEventTypes.add(ch)) evQ.add(ch);
            }
        }
        for (String ev : allEventTypes) {
            if (ev.startsWith("hackclient/rise/") && !classMap.containsKey(ev)) {
                String s = ev.substring("hackclient/rise/".length());
                assignClass.accept(ev, "hackclient/rise/Event_" + (isIllegalIdent(s) ? "kw_" + s : s));
            }
        }

        // 7. Catch ANY remaining illegal class names across the entire jar (top-level or inner classes)
        // Sort outer classes before inner classes so inner names inherit remapped outer names cleanly!
        List<String> allNamesSorted = new ArrayList<>(jarClasses.keySet());
        allNamesSorted.sort(Comparator.comparingInt(String::length));
        for (String cnName : allNamesSorted) {
            int dol = cnName.indexOf('$');
            if (dol > 0) {
                String outer = cnName.substring(0, dol);
                String innerSuffix = cnName.substring(dol);
                String mappedOuter = classMap.get(outer);
                if (mappedOuter != null) {
                    // Rename inner class to follow remapped outer class!
                    assignClass.accept(cnName, mappedOuter + innerSuffix);
                    continue;
                }
            }
            String[] segs = cnName.split("/");
            boolean illegal = false;
            for (String seg : segs) {
                String base = seg.contains("$") ? seg.substring(0, seg.indexOf('$')) : seg;
                if (isIllegalIdent(base)) { illegal = true; break; }
            }
            if (illegal && !classMap.containsKey(cnName)) {
                int slash = cnName.lastIndexOf('/');
                String pkg = slash >= 0 ? cnName.substring(0, slash + 1) : "";
                String simple = slash >= 0 ? cnName.substring(slash + 1) : cnName;
                assignClass.accept(cnName, pkg + "Kw_" + simple);
            }
        }

        // 8. Build field & method member rename map (eliminating illegal identifiers except on ACC_NATIVE / JNI-pinned classes)
        Set<String> nativeClasses = new HashSet<>();
        for (ClassNode cn : jarClasses.values()) {
            if (isJniPinned(cn.name) || cn.methods.stream().anyMatch(m -> (m.access & Opcodes.ACC_NATIVE) != 0)) {
                nativeClasses.add(cn.name);
            }
        }

        Map<String, String> memberMap = new HashMap<>(classMap);
        Set<String> handledMethodFamilies = new HashSet<>();
        int obfCounter = 1;

        for (ClassNode cn : jarClasses.values()) {
            if (nativeClasses.contains(cn.name)) continue;
            // Fields
            Set<String> usedFields = new HashSet<>();
            for (FieldNode fn : cn.fields) usedFields.add(fn.name);
            for (FieldNode fn : cn.fields) {
                if (!isIllegalIdent(fn.name)) continue;
                String base = Character.isDigit(fn.name.charAt(0)) ? ("_obf_" + (obfCounter++)) : ("kw_" + fn.name);
                String cand = base;
                int k = 2;
                while (usedFields.contains(cand)) cand = base + "_" + (k++);
                usedFields.add(cand);
                memberMap.put(cn.name + "." + fn.name, cand);
            }
            // Methods
            for (MethodNode mn : cn.methods) {
                if (!isIllegalIdent(mn.name)) continue;
                String key = cn.name + "." + mn.name + mn.desc;
                if (handledMethodFamilies.contains(key)) continue;

                boolean[] ext = {false};
                Set<String> fam = collectMethodFamily(cn.name, mn.name + mn.desc, ext);
                handledMethodFamilies.addAll(fam);
                for (String fm : fam) {
                    String fOwner = fm.substring(0, fm.indexOf('.'));
                    if (nativeClasses.contains(fOwner)) { ext[0] = true; break; }
                }
                if (ext[0]) {
                    System.err.println("[Remap3] WARN: skipping illegal method touching external/JNI class: " + key);
                    continue;
                }

                String base;
                if ("hackclient/rise/ajf".equals(cn.name) && "if".equals(mn.name) && "()V".equals(mn.desc)) {
                    base = "resetGlColor";
                } else if (Character.isDigit(mn.name.charAt(0))) {
                    base = "_obf_" + (obfCounter++);
                } else {
                    base = "kw_" + mn.name;
                }

                // Ensure cand doesn't collide with any existing method in the family
                String cand = base;
                int k = 2;
                while (true) {
                    boolean clash = false;
                    for (String fMember : fam) {
                        String fOwner = fMember.substring(0, fMember.indexOf('.'));
                        ClassMeta cm = HIERARCHY.get(fOwner);
                        if (cm != null && cm.methodKeys.contains(cand + mn.desc)) { clash = true; break; }
                    }
                    if (!clash) break;
                    cand = base + "_" + (k++);
                }
                for (String fMember : fam) {
                    memberMap.put(fMember, cand);
                }
            }
        }

        // Rename ModeValue.a(T...) / BooleanModeValue.a(aks<?>...) and overrides to "add" to avoid clash with Value.a(ahl)
        Set<String> modeValueHierarchy = new LinkedHashSet<>();
        Deque<String> mvQ = new ArrayDeque<>();
        mvQ.add("hackclient/rise/ala");
        while (!mvQ.isEmpty()) {
            String cur = mvQ.poll();
            if (!modeValueHierarchy.add(cur)) continue;
            Set<String> ch = CHILDREN.get(cur);
            if (ch != null) mvQ.addAll(ch);
        }
        for (String sub : modeValueHierarchy) {
            memberMap.put(sub + ".a([Ljava/lang/Object;)Lhackclient/rise/ala;", "add");
            memberMap.put(sub + ".a([Lhackclient/rise/aks;)Lhackclient/rise/alb;", "add");
            ClassNode scn = jarClasses.get(sub);
            if (scn != null) {
                for (MethodNode mn : scn.methods) {
                    if ("a".equals(mn.name) && mn.desc.matches("^\\(\\[L[^;]+;\\)Lhackclient/rise/.*")) {
                        memberMap.put(sub + ".a" + mn.desc, "add");
                    }
                }
            }
        }

        // Build dot-class literal map for exact reflective string updates
        Map<String, String> dotClassMap = new HashMap<>(classMap.size() * 2);
        for (var ent : classMap.entrySet()) {
            dotClassMap.put(ent.getKey().replace('/', '.'), ent.getValue().replace('/', '.'));
        }

        Remapper remapper = new SimpleRemapper(memberMap) {
            @Override
            public String mapInvokeDynamicMethodName(String name, String descriptor) {
                Type ret = Type.getReturnType(descriptor);
                if (ret.getSort() == Type.OBJECT) {
                    String owner = ret.getInternalName();
                    // Check if any illegal method with this name exists on that SAM interface
                    for (var ent : memberMap.entrySet()) {
                        if (ent.getKey().startsWith(owner + "." + name + "(")) {
                            return ent.getValue();
                        }
                    }
                }
                return name;
            }
        };

        // 9. Apply ClassRemapper + dot-string literal update across entire jar
        int remappedCount = 0;
        int ldcStringsUpdated = 0;
        Path tmpOut = OUTPUT_JAR.resolveSibling(OUTPUT_JAR.getFileName() + ".tmp");

        try (ZipFile zf = new ZipFile(INPUT_JAR.toFile());
             ZipOutputStream zos = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(tmpOut)))) {
            var en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                byte[] origBytes = zf.getInputStream(e).readAllBytes();

                if (!e.getName().endsWith(".class") || e.getName().equals("module-info.class")) {
                    ZipEntry ne = new ZipEntry(e.getName());
                    if (e.getMethod() == ZipEntry.STORED) {
                        ne.setMethod(ZipEntry.STORED);
                        ne.setSize(origBytes.length);
                        ne.setCompressedSize(origBytes.length);
                        CRC32 crc = new CRC32(); crc.update(origBytes); ne.setCrc(crc.getValue());
                    }
                    zos.putNextEntry(ne);
                    zos.write(origBytes);
                    zos.closeEntry();
                    continue;
                }

                String oldInternal = e.getName().substring(0, e.getName().length() - 6);
                String newInternal = classMap.getOrDefault(oldInternal, oldInternal);
                if (!newInternal.equals(oldInternal)) remappedCount++;

                ClassReader cr = new ClassReader(origBytes);
                ClassWriter cw = new ClassWriter(0);
                int[] strHits = {0};
                ClassVisitor cv = new ClassRemapper(cw, remapper) {
                    @Override
                    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                        MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
                        if (mv == null) return null;
                        return new MethodVisitor(Opcodes.ASM9, mv) {
                            @Override
                            public void visitLdcInsn(Object value) {
                                if (value instanceof String s) {
                                    String rep = dotClassMap.get(s);
                                    if (rep != null) {
                                        strHits[0]++;
                                        super.visitLdcInsn(rep);
                                        return;
                                    }
                                }
                                super.visitLdcInsn(value);
                            }
                        };
                    }
                };
                cr.accept(cv, 0);
                ldcStringsUpdated += strHits[0];
                byte[] outBytes = cw.toByteArray();

                zos.putNextEntry(new ZipEntry(newInternal + ".class"));
                zos.write(outBytes);
                zos.closeEntry();
            }
        }
        Files.move(tmpOut, OUTPUT_JAR, StandardCopyOption.REPLACE_EXISTING);

        // Write MAPPINGS.tsv
        List<String> tsv = new ArrayList<>();
        tsv.add("KIND\tORIGINAL\tMAPPED");
        for (var ent : classMap.entrySet()) tsv.add("CLASS\t" + ent.getKey() + "\t" + ent.getValue());
        for (var ent : memberMap.entrySet()) {
            if (!classMap.containsKey(ent.getKey())) tsv.add("MEMBER\t" + ent.getKey() + "\t" + ent.getValue());
        }
        Files.write(MAPPINGS_TSV, tsv, StandardCharsets.UTF_8);

        long ms = System.currentTimeMillis() - t0;
        System.out.printf(
            "[Remap3] Done in %dms -> %s%n  classesRemapped=%d, membersRemapped=%d, ldcStringsUpdated=%d, mappingsFile=%s (%d lines)%n",
            ms, OUTPUT_JAR, remappedCount, memberMap.size() - classMap.size(), ldcStringsUpdated, MAPPINGS_TSV, tsv.size()
        );
    }
}
