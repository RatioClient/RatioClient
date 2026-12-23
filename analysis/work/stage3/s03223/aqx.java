package net.badlion.a;
import mc.*;

public class aqx {
   private final Nd bOE;
   private final aqw bOF;
   public String bOG;
   public int w;
   public int h;
   private double bOH = 0.0;
   private int bOI = 0;
   private int bOJ = 0;
   public boolean bOK = true;

   public aqx(String var1, int var2, int var3, aqw var4) {
      this.bOG = var1;
      this.w = var2;
      this.h = var3;
      this.bOF = var4;
      this.bOE = db.jm.a((int)(var2 * this.getScaleX()), (int)(var3 * this.getScaleY()), var0 -> {
         db.jm.a(var0, Nc.b.TEXTURE, Nc.c.COLOR, new Nc.a(), 0);
         db.jm.a(var0, Nc.b.TEXTURE, Nc.c.DEPTH_16, new Nc.a(), 0);
         return var0;
      });
   }

   public void F(int var1, int var2, int var3, int var4) {
      this.bOI = var1;
      this.bOJ = var2;
      if (this.w != var3 || this.h != var4 || this.getScaleX() != this.bOH) {
         this.bOH = this.getScaleX();
         this.bOK = true;
      }

      this.w = var3;
      this.h = var4;
      this.bOE.as((int)(var3 * this.getScaleX()), (int)(var4 * this.getScaleY()));
   }

   public void aWD() {
      db.iW.aes();
      db.jm.b(this.bOE);
      net.badlion.clientcommon.util.aF.cGg = true;
      double var1 = db.minecraft.UH() / this.getScaleX() / this.w;
      double var3 = db.minecraft.UI() / this.getScaleY() / this.h;
      if (db.getInstance().fr().is1_17AndUp()) {
         db.iW.r(1.0F, -1.0F, 1.0F);
         db.iW.z(-this.bOI, -this.h * var3 - this.bOJ, 0.0);
      } else {
         db.iW.y(var1, -var3, 1.0);
         db.iW.s(-this.bOI, -this.h - this.bOJ, 0.0F);
      }

      db.iW.de(1028);
   }

   public void aWE() {
      db.iW.de(1029);
      net.badlion.clientcommon.util.aF.cGg = false;
      db.jm.dl(true);
      db.iW.aet();
   }

   public void render() {
      db.iW.cw(this.bOE.cd(0).getId());
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aW(1, 0);
      db.iY.c(this.bOI, this.bOJ, 0.0F, 0.0F, this.w, this.h, this.w, this.h);
   }

   public void delete() {
      db.jm.c(this.bOE);
      this.bOE.Qd();
   }

   private double getScaleX() {
      return net.badlion.clientcommon.util.cb.bCS() * this.bOF.aWC().bOa;
   }

   private double getScaleY() {
      return net.badlion.clientcommon.util.cb.bCS() * this.bOF.aWC().bOb;
   }
}
