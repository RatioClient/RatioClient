package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

public class Ec<T extends Ec<?>> extends Ab<T> {
   private final List<Ei<?>> Ea = new ArrayList<>();
   private String CU = "";

   public Ec(boolean var1) {
      this.c(new yX(zc.TOP, 50L));
      this.bj(true);
      db.jp.a(new net.badlion.clientcommon.util.ag<>(Executors.callable(new Ed(this))));
      if (var1) {
         float var2 = (float)db.minecraft.UH() / db.minecraft.UJ();
         float var3 = (float)db.minecraft.UI() / db.minecraft.UK();
         float var4 = 167.5F * var2;
         float var5 = 194.0F * var3;
         float var6 = db.minecraft.UI();
         var4 = Math.min(460.0F, Math.max(300.0F, var4));
         var5 = Math.min(var6 * 0.58F, Math.max(388.0F, var5));
         this.p(var4, var5);
         this.Q((float)Math.ceil(26.0F * var3));
         this.P(4.0F * var2);
      }
   }

   public void aK(String var1) {
      var1 = var1.toLowerCase(Locale.ROOT);
      if (!this.CU.equalsIgnoreCase(var1)) {
         this.CU = var1;

         for (zu var3 : this.getChildren()) {
            var3.rE();
         }

         this.getChildren().clear();
         if (!var1.isEmpty()) {
            for (Ei var7 : this.Ea) {
               if (var7.getText().toLowerCase(Locale.ROOT).contains(var1)) {
                  this.y(var7);
               }
            }
         }

         for (zu var8 : this.getChildren()) {
            var8.k(this.Hv);
         }

         this.Bl();
      }
   }

   public String qT() {
      return this.CU;
   }
}
