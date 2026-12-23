package net.badlion.a;
import mc.*;

public class aki {
   public static boolean bqW = false;
   private static final int sH = 16;
   private final float scale;
   private final int x;
   private final int y;
   private final String text;
   private final int bqX;
   private final int size;
   private boolean value;
   private aki.a bqY;

   aki(int var1, int var2, int var3, String var4, boolean var5) {
      this.x = var1;
      this.y = var2;
      this.scale = var3 / 16.0F;
      this.text = var4;
      this.bqX = db.minecraft.UO().cq(var4);
      this.size = var3;
      this.value = var5;
   }

   public void RH() {
      int var1 = Math.round(this.x / this.scale);
      int var2 = Math.round(this.y / this.scale);
      db.iW.aes();
      db.iW.r(this.scale, this.scale, 1.0F);
      WY var3 = this.value ? WY.WHITE : WY.GRAY;
      db.minecraft.UO().c(var3 + this.text, var1 + Math.round(this.size * 1.5F / this.scale), var2 + this.size / 2, -1, false);
      db.iW.adX();
      db.iW.adZ();
      db.minecraft.UM().q(akj.ICONS);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (this.value) {
         db.iY.b(var1, var2, 49.0F, 34.0F, 16, 16, 256.0F, 256.0F);
      } else {
         db.iY.b(var1, var2, 33.0F, 34.0F, 16, 16, 256.0F, 256.0F);
      }

      db.iW.adY();
      db.iW.aet();
   }

   void ad(int var1, int var2, int var3) {
      if (var3 == 0 && var1 > this.x && var1 < this.x + this.size + this.bqX && var2 > this.y && var2 < this.y + this.size) {
         this.value = !this.value;
         db.minecraft.UP().b("gui.button.press", 1.0F, 1.0F);
         if (this.bqY != null) {
            this.bqY.fl(this.value);
         }

         bqW = true;
      }
   }

   void setValue(boolean var1) {
      this.value = var1;
   }

   boolean getValue() {
      return this.value;
   }

   void a(aki.a var1) {
      this.bqY = var1;
   }

   public interface a {
      void fl(boolean var1);
   }
}
