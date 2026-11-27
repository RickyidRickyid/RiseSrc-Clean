import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;

public class RunSmoke {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("Usage: RunSmoke <clientJarPath> [timeoutSec]");
            System.exit(1);
        }
        String clientJar = args[0];
        int timeoutSec = args.length >= 2 ? Integer.parseInt(args[1]) : 45;

        Path runtimeDir = Paths.get("D:/Download/RiseData/.runtime/7d2a534a2415d477fadd/runtime");
        Path javaExe = runtimeDir.resolve("java/bin/java.exe");
        Path gameDir = Paths.get("D:/Download/RiseTestGame");
        Path assetsDir = Paths.get("D:/Download/RiseData/game/assets");
        String cp = String.join(";",
            clientJar,
            "D:/Download/RiseSrc-Clean/libs/Rise-1.8.9.jar",
            "D:/Download/RiseSrc-Clean/libs/libraries-1.0.jar"
        );
        List<String> cmd = List.of(
            javaExe.toString(),
            "-Xmx2048M",
            "--enable-native-access=ALL-UNNAMED",
            "-Drise.offline.username=DevPlayer",
            "-Drise.rawMouse=true",
            "-Djava.library.path=" + runtimeDir.resolve("natives"),
            "-cp", cp,
            "RiseBootstrap",
            "--username", "DevPlayer",
            "--uuid", "00000000-0000-0000-0000-000000000001",
            "--gameDir", gameDir.toString(),
            "--assetsDir", assetsDir.toString(),
            "--assetIndex", "1.8",
            "--width", "1100",
            "--height", "700"
        );
        System.out.println("[smoke] Launching " + clientJar + " (timeout=" + timeoutSec + "s)");
        ProcessBuilder pb = new ProcessBuilder(cmd);
        pb.directory(gameDir.toFile());
        pb.redirectErrorStream(true);
        Process proc = pb.start();
        boolean[] ready = {false};
        Thread t = new Thread(() -> {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(proc.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                    if (line.contains("[Launcher] Client ready.")) {
                        ready[0] = true;
                        proc.destroyForcibly();
                        break;
                    }
                }
            } catch (IOException ignored) {}
        });
        t.setDaemon(true);
        t.start();
        boolean done = proc.waitFor(timeoutSec, TimeUnit.SECONDS);
        if (!done) {
            System.out.println("[smoke] Timeout reached; terminating.");
            proc.destroyForcibly();
            proc.waitFor(5, TimeUnit.SECONDS);
        }
        t.join(2000);
        if (ready[0]) {
            System.out.println("[smoke] VERIFIED: [Launcher] Client ready. observed.");
            System.exit(0);
        } else {
            System.err.println("[smoke] FAILED: [Launcher] Client ready. NOT observed.");
            System.exit(1);
        }
    }
}
