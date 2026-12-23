package net.badlion.a;
import mc.*;

public class zE extends Ab<zE> {
   private final JW WI;
   private zE.a WJ = zE.a.LEFT;

   public zE(JW var1, int var2, int var3) {
      this.WI = var1;
      this.bT("info-popup")
         .d(
            new zu[]{
               new zt().bT("info-popup-header").d(new zu[]{new Ah(this.WI.getTitle()).bT("info-popup-header-title")}),
               new Ah(this.WI.getDescription()).bT("info-popup-description"),
               new zt()
                  .bT("info-popup-footer")
                  .d(
                     new zu[]{
                        ((AO)((AO)new AO(LC.b("Previous")).bT("info-popup-footer-previous")).f(var2 == 1, true)).f(new zF(this)),
                        ((AO)new AO((var2 == var3 ? LC.b("Done") : LC.b("Next")) + " (" + var2 + "/" + var3 + ")").bT("info-popup-footer-next tab-active"))
                           .f(new zG(this))
                     }
                  )
            }
         );
      this.c(Kc.TICK);
   }

   @Override
   public void a(IR var1) {
      if (this.x == 0.0F && this.y == 0.0F) {
         this.tick();
      }

      super.a(var1);
      net.badlion.clientcommon.util.aF.glTranslated(0.0, 0.0, 1.0);
      gM var2 = this.nv();
      zu var3 = this.WI.BP();
      float var4 = 0.0F;
      float var5 = 0.0F;
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      float var9 = 0.0F;
      float var10 = 0.0F;
      float var11 = 0.0F;
      float var12 = 0.0F;
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;
      switch (this.WJ) {
         case LEFT:
            var4 = this.x;
            var5 = var4 - 10.0F;
            var6 = var4;
            var7 = var3.y + var3.height / 2.0F - 10.0F;
            var8 = var7 + 10.0F;
            var9 = var7 + 20.0F;
            var10 = var4;
            var11 = var5 + 2.0F;
            var12 = var4;
            var13 = var7 + 2.0F;
            var14 = var8;
            var15 = var9 - 2.0F;
            break;
         case TOP:
            var4 = var3.x + var3.width / 2.0F;
            var5 = var4 - 10.0F;
            var6 = var4 + 10.0F;
            var7 = this.y - 10.0F;
            var8 = var7 + 10.0F;
            var9 = var8;
            var10 = var4;
            var11 = var5 + 2.0F;
            var12 = var6 - 2.0F;
            var13 = var7 + 2.0F;
            var14 = var8;
            var15 = var8;
            break;
         case RIGHT:
            var4 = this.x + this.width;
            var5 = var4;
            var6 = var4 + 10.0F;
            var7 = var3.y + var3.height / 2.0F - 10.0F;
            var8 = var7 + 20.0F;
            var9 = var7 + 10.0F;
            var10 = var4;
            var11 = var4;
            var12 = var6 - 2.0F;
            var13 = var7 + 2.0F;
            var14 = var8 - 2.0F;
            var15 = var9;
            break;
         case BOTTOM:
            var4 = var3.x + var3.width / 2.0F - 10.0F;
            var5 = var4 + 10.0F;
            var6 = var4 + 20.0F;
            var7 = this.y + this.height;
            var8 = var7 + 10.0F;
            var9 = var7;
            var10 = var4 + 2.0F;
            var11 = var5;
            var12 = var6 - 2.0F;
            var13 = var7;
            var14 = var8 - 2.0F;
            var15 = var7;
      }

      db.iW.adZ();
      db.iW.aW(770, 771);
      db.iW.aen();
      net.badlion.clientcommon.util.W.a(var2.op().Io().Ay());
      db.ja.a(4, Wf.a.POSITION);
      db.ja.A(var4, var7, 0.0).endVertex();
      db.ja.A(var5, var8, 0.0).endVertex();
      db.ja.A(var6, var9, 0.0).endVertex();
      db.ja.RH();
      net.badlion.clientcommon.util.W.a(var2.getColor().Ay());
      db.ja.a(4, Wf.a.POSITION);
      db.ja.A(var10, var13, 0.0).endVertex();
      db.ja.A(var11, var14, 0.0).endVertex();
      db.ja.A(var12, var15, 0.0).endVertex();
      db.ja.RH();
      db.iW.aei();
      db.iW.aem();
      db.iW.aea();
      db.iW.dg(7424);
      net.badlion.clientcommon.util.aF.glTranslated(0.0, 0.0, -1.0);
   }

   @Override
   public void tick() {
      super.tick();
      zu var1 = this.WI.BP();
      float var2 = var1.x + var1.width + 20.0F;
      float var3 = var1.y;
      int var4 = db.minecraft.UH();
      int var5 = db.minecraft.UI();
      this.WJ = zE.a.LEFT;
      if (var2 + this.width > var4) {
         var2 = var1.x - this.width - 20.0F;
         this.WJ = zE.a.RIGHT;
         if (var2 < 0.0F) {
            var2 = var1.x;
            var3 = var1.y + var1.height + 20.0F;
            this.WJ = zE.a.TOP;
         }
      }

      if (var3 + this.height > var5) {
         if (this.WJ == zE.a.TOP) {
            var3 = var1.y - this.height - 20.0F;
            this.WJ = zE.a.BOTTOM;
         } else {
            var3 = var1.y + var1.height - this.height;
         }
      }

      this.moveTo(var2, var3);
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
   }

   private static enum a {
      TOP,
      RIGHT,
      BOTTOM,
      LEFT;
   }
}
