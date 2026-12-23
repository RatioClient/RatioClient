package net.badlion.a;
import mc.*;

public class akl {
   public static final int sH = 32;
   private static final int MARGIN = 2;
   public static akj brd = akj.FREE;
   public static boolean bre = true;
   private final int x;
   private final int y;
   private final aki brf;

   public akl(int var1, int var2) {
      this.x = var1;
      this.y = var2;
      int var3 = var2 - 2 - 8;
      this.brf = new aki(var1, var3, 8, LC.b("Block crafting incomplete patterns (recommended)"), bre);
      this.brf.a(new akm(this));
   }

   public void aIn() {
      bre = true;
   }

   public void RH() {
      db.iW.adX();
      db.iW.adZ();
      db.minecraft.UM().q(akj.ICONS);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);

      for (akj var4 : akj.values()) {
         int var5 = this.ft(var4.getIndex());
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iY.b(this.x, this.y + var5, 0.0F, var5, 32, 32, 256.0F, 256.0F);
         if (var4 != brd) {
            db.iW.color(1.0F, 1.0F, 1.0F, 0.5F);
            db.iY.b(this.x, this.y + var5, 33.0F, 0.0F, 32, 32, 256.0F, 256.0F);
         }
      }

      db.iW.aea();
      db.iW.adY();
      this.brf.RH();
   }

   public void mouseClicked(int var1, int var2, int var3) {
      this.brf.ad(var1, var2, var3);
      if (var3 == 0 && var1 >= this.x && var1 <= this.x + 32 && var2 >= this.y && var2 <= this.y + akj.values().length * 34) {
         for (akj var7 : akj.values()) {
            int var8 = this.ft(var7.getIndex());
            if (var2 > this.y + var8 && var2 < this.y + var8 + 32 && brd != var7) {
               db.minecraft.UP().b("gui.button.press", 1.0F, 1.0F);
               brd = var7;
            }
         }

         aki.bqW = true;
      }
   }

   private int ft(int var1) {
      return var1 * 34;
   }
}
