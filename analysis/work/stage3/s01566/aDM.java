package net.badlion.a;
import mc.*;

import java.util.Map;
import org.joml.Vector3f;

public class aDM extends aDG {
   private final aDL.b cwj = new aDL.b("animation.md5anim");
   private final aDL.b cwk = new aDL.b("animation_1.md5anim");
   private final aFo cwl = new aFo();

   public aDM(aDL var1, aCX var2) {
      super("assets/minecraft/blc/textures/cosmetics/hat/models/", var1, var2);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String ak(aCU var1) {
      switch (var1.brv()) {
         case EARS:
            return "assets/minecraft/blc/textures/cosmetics/ears/models/";
         case TAIL:
            return "assets/minecraft/blc/textures/cosmetics/tail/models/";
         default:
            return super.ak(var1);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public aDL.b b(aCZ var1, aCU var2) {
      aCX var3 = db.getInstance().eY();
      aNZ var4 = var3.b(var2.brK());
      switch (var4.bIv().bIE()) {
         case SINGLE:
         default:
            return this.cwj;
         case MOVE:
            return XG.length((float)var1.Xh(), (float)var1.Xj()) > 0.05F ? this.cwk : this.cwj;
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
         Wg var7 = this.an(var3);
         if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHeadCosmeticsWithHelmet().isFalse() && var7 == Wg.HEAD) {
            Yc var8 = db.minecraft.kA();
            if (var8 != null) {
               UP var9 = var8.q(var1.bsV());
               if (var9 != null && !var9.cI(4).isEmpty()) {
                  return false;
               }
            }
         }

         aCX var31 = db.getInstance().eY();
         aNM var32 = var31.a(var3.bru(), var3.brv());
         Map var10 = var31.bsB().btS().get(var3.brv());
         if (var10 == null) {
            return false;
         } else {
            aNZ var11 = (aNZ)var10.get(var32.bHI());
            double var12 = var11.getScale();

            try (net.badlion.clientcommon.util.aF.b var14 = net.badlion.clientcommon.util.aF.push(true)) {
               if (var2 != null) {
                  switch (var7) {
                     case HEAD:
                        var2.a(Wa.a.BIPED_HEAD, 0.0625F);
                        break;
                     case BODY:
                        var2.a(Wa.a.BIPED_BODY, 0.0625F);
                  }
               }

               if (var1.bsV() != null) {
                  var12 += aEh.cxq.a(var3, var32.bHI(), var1);
               }

               db.iW.aeq();
               db.iW.adZ();
               db.iW.aW(770, 771);
               db.iW.aeo();
               db.iW.adW();
               if (var1.lL()) {
                  this.am(var3);
               }

               Vector3f var16 = var11.bIu();
               db.iW.s(var16.x, -var16.y, var16.z);
               db.iW.A(90.0F, 1.0F, 0.0F, 0.0F);
               db.iW.y(var12, var12, var12);
               aCQ var17 = var5.btY();
               if (var17.csy == -1L) {
                  var31.bsu().a(this, var1, var3);
               }

               long var18 = System.currentTimeMillis();
               var17.csy = var17.csy == -1L ? var18 : var17.csy;
               long var20 = var18 - var17.csy;
               var6.cM((float)var20 / 1000.0F);
               var17.csy = var18;
               this.cwl.o(new aFo.a(var3, var1, var11.bIu().x, var11.bIu().y, var11.bIu().z));
            }

            return true;
         }
      }
   }

   private void am(aCU var1) {
      if (db.getInstance().fr() != aBS.v1_7 && var1.bru() != 24 && var1.bru() != 26 && !db.getInstance().fr().is1_15AndUp()) {
         db.iW.s(0.0F, 0.2F, 0.0F);
      }
   }

   private Wg an(aCU var1) {
      return var1.brv() != aNH.NECK && var1.brv() != aNH.TAIL && var1.brv() != aNH.BELT && var1.brv() != aNH.BACK ? Wg.HEAD : Wg.BODY;
   }
}
