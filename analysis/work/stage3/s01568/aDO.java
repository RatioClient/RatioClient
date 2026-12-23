package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Objects;
import org.joml.Vector3f;

public class aDO extends aDG {
   private final aDL.b cwo = new aDL.b("shoulder.md5anim");
   private final aDL.b cwp = new aDL.b("air.md5anim");
   private final aDL.b cwq = new aDL.b("head.md5anim");
   private final aFp cwr;
   private String cws;
   private final Vector3f cvd = new Vector3f();

   public aDO(aDL var1, aCX var2) {
      super("assets/minecraft/blc/textures/cosmetics/pet/models/", var1, var2);
      this.cwr = new aFp();
   }

   @Override
   public aDL.b b(aCZ var1, aCU var2) {
      aDm var3 = var2.brG();
      aDm.a var4 = var3.bux();
      if (var1.cB()) {
         var4 = aDm.a.AIR;
      }

      if (!var1.cB() && var1.btG() != null) {
         aDL.b var5 = var3.lB(var1.btG());
         if (var5 != null) {
            return var5;
         }
      }

      aCX var12 = db.getInstance().eY();
      aCW var6 = var2.brK();
      aNM var7 = var12.a(var6);
      aNV var8 = var7.bHB().bIa().bIn();
      if (var8 == aNV.POSE_SWITCH) {
         aHn var13 = var12.bsu().a(this, this.cwq, var2);
         if (var13 == aDL.cvY && var4 == aDm.a.HEAD) {
            var4 = aDm.a.SHOULDER;
         }

         aDL.b var11;
         byte var14;
         switch (var4) {
            case HEAD:
               var11 = this.cwq;
               var14 = 2;
               break;
            case SHOULDER:
               var11 = this.cwo;
               var14 = 1;
               break;
            case AIR:
               var11 = this.cwp;
               var14 = 0;
               break;
            default:
               throw new IllegalStateException("Unexpected value: " + var4);
         }

         var1.c(var12.bsu().e(var6)).hS(var14);
         return var11;
      } else if (var8 == aNV.FRAME_CYCLE) {
         int var9 = var12.a(var7, var2.brv(), var2.bru());
         int var10 = (int)Math.floor((double)var9 / var7.bHB().bIa().bIo());
         return new aDL.b("frame-" + var10 + ".md5anim");
      } else {
         return null;
      }
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3, aDL.c var4) {
      this.a(var1, var3);
      aDf var5 = var1.c(var4);
      aHs var6 = var5.btU();
      if (var6.byE() == null) {
         return false;
      } else {
         aNM var7 = db.getInstance().eY().a(var3.bru(), aNH.PET);
         aNP var8 = var7.bHB();
         aDm.b var9 = aDm.b.RIGHT;
         aDm.a var10 = aDm.a.SHOULDER;
         String var11 = "";
         float var12 = 1.0F;
         float var13 = 0.0F;
         float var14 = 0.0F;
         float var15 = 0.0F;
         boolean var16 = true;
         long var17 = 0L;
         aDm var19 = var3.brG();
         if (var19 != null) {
            var9 = var19.buw();
            var10 = var19.bux();
            var11 = var19.buy();
            var12 = var19.buA();
            var13 = var19.bpo();
            var14 = var19.bpp();
            var15 = var19.bpq();
            var16 = var19.buu();
            var17 = var19.buv();
            var19.a(var8);
         }

         boolean var20 = var1.btF();
         Vector3f var21 = this.cvd;
         a(var21, var1, var10, var9, var13, var14, var15, var20);
         float var22 = var21.x;
         float var23 = var21.y;
         float var24 = var21.z;
         net.badlion.clientcommon.util.aF.glPushMatrix();
         if (var1.cB()) {
            var2.a(Wa.a.BIPED_HEAD, 0.0625F);
            if (var10 != aDm.a.HEAD) {
               var23 -= 0.25F;
               var22 += var9 == aDm.b.RIGHT ? -0.2F : 0.2F;
            }
         }

         net.badlion.clientcommon.util.aF.glPushMatrix();
         aOa var25 = var7.bHy();
         float var26 = var9 != aDm.b.RIGHT && var10 != aDm.a.HEAD ? -var25.bpo() : var25.bpo();
         float var27 = -var25.bpp();
         float var28 = var9 != aDm.b.RIGHT && var10 != aDm.a.HEAD ? -var25.bpq() : var25.bpq();
         if (!var20 && var10 == aDm.a.HEAD) {
            net.badlion.clientcommon.util.aF.glRotatef(var1.btn() - var1.bth(), 0.0F, 1.0F, 0.0F);
            net.badlion.clientcommon.util.aF.glRotatef(var1.bto(), 1.0F, 0.0F, 0.0F);
         }

         net.badlion.clientcommon.util.aF.glTranslatef(var26, var27, var28);
         net.badlion.clientcommon.util.aF.glTranslatef(var22, var23, var24);
         net.badlion.clientcommon.util.aF.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
         net.badlion.clientcommon.util.aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glScaled(var25.getScale(), var25.getScale(), var25.getScale());
         net.badlion.clientcommon.util.aF.glScaled(0.1, 0.1, 0.1);
         aCR var29 = var5.btX();
         long var30 = System.currentTimeMillis();
         var29.csy = var29.csy == -1L ? var30 : var29.csy;
         long var32 = var30 - var29.csy;
         if (var29.csA != -1L) {
            if (var30 < var29.csA) {
               var16 = false;
            } else {
               var29.csA = -1L;
            }
         }

         if (!Objects.equals(this.cws, var1.btG())) {
            this.cws = var1.btG();
            var16 = false;
         }

         this.a(var6, var3, var1, var8);
         aCN var34 = var3.getModColor();
         if (var34 == null) {
            var34 = aCN.afV;
         }

         var6.b((float)var32 / 1000.0F, var16, var34);
         db.iW.aei();
         db.iW.dg(7424);
         db.iW.adW();
         float var35 = var6.byE().byd();
         if (var16 && var35 < var29.csz && var29.csA == -1L) {
            var29.csA = var30 + var17;
            if (var1.btG() != null) {
               var1.lx(null);
            }
         }

         var29.csy = var30;
         var29.csz = var35;
         this.cwr.o(new aFp.a(var3, var1, var6, var22, var23, var24));
         net.badlion.clientcommon.util.aF.glPopMatrix();
         if (var11 != null
            && !var11.isEmpty()
            && var1.dH()
            && (!var1.cB() || db.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().isFalse())) {
            this.a(var19.buC(), var1, var5, var12, var22, var23, var24);
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
         return true;
      }
   }

   private void a(aHs var1, aCU var2, aCZ var3, aNP var4) {
      if (var2.bru() == 14 || var2.bru() == 15) {
         aHp var5 = (aHp)var1.byE();
         int var6 = (int)(var5.byd() * var5.bym().byf());
         byte var7 = 8;
         if (var6 >= 73 && var6 <= 156) {
            var1.ia(var7);
         } else {
            var1.hZ(var7);
         }
      }

      if (var4.bIb() && var3.dH()) {
         db.iW.adV();
      } else {
         db.iW.adW();
      }

      if (var4.bIc()) {
         db.iW.aei();
      } else {
         db.iW.aej();
      }

      int var8 = var4.bHU() ? 7425 : 7424;
      db.iW.dg(var8);
   }

   private void a(Xl var1, aCZ var2, aDf var3, float var4, float var5, float var6, float var7) {
      afa var8 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      if (!var8.o(null) && !var2.lL() && !net.badlion.clientcommon.hooks.m.apd) {
         net.badlion.clientcommon.util.aF.glPushMatrix();
         aHm var10 = var3.btU().byE();
         List var11 = var10.byc();
         aHo var9;
         if (var10.byc().size() > 1) {
            var9 = (aHo)var11.get(1);
         } else {
            var9 = (aHo)var11.get(0);
         }

         net.badlion.clientcommon.util.aF.glTranslatef(var5 + var9.cAm.x * 0.1F, var6 - 0.5F - var9.cAm.z * 0.1F, var7 + var9.cAm.y * 0.1F);
         net.badlion.clientcommon.util.aF.glRotatef(-var2.bth(), 0.0F, 1.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glRotatef(db.minecraft.getRenderManager().getPlayerViewY() - 180.0F, 0.0F, 1.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glRotatef(-db.minecraft.getRenderManager().getPlayerViewX(), 1.0F, 0.0F, 0.0F);
         float var12 = 0.015F * var4;
         net.badlion.clientcommon.util.aF.glScaled(var12, var12, var12);
         db.iW.adW();
         db.iW.dM(false);
         db.iW.adZ();
         db.iW.aem();
         db.iW.adX();
         net.badlion.clientcommon.hooks.m.a(var2.bsV(), false, var1, null, true, true, var8.isBadlionFont(), var2.bpG());
         db.iW.adV();
         db.iW.dM(true);
         db.iW.adZ();
         db.iW.adY();
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   public static void a(Vector3f var0, aCZ var1, aDm.a var2, aDm.b var3, float var4, float var5, float var6, boolean var7) {
      var0.x = var0.y = var0.z = 0.0F;
      if (!var7) {
         if (var2 == aDm.a.HEAD) {
            var0.y -= 0.5F;
            if (var1.bta()) {
               var0.y -= 0.066F;
            } else if (var1.ls().a(UU.HAT)) {
               var0.y -= 0.03F;
            }

            if (var1.lL()) {
               var0.y += 0.08F;
            }

            var0.x += var4;
            var0.y -= var5;
            var0.z += var6;
         } else {
            var0.x = var0.x + (var3 == aDm.b.RIGHT ? var4 : -var4);
            var0.y -= var5;
            var0.z = var0.z + (var3 == aDm.b.RIGHT ? var6 : -var6);
            if (var2 == aDm.a.AIR) {
               var0.x = var0.x + (var3 == aDm.b.RIGHT ? -0.15F : 0.15F);
               var0.y -= 0.1F;
            }
         }
      } else {
         var3 = aDm.b.RIGHT;
      }

      if (var7 || var2 != aDm.a.HEAD) {
         if (var3 == aDm.b.RIGHT) {
            var0.x -= 0.45F;
         } else {
            var0.x += 0.45F;
         }
      }

      if (var1.lL()) {
         var0.y += 0.18F;
      }
   }
}
