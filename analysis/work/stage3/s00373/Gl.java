package net.badlion.a;
import mc.*;

public class Gl extends zu<Gl> {
   private final II XN;
   private int version;
   private long ahL;
   private boolean XL = false;
   private long tL = System.nanoTime();
   private int index = 1;
   private boolean ahM = true;

   public Gl(long var1) {
      this.ahL = var1;
      this.y(this.XN = new II(this.getText()).a(IJ.a.DOWN));
      this.a(new Kc[]{Kc.RENDER});
   }

   public boolean a(long var1, int var3) {
      this.version = var3;
      this.XL = var3 != db.minecraft.getProtocolVersion();
      if (this.AQ() && var1 != this.ahL) {
         this.ahL = var1;
         this.XN.cA(this.getText());
         this.XN.Bl();
      }

      return false;
   }

   @Override
   public void a(IR var1) {
      byte var3 = 0;
      int var2;
      if (this.ahL == -2L) {
         long var4 = System.nanoTime();
         float var6 = (float)(var4 - this.tL) / 1000000.0F;
         if (var6 > 125.0F) {
            this.tL = var4;
            if (this.ahM) {
               this.index++;
               if (this.index == 4) {
                  this.ahM = false;
               }
            } else {
               this.index--;
               if (this.index == 1) {
                  this.ahM = true;
               }
            }
         }

         var3 = 1;
         var2 = this.index;
      } else if (this.ahL < 0L || this.XL) {
         var2 = 5;
      } else if (this.ahL < 150L) {
         var2 = 0;
      } else if (this.ahL < 300L) {
         var2 = 1;
      } else if (this.ahL < 600L) {
         var2 = 2;
      } else if (this.ahL < 1000L) {
         var2 = 3;
      } else {
         var2 = 4;
      }

      db.iW.adT();
      db.iW.adZ();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      float var11 = this.width / 10.0F;
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glScaled(var11, var11, 1.0);
      float var5 = var3 * 10;
      float var12 = 176 + var2 * 8;
      float var7 = 256.0F;
      float var8 = 256.0F;
      WJ var9 = db.iY.afp();
      if (db.getInstance().fr().is1_20_2AndUp()) {
         Wp var10 = db.iY.dm(var2);
         var9 = var10.afC();
         var5 = var10.x();
         var12 = var10.y();
         var7 = var10.afF();
         var8 = var10.afG();
      }

      db.minecraft.UM().q(var9);
      gI.a(this.x / var11, this.y / var11, var5, var12, 10.0F, 8.0F, var7, var8);
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   private String getText() {
      int var1 = db.minecraft.getProtocolVersion();
      String var2;
      if (this.ahL == -2L) {
         var2 = LC.b("Pinging...");
      } else if (this.version == var1) {
         if (this.ahL == -1L) {
            var2 = LC.b("No connection");
         } else {
            var2 = LC.b("{0} ms", this.ahL);
         }
      } else if (var1 > this.version) {
         var2 = LC.b("Server out of date!");
      } else {
         var2 = LC.b("Client out of date!");
      }

      return var2;
   }
}
