package net.badlion.a;
import mc.*;

import com.mlomb.freetypejni.Face;
import com.mlomb.freetypejni.FreeType;
import com.mlomb.freetypejni.Library;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.Character.UnicodeScript;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.SystemUtils;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class KN {
   private static final List<Library> aqa = new ArrayList<>();
   private static final Logger LOGGER = LogManager.getLogger(KN.class);
   public static final MZ aqb = new MZ(null, 0, 0, 0, 0, 0, 0, 0.0F, false);
   public static final Random aqc = new SecureRandom();
   private final AtomicReference<Map<String, List<KN.a>>> aqd;
   public final AtomicReference<MP> aqe;
   private final Executor Qz;
   private final int[] aqf;
   private int amN;
   private net.badlion.clientcommon.util.aK aqg;
   private int aqh;
   public final Map<Integer, Na> aqi = new HashMap<>();
   private final List<Integer> aqj = new ArrayList<>();
   private final List<Integer> aqk = new ArrayList<>();
   public boolean aql = false;
   private boolean aqm = false;
   private final Map<MT, MP> aqn = new EnumMap<>(MT.class);
   private MR aqo = new MR(null);
   private int aqp;
   private net.badlion.clientcommon.util.aK aqq;
   private int aqr;
   public final Map<Integer, MU> aqs = new HashMap<>();
   private final List<Integer> aqt = new ArrayList<>();
   private final List<Integer> aqu = new ArrayList<>();
   public boolean aqv = false;
   private final Map<Class<? extends yM>, Map<Integer, MX>> aqw = new IdentityHashMap<>();
   private boolean aqx;
   private OP dS;
   private int amQ;
   private int aqy;
   private boolean loaded;
   public boolean rendering3D = false;

   public KN() {
      this.aqd = new AtomicReference<>(new HashMap<>());
      this.aqe = new AtomicReference<>(null);
      this.Qz = aBu.newSingleThreadExecutor(new KO(this));
      this.aqx = db.iW.aeC();
      this.aqf = new int[16];

      for (int var1 = 0; var1 < 16; var1++) {
         int var2 = (var1 >> 3 & 1) * 85;
         int var3 = (var1 >> 2 & 1) * 170 + var2;
         int var4 = (var1 >> 1 & 1) * 170 + var2;
         int var5 = (var1 & 1) * 170 + var2;
         if (var1 == 6) {
            var3 += 85;
         }

         this.aqf[var1] = (var3 & 0xFF) << 16 | (var4 & 0xFF) << 8 | var5 & 0xFF;
      }

      Library var6 = Ly();
      if (var6 == null) {
         LOGGER.warn("Failed to load FreeType, disabling new fonts");
      } else {
         this.loaded = true;
         df.gf().lb = var6;
         aqa.add(var6);
         this.aqh = 0;
         this.aqr = 0;
         this.aqg = new net.badlion.clientcommon.util.aK();
         this.aqg.flip();
         this.aqq = new net.badlion.clientcommon.util.aK();
         this.aqq.flip();
         if (this.aqx) {
            this.dS = new OP("blc/shaders/a/ptcv.glsl", "blc/shaders/a/ptcf.glsl", true, false);
            if (this.dS.getProgram() == 0) {
               return;
            }

            GL20.glBindAttribLocation(this.dS.getProgram(), 0, "position");
            GL20.glBindAttribLocation(this.dS.getProgram(), 1, "texCoord");
            GL20.glBindAttribLocation(this.dS.getProgram(), 2, "color");
            this.dS.RE();
            if (this.dS.getProgram() == -1) {
               this.aqx = false;
            }
         }

         this.amN = GL15.glGenBuffers();
         GL15.glBindBuffer(34962, this.amN);
         GL15.glBufferData(34962, this.aqg.bBz(), 35048);
         GL15.glBindBuffer(34962, db.iW.aeJ());
         if (this.aqx) {
            this.aqy = GL30.glGenVertexArrays();
            GL30.glBindVertexArray(this.aqy);
         }

         this.aqp = GL15.glGenBuffers();
         GL15.glBindBuffer(34962, this.aqp);
         GL15.glBufferData(34962, this.aqq.bBz(), 35048);
         if (this.aqx) {
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, 36, 0L);
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 2, 5126, false, 36, 12L);
            GL20.glEnableVertexAttribArray(2);
            GL20.glVertexAttribPointer(2, 4, 5126, false, 36, 20L);
            GL30.glBindVertexArray(db.iW.aeI());
            this.dS.enable();
            this.amQ = GL20.glGetUniformLocation(this.dS.getProgram(), "projectionMatrix");
            this.dS.disable();
         }

         GL15.glBindBuffer(34962, db.iW.aeJ());
         Runtime.getRuntime().addShutdownHook(new KP(this));
      }
   }

   public void Lo() {
      MT[] var1 = MT.values();
      CountDownLatch var2 = new CountDownLatch(var1.length);
      Object var3 = new Object();

      for (MT var7 : var1) {
         db.jp.l(new KQ(this, var7, var3, var2));
      }

      try {
         if (!var2.await(5L, TimeUnit.MINUTES)) {
            LOGGER.error("Fonts did not load within 5 minutes");
         }
      } catch (InterruptedException var8) {
         LOGGER.error("Could not load fonts as the thread got interrupted");
         Thread.currentThread().interrupt();
      }
   }

   public void s(List<KN.a> var1) {
      if (var1 == null) {
         MP var2 = this.aqe.getAndSet(null);
         this.clearCache();
         if (var2 != null) {
            var2.release();
         }
      } else {
         this.Qz.execute(new KR(this, var1));
      }
   }

   private void Lp() {
      Object var1;
      if (SystemUtils.IS_OS_WINDOWS) {
         File[] var2 = new File("C:\\Windows\\Fonts").listFiles(new KT(this));
         var1 = var2 == null ? null : Arrays.asList(var2);
      } else {
         boolean var22 = SystemUtils.IS_OS_MAC_OSX;

         try {
            ProcessBuilder var3 = new ProcessBuilder("fc-list", ":", "file");
            var3.environment();
            Process var4 = var3.start();

            try (BufferedReader var5 = new BufferedReader(new InputStreamReader(var4.getInputStream()))) {
               var1 = new LinkedList();

               String var7;
               while ((var7 = var5.readLine()) != null) {
                  String var8 = var7.substring(0, var7.length() - 2);
                  if (var8.toLowerCase(Locale.ROOT).endsWith(".ttf") && (!var22 || !var8.startsWith("/opt/X11/"))) {
                     File var9 = new File(var8);
                     if (var9.exists()) {
                        var1.add(var9);
                     }
                  }
               }
            }
         } catch (Exception var21) {
            LOGGER.warn("[CustomFontManager] Failed to load font list on MAC/Linux : " + var21.getMessage(), var21);
            var1 = null;
         }
      }

      TreeMap var23 = new TreeMap<>(new KU(this));
      var23.put("Default", null);
      if (var1 == null) {
         LOGGER.warn("[CustomFontManager] No system font files found");
      } else {
         Library var24 = Lz();

         for (File var27 : var1) {
            Face var29 = var24.newFace(var27.getAbsolutePath(), 0);
            if (var29 != null) {
               String var31 = var29.getFamilyName();
               Object var33 = (List)var23.get(var31);
               if (var33 == null) {
                  var33 = new ArrayList();
                  var23.put(var31, var33);
               }

               var33.add(new KN.a(var27, var29, null));
               var29.delete();
            }
         }

         Iterator var26 = var23.entrySet().iterator();

         while (var26.hasNext()) {
            Entry var28 = (Entry)var26.next();
            List var30 = (List)var28.getValue();
            if (var30 != null) {
               KN.a var32 = null;
               KN.a var34 = null;
               KN.a var35 = null;
               KN.a var10 = null;

               for (KN.a var12 : var30) {
                  if (var32 == null && !var12.aqF && !var12.aqG) {
                     var32 = var12;
                  }

                  if (var34 == null && var12.aqF && !var12.aqG) {
                     var34 = var12;
                  }

                  if (var35 == null && !var12.aqF && var12.aqG) {
                     var35 = var12;
                  }

                  if (var10 == null && var12.aqF && var12.aqG) {
                     var10 = var12;
                  }
               }

               if (var32 == null) {
                  var26.remove();
               } else {
                  var30.clear();
                  var30.add(var32);
                  var30.add(var34);
                  var30.add(var35);
                  var30.add(var10);
               }
            }
         }

         LOGGER.warn("[CustomFontManager] Found " + var23.size() + " system font files");
      }

      this.aqd.set(var23);
   }

   public boolean Lq() {
      return this.aqe.get() != null;
   }

   @aBP
   public int drawMCString(float var1, float var2, String var3, int var4) {
      if (this.aqm) {
         return -1;
      } else {
         if ((var4 & -67108864) == 0) {
            var4 |= -16777216;
         }

         net.badlion.clientcommon.util.W.v(var4, true);
         return (int)this.a(var1 - 1.0F, var2 - 2.0F, var3, 9.0F / MN.ayR, var4, (var4 >> 24 & 0xFF) / 255.0F);
      }
   }

   public float a(float var1, float var2, String var3, int var4) {
      if (this.aqm) {
         return -1.0F;
      } else {
         if ((var4 & -67108864) == 0) {
            var4 |= -16777216;
         }

         net.badlion.clientcommon.util.W.v(var4, true);
         return this.a(var1 - 1.0F, var2 - 2.0F, var3, 9.0F / MN.ayR, var4, (var4 >> 24 & 0xFF) / 255.0F);
      }
   }

   private float a(float var1, float var2, String var3, float var4, int var5, float var6) {
      if (var3 == null) {
         return 0.0F;
      } else {
         MP var7 = this.aqe.get();
         if (var7 == null) {
            return -1.0F;
         } else {
            db.iW.aes();
            db.iW.adT();
            db.iW.adZ();
            db.iW.aW(770, 771);
            db.iW.r(var4, var4, 1.0F);
            var1 /= var4;
            var2 /= var4;
            net.badlion.clientcommon.util.aF.a var8 = net.badlion.clientcommon.util.aF.cFW.bzy();
            float var9;
            float var10;
            if (var8 == null) {
               var9 = 1.0F;
               var10 = 1.0F;
            } else {
               float var11 = var8.bBy().m11();
               var9 = Math.max(XG.cx(var11 * 2.0F) / 2.0F, 1.0F);
               var10 = 1.0F / var9;
               db.iW.r(var10, var10, 1.0F);
               var1 *= var9;
               var2 *= var9;
            }

            float var34 = var9 * MN.ayR;
            var2 += var7.a(var34, MO.ASCENT);
            boolean var12 = false;
            boolean var13 = false;
            MW var14 = MW.azS;
            MW var15 = MW.azS;
            MP.a var16 = var7.bJ(var34);
            boolean var17 = false;
            byte var18 = 0;
            if (db.minecraft.UO().acf()) {
               var3 = db.minecraft.UO().dZ(var3);
            }

            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K var19 = ais.bhm;
            Map var20 = null;
            boolean var21 = false;
            if (var19.boY) {
               var20 = var19.n(var3, true);
            }

            int var22 = 0;
            int var23 = var3.codePointCount(0, var3.length());

            while (var22 < var23) {
               if (var19.boY && var22 == var19.bpb) {
                  var21 = false;
                  net.badlion.clientcommon.util.W.a(var19.boZ);
               }

               int var24 = var3.codePointAt(var22);
               if (var24 == 167 && var22 < var23 - 1) {
                  int var36 = Character.toLowerCase(var3.codePointAt(var22 + 1));
                  int var38 = "0123456789abcdefklmnor".indexOf(var36);
                  if (var38 != -1) {
                     if (var38 < 16) {
                        if (var14 != MW.azS) {
                           var14.render(-1, -1);
                           var14 = MW.azS;
                        }

                        if (var15 != MW.azS) {
                           var15.render(-1, -1);
                           var15 = MW.azS;
                        }

                        int var42 = this.aqf[var38];
                        net.badlion.clientcommon.util.U var47 = new net.badlion.clientcommon.util.U(
                           var42 >> 16, var42 >> 8 & 0xFF, var42 & 0xFF, (int)(var6 * 255.0F)
                        );
                        var19.boZ = var47;
                        net.badlion.clientcommon.util.W.a(var47);
                        var12 = false;
                        var13 = false;
                        var17 = false;
                        var18 = 0;
                     } else if (var38 == 16) {
                        var17 = true;
                     } else if (var38 == 17) {
                        var18 |= 1;
                     } else if (var38 == 18) {
                        var13 = true;
                     } else if (var38 == 19) {
                        var12 = true;
                     } else if (var38 == 20) {
                        var18 |= 2;
                     } else {
                        if (var14 != MW.azS) {
                           var14.render(-1, -1);
                           var14 = MW.azS;
                        }

                        if (var15 != MW.azS) {
                           var15.render(-1, -1);
                           var15 = MW.azS;
                        }

                        var12 = false;
                        var13 = false;
                        var17 = false;
                        var18 = 0;
                        net.badlion.clientcommon.util.W.v(var5, true);
                     }
                  }

                  var22 += Character.charCount(var24) + Character.charCount(var36);
               } else {
                  if (var20 != null) {
                     Pair var25 = (Pair)var20.get(var22);
                     if (var25 != null) {
                        aCN var26 = (aCN)var25.getA();
                        var19.bpa = var26;
                        var19.bpb = (Integer)var25.getB();
                        if (var26.bqU() == aCN.a.CHROMA) {
                           var21 = true;
                        } else {
                           net.badlion.clientcommon.util.W.a(var26.Ay());
                        }
                     }
                  }

                  if (var21) {
                     net.badlion.clientcommon.util.W.a(
                        new net.badlion.clientcommon.util.U(net.badlion.clientcommon.util.W.getChromaColor((int)var1, (int)var2))
                     );
                  }

                  ML var35 = var7.d(var24, var18, var34);
                  float var37 = var35.Ps().getAdvance();
                  if (var17) {
                     var35 = var7.e(var24, var18, var34);
                  }

                  if (var24 != 32) {
                     var7.a(var35);
                     if (!var35.isEmpty()) {
                        MR var27 = var7.Px();
                        db.iW.cw(var27.Da());
                        db.iY
                           .b(
                              (int)(var1 + var35.Ps().PW()),
                              (int)(var2 - var35.Ps().PX()),
                              var35.Pt(),
                              var35.Pu(),
                              var35.Ps().PU(),
                              var35.Ps().PV(),
                              var27.getSize(),
                              var27.getSize()
                           );
                        db.iW.cw(0);
                     } else {
                        float var39 = 1.0F / var4 / var10;
                        db.iW.aes();
                        db.iW.s(var1, var2 - 7.0F * var39, 0.0F);
                        db.iW.r(var39, var39, 1.0F);
                        char[] var28 = new char[4];
                        int var29 = 0;
                        if (var17) {
                           var28[0] = 167;
                           var28[1] = 'k';
                           var29 += 2;
                        }

                        var29 += Character.toChars(var24, var28, var29);
                        String var30 = new String(var28, 0, var29);
                        this.aqm = true;
                        var37 = db.minecraft.UO().c(var30, 0.0F, 0.0F, var5, false) * var39;
                        this.aqm = false;
                        db.iW.aet();
                        db.iW.adZ();
                     }
                  }

                  if (var12) {
                     if (var14 != MW.azS) {
                        var14.bK(var37);
                     } else {
                        float var40 = var16.PC();
                        float var43 = var16.getUnderlineThickness();
                        if (var43 > 0.0F) {
                           var43 = Math.max(1.0F, var43);
                           float var49 = var2 - var40 - var43 * 0.5F;
                           float var51 = var49 + var43;
                           var14 = new MW(var49, var51, var1, var1 + var37);
                        }
                     }
                  }

                  if (var13) {
                     if (var15 != MW.azS) {
                        var15.bK(var37);
                     } else {
                        float var41 = var16.PA() * 0.5F;
                        float var45 = var16.getUnderlineThickness();
                        if (var45 > 0.0F) {
                           var45 = Math.max(1.0F, var45);
                           float var50 = var2 - var41 - var45 * 0.5F;
                           float var52 = var50 + var45;
                           var15 = new MW(var50, var52, var1, var1 + var37);
                        }
                     }
                  }

                  var1 += var37;
                  var22 += Character.charCount(var24);
               }
            }

            if (var14 != MW.azS) {
               var14.render(-1, -1);
            }

            if (var15 != MW.azS) {
               var15.render(-1, -1);
            }

            db.iW.aea();
            db.iW.aet();
            net.badlion.clientcommon.util.W.aeq();
            return var1 * var4 / var9;
         }
      }
   }

   public boolean a(MutableInt var1, Xl var2, float var3, float var4, aCN var5, boolean var6) {
      return this.a(var1, var2, var3, var4, var5, 9.0F / MN.ayR, var6);
   }

   private boolean a(MutableInt var1, Xl var2, float var3, float var4, aCN var5, float var6, boolean var7) {
      MP var8 = this.aqe.get();
      if (var8 == null) {
         return false;
      } else {
         Na var9 = this.aqi.get(var1.getValue());
         if (var1.getValue() != -1 && var9 != null) {
            this.aqj.add(var1.getValue());
            boolean var10 = var9.a(var8, var6, var2, var3, var4, var5, var9.PI(), var7);
            if (var10) {
               this.aql = true;
            }

            boolean var11 = this.aqk.remove(var1.getValue());
            if (!var11) {
               this.aql = true;
            }

            return true;
         } else {
            if (var1.getValue() == -1) {
               var1.setValue(db.jn.bCa());
            }

            this.aqj.add(var1.getValue());
            this.aqi.put(var1.getValue(), new Na(this, var8, var6, var2, var3, var4, var5, var7));
            this.aql = true;
            return true;
         }
      }
   }

   public boolean Lr() {
      MP var1 = this.aqe.get();
      if (var1 == null) {
         return false;
      } else {
         if (this.aql || !this.aqk.isEmpty()) {
            this.gt();
            this.aql = false;
            this.aqk.clear();
         }

         if (this.aqj.isEmpty()) {
            return true;
         } else {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.aem();
            db.iW.cw(var1.Px().Da());
            GL15.glBindBuffer(34962, this.amN);
            GL11.glEnableClientState(32884);
            GL11.glEnableClientState(32888);
            GL11.glEnableClientState(32886);
            GL11.glVertexPointer(3, 5126, 36, 0L);
            GL11.glTexCoordPointer(2, 5126, 36, 12L);
            GL11.glColorPointer(4, 5126, 36, 20L);
            GL11.glDrawArrays(7, 0, this.aqh);
            GL11.glDisableClientState(32886);
            GL11.glDisableClientState(32888);
            GL11.glDisableClientState(32884);
            GL15.glBindBuffer(34962, db.iW.aeJ());
            db.iW.cw(0);

            for (int var3 : this.aqj) {
               Na var4 = this.aqi.get(var3);
               if (var4 != null) {
                  var4.PJ();
               }
            }

            this.aqk.addAll(this.aqj);
            this.aqj.clear();
            return true;
         }
      }
   }

   private void gt() {
      this.aqg.clear();
      this.aqh = 0;

      for (int var2 : this.aqj) {
         Na var3 = this.aqi.get(var2);
         if (var3 != null) {
            this.aqh = this.aqh + var3.PE() * 4;
            this.aqg.a(var3.PF(), 0, var3.PE() * 36);
            this.aqh = this.aqh + var3.PG() * 4;
            this.aqg.a(var3.PH(), 0, var3.PG() * 36);
         }
      }

      this.aqg.flip();
      GL15.glBindBuffer(34962, this.amN);
      GL15.glBufferData(34962, this.aqg.bBz(), 35048);
      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   public void clearCache() {
      this.aqi.clear();
      this.aqs.clear();
   }

   @aBP
   public int getMCStringWidth(String var1) {
      return this.aqm ? -1 : this.c(var1, 9.0F / MN.ayR);
   }

   private int c(String var1, float var2) {
      if (var1 == null) {
         return 0;
      } else {
         MP var3 = this.aqe.get();
         if (var3 == null) {
            return -1;
         } else {
            net.badlion.clientcommon.util.aF.a var4 = net.badlion.clientcommon.util.aF.cFW.bzy();
            float var5;
            if (var4 == null) {
               var5 = 1.0F;
            } else {
               float var6 = var4.bBy().m11();
               var5 = Math.max(XG.cx(var6 * 2.0F) / 2.0F, 1.0F);
            }

            float var14 = var5 * MN.ayR;
            int var7 = 0;
            byte var8 = 0;
            int var9 = 0;
            int var10 = var1.codePointCount(0, var1.length());

            while (var9 < var10) {
               int var11 = var1.codePointAt(var9);
               if (var11 == 167 && var9 < var10 - 1) {
                  int var12 = Character.toLowerCase(var1.codePointAt(var9 + 1));
                  int var13 = "0123456789abcdefklmnor".indexOf(var12);
                  if (var13 != -1) {
                     if (var13 == 17) {
                        var8 |= 1;
                     } else if (var13 == 20) {
                        var8 |= 2;
                     } else if (var13 < 16 || var13 == 21) {
                        var8 = 0;
                     }

                     var9 += Character.charCount(var12) + Character.charCount(var11);
                     continue;
                  }
               }

               ML var15 = var3.d(var11, var8, var14);
               if (var15.isEmpty() && var11 != 32) {
                  this.aqm = true;
                  var7 += db.minecraft.UO().cq(new String(Character.toChars(var11)));
                  this.aqm = false;
               } else {
                  var7 = (int)(var7 + var15.Ps().getAdvance());
               }

               var9 += Character.charCount(var11);
            }

            return (int)(var7 * var2 / var5);
         }
      }
   }

   public boolean isEnabled() {
      return this.loaded && this.aqe.get() != null;
   }

   public float a(MT var1, float var2, float var3, float var4, String var5) {
      if (db.minecraft.UO().acf()) {
         var5 = db.minecraft.UO().dZ(var5);
      }

      return this.a(null, var1, var2, var3, var4, net.badlion.clientcommon.util.ab.mp(var5), MO.ASCENT, MO.ASCENT, 255, 255, 255, 255, false);
   }

   public float a(MT var1, float var2, float var3, float var4, Xl var5) {
      return this.a(null, var1, var2, var3, var4, var5, MO.ASCENT, MO.ASCENT, 255, 255, 255, 255, false);
   }

   public float a(MT var1, float var2, float var3, float var4, String var5, boolean var6) {
      if (db.minecraft.UO().acf()) {
         var5 = db.minecraft.UO().dZ(var5);
      }

      return this.a(null, var1, var2, var3, var4, net.badlion.clientcommon.util.ab.mp(var5), MO.ASCENT, MO.ASCENT, 255, 255, 255, 255, var6);
   }

   public float a(MT var1, float var2, float var3, float var4, Xl var5, boolean var6) {
      return this.a(null, var1, var2, var3, var4, var5, MO.ASCENT, MO.ASCENT, 255, 255, 255, 255, var6);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, String var6, boolean var7) {
      if (db.minecraft.UO().acf()) {
         var6 = db.minecraft.UO().dZ(var6);
      }

      return this.a(var1, var2, var3, var4, var5, net.badlion.clientcommon.util.ab.mp(var6), MO.ASCENT, MO.ASCENT, 255, 255, 255, 255, var7);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, boolean var7) {
      return this.a(var1, var2, var3, var4, var5, var6, MO.ASCENT, MO.ASCENT, 255, 255, 255, 255, var7);
   }

   public float a(MT var1, float var2, float var3, float var4, String var5, MO var6, MO var7) {
      if (db.minecraft.UO().acf()) {
         var5 = db.minecraft.UO().dZ(var5);
      }

      return this.a(null, var1, var2, var3, var4, net.badlion.clientcommon.util.ab.mp(var5), var6, var7, 255, 255, 255, 255, false);
   }

   public float a(MT var1, float var2, float var3, float var4, Xl var5, MO var6, MO var7) {
      return this.a(null, var1, var2, var3, var4, var5, var6, var7, 255, 255, 255, 255, false);
   }

   public float a(MT var1, float var2, float var3, float var4, String var5, aCN var6) {
      if (db.minecraft.UO().acf()) {
         var5 = db.minecraft.UO().dZ(var5);
      }

      net.badlion.clientcommon.util.U var7 = var6.Ay();
      return this.a(
         null,
         var1,
         var2,
         var3,
         var4,
         net.badlion.clientcommon.util.ab.mp(var5),
         MO.ASCENT,
         MO.ASCENT,
         var7.getRed(),
         var7.getGreen(),
         var7.getBlue(),
         var7.getAlpha(),
         false
      );
   }

   public float a(MT var1, float var2, float var3, float var4, Xl var5, aCN var6) {
      net.badlion.clientcommon.util.U var7 = var6.Ay();
      return this.a(null, var1, var2, var3, var4, var5, MO.ASCENT, MO.ASCENT, var7.getRed(), var7.getGreen(), var7.getBlue(), var7.getAlpha(), false);
   }

   public float a(MT var1, float var2, float var3, float var4, String var5, aCN var6, boolean var7) {
      if (db.minecraft.UO().acf()) {
         var5 = db.minecraft.UO().dZ(var5);
      }

      return this.a(null, var1, var2, var3, var4, net.badlion.clientcommon.util.ab.mp(var5), MO.ASCENT, MO.ASCENT, var6, var7, -1);
   }

   public float a(MT var1, float var2, float var3, float var4, Xl var5, aCN var6, boolean var7) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, -1);
   }

   public float a(MT var1, float var2, float var3, float var4, Xl var5, aCN var6, boolean var7, int var8) {
      return this.a(null, var1, var2, var3, var4, var5, MO.ASCENT, MO.ASCENT, var6, var7, var8);
   }

   public float a(MT var1, float var2, float var3, float var4, String var5, int var6, int var7, int var8, int var9, boolean var10) {
      if (db.minecraft.UO().acf()) {
         var5 = db.minecraft.UO().dZ(var5);
      }

      return this.a(null, var1, var2, var3, var4, net.badlion.clientcommon.util.ab.mp(var5), MO.ASCENT, MO.ASCENT, var6, var7, var8, var9, var10);
   }

   public float a(MT var1, float var2, float var3, float var4, Xl var5, int var6, int var7, int var8, int var9, boolean var10, int var11) {
      return this.a(null, var1, var2, var3, var4, var5, MO.ASCENT, MO.ASCENT, var6, var7, var8, var9, var10, false, 0.0F, var11);
   }

   public float a(MT var1, float var2, float var3, float var4, Xl var5, int var6, int var7, int var8, int var9, boolean var10) {
      return this.a(null, var1, var2, var3, var4, var5, MO.ASCENT, MO.ASCENT, var6, var7, var8, var9, var10);
   }

   public float a(MT var1, float var2, float var3, float var4, String var5, int var6, int var7, int var8, int var9) {
      if (db.minecraft.UO().acf()) {
         var5 = db.minecraft.UO().dZ(var5);
      }

      return this.a(null, var1, var2, var3, var4, net.badlion.clientcommon.util.ab.mp(var5), MO.ASCENT, MO.ASCENT, var6, var7, var8, var9, false);
   }

   public float a(MT var1, float var2, float var3, float var4, Xl var5, int var6, int var7, int var8, int var9) {
      return this.a(null, var1, var2, var3, var4, var5, MO.ASCENT, MO.ASCENT, var6, var7, var8, var9, false);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, String var6, int var7, int var8, int var9, int var10) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, false);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, int var7, int var8, int var9, int var10) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, false);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, String var6, int var7, int var8, int var9, int var10, boolean var11) {
      if (db.minecraft.UO().acf()) {
         var6 = db.minecraft.UO().dZ(var6);
      }

      return this.a(var1, var2, var3, var4, var5, net.badlion.clientcommon.util.ab.mp(var6), MO.ASCENT, MO.ASCENT, var7, var8, var9, var10, var11);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, int var7, int var8, int var9, int var10, boolean var11) {
      return this.a(var1, var2, var3, var4, var5, var6, MO.ASCENT, MO.ASCENT, var7, var8, var9, var10, var11);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, String var6, MO var7, MO var8, int var9, int var10, int var11, int var12) {
      if (db.minecraft.UO().acf()) {
         var6 = db.minecraft.UO().dZ(var6);
      }

      return this.a(var1, var2, var3, var4, var5, net.badlion.clientcommon.util.ab.mp(var6), var7, var8, var9, var10, var11, var12, false);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, MO var7, MO var8, int var9, int var10, int var11, int var12) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, false);
   }

   public float a(
      yM var1,
      int var2,
      MutableInt var3,
      MT var4,
      float var5,
      float var6,
      float var7,
      String var8,
      MO var9,
      MO var10,
      int var11,
      int var12,
      int var13,
      int var14
   ) {
      if (db.minecraft.UO().acf()) {
         var8 = db.minecraft.UO().dZ(var8);
      }

      if (var3 != null && db.jn.bBZ()) {
         MX var15 = this.a(var1, var2);
         return this.a(var15, var3, var4, var5, var6, var7, net.badlion.clientcommon.util.ab.mp(var8), var9, var10, var11, var12, var13, var14, false);
      } else {
         return this.a(var3, var4, var5, var6, var7, net.badlion.clientcommon.util.ab.mp(var8), var9, var10, var11, var12, var13, var14, false);
      }
   }

   public float a(
      yM var1, int var2, MutableInt var3, MT var4, float var5, float var6, float var7, Xl var8, MO var9, MO var10, int var11, int var12, int var13, int var14
   ) {
      if (var3 != null && db.jn.bBZ()) {
         MX var15 = this.a(var1, var2);
         return this.a(var15, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, false);
      } else {
         return this.a(var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, false);
      }
   }

   public float b(MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, boolean var7) {
      return this.a(var1, var2, var3, var4, var5, var6, MO.ASCENT, MO.ASCENT, 255, 255, 255, 255, var7);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, MO var7, MO var8, boolean var9, aCN var10) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, var8, var10, var9, -1);
   }

   public float a(
      MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, MO var7, MO var8, int var9, int var10, int var11, int var12, boolean var13
   ) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, false, 0.0F, -1);
   }

   public float a(
      MutableInt var1,
      MT var2,
      float var3,
      float var4,
      float var5,
      Xl var6,
      MO var7,
      MO var8,
      int var9,
      int var10,
      int var11,
      int var12,
      boolean var13,
      boolean var14,
      float var15,
      int var16
   ) {
      return this.a(var1, var2, var3, var4, var5, var6, var7, var8, new aCN(var9 / 255.0F, var10 / 255.0F, var11 / 255.0F, var12 / 255.0F), var13, var16);
   }

   public float a(MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, MO var7, MO var8, aCN var9, boolean var10, int var11) {
      if (var1 != null && db.jn.bBZ() && !ais.bhm.boY && !var9.bqV()) {
         return this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      } else if (var6 == null) {
         return 0.0F;
      } else {
         MP var12 = this.aqn.get(var2);
         if (var12 == null) {
            return -1.0F;
         } else {
            var4 += (var12.a(var5, var8) + var12.a(var5, var7)) * 0.5F;
            MutableInt var13 = new MutableInt(Math.round(var3));
            MutableInt var14 = new MutableInt(Math.round(var4));
            db.iW.aem();
            db.iW.adT();
            db.iW.adZ();
            db.iW.aW(770, 771);
            int var15 = var6.ajp().length();
            int var16 = 0;

            for (Xl.a var18 : var6) {
               db.iW.aes();
               db.iW.adT();
               db.iW.adZ();
               db.iW.aW(770, 771);
               byte var19 = 0;
               boolean var20 = false;
               boolean var21 = false;
               boolean var22 = false;
               int var23 = -1;
               boolean var24 = false;
               MW var25 = MW.azS;
               MW var26 = MW.azS;
               MP.a var27 = var12.bJ(var5);
               int var28 = var9.Ay().getRed();
               int var29 = var9.Ay().getGreen();
               int var30 = var9.Ay().getBlue();
               int var31 = var28;
               int var32 = var29;
               int var33 = var30;
               int var34 = var9.Ay().getAlpha();
               if (var18.aNY != null) {
                  var20 = var18.aNY.ajR();
                  var21 = var18.aNY.ajP();
                  var22 = var18.aNY.ajQ();
                  if (var18.aNY.isBold()) {
                     var19 |= 1;
                  }

                  if (var18.aNY.isItalic()) {
                     var19 |= 2;
                  }

                  if (var18.aNY.getColor() > -1) {
                     net.badlion.clientcommon.util.U var35 = new net.badlion.clientcommon.util.U(var18.aNY.getColor());
                     var31 = var35.getRed();
                     var32 = var35.getGreen();
                     var33 = var35.getBlue();
                  }
               }

               net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K var51 = ais.bhm;
               Map var36 = null;
               boolean var37 = false;
               if (var51.boY) {
                  var36 = var51.n(var18.text, true);
               }

               int var38 = 0;
               int var39 = var18.text.length();

               while (var38 < var39) {
                  if (var51.boY && var38 == var51.bpb) {
                     var37 = false;
                     net.badlion.clientcommon.util.W.a(var51.boZ);
                  }

                  int var40 = var18.text.codePointAt(var38);
                  if (!db.getInstance().fr().is1_14AndUp()) {
                     int var41 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                        .indexOf(var40);
                     if (var41 == -1) {
                        char[] var42 = new char[2];
                        int var43 = Character.toChars(var40, var42, 0);
                        byte var44 = 0;

                        for (int var45 = 0; var45 < var43; var45++) {
                           byte var46 = db.minecraft.UO().abX()[var42[var45]];
                           var44 += var46;
                        }

                        if (var44 == 0) {
                           var38 += var43;
                           continue;
                        }
                     }
                  }

                  if (var40 == 167 && var38 < var39 - 1) {
                     int var55 = Character.toLowerCase(var18.text.codePointAt(var38 + 1));
                     int var58 = "0123456789abcdefklmnor".indexOf(var55);
                     if (var58 != -1) {
                        if (var58 < 16) {
                           if (var24) {
                              var24 = false;
                              db.ja.RH();
                              db.iW.cw(0);
                              var23 = -1;
                           }

                           if (var25 != MW.azS) {
                              gI.e(var31 * 0.003921569F, var32 * 0.003921569F, var33 * 0.003921569F, var34 * 0.003921569F);
                              var25.render(var34 << 24 | var31 << 16 | var32 << 8 | var33, var11);
                              var25 = MW.azS;
                           }

                           if (var26 != MW.azS) {
                              gI.e(var31 * 0.003921569F, var32 * 0.003921569F, var33 * 0.003921569F, var34 * 0.003921569F);
                              var26.render(var34 << 24 | var31 << 16 | var32 << 8 | var33, var11);
                              var26 = MW.azS;
                           }

                           int var66 = this.aqf[var58];
                           var31 = var66 >> 16;
                           var32 = var66 >> 8 & 0xFF;
                           var33 = var66 & 0xFF;
                           var51.boZ = new net.badlion.clientcommon.util.U(var66);
                           net.badlion.clientcommon.util.W.a(var51.boZ);
                           var21 = false;
                           var22 = false;
                           var20 = false;
                           var19 = 0;
                        } else if (var58 == 16) {
                           var20 = true;
                        } else if (var58 == 17) {
                           var19 |= 1;
                        } else if (var58 == 18) {
                           var22 = true;
                        } else if (var58 == 19) {
                           var21 = true;
                        } else if (var58 == 20) {
                           var19 |= 2;
                        } else {
                           if (var24) {
                              var24 = false;
                              db.ja.RH();
                              db.iW.cw(0);
                              var23 = -1;
                           }

                           if (var25 != MW.azS) {
                              gI.e(var31 * 0.003921569F, var32 * 0.003921569F, var33 * 0.003921569F, var34 * 0.003921569F);
                              var25.render(var34 << 24 | var31 << 16 | var32 << 8 | var33, var11);
                              var25 = MW.azS;
                           }

                           if (var26 != MW.azS) {
                              gI.e(var31 * 0.003921569F, var32 * 0.003921569F, var33 * 0.003921569F, var34 * 0.003921569F);
                              var26.render(var34 << 24 | var31 << 16 | var32 << 8 | var33, var11);
                              var26 = MW.azS;
                           }

                           var21 = false;
                           var22 = false;
                           var20 = false;
                           var19 = 0;
                           var31 = var28;
                           var32 = var29;
                           var33 = var30;
                        }
                     }

                     var38 += Character.charCount(var55) + Character.charCount(var40);
                  } else {
                     if (var36 != null) {
                        Pair var52 = (Pair)var36.get(var38);
                        if (var52 != null) {
                           aCN var56 = (aCN)var52.getA();
                           var51.bpa = var56;
                           var51.bpb = (Integer)var52.getB();
                           if (var56.bqU() == aCN.a.CHROMA) {
                              var37 = true;
                           } else {
                              net.badlion.clientcommon.util.U var59 = var56.Ay();
                              var31 = var59.getRed();
                              var32 = var59.getGreen();
                              var33 = var59.getBlue();
                           }
                        }
                     }

                     if (var37) {
                        net.badlion.clientcommon.util.U var53 = new net.badlion.clientcommon.util.U(
                           net.badlion.clientcommon.util.W.getChromaColor((int)var3, (int)var4)
                        );
                        var31 = var53.getRed();
                        var32 = var53.getGreen();
                        var33 = var53.getBlue();
                     }

                     ML var54 = var12.d(var40, var19, var5);
                     float var57 = var54.Ps().getAdvance();
                     if (var20) {
                        var54 = var12.e(var40, var19, var5);
                     }

                     if (var40 != 32) {
                        var12.a(var54);
                        if (var9.bqU() == aCN.a.CHROMA) {
                           int var60 = net.badlion.clientcommon.util.W.a(var9.brd(), var38 * 6.0, var4);
                           var31 = var60 >> 16;
                           var32 = var60 >> 8 & 0xFF;
                           var33 = var60 & 0xFF;
                        } else if (var9.bqU() == aCN.a.GRADIENT) {
                           int var61 = var9.Y(var16++, var15 - 1);
                           net.badlion.clientcommon.util.U var67 = new net.badlion.clientcommon.util.U(var61);
                           var31 = var67.getRed();
                           var32 = var67.getGreen();
                           var33 = var67.getBlue();
                        }

                        if (!var54.isEmpty()) {
                           MR var62 = var12.Px();
                           if (var62.Da() != var23) {
                              db.iW.cw(var62.Da());
                              var23 = var62.Da();
                              if (!var24) {
                                 db.ja.a(7, var11 == -1 ? Wf.a.POSITION_TEX_COLOR : Wf.a.POSITION_TEX_COLOR_LIGHTMAP);
                                 if (db.getInstance().fr().is1_17AndUp()) {
                                    db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                                 }

                                 var24 = true;
                              }
                           }

                           if (var10) {
                              int var68 = var31;
                              int var75 = var32;
                              byte var81 = 30;
                              if (var9.bqU() == aCN.a.CHROMA) {
                                 var68 = 30;
                                 var75 = 30;
                                 var81 = 30;
                              }

                              if (this.rendering3D) {
                                 gI.tf = true;
                              }

                              gI.a(
                                 (int)(var13.getValue() + var54.Ps().PW() + 0.1F * var5),
                                 (int)(var14.getValue() - var54.Ps().PX() + 0.1F * var5),
                                 var54.Pt(),
                                 var54.Pu(),
                                 var54.Ps().PU(),
                                 var54.Ps().PV(),
                                 var62.getSize(),
                                 var62.getSize(),
                                 var68 * 0.003921569F * 0.125F,
                                 var75 * 0.003921569F * 0.125F,
                                 var81 * 0.003921569F * 0.125F,
                                 var34 * 0.003921569F,
                                 var11
                              );
                              if (this.rendering3D) {
                                 gI.tf = false;
                              }
                           }

                           gI.a(
                              (int)(var13.intValue() + var54.Ps().PW() + 0.5F),
                              (int)(var14.intValue() - var54.Ps().PX() + 0.5F),
                              var54.Pt(),
                              var54.Pu(),
                              var54.Ps().PU(),
                              var54.Ps().PV(),
                              var62.getSize(),
                              var62.getSize(),
                              var31 * 0.003921569F,
                              var32 * 0.003921569F,
                              var33 * 0.003921569F,
                              var34 * 0.003921569F,
                              var11
                           );
                        } else {
                           if (var24) {
                              var24 = false;
                              db.ja.RH();
                              db.iW.cw(0);
                              var23 = -1;
                           }

                           float var63 = var27.PA() / 7.0F;
                           db.iW.aes();
                           if (db.getInstance().fr().is1_17AndUp()) {
                              float var69 = net.badlion.clientcommon.util.cb.bCT();
                              net.badlion.clientcommon.util.aF.a var49 = net.badlion.clientcommon.util.aF.cFW.bzy();
                              float var47;
                              float var48;
                              float var76;
                              float var82;
                              if (var49 != null) {
                                 var76 = var49.bBy().m00();
                                 var82 = var49.bBy().m11();
                                 var47 = var49.bBy().m30();
                                 var48 = var49.bBy().m31();
                              } else {
                                 var82 = 1.0F;
                                 var76 = 1.0F;
                                 var48 = 0.0F;
                                 var47 = 0.0F;
                              }

                              db.iW.aer();
                              db.iW.s(var47, var48, 1000.0F);
                              db.iW.r(var76 / var69, var82 / var69, 1.0F);
                           }

                           db.iW.s(var13.intValue(), var14.intValue() - var27.PA(), 0.0F);
                           db.iW.r(var63, var63, 1.0F);
                           char[] var70 = new char[4];
                           int var77 = 0;
                           if (var20) {
                              var70[0] = 167;
                              var70[1] = 'k';
                              var77 += 2;
                           }

                           var77 += Character.toChars(var40, var70, var77);
                           String var83 = new String(var70, 0, var77);
                           Xl var86 = net.badlion.clientcommon.util.ab.mp(var83);
                           var86.c(var18.aNY);
                           var57 = db.minecraft.UO().a(var86.ajq(), 0, 0, new aCN(net.badlion.clientcommon.util.W.S(var34, var31, var32, var33)), false, true)
                              * var63;
                           db.iW.aet();
                           db.iW.adZ();
                        }
                     }

                     if (var21) {
                        if (var25 != MW.azS) {
                           var25.bK(var57);
                        } else {
                           float var64 = var27.PC();
                           float var71 = var27.getUnderlineThickness();
                           if (var71 > 0.0F) {
                              var71 = Math.max(1.0F, var71);
                              float var79 = var14.intValue() - var64 - var71 * 0.5F;
                              float var84 = var79 + var71;
                              var25 = new MW(var79, var84, var13.intValue(), var13.intValue() + var57);
                           }
                        }
                     }

                     if (var22) {
                        if (var26 != MW.azS) {
                           var26.bK(var57);
                        } else {
                           float var65 = var27.PA() * 0.5F;
                           float var73 = var27.getUnderlineThickness();
                           if (var73 > 0.0F) {
                              var73 = Math.max(1.0F, var73);
                              float var80 = var14.intValue() - var65 - var73 * 0.5F;
                              float var85 = var80 + var73;
                              var26 = new MW(var80, var85, var13.intValue(), var13.intValue() + var57);
                           }
                        }
                     }

                     var13.add((int)var57);
                     var38 += Character.charCount(var40);
                  }
               }

               if (var24) {
                  db.ja.RH();
                  db.iW.cw(0);
               }

               if (var25 != MW.azS) {
                  gI.e(var31 * 0.003921569F, var32 * 0.003921569F, var33 * 0.003921569F, var34 * 0.003921569F);
                  var25.render(var34 << 24 | var31 << 16 | var32 << 8 | var33, var11);
               }

               if (var26 != MW.azS) {
                  gI.e(var31 * 0.003921569F, var32 * 0.003921569F, var33 * 0.003921569F, var34 * 0.003921569F);
                  var26.render(var34 << 24 | var31 << 16 | var32 << 8 | var33, var11);
               }

               db.iW.aea();
               db.iW.aet();
            }

            return var13.intValue();
         }
      }
   }

   private float a(
      MX var1,
      MutableInt var2,
      MT var3,
      float var4,
      float var5,
      float var6,
      Xl var7,
      MO var8,
      MO var9,
      int var10,
      int var11,
      int var12,
      int var13,
      boolean var14
   ) {
      MP var15 = this.aqn.get(var3);
      return var15 == null ? -1.0F : var1.a(this, var15, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   private float a(MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, MO var7, MO var8, aCN var9, boolean var10) {
      net.badlion.clientcommon.util.U var11 = var9.Ay();
      return this.b(var1, var2, var3, var4, var5, var6, var7, var8, var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha(), var10);
   }

   private float b(
      MutableInt var1, MT var2, float var3, float var4, float var5, Xl var6, MO var7, MO var8, int var9, int var10, int var11, int var12, boolean var13
   ) {
      MP var14 = this.aqn.get(var2);
      if (var14 == null) {
         return -1.0F;
      } else {
         MU var15 = this.aqs.get(var1.intValue());
         if (var1.intValue() != -1 && var15 != null) {
            this.aqt.add(var1.intValue());
            boolean var16 = var15.a(var14, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var15.PI());
            if (var16) {
               this.aqv = true;
            }

            boolean var17 = this.aqu.remove(var1.getValue());
            if (!var17) {
               this.aqv = true;
            }

            return var15.getWidth();
         } else {
            if (var1.intValue() == -1) {
               var1.setValue(db.jn.bCa());
            }

            var15 = new MU(this);
            this.aqt.add(var1.intValue());
            this.aqs.put(var1.intValue(), var15);
            var15.a(var14, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, true);
            this.aqv = true;
            return var15.getWidth();
         }
      }
   }

   public MX a(yM var1, int var2) {
      Class var3 = var1.getClass();
      Map var4 = this.aqw.get(var3);
      if (var4 == null) {
         HashMap var6 = new HashMap();
         MX var7 = new MX(this.aqx);
         var6.put(var2, var7);
         this.aqw.put(var3, var6);
         return var7;
      } else {
         MX var5 = (MX)var4.get(var2);
         if (var5 == null) {
            var5 = new MX(this.aqx);
            var4.put(var2, var5);
         }

         return var5;
      }
   }

   public void l(yM var1) {
      Class var2 = var1.getClass();
      Map var3 = this.aqw.remove(var2);
      if (var3 != null) {
         for (MX var5 : var3.values()) {
            var5.destroy();
         }
      }
   }

   public void a(MX var1) {
      if (var1.shouldRender()) {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aem();
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.cw(this.aqo.Da());
         if (this.aqx) {
            this.dS.enable();
            net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
            db.jh.glUniformMatrix4(this.amQ, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
            db.iW.adZ();
            db.iW.adY();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            GL30.glBindVertexArray(var1.PM());
            GL15.glBindBuffer(34963, db.iW.aeK());
            GL20.glEnableVertexAttribArray(0);
            GL20.glEnableVertexAttribArray(1);
            GL20.glEnableVertexAttribArray(2);
            GL11.glDrawArrays(4, 0, var1.PO());
            GL20.glDisableVertexAttribArray(0);
            GL20.glDisableVertexAttribArray(1);
            GL20.glDisableVertexAttribArray(2);
            GL30.glBindVertexArray(db.iW.aeI());
            GL15.glBindBuffer(34962, db.iW.aeJ());
            GL15.glBindBuffer(34963, db.iW.aeK());
            this.dS.disable();
         } else {
            GL15.glBindBuffer(34962, var1.PN());
            GL11.glEnableClientState(32884);
            GL11.glEnableClientState(32888);
            GL11.glEnableClientState(32886);
            GL11.glVertexPointer(3, 5126, 36, 0L);
            GL11.glTexCoordPointer(2, 5126, 36, 12L);
            GL11.glColorPointer(4, 5126, 36, 20L);
            GL11.glDrawArrays(7, 0, var1.PO());
            GL11.glDisableClientState(32886);
            GL11.glDisableClientState(32888);
            GL11.glDisableClientState(32884);
            GL15.glBindBuffer(34962, db.iW.aeJ());
         }

         db.iW.cw(0);
         var1.PK();
         var1.finish();
      }
   }

   public void Ls() {
      if (this.aqv || !this.aqu.isEmpty()) {
         this.Lt();
         this.aqv = false;
         this.aqu.clear();
      }

      if (!this.aqt.isEmpty()) {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aem();
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.cw(this.aqo.Da());
         if (this.aqx) {
            this.dS.enable();
            net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
            db.jh.glUniformMatrix4(this.amQ, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
            db.iW.adZ();
            db.iW.adY();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            GL30.glBindVertexArray(this.aqy);
            GL15.glBindBuffer(34963, db.iW.aeK());
            GL20.glEnableVertexAttribArray(0);
            GL20.glEnableVertexAttribArray(1);
            GL20.glEnableVertexAttribArray(2);
            GL11.glDrawArrays(4, 0, this.aqr);
            GL20.glDisableVertexAttribArray(0);
            GL20.glDisableVertexAttribArray(1);
            GL20.glDisableVertexAttribArray(2);
            GL30.glBindVertexArray(db.iW.aeI());
            GL15.glBindBuffer(34962, db.iW.aeJ());
            GL15.glBindBuffer(34963, db.iW.aeK());
            this.dS.disable();
         } else {
            GL15.glBindBuffer(34962, this.aqp);
            GL11.glEnableClientState(32884);
            GL11.glEnableClientState(32888);
            GL11.glEnableClientState(32886);
            GL11.glVertexPointer(3, 5126, 36, 0L);
            GL11.glTexCoordPointer(2, 5126, 36, 12L);
            GL11.glColorPointer(4, 5126, 36, 20L);
            GL11.glDrawArrays(7, 0, this.aqr);
            GL11.glDisableClientState(32886);
            GL11.glDisableClientState(32888);
            GL11.glDisableClientState(32884);
            GL15.glBindBuffer(34962, db.iW.aeJ());
         }

         db.iW.cw(0);

         for (int var2 : this.aqt) {
            MU var3 = this.aqs.get(var2);
            if (var3 != null) {
               var3.PJ();
            }
         }

         this.aqu.addAll(this.aqt);
         this.aqt.clear();
      }
   }

   private void Lt() {
      this.aqq.clear();
      this.aqr = 0;

      for (int var2 : this.aqt) {
         MU var3 = this.aqs.get(var2);
         if (var3 != null) {
            if (this.aqx) {
               this.aqr = this.aqr + var3.PE() * 6;
               this.aqq.a(var3.PF(), 0, var3.PE() * 54);
               this.aqr = this.aqr + var3.PG() * 6;
               this.aqq.a(var3.PH(), 0, var3.PG() * 54);
            } else {
               this.aqr = this.aqr + var3.PE() * 4;
               this.aqq.a(var3.PF(), 0, var3.PE() * 36);
               this.aqr = this.aqr + var3.PG() * 4;
               this.aqq.a(var3.PH(), 0, var3.PG() * 36);
            }
         }
      }

      this.aqq.flip();
      GL15.glBindBuffer(34962, this.aqp);
      GL15.glBufferData(34962, this.aqq.bBz(), 35048);
      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   public float a(MT var1, float var2, String var3) {
      return this.a(var1, var2, net.badlion.clientcommon.util.ab.mp(var3));
   }

   public float a(MT var1, float var2, Xl var3) {
      if (var3 == null) {
         return 0.0F;
      } else {
         MP var4 = this.aqn.get(var1);
         if (var4 == null) {
            return -1.0F;
         } else {
            int var5 = 0;

            for (Xl.a var7 : var3) {
               MP.a var8 = var4.bJ(var2);
               byte var9 = 0;
               if (var7.aNY != null) {
                  if (var7.aNY.isBold()) {
                     var9 |= 1;
                  }

                  if (var7.aNY.isItalic()) {
                     var9 |= 2;
                  }
               }

               int var10 = 0;
               int var11 = var7.text.codePointCount(0, var7.text.length());

               while (var10 < var11) {
                  int var12 = var7.text.codePointAt(var10);
                  if (var12 == 167 && var10 < var11 - 1) {
                     int var15 = Character.toLowerCase(var7.text.codePointAt(var10 + 1));
                     int var14 = "0123456789abcdefklmnor".indexOf(var15);
                     if (var14 != -1) {
                        if (var14 == 17) {
                           var9 |= 1;
                        } else if (var14 == 20) {
                           var9 |= 2;
                        } else if (var14 < 16 || var14 == 21) {
                           var9 = 0;
                        }
                     }

                     var10 += Character.charCount(var15) + Character.charCount(var12);
                  } else {
                     ML var13 = var4.d(var12, var9, var2);
                     if (var13.isEmpty() && var12 != 32) {
                        var5 = (int)(var5 + db.minecraft.UO().h((char)var12) * var8.PA() / 7.0F);
                     } else {
                        var5 = (int)(var5 + var13.Ps().getAdvance());
                     }

                     var10 += Character.charCount(var12);
                  }
               }
            }

            return var5;
         }
      }
   }

   public float a(MT var1, float var2, int var3) {
      return this.a(var1, var2, 0, var3);
   }

   public float a(MT var1, float var2, int var3, int var4) {
      MP var5 = this.aqn.get(var1);
      if (var5 == null) {
         return -1.0F;
      } else {
         ML var6 = var5.d(var4, var3, var2);
         if (var6.isEmpty() && var4 != 32) {
            float var7 = db.minecraft.UO().h((char)var4);
            return var7 * var5.bJ(var2).PA() / 7.0F;
         } else {
            return var6.Ps().getAdvance();
         }
      }
   }

   public String a(float var1, MT var2, float var3, String var4) {
      StringBuilder var5 = new StringBuilder();

      for (int var6 = 0; var6 < var4.length(); var6++) {
         char var7 = var4.charAt(var6);
         if (var7 == 167 && var6 + 1 < var4.length()) {
            var6++;
         } else {
            var1 -= this.a(var2, var3, var4.charAt(var6));
            if (var1 < 0.0F) {
               break;
            }

            var5.append(var7);
         }
      }

      return var5.toString();
   }

   public float a(MT var1, float var2, MO var3) {
      MP var4 = this.aqn.get(var1);
      return var4 == null ? 0.0F : var4.a(var2, var3);
   }

   public float a(MT var1, float var2, MO var3, MO var4) {
      MP var5 = this.aqn.get(var1);
      return var5 == null ? 0.0F : var5.a(var2, var3) - var5.a(var2, var4);
   }

   public float a(MT var1, float var2) {
      MP var3 = this.aqn.get(var1);
      return var3 == null ? 0.0F : var3.bJ(var2).PB();
   }

   public UnicodeScript cM(String var1) {
      int[] var2 = new int[UnicodeScript.values().length];
      UnicodeScript var3 = null;
      int var4 = 0;
      int var5 = var1.codePointCount(0, var1.length());

      for (int var6 = 0; var6 < var5; var6 = var1.offsetByCodePoints(var6, 1)) {
         int var7 = var1.codePointAt(var6);
         UnicodeScript var8 = UnicodeScript.of(var7);
         int var9 = var2[var8.ordinal()]++;
         if (var3 == null || var9 > var4) {
            var4 = var9;
            var3 = var8;
         }
      }

      return var3;
   }

   public Map<String, List<KN.a>> Lu() {
      return this.aqd.get();
   }

   public int[] Lv() {
      return this.aqf;
   }

   public MR Lw() {
      return this.aqo;
   }

   public void a(int var1, MR var2) {
      this.aqo = var2;

      for (MU var4 : this.aqs.values()) {
         var4.aq(var1, var2.getSize());
      }

      this.aqv = true;

      for (Map var8 : this.aqw.values()) {
         for (MX var6 : var8.values()) {
            var6.ar(var1, var2.getSize());
         }
      }
   }

   public boolean Lx() {
      return this.aqx;
   }

   private static Library Ly() {
      try {
         return FreeType.newLibrary();
      } catch (Throwable var1) {
         LOGGER.warn("Failed to load FreeType : " + var1.getMessage(), var1);
         return null;
      }
   }

   private static Library Lz() {
      df var0 = df.gf();
      Library var1 = var0.lb;
      if (var1 == null) {
         var1 = Ly();
         Objects.requireNonNull(var1, "Failed to initialize FreeType");
         var0.lb = var1;
         synchronized (aqa) {
            aqa.add(var1);
         }
      }

      return var1;
   }

   public static class a {
      private final File file;
      private final boolean aqF;
      private final boolean aqG;

      private a(File var1, Face var2) {
         this.file = var1;
         long var3 = var2.getStyleFlags();
         this.aqF = (var3 & 2L) != 0L;
         this.aqG = (var3 & 1L) != 0L;
      }
   }
}
