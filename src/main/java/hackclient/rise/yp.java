package hackclient.rise;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class yp {
   private static final byte[] auE = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
   private static final byte[] auF = new byte[]{-1, -40, -1};
   private static final byte[] auG = new byte[]{71, 73, 70, 56, 55, 97};
   private static final byte[] auH = new byte[]{71, 73, 70, 56, 57, 97};
   private static final long auI = 15000L;
   private static volatile boolean auJ = false;
   private static final Pattern auK = Pattern.compile("(https?://[^\\s<>\\\"']+)", 2);
   private static final Pattern auL = Pattern.compile("(?is)<meta\\b[^>]*>");
   private static final Pattern auM = Pattern.compile("(?is)\\bcontent\\s*=\\s*[\"']([^\"']+)[\"']");
   private static final String[] auN = new String[]{".png", ".jpg", ".jpeg", ".gif", ".webp", ".bmp"};
   private static final String[] auO = new String[]{".mp4", ".webm", ".mov"};
   private static final int auP = 3;
   private static final int auQ = 8;
   private static final int auR = 10485760;
   private static final int auS = 200;
   private static final int auT = 4096;
   private static final String[] auU = new String[]{
      "discord.com",
      "discordapp.com",
      "media.discordapp.net",
      "cdn.discordapp.com",
      "imgur.com",
      "i.imgur.com",
      "giphy.com",
      "media.giphy.com",
      "media0.giphy.com",
      "media1.giphy.com",
      "media2.giphy.com",
      "media3.giphy.com",
      "media4.giphy.com",
      "tenor.com",
      "media.tenor.com",
      "tenor.googleapis.com",
      "imgflip.com",
      "i.imgflip.com",
      "reddit.com",
      "i.redd.it",
      "preview.redd.it",
      "styles.redditmedia.com",
      "external-preview.redd.it",
      "twimg.com",
      "x.com",
      "gyazo.com",
      "i.gyazo.com",
      "scdn.co",
      "prnt.sc",
      "prntscr.com",
      "imgbox.com",
      "th.imgbox.com",
      "freeimagehost.com",
      "servimg.com",
      "tinypic.com",
      "tinypic.org",
      "streamable.com",
      "cloudinary.com",
      "res.cloudinary.com",
      "imgbb.com",
      "i.ibb.co",
      "postimages.org",
      "i.postimg.cc",
      "imagebb.com",
      "i.ibb.co",
      "swapzd.com",
      "lhosti.com",
      "ifunny.co",
      "pifunny.com",
      "meme-kingdom.com",
      "lomdei.com"
   };
   private final Map<String, yo> auV = new ConcurrentHashMap<>();
   private final Set<String> auW = ConcurrentHashMap.newKeySet();
   private final ExecutorService auXX = Executors.newFixedThreadPool(3);
   private static final ExecutorService auY = Executors.newCachedThreadPool(var0 -> {
      Thread var1 = new Thread(var0, "ChatImage-Decode");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private final net.minecraft.client.d auZ = net.minecraft.client.d.BL();

   private static synchronized void nU() {
      if (!auJ) {
         auJ = true;
         System.out.println("[ChatImage] Security sandbox initialized (format validation + timeout protection)");
      }
   }

   private static boolean a(byte[] var0, yu var1, String var2, yr var3) {
      nU();
      ys[] var10000 = new ys[1];
      Exception[] var11 = new Exception[1];
      Callable var6 = () -> {
         if (var1 == yu.avm) {
            yq var3x = h(var0);
            return var3x != null ? new ys(var3x.ava, var3x.avb, var3x.ava.length) : null;
         } else {
            BufferedImage var2x = ImageIO.read(new ByteArrayInputStream(var0));
            return var2x != null ? new ys(new BufferedImage[]{var2x}, new int[]{100}, 1) : null;
         }
      };
      Future var7 = auY.submit(var6);

      try {
         ys var8 = (ys)var7.get(15000L, TimeUnit.MILLISECONDS);
         if (var8 == null) {
            return false;
         } else {
            var3.ava = var8.avd;
            var3.avb = var8.ave;
            var3.avc = var8.avf;
            return true;
         }
      } catch (TimeoutException var9) {
         var7.cancel(true);
         System.out.println("[ChatImage] decode timed out for: " + var2);
         return false;
      } catch (Exception var10) {
         System.out.println("[ChatImage] decode threw: " + var10.getClass().getSimpleName() + ": " + var10.getMessage());
         return false;
      }
   }

   private static yu b(byte[] var0) {
      if (var0 == null || var0.length < 8) {
         return yu.avp;
      } else if (a(var0, auE)) {
         return yu.avk;
      } else if (a(var0, auF)) {
         return yu.avl;
      } else if (a(var0, auG) || a(var0, auH)) {
         return yu.avm;
      } else if (var0.length >= 12
         && var0[0] == 82
         && var0[1] == 73
         && var0[2] == 70
         && var0[3] == 70
         && var0[8] == 87
         && var0[9] == 69
         && var0[10] == 66
         && var0[11] == 80) {
         return yu.avo;
      } else {
         return var0[0] == 66 && var0[1] == 77 ? yu.avn : yu.avp;
      }
   }

   private static boolean a(byte[] var0, byte[] var1) {
      if (var0.length < var1.length) {
         return false;
      } else {
         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var0[var2] != var1[var2]) {
               return false;
            }
         }

         return true;
      }
   }

   private static boolean a(byte[] var0, yu var1) {
      switch (var1) {
         case avk:
            return c(var0);
         case avl:
            return d(var0);
         case avm:
            return e(var0);
         case avn:
            return g(var0);
         case avo:
            return f(var0);
         default:
            return false;
      }
   }

   private static boolean c(byte[] var0) {
      if (var0.length < 29) {
         return false;
      } else if (var0[12] == 73 && var0[13] == 72 && var0[14] == 68 && var0[15] == 82) {
         int var1 = (var0[16] & 255) << 24 | (var0[17] & 255) << 16 | (var0[18] & 255) << 8 | var0[19] & 255;
         int var2 = (var0[20] & 255) << 24 | (var0[21] & 255) << 16 | (var0[22] & 255) << 8 | var0[23] & 255;
         if (var1 > 0 && var2 > 0 && var1 <= 4096 && var2 <= 4096) {
            int var3 = var0[25] & 255;
            if (var3 != 3 && var3 != 4) {
               boolean var4 = false;
               boolean var5 = false;
               int var6 = 8;

               while (var6 + 12 <= var0.length) {
                  int var7 = (var0[var6] & 255) << 24 | (var0[var6 + 1] & 255) << 16 | (var0[var6 + 2] & 255) << 8 | var0[var6 + 3] & 255;
                  if (var6 + 12 + var7 > var0.length) {
                     break;
                  }

                  String var8 = new String(var0, var6 + 4, 4, StandardCharsets.US_ASCII);
                  if ("IDAT".equals(var8)) {
                     var4 = true;
                  }

                  if ("IEND".equals(var8)) {
                     var5 = true;
                     break;
                  }

                  int var9 = var6 + 12 + var7;
                  if (var9 < var6) {
                     break;
                  }

                  var6 = var9;
               }

               return var4 && var5;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean d(byte[] var0) {
      if (var0.length >= 2 && var0[0] == -1 && var0[1] == -40) {
         boolean var1 = false;
         int var2 = 2;

         while (true) {
            while (var2 < var0.length - 1) {
               if (var0[var2] != -1) {
                  var2++;
               } else {
                  byte var3 = var0[var2 + 1];
                  if (var3 == -1) {
                     var2++;
                  } else {
                     if (var3 != -64 && var3 != -63 && var3 != -62) {
                        if (var3 != -38 && var2 + 3 <= var0.length) {
                           int var6 = (var0[var2 + 2] & 255) << 8 | var0[var2 + 3] & 255;
                           int var7 = var2 + 2 + var6;
                           if (var7 >= var2 && var7 <= var0.length) {
                              var2 = var7;
                              continue;
                           }
                        }
                        break;
                     }

                     if (var2 + 9 > var0.length) {
                        return false;
                     }

                     var1 = true;
                     int var4 = (var0[var2 + 5] & 255) << 8 | var0[var2 + 6] & 255;
                     int var5 = (var0[var2 + 7] & 255) << 8 | var0[var2 + 8] & 255;
                     if (var5 <= 0 || var4 <= 0 || var5 > 4096 || var4 > 4096) {
                        return false;
                     }
                     break;
                  }
               }
            }

            return var1;
         }
      } else {
         return false;
      }
   }

   private static boolean e(byte[] var0) {
      if (var0.length < 14) {
         return false;
      } else {
         String var1 = new String(var0, 0, 6, StandardCharsets.US_ASCII);
         if (!var1.startsWith("GIF8")) {
            return false;
         } else {
            int var2 = var0[6] & 255 | (var0[7] & 255) << 8;
            int var3 = var0[8] & 255 | (var0[9] & 255) << 8;
            if (var2 > 0 && var3 > 0 && var2 <= 4096 && var3 <= 4096) {
               int var4 = 0;
               int var5 = 13;
               int var6 = var0[10] & 255;
               if ((var6 & 128) != 0) {
                  int var7 = 3 * (1 << (var6 & 7) + 1);
                  if (var5 + var7 < var5 || var5 + var7 > var0.length) {
                     return false;
                  }

                  var5 += var7;
               }

               while (var5 < var0.length - 1 && var4 <= 200) {
                  int var9 = var0[var5] & 255;
                  if (var9 == 33) {
                     if (var5 + 1 >= var0.length) {
                        break;
                     }

                     var5 += 2;

                     while (var5 < var0.length) {
                        int var10 = var0[var5] & 255;
                        if (var10 == 0) {
                           var5++;
                           break;
                        }

                        var5 += 1 + var10;
                        if (var5 > var0.length) {
                           break;
                        }
                     }
                  } else if (var9 == 44) {
                     var4++;
                     var5 += 10;
                     if (var5 < var0.length) {
                        var5++;
                     }

                     while (var5 < var0.length) {
                        int var8 = var0[var5] & 255;
                        if (var8 == 0) {
                           var5++;
                           break;
                        }

                        var5 += 1 + var8;
                        if (var5 > var0.length) {
                           break;
                        }
                     }
                  } else {
                     if (var9 == 59) {
                        break;
                     }

                     var5++;
                  }
               }

               return var4 > 0 && var4 <= 200;
            } else {
               return false;
            }
         }
      }
   }

   private static boolean f(byte[] var0) {
      if (var0.length < 30) {
         return false;
      } else if (var0[0] == 82 && var0[1] == 73 && var0[2] == 70 && var0[3] == 70) {
         if (var0[8] == 87 && var0[9] == 69 && var0[10] == 66 && var0[11] == 80) {
            int var1 = 12;
            boolean var2 = false;
            int var3 = 0;
            int var4 = 0;

            while (var1 + 8 <= var0.length) {
               int var5 = var0[var1 + 4] & 255 | (var0[var1 + 5] & 255) << 8 | (var0[var1 + 6] & 255) << 16 | (var0[var1 + 7] & 255) << 24;
               String var6 = new String(var0, var1, 4, StandardCharsets.US_ASCII);
               if ("VP8 ".equals(var6) && var1 + 14 <= var0.length) {
                  var2 = true;
                  var3 = var0[var1 + 10] & 255 | (var0[var1 + 11] & 255) << 8;
                  var4 = var0[var1 + 12] & 255 | (var0[var1 + 13] & 255) << 8;
               } else if ("VP8L".equals(var6) && var1 + 14 <= var0.length) {
                  var2 = true;
                  int var7 = var0[var1 + 8] & 255 | (var0[var1 + 9] & 255) << 8;
                  if (var7 == 47) {
                     var3 = var0[var1 + 10] & 255 | (var0[var1 + 11] & 255) << 8;
                     var4 = var0[var1 + 12] & 255 | (var0[var1 + 13] & 255) << 8;
                     var3 = (var3 & 16383) + 1;
                     var4 = (var4 & 16383) + 1;
                  }
               } else if ("VP8X".equals(var6) && var1 + 18 <= var0.length) {
                  var2 = true;
                  var3 = (var0[var1 + 12] & 255 | (var0[var1 + 13] & 255) << 8 | (var0[var1 + 14] & 255) << 16) + 1;
                  var4 = (var0[var1 + 15] & 255 | (var0[var1 + 16] & 255) << 8 | (var0[var1 + 17] & 255) << 16) + 1;
               }

               var1 += 8 + var5;
               if (var5 % 2 != 0) {
                  var1++;
               }
            }

            return !var2 ? false : var3 > 0 && var4 > 0 && var3 <= 4096 && var4 <= 4096;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean g(byte[] var0) {
      if (var0.length >= 54 && var0[0] == 66 && var0[1] == 77) {
         int var3 = var0[14] & 255 | (var0[15] & 255) << 8 | (var0[16] & 255) << 16 | (var0[17] & 255) << 24;
         int var1;
         int var2;
         if (var3 == 12) {
            var1 = var0[18] & 255 | (var0[19] & 255) << 8;
            var2 = var0[20] & 255 | (var0[21] & 255) << 8;
         } else {
            var1 = var0[18] & 255 | (var0[19] & 255) << 8 | (var0[20] & 255) << 16 | (var0[21] & 255) << 24;
            var2 = Math.abs(var0[22] & 255 | (var0[23] & 255) << 8 | (var0[24] & 255) << 16 | (var0[25] & 255) << 24);
         }

         return var1 > 0 && var2 > 0 && var1 <= 4096 && var2 <= 4096;
      } else {
         return false;
      }
   }

   private static yq h(byte[] var0) {
      try {
      int var1 = i(var0);
      if (var1 > 0 && var1 <= 200) {
         ByteArrayInputStream var2 = new ByteArrayInputStream(var0);
         ImageInputStream var3 = ImageIO.createImageInputStream(var2);
         if (var3 == null) {
            return null;
         } else {
            try {
               Iterator var4 = ImageIO.getImageReaders(var3);
               if (!var4.hasNext()) {
                  return null;
               } else {
                  ImageReader var5 = (ImageReader)var4.next();

                  try {
                     var5.setInput(var3, false, false);
                     int var6 = var5.getNumImages(true);
                     if (var6 > 200) {
                        return null;
                     } else {
                        BufferedImage[] var7 = new BufferedImage[var6];
                        int[] var8 = new int[var6];

                        for (int var9 = 0; var9 < var6; var9++) {
                           var7[var9] = var5.read(var9);
                           if (!c(var7[var9])) {
                              return null;
                           }

                           var8[var9] = a(var5.getImageMetadata(var9));
                        }

                        return new yq(var7, var8);
                     }
                  } finally {
                     var5.dispose();
                  }
               }
            } finally {
               var3.close();
            }
         }
      } else {
         return null;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static int i(byte[] var0) {
      int var1 = 0;
      int var2 = 13;
      int var3 = var0[10] & 255;
      if ((var3 & 128) != 0) {
         int var4 = 3 * (1 << (var3 & 7) + 1);
         if (var2 + var4 < var2 || var2 + var4 > var0.length) {
            return 0;
         }

         var2 += var4;
      }

      while (var2 < var0.length - 1 && var1 <= 200) {
         int var6 = var0[var2] & 255;
         if (var6 == 33) {
            if (var2 + 1 >= var0.length) {
               break;
            }

            var2 += 2;

            while (var2 < var0.length) {
               int var7 = var0[var2] & 255;
               if (var7 == 0) {
                  var2++;
                  break;
               }

               var2 += 1 + var7;
               if (var2 > var0.length) {
                  break;
               }
            }
         } else if (var6 == 44) {
            var1++;
            var2 += 10;
            if (var2 < var0.length) {
               var2++;
            }

            while (var2 < var0.length) {
               int var5 = var0[var2] & 255;
               if (var5 == 0) {
                  var2++;
                  break;
               }

               var2 += 1 + var5;
               if (var2 > var0.length) {
                  break;
               }
            }
         } else {
            if (var6 == 59) {
               break;
            }

            var2++;
         }
      }

      return var1;
   }

   public List<String> Y(String var1) {
      ArrayList var2 = new ArrayList();
      Matcher var3 = auK.matcher(var1);

      while (var3.find()) {
         String var4 = this.ae(var3.group(1));
         if (var4 != null && this.af(var4)) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public boolean Z(String var1) {
      return !this.Y(var1).isEmpty();
   }

   public String aa(String var1) {
      List var2 = this.Y(var1);
      return var2.isEmpty() ? null : (String)var2.get(0);
   }

   public void b(yo var1) {
      String var2 = var1.nK();
      this.auV.putIfAbsent(var2, var1);
      if (!this.aj(var2)) {
         System.out.println("[ChatImage] blocked unsafe url " + var2);
         this.ac(var2);
      } else {
         if (this.auW.add(var2)) {
            System.out.println("[ChatImage] queued " + var2);
            this.auXX.submit(() -> this.a(var2, var2, 0, new LinkedHashSet<>()));
         }
      }
   }

   private void a(String var1, String var2, int var3, Set<String> var4) {
      if (var3 > 3 || !var4.add(var2)) {
         System.out.println("[ChatImage] stopping resolve depth for " + var2);
         if (var3 == 0) {
            this.ac(var1);
            this.auW.remove(var1);
         }
      } else if (!this.aj(var2)) {
         System.out.println("[ChatImage] blocked unsafe target " + var2);
         if (var3 == 0) {
            this.ac(var1);
            this.auW.remove(var1);
         }
      } else {
         try {
            for (String var6 : this.ag(var2)) {
               if (this.aj(var6)) {
                  try {
                     System.out.println("[ChatImage] downloading " + var6);
                     yt var7 = this.ab(var6);
                     if (var7 != null) {
                        System.out.println("[ChatImage] downloaded " + var6 + " status=" + var7.avj + " contentType=" + var7.avi + " resolved=" + var7.avh);
                        if (this.a(var1, var7)) {
                           System.out.println("[ChatImage] decoded " + var1);
                           return;
                        }

                        for (String var9 : this.n(var7.avh, var7.avi)) {
                           if (!this.aj(var9)) {
                              System.out.println("[ChatImage] blocked unsafe fallback " + var9);
                           } else {
                              System.out.println("[ChatImage] retrying decode fallback " + var9);
                              yt var10 = this.ab(var9);
                              if (var10 != null) {
                                 System.out
                                    .println(
                                       "[ChatImage] fallback downloaded "
                                          + var9
                                          + " status="
                                          + var10.avj
                                          + " contentType="
                                          + var10.avi
                                          + " resolved="
                                          + var10.avh
                                    );
                                 if (this.a(var1, var10)) {
                                    System.out.println("[ChatImage] decoded via fallback " + var1);
                                    return;
                                 }
                              }
                           }
                        }

                        if (this.a(var7)) {
                           var var17 = this.b(var7);
                           System.out.println("[ChatImage] html media candidates=" + var17);

                           for (String var19 : var17) {
                              this.a(var1, var19, var3 + 1, var4);
                              yo var11 = this.auV.get(var1);
                              if (var11 != null && var11.isLoaded() && !var11.nO()) {
                                 return;
                              }
                           }
                        }

                        System.out.println("[ChatImage] decode failed " + var1);
                     }
                  } catch (Exception var15) {
                     System.out.println("[ChatImage] failed " + var6 + " " + var15.getClass().getSimpleName() + ": " + var15.getMessage());
                  }
               } else {
                  System.out.println("[ChatImage] blocked unsafe candidate " + var6);
               }
            }

            System.out.println("[ChatImage] no candidate succeeded " + var1);
            if (var3 == 0) {
               this.ac(var1);
            }
         } finally {
            if (var3 == 0) {
               this.auW.remove(var1);
            }
         }
      }
   }

   private yt ab(String var1) {
      try {
      IOException var2 = null;

      for (Proxy var4 : this.nV()) {
         HttpURLConnection var5 = null;

         yt var11;
         try {
            var5 = (HttpURLConnection)new URL(var1).openConnection(var4);
            var5.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
            var5.setConnectTimeout(10000);
            var5.setReadTimeout(10000);
            var5.setDoInput(true);
            var5.connect();
            int var6 = var5.getResponseCode();
            if (var6 / 100 != 2) {
               continue;
            }

            try (
               InputStream var7 = var5.getInputStream();
               ByteArrayOutputStream var8 = new ByteArrayOutputStream();
            ) {
               byte[] var9 = new byte[8192];

               int var10;
               while ((var10 = var7.read(var9)) != -1) {
                  if (var8.size() > 10485760) {
                     throw new IOException("File too large");
                  }

                  var8.write(var9, 0, var10);
               }

               if (var8.size() > 10485760) {
                  throw new IOException("File too large");
               }

               var11 = new yt(var8.toByteArray(), var5.getURL().toString(), var5.getContentType(), var6);
            }
         } catch (IOException var23) {
            var2 = var23;
            continue;
         } finally {
            if (var5 != null) {
               var5.disconnect();
            }
         }

         return var11;
      }

      if (var2 != null) {
         throw var2;
      } else {
         return null;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private boolean a(String var1, yt var2) {
      byte[] var3 = var2.avg;
      yu var4 = b(var3);
      if (var4 == yu.avp) {
         System.out.println("[ChatImage] unknown format, no magic bytes match");
         return false;
      } else if (!a(var3, var4)) {
         System.out.println("[ChatImage] structure validation failed: " + var4);
         return false;
      } else {
         System.out.println("[ChatImage] format=" + var4 + " validated, decoding with timeout...");
         yr var5 = new yr();
         if (!a(var3, var4, var1, var5)) {
            return false;
         } else {
            for (int var6 = 0; var6 < var5.avc; var6++) {
               if (!c(var5.ava[var6])) {
                  System.out.println("[ChatImage] post-decode dimension check failed");
                  return false;
               }
            }

            yo var7 = this.auV.get(var1);
            if (var7 != null) {
               if (var5.avc == 1) {
                  var7.b(var5.ava[0]);
               } else {
                  var7.a(var5.ava, var5.avb);
               }
            }

            return true;
         }
      }
   }

   public void c(yo var1) {
      if (var1 != null && var1.nQ()) {
         synchronized (var1) {
            if (var1.nQ()) {
               BufferedImage[] var3 = var1.nR();
               if (var3 != null && var3.length != 0) {
                  int[] var4 = new int[var3.length];

                  for (int var5 = 0; var5 < var3.length; var5++) {
                     var4[var5] = TextureUtil.a(TextureUtil.Po(), var3[var5], true, true);
                  }

                  var1.a(var4);
                  System.out.println("[ChatImage] uploaded " + var4.length + " texture(s) for " + var1.nK());
               }
            }
         }
      }
   }

   private void ac(String var1) {
      yo var2 = this.auV.get(var1);
      if (var2 != null) {
         var2.nS();
      }

      System.out.println("[ChatImage] marked failed " + var1);
   }

   public yo ad(String var1) {
      return this.auV.get(var1);
   }

   private String ae(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var2;
         for (var2 = var1.trim(); !var2.isEmpty(); var2 = var2.substring(0, var2.length() - 1)) {
            char var3 = var2.charAt(var2.length() - 1);
            if (var3 != ')' && var3 != ']' && var3 != '}' && var3 != ',' && var3 != '.' && var3 != '!' && var3 != '?') {
               break;
            }
         }

         return var2.isEmpty() ? null : var2;
      } else {
         return null;
      }
   }

   private boolean af(String var1) {
      try {
         URI var2 = URI.create(var1);
         String var3 = var2.getScheme() == null ? "" : var2.getScheme().toLowerCase();
         return "http".equals(var3) || "https".equals(var3);
      } catch (IllegalArgumentException var4) {
         return false;
      }
   }

   private List<String> ag(String var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      var2.add(var1);

      try {
         URI var3 = URI.create(var1);
         String var4 = var3.getHost() == null ? "" : var3.getHost().toLowerCase();
         String var5 = var3.getPath();
         if ((var4.endsWith("discordapp.com") || var4.endsWith("discord.com")) && var5 != null && var5.contains("/attachments/")) {
            var2.add("https://media.discordapp.net" + var5);
            var2.add("https://cdn.discordapp.com" + var5);
         }
      } catch (IllegalArgumentException var6) {
      }

      return new ArrayList<>(var2);
   }

   private List<String> n(String var1, String var2) {
      LinkedHashSet var3 = new LinkedHashSet();

      try {
         URI var4 = URI.create(var1);
         String var5 = var4.getHost() == null ? "" : var4.getHost().toLowerCase();
         String var6 = var4.getPath();
         String var7 = this.ah(var4.getRawQuery());
         boolean var8 = var2 != null && var2.toLowerCase().contains("image/webp");
         boolean var9 = var5.endsWith("discordapp.net") && var6 != null && var6.contains("/attachments/");
         if (var8 && var9) {
            var3.add(this.a("https://cdn.discordapp.com", var6, var7));
            var3.add(this.a("https://media.discordapp.net", var6, var7));
         }
      } catch (IllegalArgumentException var10) {
      }

      return new ArrayList<>(var3);
   }

   private String ah(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         StringBuilder var2 = new StringBuilder();

         for (String var6 : var1.split("&")) {
            if (var6 != null && !var6.isEmpty()) {
               int var7 = var6.indexOf(61);
               String var8 = var7 >= 0 ? var6.substring(0, var7) : var6;
               if (!"format".equalsIgnoreCase(var8) && !"quality".equalsIgnoreCase(var8) && !"width".equalsIgnoreCase(var8) && !"height".equalsIgnoreCase(var8)
                  )
                {
                  if (var2.length() > 0) {
                     var2.append('&');
                  }

                  var2.append(var6);
               }
            }
         }

         return var2.length() == 0 ? null : var2.toString();
      } else {
         return null;
      }
   }

   private String a(String var1, String var2, String var3) {
      return var3 != null && !var3.isEmpty() ? var1 + var2 + "?" + var3 : var1 + var2;
   }

   private List<Proxy> nV() {
      ArrayList var1 = new ArrayList(1);
      Proxy var2 = this.auZ.Cb();
      if (var2 != null) {
         var1.add(var2);
      } else {
         var1.add(Proxy.NO_PROXY);
      }

      return var1;
   }

   public void hK() {
      for (yo var2 : this.auV.values()) {
         for (int var6 : var2.nP()) {
            if (var6 >= 0) {
               TextureUtil.cO(var6);
            }
         }
      }

      this.auV.clear();
      this.auXX.shutdown();
      auY.shutdown();
   }

   private boolean a(yt var1) {
      if (var1.avi != null && var1.avi.toLowerCase().contains("html")) {
         return true;
      } else {
         String var2 = new String(var1.avg, 0, Math.min(var1.avg.length, 256), StandardCharsets.UTF_8).toLowerCase();
         return var2.contains("<html") || var2.contains("<meta");
      }
   }

   private List<String> b(yt var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      String var3 = new String(var1.avg, StandardCharsets.UTF_8);

      URI var4;
      try {
         var4 = URI.create(var1.avh);
      } catch (IllegalArgumentException var9) {
         return new ArrayList<>(var2);
      }

      Matcher var5 = auL.matcher(var3);

      while (var5.find()) {
         String var6 = var5.group();
         String var7 = var6.toLowerCase();
         if (var7.contains("og:image")
            || var7.contains("twitter:image")
            || var7.contains("og:video")
            || var7.contains("twitter:player:stream")
            || var7.contains("twitter:image:src")) {
            Matcher var8 = auM.matcher(var6);
            if (var8.find()) {
               this.a(var2, var4, var8.group(1));
               if (var2.size() >= 8) {
                  break;
               }
            }
         }
      }

      return new ArrayList<>(var2);
   }

   private void a(Set<String> var1, URI var2, String var3) {
      String var4 = this.ae(var3);
      if (var4 != null) {
         try {
            String var5 = var2.resolve(var4).toString();
            if (this.ai(var5) && this.aj(var5)) {
               var1.add(var5);
            }
         } catch (IllegalArgumentException var6) {
         }
      }
   }

   private boolean ai(String var1) {
      try {
         URI var2 = URI.create(var1);
         String var3 = var2.getPath() == null ? "" : var2.getPath().toLowerCase();
         String var4 = var2.getHost() == null ? "" : var2.getHost().toLowerCase();

         for (String var8 : auN) {
            if (var3.endsWith(var8)) {
               return true;
            }
         }

         for (String var13 : auO) {
            if (var3.endsWith(var13)) {
               return true;
            }
         }

         return (var4.endsWith("discordapp.com") || var4.endsWith("discord.com") || var4.endsWith("discordapp.net")) && var3.contains("/attachments/");
      } catch (IllegalArgumentException var9) {
         return false;
      }
   }

   private static int a(IIOMetadata var0) {
      if (var0 == null) {
         return 100;
      } else {
         try {
            Node var1 = var0.getAsTree("javax_imageio_gif_image_1.0");
            Node var2 = a(var1, "GraphicControlExtension");
            if (var2 == null) {
               return 100;
            } else {
               NamedNodeMap var3 = var2.getAttributes();
               Node var4 = var3 == null ? null : var3.getNamedItem("delayTime");
               if (var4 == null) {
                  return 100;
               } else {
                  int var5 = Integer.parseInt(var4.getNodeValue());
                  return Math.max(var5 * 10, 20);
               }
            }
         } catch (Exception var6) {
            return 100;
         }
      }
   }

   private static Node a(Node var0, String var1) {
      if (var0 == null) {
         return null;
      } else if (var1.equals(var0.getNodeName())) {
         return var0;
      } else {
         for (Node var2 = var0.getFirstChild(); var2 != null; var2 = var2.getNextSibling()) {
            Node var3 = a(var2, var1);
            if (var3 != null) {
               return var3;
            }
         }

         return null;
      }
   }

   private boolean aj(String var1) {
      try {
         URI var2 = URI.create(var1);
         String var3 = var2.getScheme() == null ? "" : var2.getScheme().toLowerCase();
         if (!"http".equals(var3) && !"https".equals(var3)) {
            return false;
         } else {
            String var4 = var2.getHost() == null ? "" : var2.getHost().toLowerCase();
            if (!ak(var4)) {
               System.out.println("[ChatImage] domain not in allowlist: " + var4);
               return false;
            } else {
               return true;
            }
         }
      } catch (Exception var5) {
         return false;
      }
   }

   private static boolean ak(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         for (String var4 : auU) {
            if (var0.equals(var4) || var0.endsWith("." + var4)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean c(BufferedImage var0) {
      return var0.getWidth() > 0 && var0.getHeight() > 0 && var0.getWidth() <= 4096 && var0.getHeight() <= 4096;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
