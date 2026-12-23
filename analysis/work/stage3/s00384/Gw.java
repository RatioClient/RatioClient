package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class Gw<T extends Gw<?>> extends Ab<T> {
   private final List<String> images = new ArrayList<>();
   private final aND ahU = new aND(0.0F, 10.0F);
   private int index;
   private At.a Yw;
   private boolean ZU = false;

   public Gw() {
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE});
   }

   @Override
   public void a(IR var1) {
      this.ahU.update();
      if (this.ZU) {
         net.badlion.clientcommon.util.cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
      }

      if (!this.images.isEmpty()) {
         int var2 = this.ZU ? 0 : 20;
         float var3 = this.width + var2;
         float var4 = -var3 * this.ahU.bHo();

         for (int var5 = 0; var5 < this.images.size(); var5++) {
            float var6 = var5 * var3;
            float var7 = this.x + var6 + var4;
            float var8 = this.B(var7, this.width);
            if (var8 > 0.0F && this.p(var7, this.y, this.width, this.height)) {
               String var9 = this.images.get(var5);
               aCN var10 = new aCN().dL(var8);
               if (db.jl.md(var9)) {
                  gI.a(var7, this.y, this.width, this.height, var10, var9);
               }
            }
         }
      }

      if (this.ZU) {
         net.badlion.clientcommon.util.cc.bCY();
      }

      super.a(var1);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2)) {
         if (this.Yw != null) {
            this.Yw.onClick();
         }

         return true;
      } else {
         return false;
      }
   }

   private float B(float var1, float var2) {
      if (this.ZU) {
         return 1.0F;
      } else {
         float var3 = this.x + this.width / 2.0F;
         float var4 = var1 + var2 / 2.0F;
         float var5 = XG.v(Math.abs(var3 - var4) / this.width, 0.0F, 1.0F);
         return 0.1F + (1.0F - var5) * 0.9F;
      }
   }

   private boolean p(float var1, float var2, float var3, float var4) {
      int var5 = db.minecraft.UH();
      int var6 = db.minecraft.UI();
      return !(var1 >= var5) && !(var1 + var3 <= 0.0F) && !(var2 >= var6) && !(var2 + var4 <= 0.0F);
   }

   public void cx(String var1) {
      this.images.add(var1);
   }

   public String bn(int var1) {
      return this.images.get(var1);
   }

   public int Ff() {
      return this.images.size();
   }

   public int getIndex() {
      return this.index;
   }

   public void a(Gw.a var1) {
      switch (var1) {
         case FORWARD:
         default:
            this.index = this.index == this.images.size() - 1 ? 0 : this.index + 1;
            break;
         case BACKWARD:
            this.index = this.index == 0 ? this.images.size() - 1 : this.index - 1;
      }

      this.ahU.g((float)this.index);
   }

   public void setIndex(int var1) {
      this.index = var1;
      this.ahU.g((float)var1);
   }

   public T j(At.a var1) {
      this.Yw = var1;
      return (T)this;
   }

   public T cp(boolean var1) {
      this.ZU = var1;
      return (T)this;
   }

   public static enum a {
      FORWARD,
      BACKWARD;
   }
}
