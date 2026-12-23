package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class Ab<T extends Ab<?>> extends zu<T> {
   private final List<JN> Xt = new ArrayList<>();

   public Ab() {
      this.c(Kc.RENDER);

      for (zu var2 : this.getChildren()) {
         this.y(var2);
      }
   }

   @Override
   public void a(IR var1) {
      gM var2 = this.nv();
      aCN var3 = this.d(var2);
      Ji var4 = var2.oe();
      if (var4 != null && var4.IA()) {
         gI.c(
            this.x,
            this.y,
            this.width,
            this.height,
            var4.IC() ? var4.IG() : 0.0F,
            var4.IE() ? var4.II() : 0.0F,
            var4.ID() ? var4.IH() : 0.0F,
            var4.IF() ? var4.IJ() : 0.0F,
            var3
         );
      } else {
         gI.a(this.x, this.y, this.width, this.height, var3);
      }

      for (JN var6 : this.Xt) {
         var6.r(this.x, this.y, this.width, this.height);
      }

      this.a(var2.op(), var4);
      db.iW.dd(513);
      Jk var9 = var2.og();
      if (var9 != null && var9.IT()) {
         gI.a(this.x, this.y, this.width, this.height, var9);
      }

      List var10 = var2.of();
      if (var10 != null) {
         for (Jk var8 : var10) {
            if (var8.IT()) {
               gI.a(this.x, this.y, this.width, this.height, var8);
            }
         }
      }

      db.iW.dd(515);
      super.a(var1);
   }

   protected aCN d(gM<?> var1) {
      return var1.getColor();
   }

   public Ab<?> a(JN var1) {
      this.Xt.add(var1);
      return this;
   }
}
