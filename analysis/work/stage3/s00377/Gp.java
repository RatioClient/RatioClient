package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.util.Pair;

public class Gp extends Ab<Gp> {
   private final aHH ahT;
   private final aND ahU = new aND(0.0F, 10.0F);
   private Long ahV;
   private Long ahW;
   private boolean ahX = false;

   public Gp(aHH var1) {
      this("", var1);
   }

   public Gp(String var1, aHH var2) {
      this.ahT = var2;
      this.c(new String[]{"notification-element", var1 + "-notification-element"});
      if (this.ahT.getTexture() != null) {
         this.y((zu<?>)((Ae)new Ae(var2.getTexture()).bT("notification-element-icon")).a(var2.getTextureColor()));
      } else if (this.ahT.getUuid() != null) {
         this.y(new DZ(this.ahT.getUuid(), this.ahT.getTextureColor()).bT("notification-element-icon"));
      }

      this.d(
         new zu[]{
            new zt()
               .bT("notification-element-text")
               .d(
                  new zu[]{
                     new Ah(var2.getTitle()).bT("notification-element-text-title"),
                     new Ah(var2.getDescription()).c(new String[]{"notification-element-text-text", var1 + "-notification-element-text-text"})
                  }
               ),
            new AB("notification-element").f(new Gq(this))
         }
      );
      if (var2.byP().size() > 0) {
         zu var3 = new zt().bT("notification-element-buttons");

         for (Pair var5 : var2.byP()) {
            var3.y(new AO("notification-element-button", (String)var5.getA()).f(this.i((At.a)var5.getB())));
         }

         this.y(var3);
      }

      this.ahU.g(1.0F);
      this.Wg = false;
      this.a(new Kc[]{Kc.TICK, Kc.MOUSE_CLICK});
   }

   @Override
   public void a(IR var1) {
      this.ahU.update();
      long var2 = System.currentTimeMillis();
      if (this.ahV == null) {
         this.ahV = var2;
         this.ahW = this.ahV + this.ahT.byQ();
      }

      dE var4 = db.getInstance().fu();
      if (var2 > this.ahW) {
         this.ahX = true;
         this.ahU.g(0.0F);
      }

      dS var5 = var4.hF();
      float var6;
      if (var5 != dS.TOP_LEFT && var5 != dS.BOTTOM_LEFT) {
         var6 = db.minecraft.UH() - (db.minecraft.UH() - this.sU) * this.ahU.bHo();
      } else {
         float var7 = this.width + this.sU;
         var6 = this.ahU.bHo() * var7 - this.width;
      }

      if (var6 != this.x) {
         this.moveTo(var6, this.y);
      }

      super.a(var1);
   }

   @Override
   public void tick() {
      if (this.ahX && this.ahU.isFinished()) {
         this.EY();
      }

      super.tick();
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      return this.H(var1, var2);
   }

   private void EY() {
      ((iq)this.Hv).a(this);
   }

   public At.a i(At.a var1) {
      return (At.a)(this.ahT.byR() ? new Gr(this, var1) : var1);
   }
}
