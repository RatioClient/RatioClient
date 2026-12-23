package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.mutable.MutableInt;

public class zY<T extends zY<?>> extends Ah<T> {
   private Xl qE;
   private final Map<String, Xl> Xr = new HashMap<>();

   public zY(Xl var1, float var2) {
      super(var1.ajo(), var2);
      this.qE = var1;
      if (this.qE == null) {
         this.qE = net.badlion.clientcommon.util.ab.bBa();
      }
   }

   public zY(Xl var1) {
      super(var1 == null ? "" : var1.ajo());
      this.qE = var1;
      if (this.qE == null) {
         this.qE = net.badlion.clientcommon.util.ab.bBa();
      }
   }

   @Override
   protected void a(MutableInt var1, MutableInt var2, String var3, float var4, float var5, IR var6, Jm var7) {
      if (!var3.isEmpty()) {
         float var8 = var7.Ji();
         db.iW.aem();
         if (var7.Jg() && !var7.Jl()) {
            db.customFontManager.a(var2, this.XK, var4 + 1.0F, var5 + 1.0F, var8, this.Xr.get(var3), MO.ASCENT, MO.ASCENT, 0, 0, 0, 255, true);
         }

         aCN var9 = var7.getTextColor();
         net.badlion.clientcommon.util.U var10 = var9.Ay();
         if (var7.Jl()) {
            float var11 = var8 / db.minecraft.UO().abU();
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(var11, var11, 1.0);
            switch (this.nv().oz()) {
               case HALF:
                  var5 += 2.0F;
                  break;
               case ONE:
                  var5 += 4.0F;
            }

            db.minecraft.UO().a(this.Xr.get(var3), Math.round(var4 / var11), Math.round(var5 / var11), var9, true);
            net.badlion.clientcommon.util.aF.glPopMatrix();
         } else {
            db.customFontManager
               .a(
                  var1,
                  this.XK,
                  var4,
                  var5,
                  var8,
                  this.Xr.get(var3),
                  this.XR,
                  this.XS,
                  var10.getRed(),
                  var10.getGreen(),
                  var10.getBlue(),
                  var10.getAlpha(),
                  true
               );
         }
      }
   }

   @Override
   protected void a(MT var1, float var2, float var3, Jm var4) {
      boolean var5 = this.XL;
      super.a(var1, var2, var3, var4);
      if (var5) {
         this.Xr.clear();
         int var6 = 0;

         for (String var8 : this.XG) {
            this.Xr.put(var8, this.qE.bd(var6, var6 + var8.length()).a('\n', '\u0000'));
            var6 += var8.length();
         }
      }
   }

   public T bZ(String var1) {
      Xu var2 = this.qE.ajw();
      if (var1 == null) {
         this.qE = net.badlion.clientcommon.util.ab.bBa();
      } else {
         this.qE = net.badlion.clientcommon.util.ab.mr(var1);
      }

      this.text = this.qE.ajo();
      if (var1 == null) {
         var1 = "";
      }

      if (Objects.equals(this.text, var1)) {
         return (T)this;
      } else {
         this.text = var1;
         this.XL = true;
         return (T)this;
      }
   }

   public T c(Xl var1) {
      if (var1 == null) {
         var1 = net.badlion.clientcommon.util.ab.bBa();
      }

      if (Objects.equals(this.qE, var1)) {
         return (T)this;
      } else {
         this.qE = var1;
         this.text = this.qE.ajo();
         this.XL = true;
         return (T)this;
      }
   }
}
