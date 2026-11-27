import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class FixResugarAndSource {
    static final Path HC_DIR = Paths.get("D:/Download/RiseSrc-Clean/src/main/java/hackclient/rise");
    static final Set<String> SKIP = Set.of("a.java", "bq.java", "cu.java", "do.java", "rk.java", "zo.java", "Category.java");

    static final Pattern NEW_LINE = Pattern.compile("^(\\s*)(?:([\\w$.\\[\\]<>]+)\\s+)?([\\w$]+)\\s*=\\s*new\\s+([\\w$.<>]+)\\s*;\\s*$");
    static final Pattern INIT_START = Pattern.compile("^(\\s*)([\\w$]+)\\./\\*\\s*\\$VF: Unable to resugar constructor \\*/<init>\\(");

    public static void main(String[] args) throws Exception {
        int filesChanged = 0, resugared = 0, zeroCallsFixed = 0;
        try (var st = Files.list(HC_DIR)) {
            for (Path p : st.filter(x -> x.toString().endsWith(".java")).sorted().toList()) {
                String fn = p.getFileName().toString();
                if (SKIP.contains(fn)) continue;
                String orig = Files.readString(p, StandardCharsets.UTF_8);
                String cur = orig;

                if (cur.contains("_OOOoo00o0") && cur.contains("0OOOoo00o0();")) {
                    String next = cur.replace("0OOOoo00o0();", "_OOOoo00o0();");
                    if (!next.equals(cur)) {
                        zeroCallsFixed++;
                        cur = next;
                    }
                }

                if (cur.contains("Unable to resugar constructor")) {
                    int[] cnt = {0};
                    cur = fixResugar(cur, cnt, fn);
                    resugared += cnt[0];
                }

                if (!cur.equals(orig)) {
                    Files.writeString(p, cur, StandardCharsets.UTF_8);
                    filesChanged++;
                }
            }
        }
        System.out.println("[FixResugar] filesChanged=" + filesChanged + ", resugared=" + resugared + ", zeroCallsFixed=" + zeroCallsFixed);
    }

    static String fixResugar(String text, int[] count, String fn) {
        List<String> lines = new ArrayList<>(Arrays.asList(text.split("\\r?\\n", -1)));
        boolean progress = true;
        while (progress) {
            progress = false;
            for (int m = 0; m < lines.size(); m++) {
                Matcher im = INIT_START.matcher(lines.get(m));
                if (!im.find()) continue;
                String varName = im.group(2);

                // Find end of <init>(...) statement (supports multi-line args)
                int openParenCol = lines.get(m).indexOf("<init>(") + 7;
                int depth = 1;
                int endLine = m;
                int endCol = -1;
                boolean inStr = false, inChr = false, esc = false;
                outer:
                for (int li = m; li < lines.size(); li++) {
                    String s = lines.get(li);
                    int startC = (li == m) ? openParenCol : 0;
                    for (int ci = startC; ci < s.length(); ci++) {
                        char c = s.charAt(ci);
                        if (esc) { esc = false; continue; }
                        if (c == '\\' && (inStr || inChr)) { esc = true; continue; }
                        if (c == '"' && !inChr) { inStr = !inStr; continue; }
                        if (c == '\'' && !inStr) { inChr = !inChr; continue; }
                        if (inStr || inChr) continue;
                        if (c == '(') depth++;
                        else if (c == ')') {
                            depth--;
                            if (depth == 0) {
                                endLine = li;
                                endCol = ci;
                                break outer;
                            }
                        }
                    }
                }
                if (endCol < 0) {
                    System.err.println("[FixResugar] WARN: unmatched paren in " + fn + ":" + (m + 1));
                    continue;
                }

                // Extract argument string (single or multi-line joined cleanly)
                StringBuilder argSb = new StringBuilder();
                if (endLine == m) {
                    argSb.append(lines.get(m), openParenCol, endCol);
                } else {
                    argSb.append(lines.get(m).substring(openParenCol));
                    for (int li = m + 1; li < endLine; li++) argSb.append("\n").append(lines.get(li));
                    argSb.append("\n").append(lines.get(endLine), 0, endCol);
                }
                String tailAfterCall = lines.get(endLine).substring(endCol + 1); // expects ";"

                // Search backward for matching `<varName> = new <Type>;` at the same relative brace depth
                int matchLine = -1;
                String newIndent = null, declType = null, allocType = null;
                int braceBal = 0;
                for (int k = m - 1; k >= 0; k--) {
                    String s = lines.get(k);
                    if (braceBal == 0) {
                        Matcher nm = NEW_LINE.matcher(s);
                        if (nm.matches() && nm.group(3).equals(varName)) {
                            matchLine = k;
                            newIndent = nm.group(1);
                            declType = nm.group(2);
                            allocType = nm.group(4);
                            break;
                        }
                    }
                    // Track braces backward carefully
                    for (int ci = s.length() - 1; ci >= 0; ci--) {
                        char c = s.charAt(ci);
                        if (c == '}') braceBal++;
                        else if (c == '{') {
                            braceBal--;
                            if (braceBal < 0) break; // left enclosing block
                        }
                    }
                    if (braceBal < 0) break;
                }

                if (matchLine < 0) {
                    System.err.println("[FixResugar] WARN: no matching `new` for " + varName + " in " + fn + ":" + (m + 1));
                    continue;
                }

                // Move lines [matchLine+1 .. m-1] before matchLine, and replace [matchLine .. endLine]
                List<String> between = new ArrayList<>(lines.subList(matchLine + 1, m));
                String combinedNew = newIndent + (declType != null ? declType + " " : "") + varName + " = new " + allocType + "(" + argSb + ")" + tailAfterCall;
                List<String> rep = new ArrayList<>(between);
                rep.addAll(Arrays.asList(combinedNew.split("\\n", -1)));

                lines.subList(matchLine, endLine + 1).clear();
                lines.addAll(matchLine, rep);
                count[0]++;
                progress = true;
                break;
            }
        }
        return String.join("\n", lines);
    }
}
