package net.badlion.clientcommon.util;
import mc.*;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.Xl;
import net.badlion.a.Yl;
import net.badlion.a.aCN;
import net.badlion.a.aaW;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class bk {
   private static final Logger LOGGER = LogManager.getLogger(bk.class);
   public static final char cGT = '❘';
   private final Map<bk.b, bk.a> aAu = new EnumMap<>(bk.b.class);
   private final boolean cGU = db.iW.aez();

   public bk() {
      for (bk.b var4 : bk.b.values()) {
         bk.a var5 = new bk.a(var4, null);
         var5.cHa = var4 == bk.b.SIGN;
         this.aAu.put(var4, var5);
      }
   }

   public void b(bk.b var1) {
      this.aAu.get(var1).bCb();
      if (var1 == bk.b.SCOREBOARD) {
         this.aAu.get(bk.b.SCOREBOARD_VANILLA).bCb();
      } else if (var1 == bk.b.GUI_INGAME) {
         this.aAu.get(bk.b.GUI_INGAME_VANILLA).bCb();
      } else if (var1 == bk.b.GUI_INGAME_BLUR) {
         this.aAu.get(bk.b.GUI_INGAME_VANILLA_BLUR).bCb();
      } else if (var1 == bk.b.GUI_INGAME_CHAT_BLUR) {
         this.aAu.get(bk.b.GUI_INGAME_CHAT_VANILLA_BLUR).bCb();
      } else if (var1 == bk.b.POST_HUD) {
         this.aAu.get(bk.b.POST_HUD_VANILLA).bCb();
      }
   }

   public void a(bk.b var1, MutableInt var2, String var3, int var4, int var5, int var6, boolean var7) {
      this.aAu.get(var1).a(var2, ab.mr(var3), var4, var5, var6, var7);
   }

   public void a(MutableInt var1, String var2, int var3, int var4, aCN var5, boolean var6, boolean var7) {
      this.aAu.get(bk.b.GUI_INGAME).a(var1, ab.mr(var2), var3, var4, var5, var6, var7);
   }

   public void a(MutableInt var1, String var2, int var3, int var4, int var5, boolean var6) {
      this.aAu.get(bk.b.GUI_INGAME).a(var1, ab.mr(var2), var3, var4, var5, var6);
   }

   public void a(MutableInt var1, String var2, int var3, int var4, aCN var5, boolean var6) {
      this.aAu.get(bk.b.GUI_INGAME).a(var1, ab.mr(var2), var3, var4, var5, var6);
   }

   public void a(bk.b var1, MutableInt var2, String var3, int var4, int var5, aCN var6, boolean var7) {
      this.aAu.get(var1).a(var2, ab.mr(var3), var4, var5, var6, var7);
   }

   public void a(bk.b var1, MutableInt var2, Xl var3, int var4, int var5, int var6, boolean var7) {
      this.aAu.get(var1).a(var2, var3, var4, var5, var6, var7);
   }

   public void a(MutableInt var1, Xl var2, int var3, int var4, aCN var5, boolean var6, boolean var7) {
      this.aAu.get(bk.b.GUI_INGAME).a(var1, var2, var3, var4, var5, var6, var7);
   }

   public void a(MutableInt var1, Xl var2, int var3, int var4, int var5, boolean var6) {
      this.aAu.get(bk.b.GUI_INGAME).a(var1, var2, var3, var4, var5, var6);
   }

   public void a(MutableInt var1, Xl var2, int var3, int var4, aCN var5, boolean var6) {
      this.aAu.get(bk.b.GUI_INGAME).a(var1, var2, var3, var4, var5, var6);
   }

   public void a(bk.b var1, MutableInt var2, Xl var3, int var4, int var5, aCN var6, boolean var7) {
      this.aAu.get(var1).a(var2, var3, var4, var5, var6, var7);
   }

   public void clearCache() {
      for (bk.a var2 : this.aAu.values()) {
         var2.clearCache();
      }
   }

   public boolean Mm() {
      if (db.minecraft.getGameSettings().ahT()) {
         return false;
      } else {
         db var1 = db.getInstance();
         return var1.getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().booleanValue() && this.cGU && db.minecraft.UO().acd();
      }
   }

   public boolean bBY() {
      Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
      boolean var2 = aaW.e(aaW.c.HOTBAR);
      return var1.getBetterframesConfig().getFpsBoost().booleanValue() && this.cGU && !var2 && db.minecraft.UO().acd();
   }

   public boolean bBZ() {
      db var1 = db.getInstance();
      return var1.getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().booleanValue() && this.cGU;
   }

   public int c(bk.b var1) {
      return this.aAu.get(var1).currentIndex++;
   }

   public int bCa() {
      return this.aAu.get(bk.b.GUI_INGAME).currentIndex++;
   }

   private static class a {
      private final transient bg aBb;
      private final transient bg cGV;
      private final transient bg cGW;
      private transient int asO;
      private transient boolean initialized = false;
      private final transient aK aqg;
      private final transient aK cGX;
      private final transient aJ asm;
      private transient int aqh;
      private int currentIndex = 0;
      private final Map<MutableInt, bV> aqi = new HashMap<>();
      private final Set<MutableInt> cGY = new LinkedHashSet<>();
      private final Set<MutableInt> cGZ = new LinkedHashSet<>();
      private boolean aql = false;
      private boolean cHa = false;
      private final bk.b cHb;

      private a(bk.b var1) {
         this.cHb = var1;
         if (db.getInstance().fr().is1_17AndUp()) {
            this.asO = GL30.glGenVertexArrays();
         }

         this.aqg = new aK();
         this.aqg.flip();
         this.aBb = new bg(34962, 35048);
         this.cGX = new aK();
         this.cGX.flip();
         this.cGV = new bg(34962, 35048);
         this.asm = new aJ();
         this.asm.flip();
         this.cGW = new bg(34962, 35048);
         GL15.glBindBuffer(34962, db.iW.aeJ());
      }

      private void clearCache() {
         this.aqi.clear();
      }

      private void gt() {
         try {
            this.aqg.clear();
            this.cGX.clear();
            this.asm.clear();
            this.aqh = 0;
            Iterator var1 = this.cGY.iterator();

            while (true) {
               bV var3;
               float[] var4;
               while (true) {
                  if (!var1.hasNext()) {
                     this.aqg.flip();
                     this.cGX.flip();
                     this.asm.flip();
                     this.aBb.d(this.aqg.bBz());
                     this.cGV.d(this.cGX.bBz());
                     this.cGW.h(this.asm.getByteBuffer());
                     GL15.glBindBuffer(34962, db.iW.aeJ());
                     return;
                  }

                  MutableInt var14 = (MutableInt)var1.next();
                  var3 = this.aqi.get(var14);
                  if (var3 != null) {
                     var4 = var3.PF();
                     if (var4 != null) {
                        break;
                     }

                     boolean var5 = this.cHb == bk.b.GUI_INGAME_VANILLA
                        || this.cHb == bk.b.GUI_INGAME_VANILLA_BLUR
                        || this.cHb == bk.b.GUI_INGAME_CHAT_VANILLA_BLUR
                        || this.cHb == bk.b.POST_HUD_VANILLA;
                     var3.a(var3.cIN, (int)var3.azy, (int)var3.azz, var3.defaultColor, true, var3.shadow, var5);
                     var4 = var3.PF();
                     if (var4 != null) {
                        break;
                     }
                  }
               }

               this.aqh = this.aqh + var3.PE() * 4;
               this.aqg.d(var4);
               this.cGX.d(var3.bCM());
               float[] var15 = var3.bCN();

               for (int var6 = 0; var6 < var15.length / 4; var6++) {
                  int var7 = var6 * 4;
                  int var8 = (int)(var15[var7] * 255.0F);
                  int var9 = (int)(var15[var7 + 1] * 255.0F);
                  int var10 = (int)(var15[var7 + 2] * 255.0F);
                  int var11 = (int)(var15[var7 + 3] * 255.0F);
                  int var12 = var11 << 24 | var10 << 16 | var9 << 8 | var8;
                  this.asm.putInt(var12);
               }
            }
         } catch (Exception var13) {
            String var2 = "Rendered string amount: " + this.aqi.size();
            bk.LOGGER.warn("Something went wrong while updating the buffer data! " + var2, var13);
         }
      }

      private void bCb() {
         if (!db.customFontManager.Lr()) {
            if (this.cGY.isEmpty() && !this.cGZ.isEmpty()) {
               this.cGZ.clear();
            }

            if (this.aql || !this.cGZ.isEmpty() || db.getInstance().fr().is1_14AndUp() && !this.cGY.isEmpty() && this.aqh == 0) {
               this.gt();
               this.aql = false;
            }

            if (!this.cGY.isEmpty()) {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iW.aem();
               db.iW.adT();
               if (db.getInstance().fr().is1_17AndUp()) {
                  this.bCc();
               } else {
                  if (this.cHb.usesVanillaFont()) {
                     db.minecraft.UO().abZ();
                  } else {
                     db.minecraft.UO().abY();
                  }

                  this.aBb.aWD();
                  GL11.glVertexPointer(3, 5126, 0, 0L);
                  this.cGW.aWD();
                  GL11.glColorPointer(4, 5121, 0, 0L);
                  this.cGV.aWD();
                  GL11.glTexCoordPointer(2, 5126, 0, 0L);
                  GL11.glEnableClientState(32884);
                  GL11.glEnableClientState(32888);
                  GL11.glEnableClientState(32886);
                  GL11.glDrawArrays(7, 0, this.aqh);
                  GL11.glDisableClientState(32886);
                  GL11.glDisableClientState(32888);
                  GL11.glDisableClientState(32884);
                  GL15.glBindBuffer(34962, db.iW.aeJ());
               }

               for (MutableInt var2 : this.cGY) {
                  bV var3 = this.aqi.get(var2);
                  if (var3 != null) {
                     if (var3.aBq != null) {
                        for (bV.b var5 : var3.aBq) {
                           var5.render();
                        }
                     }

                     if (!var3.aBr.isEmpty()) {
                        for (bV.a var7 : var3.aBr) {
                           var7.render();
                        }
                     }
                  }
               }

               this.cGZ.clear();
               this.cGZ.addAll(this.cGY);
               this.cGY.clear();
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      }

      public void bCc() {
         int var1 = db.minecraft
            .UO()
            .dE(
               this.cHb == bk.b.GUI_INGAME_VANILLA
                  || this.cHb == bk.b.GUI_INGAME_VANILLA_BLUR
                  || this.cHb == bk.b.GUI_INGAME_CHAT_VANILLA_BLUR
                  || this.cHb == bk.b.POST_HUD_VANILLA
            );
         GL30.glBindVertexArray(this.asO);
         if (!this.initialized) {
            this.initialized = true;
            int var2 = GL20.glGetAttribLocation(var1, "Position");
            int var3 = GL20.glGetAttribLocation(var1, "Color");
            int var4 = GL20.glGetAttribLocation(var1, "UV0");
            this.aBb.aWD();
            GL20.glEnableVertexAttribArray(var2);
            GL20.glVertexAttribPointer(var2, 3, 5126, false, 0, 0L);
            this.cGW.aWD();
            GL20.glEnableVertexAttribArray(var3);
            GL20.glVertexAttribPointer(var3, 4, 5121, true, 0, 0L);
            this.cGV.aWD();
            GL20.glEnableVertexAttribArray(var4);
            GL20.glVertexAttribPointer(var4, 2, 5126, false, 0, 0L);
         }

         int var5 = this.aqh / 4 * 6;
         Pair var6 = db.jh.dc(var5);
         GL15.glBindBuffer(34963, (Integer)var6.getA());
         GL11.glDrawElements(4, var5, (Integer)var6.getB(), 0L);
         GL30.glBindVertexArray(db.iW.aeI());
         GL20.glUseProgram(db.iW.aeL());
      }

      private void a(MutableInt var1, Xl var2, int var3, int var4, int var5, boolean var6) {
         if ((var5 & -67108864) == 0) {
            var5 |= -16777216;
         }

         this.a(var1, var2, var3, var4, new aCN(var5), var6, false);
      }

      private void a(MutableInt var1, Xl var2, int var3, int var4, aCN var5, boolean var6) {
         this.a(var1, var2, var3, var4, var5, var6, false);
      }

      private void a(MutableInt var1, Xl var2, int var3, int var4, aCN var5, boolean var6, boolean var7) {
         if (!db.getInstance().fr().is1_16AndUp() || !var2.ajE() && !var2.ajG()) {
            if (!db.customFontManager.a(var1, var2, var3, var4, var5, var6)) {
               if (db.minecraft.UO().ace()) {
                  bk.b var8;
                  if (this.cHb == bk.b.SCOREBOARD) {
                     var8 = bk.b.SCOREBOARD_VANILLA;
                  } else if (this.cHb == bk.b.GUI_INGAME) {
                     var8 = bk.b.GUI_INGAME_VANILLA;
                  } else if (this.cHb == bk.b.GUI_INGAME_BLUR) {
                     var8 = bk.b.GUI_INGAME_VANILLA_BLUR;
                  } else if (this.cHb == bk.b.GUI_INGAME_CHAT_BLUR) {
                     var8 = bk.b.GUI_INGAME_CHAT_VANILLA_BLUR;
                  } else if (this.cHb == bk.b.POST_HUD) {
                     var8 = bk.b.POST_HUD_VANILLA;
                  } else {
                     var8 = null;
                  }

                  if (var8 != null) {
                     db.jn.aAu.get(var8).a(var1, var2, var3, var4, var5, var6, var7);
                     return;
                  }
               }

               bV var11 = this.aqi.get(var1);
               if (!var7 && var1.intValue() != -1 && var11 != null) {
                  this.cGY.add(var1);
                  boolean var12 = var11.a(
                     var2,
                     var3,
                     var4,
                     var5,
                     var11.azN,
                     var6,
                     this.cHb == bk.b.GUI_INGAME_VANILLA
                        || this.cHb == bk.b.GUI_INGAME_VANILLA_BLUR
                        || this.cHb == bk.b.GUI_INGAME_CHAT_VANILLA_BLUR
                        || this.cHb == bk.b.POST_HUD_VANILLA
                  );
                  if (var12) {
                     this.aql = true;
                  }

                  boolean var10 = this.cGZ.remove(var1);
                  if (!var10) {
                     this.aql = true;
                  }
               } else {
                  if (var1.intValue() == -1) {
                     var1.setValue(this.currentIndex++);
                  }

                  this.cGY.add(var1);
                  bV var9 = new bV(
                     var2,
                     var3,
                     var4,
                     var5,
                     var6,
                     this.cHb == bk.b.GUI_INGAME_VANILLA
                        || this.cHb == bk.b.GUI_INGAME_VANILLA_BLUR
                        || this.cHb == bk.b.GUI_INGAME_CHAT_VANILLA_BLUR
                        || this.cHb == bk.b.POST_HUD_VANILLA
                  );
                  var9.cHa = this.cHa;
                  this.aqi.put(var1, var9);
                  this.aql = true;
               }
            }
         } else {
            db.minecraft.UO().a(var2, var3, var4, var5, var6);
         }
      }
   }

   public static enum b {
      F3_MENU(false),
      SCOREBOARD(false),
      SCOREBOARD_VANILLA(true),
      GUI_INGAME_BLUR(false),
      GUI_INGAME_CHAT_BLUR(false),
      GUI_INGAME(false),
      GUI_INGAME_VANILLA_BLUR(true),
      GUI_INGAME_CHAT_VANILLA_BLUR(true),
      GUI_INGAME_VANILLA(true),
      CONTAINER(false),
      SIGN(false),
      POST_HUD(false),
      POST_HUD_VANILLA(true);

      private final boolean vanillaFont;

      private b(boolean var3) {
         this.vanillaFont = var3;
      }

      public boolean usesVanillaFont() {
         return this.vanillaFont;
      }
   }
}
