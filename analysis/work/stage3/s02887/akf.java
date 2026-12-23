package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import net.badlion.clientcommon.util.Pair;

public class akf extends aiP {
   private static final aCN bqK = new aCN(-16711936);
   private static final int bqL = 45;
   private static final int bqM = 42;
   private static final int bqN = 39;
   private boolean bqO = false;
   private float bqP = 1.0F;
   private float bqQ = 0.0F;
   private int bqR = -1;
   private transient Map<String, Boolean> bqS = new akg(this);

   public void a(float var1, float var2, int var3) {
      if (this.bqO && !aIh()) {
         if (var3 == this.bqR) {
            gI.c(var1, var2, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, bqK);
         }
      }
   }

   @aiG
   private void g(fT var1) {
      if (aIh()) {
         this.bqO = false;
      } else {
         UP var2 = db.minecraft.UP();
         if (var2 == null) {
            this.bqO = false;
         } else {
            Va var3 = var2.Zb();
            if (!(var3 instanceof UZ)) {
               this.bqO = false;
            } else {
               UZ var4 = (UZ)var3;
               String var5 = WY.getTextWithoutFormattingCodes(var4.ZQ());
               this.bqO = var5 != null && var5.startsWith("Chocolate Factory");
               if (this.bqO) {
                  if (var4.ZR() > 45) {
                     this.a(var4);
                     this.b(var4);
                  }
               }
            }
         }
      }
   }

   private void a(Va var1) {
      Vg var2 = var1.cJ(45);
      if (!var2.isEmpty() && !var2.getDisplayName().equals(" ")) {
         float var3 = this.a(var2, " Chocolate per second", false).orElse(0.0F);
         float var4 = this.a(var2, "Total Multiplier: ", true).orElse(1.0F);
         this.bqP = var4;
         this.bqQ = var3 / var4;
      }
   }

   private void b(Va var1) {
      int var2 = -1;
      float var3 = 0.0F;
      Pair var4 = this.a(var1, var3, var2);
      var3 = (Float)var4.getA();
      var2 = (Integer)var4.getB();
      float var5 = this.a(var1, 42, 0.01F);
      if (var5 > var3) {
         var3 = var5;
         var2 = 42;
      }

      float var6 = this.a(var1, var1x -> {
         Boolean var2x = this.bqS.computeIfAbsent(asw.getProfileName(), var0 -> false);
         return var1x / (var2x ? 7.0F : 8.0F);
      }, 39, 0.1F);
      if (var6 > var3) {
         var2 = 39;
      }

      this.bqR = var2;
   }

   private Pair<Float, Integer> a(Va var1, float var2, int var3) {
      for (int var4 = 28; var4 < 35; var4++) {
         Vg var5 = var1.cJ(var4);
         if (!var5.isEmpty()) {
            Optional var6 = this.a(var5, " Chocolate", false);
            if (var6.isPresent()) {
               float var7 = (Float)var6.get();
               float var8 = (var4 - 27) * this.bqP;
               float var9 = var8 / var7;
               if (var9 > var2) {
                  var2 = var9;
                  var3 = var4;
               }
            }
         }
      }

      return Pair.of(var2, var3);
   }

   private float a(Va var1, int var2, float var3) {
      return this.a(var1, null, var2, var3);
   }

   private float a(Va var1, Function<Float, Float> var2, int var3, float var4) {
      Vg var5 = var1.cJ(var3);
      if (!var5.isEmpty() && !var5.aaX()) {
         Optional var6 = this.a(var5, " Chocolate", false);
         if (!var6.isPresent()) {
            return 0.0F;
         } else {
            float var7 = (Float)var6.get();
            float var8 = this.bqQ * var4;
            if (var2 != null) {
               var8 = (Float)var2.apply(var8);
            }

            return var8 / var7;
         }
      } else {
         return 0.0F;
      }
   }

   private Optional<Float> a(Vg var1, String var2, boolean var3) {
      Optional var4 = var1.dB(false)
         .stream()
         .filter(Objects::nonNull)
         .map(WY::getTextWithoutFormattingCodes)
         .filter(var2x -> var3 ? var2x.startsWith(var2) : var2x.endsWith(var2))
         .findFirst();
      if (!var4.isPresent()) {
         return Optional.empty();
      } else {
         String var5 = ((String)var4.get()).replace(var2, "").replace(",", "").replace("x", "").trim();

         try {
            Float var6 = Float.valueOf(var5);
            return Optional.of(var6);
         } catch (Exception var7) {
            return Optional.empty();
         }
      }
   }

   private static boolean aIh() {
      ais var0 = aiP.getSkyblockAddons();
      return var0.showChocolateUpgradeHighlight.isFalse();
   }
}
