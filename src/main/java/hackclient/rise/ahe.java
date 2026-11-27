package hackclient.rise;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.minecraft.util.ResourceLocation;

public final class ahe {
   private final NavigableMap<String, List<String>> aMZ;
   private static final int aNa = 64;
   private static final String[] aNb = new String[]{
      "rise/ime/rise.dict.yaml", "rise/ime/rise_extra_common_words.dict.yaml", "rise/ime/luna_pinyin.sogou2.dict.yaml"
   };

   private ahe(NavigableMap<String, List<String>> var1) {
      this.aMZ = var1;
   }

   public List<String> s(String var1, int var2) {
      if (var1 == null) {
         return Collections.emptyList();
      } else {
         String var3 = var1.toLowerCase(Locale.ROOT);
         List var4 = this.aMZ.get(var3);
         if (var4 != null && !var4.isEmpty()) {
            return a(var3, var4, var2);
         } else if (var2 <= 0) {
            return Collections.emptyList();
         } else {
            ArrayList var5 = new ArrayList(var2);
            String var7 = var3 + "\uffff";

            for (List var9 : this.aMZ.subMap(var3, true, var7, true).values()) {
               for (String var11 : (Iterable<String>)(Object)(var9)) {
                  if (var11 != null && !var11.isEmpty()) {
                     var5.add(var11);
                     if (var5.size() >= var2) {
                        return var5;
                     }
                  }
               }
            }

            return a(var3, var5, var2);
         }
      }
   }

   private static List<String> a(String var0, List<String> var1, int var2) {
      if (var1 != null && !var1.isEmpty()) {
         if (var1.size() <= 1) {
            return var1;
         } else {
            ahi var3 = ahi.vl();
            ArrayList<ahf> var4 = new ArrayList<>(var1.size());

            for (int var5 = 0; var5 < var1.size(); var5++) {
               String var6 = (String)var1.get(var5);
               if (var6 != null && !var6.isEmpty()) {
                  int var7 = var3.C(var0, var6);
                  int var8 = var3.cc(var6);
                  int var9 = var7 * 1000 + var8;
                  var4.add(new ahf(var6, var9, var5));
               }
            }

            var4.sort((var0x, var1x) -> {
               int var2x = Integer.compare(var1x.aNd, var0x.aNd);
               return var2x != 0 ? var2x : Integer.compare(var0x.aNe, var1x.aNe);
            });
            int var10 = var2 <= 0 ? var4.size() : Math.min(var2, var4.size());
            ArrayList var11 = new ArrayList(var10);

            for (int var12 = 0; var12 < var10; var12++) {
               var11.add(((ahf)var4.get(var12)).aNc);
            }

            return var11;
         }
      } else {
         return Collections.emptyList();
      }
   }

   public static ahe uV() {
      TreeMap var0 = new TreeMap();
      a(var0, "a", "啊", "阿", "吖");
      a(var0, "o", "哦", "噢", "喔");
      a(var0, "e", "呃", "额", "鹅");
      a(var0, "ai", "爱", "矮", "挨", "哎");
      a(var0, "ei", "诶", "欸");
      a(var0, "ao", "奥", "熬", "傲", "凹");
      a(var0, "ou", "欧", "偶", "哦");
      a(var0, "an", "安", "按", "案");
      a(var0, "en", "嗯", "恩");
      a(var0, "ang", "昂", "盎");
      a(var0, "eng", "嗯");
      a(var0, "er", "二", "而", "耳");
      a(var0, "ni", "你", "尼", "呢");
      a(var0, "hao", "好", "号", "浩");
      a(var0, "ma", "吗", "妈", "马");
      a(var0, "wo", "我", "握", "窝");
      a(var0, "shi", "是", "时", "事", "十");
      a(var0, "xian", "显", "现", "先", "线");
      a(var0, "xianshi", "显示");
      a(var0, "xuan", "渲", "选", "宣");
      a(var0, "ran", "染", "然", "燃");
      a(var0, "xuanran", "渲染");
      a(var0, "bps", "BPS");
      a(var0, "de", "的", "得", "德");
      a(var0, "le", "了", "乐", "勒");
      a(var0, "bu", "不", "部", "步");
      a(var0, "zai", "在", "再", "载");
      a(var0, "you", "有", "又", "友", "右");
      a(var0, "mei", "没", "美", "每");
      a(var0, "yao", "要", "摇", "药");
      a(var0, "hen", "很", "狠", "恨");
      a(var0, "kan", "看", "砍", "刊");
      a(var0, "ting", "听", "停", "厅");
      a(var0, "shuo", "说", "硕", "朔");
      a(var0, "xie", "写", "些", "谢");
      a(var0, "qing", "请", "清", "情");
      a(var0, "xiexie", "谢谢");
      a(var0, "nihao", "你好");
      a(var0, "zaijian", "再见");
      a(var0, "shiwo", "是我");
      a(var0, "li", "里", "李", "理", "力", "礼", "利", "离", "梨");
      a(var0, "liu", "六", "流", "刘", "留", "柳", "溜");
      a(var0, "lin", "林", "临", "邻", "琳", "淋");
      a(var0, "ling", "零", "领", "令", "灵", "玲");
      a(var0, "lian", "连", "脸", "练", "恋", "莲");
      a(var0, "liang", "两", "量", "亮", "良", "凉");
      a(var0, "lu", "路", "录", "露", "卢", "鲁");
      a(var0, "lou", "楼", "喽", "漏", "搂");
      a(var0, "yi", "一", "亿", "以");
      a(var0, "er", "二", "而", "尔");
      a(var0, "san", "三", "散", "伞");
      a(var0, "si", "四", "死", "司");
      a(var0, "wu", "五", "无", "吴");
      a(var0, "liu", "六", "流", "刘");
      a(var0, "qi", "七", "起", "其");
      a(var0, "ba", "八", "吧", "把");
      a(var0, "jiu", "九", "久", "酒");
      a(var0, "shi", "十");
      a(var0, "lv", "绿", "吕", "旅");
      a(var0, "nve", "虐");
      c(var0);
      b(var0);
      return new ahe(a(var0));
   }

   private static void a(Map<String, List<String>> var0, String var1, String... var2) {
      if (var1 != null && !var1.isEmpty() && var2 != null && var2.length != 0) {
         ArrayList var3 = new ArrayList(var2.length);

         for (String var7 : var2) {
            if (var7 != null && !var7.isEmpty()) {
               var3.add(var7);
            }
         }

         if (!var3.isEmpty()) {
            var0.put(var1.toLowerCase(Locale.ROOT), Collections.unmodifiableList(var3));
         }
      }
   }

   private static void b(Map<String, List<String>> var0) {
      try {
         File var1 = net.minecraft.client.d.BL().bkD;
         if (var1 == null) {
            return;
         }

         File var2 = new File(var1, "Rise");
         if (!var2.isDirectory()) {
            return;
         }

         File var3 = new File(var2, "pinyin_dict.properties");
         if (var3.isFile()) {
            a(var3, var0, true);
         }

         File var4 = e(var2);
         if (var4 == null) {
            return;
         }

         File var5 = new File(var2, "pinyin_dict.cache.properties");
         if (var5.isFile() && var5.lastModified() >= var4.lastModified()) {
            a(var5, var0, true);
            return;
         }

         LinkedHashMap var6 = new LinkedHashMap();
         a(var4, var6);
         if (var6.isEmpty()) {
            return;
         }

         a(var0, var6, true);
         b(var5, var6);
      } catch (Throwable var7) {
      }
   }

   private static NavigableMap<String, List<String>> a(NavigableMap<String, List<String>> var0) {
      return Collections.unmodifiableNavigableMap(var0);
   }

   private static void c(Map<String, List<String>> var0) {
      try {
         net.minecraft.client.d var1 = net.minecraft.client.d.BL();
         if (var1 == null || var1.Cd() == null) {
            return;
         }

         for (String var5 : aNb) {
            if (var5 != null && !var5.isEmpty()) {
               ResourceLocation var6 = new ResourceLocation(var5);
               InputStream var7 = var1.Cd().v(var6).getInputStream();
               if (var7 != null) {
                  LinkedHashMap var8 = new LinkedHashMap();

                  try (BufferedReader var9 = new BufferedReader(new InputStreamReader(var7, StandardCharsets.UTF_8))) {
                     a(var9, var8);
                  }

                  a(var0, var8, false);
               }
            }
         }
      } catch (Throwable var14) {
      }
   }

   private static void a(Map<String, List<String>> var0, Map<String, LinkedHashSet<String>> var1, boolean var2) {
      if (var0 != null && var1 != null && !var1.isEmpty()) {
         for (Entry var4 : var1.entrySet()) {
            String var5 = (String)var4.getKey();
            LinkedHashSet var6 = (LinkedHashSet)var4.getValue();
            if (var5 != null && !var5.isEmpty() && var6 != null && !var6.isEmpty()) {
               LinkedHashSet<String> var7 = new LinkedHashSet<>();
               List var8 = (List)var0.get(var5);
               if (var2) {
                  var7.addAll(var6);
                  if (var8 != null) {
                     var7.addAll(var8);
                  }
               } else {
                  if (var8 != null) {
                     var7.addAll(var8);
                  }

                  var7.addAll(var6);
               }

               ArrayList var9 = new ArrayList(Math.min(64, var7.size()));

               for (String var11 : var7) {
                  if (var11 != null && !var11.isEmpty()) {
                     var9.add(var11);
                     if (var9.size() >= 64) {
                        break;
                     }
                  }
               }

               if (!var9.isEmpty()) {
                  var0.put(var5, Collections.unmodifiableList(var9));
               }
            }
         }
      }
   }

   private static void a(File var0, Map<String, List<String>> var1, boolean var2) {
      String var4;
      try (BufferedReader var3 = new BufferedReader(new InputStreamReader(new FileInputStream(var0), StandardCharsets.UTF_8))) {
         while ((var4 = var3.readLine()) != null) {
            var4 = var4.trim();
            if (!var4.isEmpty() && !var4.startsWith("#")) {
               int var5 = var4.indexOf(61);
               if (var5 > 0) {
                  String var6 = var4.substring(0, var5).trim().toLowerCase(Locale.ROOT);
                  String var7 = var4.substring(var5 + 1).trim();
                  if (!var6.isEmpty() && !var7.isEmpty()) {
                     String[] var8 = var7.split(",");
                     ArrayList var9 = new ArrayList(Math.min(var8.length, 64));

                     for (String var13 : var8) {
                        String var14 = var13.trim();
                        if (!var14.isEmpty()) {
                           var9.add(var14);
                           if (var9.size() >= 64) {
                              break;
                           }
                        }
                     }

                     if (!var9.isEmpty()) {
                        LinkedHashMap var19 = new LinkedHashMap();
                        var19.put(var6, new LinkedHashSet(var9));
                        a(var1, var19, var2);
                     }
                  }
               }
            }
         }
      } catch (Throwable var17) {
      }
   }

   private static File e(File var0) {
      try {
         File var1 = new File(var0, "pinyin.dict.yaml");
         if (var1.isFile()) {
            return var1;
         }

         File var2 = new File(var0, "pinyin_dict.dict.yaml");
         if (var2.isFile()) {
            return var2;
         }

         File var3 = new File(var0, "pinyin_dict.tsv");
         if (var3.isFile()) {
            return var3;
         }

         File var4 = new File(var0, "pinyin_dict.txt");
         if (var4.isFile()) {
            return var4;
         }

         File[] var5 = var0.listFiles((var0x, var1x) -> var1x != null && var1x.toLowerCase(Locale.ROOT).endsWith(".dict.yaml"));
         if (var5 != null && var5.length > 0) {
            File var6 = var5[0];

            for (File var10 : var5) {
               if (var10 != null && var10.isFile() && var10.lastModified() > var6.lastModified()) {
                  var6 = var10;
               }
            }

            return var6;
         }
      } catch (Throwable var11) {
      }

      return null;
   }

   private static void a(File var0, Map<String, LinkedHashSet<String>> var1) {
      try (BufferedReader var2 = new BufferedReader(new InputStreamReader(new FileInputStream(var0), StandardCharsets.UTF_8))) {
         a(var2, var1);
      } catch (Throwable var7) {
      }
   }

   private static void a(BufferedReader var0, Map<String, LinkedHashSet<String>> var1) {
      try {
      String var2;
      while ((var2 = var0.readLine()) != null) {
         var2 = var2.trim();
         if (!var2.isEmpty() && !var2.startsWith("#")) {
            int var3 = var2.indexOf(9);
            if (var3 > 0) {
               String[] var4 = var2.split("\t");
               if (var4.length >= 2) {
                  String var5 = var4[0].trim();
                  String var6 = var4[1].trim();
                  if (!var5.isEmpty() && !var6.isEmpty()) {
                     String var7 = ca(var6);
                     if (!var7.isEmpty()) {
                        LinkedHashSet var8 = var1.computeIfAbsent(var7, var0x -> new LinkedHashSet());
                        if (var8.size() < 64) {
                           var8.add(var5);
                        }
                     }
                  }
               }
            }
         }
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static String ca(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.trim().toLowerCase(Locale.ROOT);
         var1 = var1.replace(" ", "");
         var1 = var1.replace("'", "");
         var1 = var1.replace("u:", "v");
         return var1.replace("ü", "v");
      } else {
         return "";
      }
   }

   private static void b(File var0, Map<String, LinkedHashSet<String>> var1) {
      try {
         if (var0 == null || var1 == null || var1.isEmpty()) {
            return;
         }

         try (FileOutputStream var2 = new FileOutputStream(var0)) {
            var2.write(
               "# Auto-generated cache. Source: user IME dict file\n# Do not edit; edit your *.dict.yaml / pinyin_dict.tsv instead.\n"
                  .getBytes(StandardCharsets.UTF_8)
            );

            for (Entry var4 : var1.entrySet()) {
               String var5 = (String)var4.getKey();
               LinkedHashSet var6 = (LinkedHashSet)var4.getValue();
               if (var5 != null && !var5.isEmpty() && var6 != null && !var6.isEmpty()) {
                  StringBuilder var7 = new StringBuilder();
                  boolean var8 = true;

                  for (String var10 : (Iterable<String>)(Object)(var6)) {
                     if (var10 != null && !var10.isEmpty()) {
                        if (!var8) {
                           var7.append(',');
                        }

                        var7.append(var10.replace(",", "，"));
                        var8 = false;
                     }
                  }

                  if (!var8) {
                     var2.write(var5.getBytes(StandardCharsets.UTF_8));
                     var2.write(61);
                     var2.write(var7.toString().getBytes(StandardCharsets.UTF_8));
                     var2.write(10);
                  }
               }
            }
         }
      } catch (Throwable var13) {
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
