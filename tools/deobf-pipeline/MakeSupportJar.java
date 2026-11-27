import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

public class MakeSupportJar {
    public static void main(String[] args) throws Exception {
        Path inJar = Paths.get("D:/Download/RiseSrc-Clean/work/client-pass3-remapped.jar");
        Path outJar = Paths.get("D:/Download/RiseSrc-Clean/work/support-pass3.jar");
        Path tmpJar = outJar.resolveSibling("support-pass3.jar.tmp");
        Remapper remapper = new SimpleRemapper(Map.of("net/minecraft/entity/ai", "net/minecraft/entity/aiTrade"));

        int remappedClasses = 0;
        try (ZipFile zf = new ZipFile(inJar.toFile());
             ZipOutputStream zos = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(tmpJar)))) {
            zos.setLevel(0);
            var en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                byte[] b = zf.getInputStream(e).readAllBytes();
                String entryName = e.getName();
                if (entryName.endsWith(".class") && !entryName.equals("module-info.class")) {
                    if ("net/minecraft/entity/ai.class".equals(entryName)) {
                        entryName = "net/minecraft/entity/aiTrade.class";
                    }
                    ClassReader cr = new ClassReader(b);
                    ClassWriter cw = new ClassWriter(0);
                    cr.accept(new ClassRemapper(cw, remapper), 0);
                    b = cw.toByteArray();
                    remappedClasses++;
                }
                zos.putNextEntry(new ZipEntry(entryName));
                zos.write(b);
                zos.closeEntry();
            }
        }
        Files.move(tmpJar, outJar, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("[MakeSupportJar] Created " + outJar + " (classes processed=" + remappedClasses + ")");
    }
}
