package net.badlion.a;
import mc.*;

public class axv {
   private net.badlion.a.axr music;
   private long cms;
   private long cmt;
   private long cmu;
   private boolean cmv;
   private boolean cmw;

   public axv(net.badlion.a.axr var1) {
      this.music = var1;
   }

   public void update() {
      this.blw();
      this.blx();
      this.bly();
   }

   private void blw() {
      if (!this.cmw) {
         this.cmw = true;
         db.jp.l(new axw(this));
      }
   }

   private void blx() {
      if (this.cmu + 500L < System.currentTimeMillis()) {
         net.badlion.a.axu var1 = this.music.blq();
         if (var1.name == null) {
            return;
         }

         if (!var1.cmr) {
            this.cmu = System.currentTimeMillis();
            return;
         }

         long var2 = System.currentTimeMillis() - this.cmu;
         if (var1.cmq + var2 > var1.cmp) {
            var1.cmq = var1.cmp;
         } else {
            var1.cmq += var2;
         }

         this.cmu = System.currentTimeMillis();
      }
   }

   private void bly() {
      if (this.cmv || this.cms + 60000L < System.currentTimeMillis()) {
         this.cmv = false;
         this.cms = System.currentTimeMillis();
         this.music.blr().blA();
      }
   }
}
