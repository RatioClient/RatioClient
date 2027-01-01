package net.badlion.a;
import mc.*;
import mc.ave;
import mc.avp;
import mc.avs;
import mc.jy;


public class cr extends avs {
   private final jy hj;

   public cr(int var1, int var2, int var3, jy var4) {
      this(var1, var2, var3, 18, 18, var4);
   }

   public cr(int var1, int var2, int var3, int var4, int var5, jy var6) {
      super(var1, var2, var3, var4, var5, "");
      this.hj = var6;
   }

   @Override
   public void a(ave var1, int var2, int var3) {
      if (this.m) {
         var1.P().a(this.hj);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         boolean var4 = var2 >= this.h && var3 >= this.i && var2 < this.h + this.f && var3 < this.i + this.g;
         if (this.parentGui != null) {
            var4 &= !this.parentGui.isButtonOccludedByOtherGui(var2, var3);
         }

         if (var4) {
            bfl.c(0.7F, 0.7F, 0.7F, 1.0F);
         }

         avp.a(this.h, this.i, 0.0F, 0.0F, this.f, this.g, this.f, this.g);
      }
   }
}
