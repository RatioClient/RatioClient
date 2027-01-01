package net.badlion.a;
import mc.*;


import net.badlion.clientcommon.mods.render.crosshair.Preset;

class CA extends Ay<CA> {
   static CA.a a(CA var0) {
      return var0.abf;
   }

   static int b(CA var0) {
      return var0.Bm();
   }

   static int c(CA var0) {
      return var0.Bn();
   }

   static yM d(CA var0) {
      return var0.Hv;
   }

   static HJ e(CA var0) {
      return var0.Dw;
   }

   static yM f(CA var0) {
      return var0.Hv;
   }

   static HJ a(CA var0, HJ var1) {
      var0.Dw = var1;
      return var1;
   }

   static void g(CA var0) {
      var0.Dc();
   }

   static boolean h(CA var0) {
      return var0.Yl;
   }

   private final Preset preset;
   private final net.badlion.clientcommon.mods.render.aq crosshair;
   private HJ Dw;
   private CA.a abf;
   private net.badlion.clientcommon.util.cx<Preset> abg;

   protected CA(Preset var1, net.badlion.clientcommon.mods.render.aq var2, net.badlion.clientcommon.util.cx<Preset> var3) {
      this.c(Kc.MOUSE_ACTION);
      this.preset = var1;
      this.crosshair = var2;
      this.bT("preset-button");
      this.P(2.0F);
      if (var1.getSnapshot() == null) {
         this.y(new Ae(var1.getTexture()).bx(true).bT("preset-button-icon"));
      } else {
         this.y(this.abf = new CA.a(this).bT("mod-options-exit-btn").O(4.0F).P(3.0F));
      }

      this.f(new CB(this, var3, var1));
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (var4 == Kd.a.PRESS && var3 == 0 && this.abf != null && this.abf.H(var1, var2)) {
         this.crosshair.b(this.preset);
         return true;
      } else if (var3 == 1 && this.H(var1, var2) && this.Dw == null) {
         this.Dw = new HJ(150, 50, new CC(this)).bT("right-click-right-margin").a(new Ku(var1), new Ku(var2 + 10));
         this.Dw.a(new CD(this), new Ah(LC.b("Favourite")).bT("right-click-option-text"));
         this.Dw.k(this.Hv);
         this.Dw.Bl();
         return super.a(var1, var2, var3, var4);
      } else {
         return super.a(var1, var2, var3, var4);
      }
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      if (this.preset.getSnapshot() != null) {
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslatef(this.x + this.width / 2.0F, this.y + this.height / 2.0F, 10.0F);
         net.badlion.clientcommon.util.cc.V(
            (int)Math.ceil(this.x + 1.0F), (int)Math.ceil(this.y + 1.0F), (int)Math.floor(this.width - 2.0F), (int)Math.floor(this.height - 2.0F)
         );
         float var2 = this.preset.getSnapshot().width / 80.0F;
         float var3 = this.preset.getSnapshot().height / 80.0F;
         var2 = 1.0F - var2;
         var3 = 1.0F - var3;
         float var4 = (var2 + var3 + (1.0F - this.preset.getSnapshot().gap / 40.0F)) / 3.0F;
         if (var4 > 0.9F) {
            var4 = 1.0F;
         }

         if (var4 != 1.0F) {
            var4 = (int)((var4 + 0.1F) * 10.0F) / 10.0F;
         }

         net.badlion.clientcommon.util.aF.glScalef(var4, var4, 1.0F);
         this.crosshair.a(true, true, this.preset.getSnapshot());
         net.badlion.clientcommon.util.cc.bCY();
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   private void Dc() {
      if (this.abg != null) {
         this.abg.update(this.preset);
      }
   }

   public void p(net.badlion.clientcommon.util.cx<Preset> var1) {
      this.abg = var1;
   }

   static class a extends Ae<CA.a> {
      final CA abi;

      public a(CA var1) {
         super(gP.vq);
         this.abi = var1;
         aCN var2 = new aCN(1.0F, 0.0F, 0.0F, 0.7F);
         aCN var3 = new aCN(1.0F, 0.0F, 0.0F, 1.0F);
         this.d(new CE(this, var1, var3, var2));
         this.bx(true);
         this.p(16.0F, 16.0F);
      }

      @Override
      public void a(IR var1) {
         if (CA.h(this.abi)) {
            super.a(var1);
         }
      }

      static int a(CA.a var0) {
         return var0.Bm();
      }

      static int b(CA.a var0) {
         return var0.Bn();
      }
   }
}
