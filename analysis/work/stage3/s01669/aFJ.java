package net.badlion.a;
import mc.*;

public class aFJ {
   private final int cosmeticId;
   private final String cyK;
   private double cyL;
   private double cyM;

   public aFJ(int var1, String var2, double var3, double var5) {
      this.cosmeticId = var1;
      this.cyK = var2;
      this.cyL = var3;
      this.cyM = var5;
   }

   public int bru() {
      return this.cosmeticId;
   }

   public String bwj() {
      return this.cyK;
   }

   public double bwk() {
      return this.cyL;
   }

   public double bwl() {
      return this.cyM;
   }

   public double bwm() {
      return this.cyL / this.cyM;
   }

   public String getKey() {
      return this.hs(true);
   }

   public String hs(boolean var1) {
      aCX var2 = db.getInstance().eY();
      aNM var3 = var2.bsD().get(new aCW(this.cosmeticId, aNH.SPRAY));
      String var4 = var2.a(var3);
      if (var1) {
         this.register(var4);
      }

      return var4;
   }

   public void register(String var1) {
      if (!db.jl.isRegistered(var1)) {
         String var2 = aNH.SPRAY.getDirName();
         db.jl.ad(var1, "blc/textures/cosmetics/" + var2 + "/" + var2 + "_" + this.cosmeticId + aCX.getExtension());
      }
   }
}
