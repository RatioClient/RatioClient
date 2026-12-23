package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class In extends zu<In> {
   private static final Map<UU, Wa.a> akH = new EnumMap<>(UU.class);
   private static final List<Integer> akI = Arrays.asList(2, 3, 1, 0);
   public static boolean akJ = false;
   private final Wa Xf;
   private final Wa akK;
   private final Wa akL;
   private final Wa akM;
   private final aBe akN;
   private Vg[] akO;
   private UUID uuid;
   private long akP;
   private float afx;
   private boolean cx;
   private boolean afy;
   private int afz;
   private long akQ;
   private boolean akR;
   private int adj;

   public In(Vg[] var1, UUID var2, String var3) {
      if (var1.length != 4) {
         throw new IllegalArgumentException("Invalid armor size: " + var1.length);
      } else {
         this.akO = var1;
         this.uuid = var2;
         this.Xf = db.jd.g(0.0F, false);
         this.akK = db.jd.g(0.0F, true);
         this.akL = db.jd.cg(0.5F);
         this.akM = db.jd.cg(1.0F);
         this.akN = new aBe(this.Xf, this.akK);
         this.akP = System.currentTimeMillis();
         this.afx = 0.0F;
         this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_ACTION, Kc.MOUSE_MOVE, Kc.TICK});
         db.getInstance().fo().l(var2, var3);
      }
   }

   @Override
   public void a(IR var1) {
      this.Ev();
      WJ var2 = db.getInstance().fa().G(this.uuid);
      if (var2 == null) {
         var2 = db.getInstance().fo().Q(this.uuid);
      }

      this.a(var2, this.x, this.y, this.width, this.height);
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (var4 != Kd.a.PRESS) {
         return false;
      } else if (var1 >= this.x && var1 < this.x + this.width && var2 >= this.y && var2 < this.y + this.height) {
         this.afy = true;
         this.afz = var1;
         this.akR = !this.cx;
         this.cx = true;
         this.akQ = System.currentTimeMillis();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void G(int var1, int var2) {
      if (this.afy) {
         if (db.minecraft.cG(0)) {
            int var3 = this.afz - var1;
            if (var3 != 0) {
               this.akR = true;
            }

            this.afz = var1;
            this.afx += var3;
            this.afx %= 360.0F;
            if (this.afx < 0.0F) {
               this.afx += 360.0F;
            }
         } else {
            if (!this.akR && System.currentTimeMillis() - this.akQ < 500L) {
               this.cx = false;
            }

            this.afy = false;
         }
      }
   }

   @Override
   public void tick() {
      this.adj++;
   }

   private void Ev() {
      if (!this.cx) {
         float var1 = 10000.0F;
         long var2 = System.currentTimeMillis();
         float var4 = (float)(var2 - this.akP) / var1;
         this.afx += var4 * 360.0F;
         if (this.afx >= 360.0F) {
            this.afx %= 360.0F;
         }

         this.akP = var2;
      } else {
         this.akP = System.currentTimeMillis();
      }
   }

   private void a(WJ var1, float var2, float var3, float var4, float var5) {
      aDC.cvx = true;
      akJ = true;
      byte var6 = 1;
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aes();
      db.iW.s(var2, var3, 0.0F);
      db.iW.adX();
      db.iW.adY();
      db.iW.dM(true);
      db.iW.dd(518);
      db.iW.aei();
      float var7 = var6 / 0.0625F;
      float var8 = 32.0F;
      float var9 = var5 / 32.0F;
      var7 *= var9;
      float var10 = 8.0F;
      db.iW.r(var7, var7, 1.0F);
      db.iW.s(var4 / 2.0F * (1.0F / var9) * 0.0625F, var10 * 0.0625F, -10.0F);
      db.iW.A(this.afx % 360.0F, 0.0F, 1.0F, 0.0F);
      net.badlion.clientcommon.util.b var11 = db.getInstance().fo();
      Object var12 = db.minecraft.getGameSettings().ahE();
      String var13 = var11.R(this.uuid);
      boolean var14 = "slim".equals(var13);
      WJ var15;
      if (var1 == null) {
         var15 = var11.Q(this.uuid);
      } else {
         var15 = var1;
      }

      if (var15 != null) {
         db.minecraft.UM().q(var15);
         this.akN.w(var15);
      } else {
         WJ var16 = db.jl.eN();
         db.minecraft.UM().q(var16);
         this.akN.w(var16);
         var12 = EnumSet.allOf(UU.class);
      }

      this.a(var14 ? this.akK : this.Xf, 0.0625F, (Set<UU>)var12);
      db.getInstance().fc().a(this.akN, var14, 655360, 15728880, true);
      db.iW.dd(518);
      db.iW.adT();
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);

      for (int var17 : akI) {
         Vg var18 = this.akO[var17];
         if (!var18.isEmpty()) {
            boolean var19 = var17 == 2;
            Wa var20;
            if (var19) {
               var20 = this.akL;
            } else {
               var20 = this.akM;
            }

            String var21 = var18.kC().i(var18);
            if (var21 == null) {
               if (var17 == 0) {
                  db.minecraft.UV().a(var18, var20.a(Wa.a.BIPED_HEAD));
               }
            } else {
               db.minecraft.UM().q(db.minecraft.UV().a(var18, var17, null));
               if (var21.contains("leather")) {
                  int var22 = var18.kC().j(var18);
                  float var23 = (var22 >> 16 & 0xFF) / 255.0F;
                  float var24 = (var22 >> 8 & 0xFF) / 255.0F;
                  float var25 = (var22 & 0xFF) / 255.0F;
                  db.iW.color(var23, var24, var25, 1.0F);
                  this.a(var20, var17);
                  db.minecraft.UM().q(db.minecraft.UV().a(var18, var17, "overlay"));
               }

               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               this.a(var20, var17);
               if (var18.aaR() && !db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().isDisableAllGlints()) {
               }
            }
         }
      }

      db.iW.adW();
      db.iW.dd(515);
      db.iW.aeq();
      db.iW.aet();
      aDC.cvx = false;
      akJ = false;
   }

   private void a(Wa var1, float var2, Set<UU> var3) {
      var1.a(Wa.a.BIPED_HEAD).d(var2, false);
      var1.a(Wa.a.BIPED_BODY).d(var2, false);
      var1.a(Wa.a.BIPED_RIGHT_ARM).d(var2, false);
      var1.a(Wa.a.BIPED_LEFT_ARM).d(var2, false);
      var1.a(Wa.a.BIPED_RIGHT_LEG).d(var2, false);
      var1.a(Wa.a.BIPED_LEFT_LEG).d(var2, false);

      for (UU var5 : var3) {
         Wb var6 = var1.a(akH.get(var5));
         if (var6 != null) {
            var6.d(var2, false);
         }
      }
   }

   private void a(Wa var1, int var2) {
      switch (var2) {
         case 0:
            var1.a(Wa.a.BIPED_HEAD).d(0.0625F, false);
            var1.a(Wa.a.BIPED_HEADWEAR).d(0.0625F, false);
            break;
         case 1:
            var1.a(Wa.a.BIPED_BODY).d(0.0625F, false);
            var1.a(Wa.a.BIPED_RIGHT_ARM).d(0.0625F, false);
            var1.a(Wa.a.BIPED_LEFT_ARM).d(0.0625F, false);
            break;
         case 2:
            var1.a(Wa.a.BIPED_BODY).d(0.0625F, false);
            var1.a(Wa.a.BIPED_RIGHT_LEG).d(0.0625F, false);
            var1.a(Wa.a.BIPED_LEFT_LEG).d(0.0625F, false);
            break;
         case 3:
            var1.a(Wa.a.BIPED_RIGHT_LEG).d(0.0625F, false);
            var1.a(Wa.a.BIPED_LEFT_LEG).d(0.0625F, false);
      }
   }

   private void a(Wa var1, int var2, float var3) {
      float var4 = this.adj + var3;
      db.minecraft.UM().q(WN.aMz);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      db.iW.adZ();
      db.iW.dd(514);
      db.iW.dM(false);
      float var5 = 0.5F;
      db.iW.color(var5, var5, var5, 1.0F);

      for (int var6 = 0; var6 < 2; var6++) {
         db.iW.adW();
         db.iW.aW(768, 1);
         int var7 = db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint().getGlintColor(null).brc();
         float var8 = (var7 >> 16 & 0xFF) / 255.0F;
         float var9 = (var7 >> 8 & 0xFF) / 255.0F;
         float var10 = (var7 & 0xFF) / 255.0F;
         db.iW.color(var8, var9, var10, 1.0F);
         db.iW.matrixMode(5890);
         net.badlion.clientcommon.util.aF.identity();
         float var11 = 0.33333334F;
         db.iW.r(var11, var11, var11);
         db.iW.A(30.0F - var6 * 60.0F, 0.0F, 0.0F, 1.0F);
         db.iW.s(0.0F, var4 * (0.001F + var6 * 0.003F) * 20.0F, 0.0F);
         db.iW.matrixMode(5888);
         this.a(var1, var2);
      }

      db.iW.matrixMode(5890);
      net.badlion.clientcommon.util.aF.identity();
      db.iW.matrixMode(5888);
      db.iW.dM(true);
      db.iW.dd(518);
      db.iW.aea();
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   public void f(UUID var1, String var2) {
      this.uuid = var1;
      db.getInstance().fo().l(this.uuid, var2);
   }

   public void a(Vg[] var1) {
      this.akO = var1;
   }

   static {
      akH.put(UU.HAT, Wa.a.BIPED_HEADWEAR);
      akH.put(UU.JACKET, Wa.a.PLAYER_BODY_WEAR);
      akH.put(UU.LEFT_SLEEVE, Wa.a.PLAYER_LEFT_ARMWEAR);
      akH.put(UU.RIGHT_SLEEVE, Wa.a.PLAYER_RIGHT_ARMWEAR);
      akH.put(UU.LEFT_PANTS_LEG, Wa.a.PLAYER_LEFT_LEGWEAR);
      akH.put(UU.RIGHT_PANTS_LEG, Wa.a.PLAYER_RIGHT_LEGWEAR);
      akH.put(UU.CAPE, Wa.a.PLAYER_CLOAK);
   }
}
