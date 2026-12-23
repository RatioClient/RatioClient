package net.badlion.a;
import mc.*;

@aBN
public class aGm {
   private int status;
   private int newSetting;
   private boolean showServerSetting;

   public aGm(int var1, int var2) {
      this.status = var1;
      this.newSetting = var2;
      this.showServerSetting = false;
   }

   public aGm(int var1, int var2, boolean var3) {
      this.status = var1;
      this.newSetting = var2;
      this.showServerSetting = var3;
   }

   public int getStatus() {
      return this.status;
   }

   public int bxE() {
      return this.newSetting;
   }

   public boolean bxF() {
      return this.showServerSetting;
   }
}
