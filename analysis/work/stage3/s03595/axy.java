package net.badlion.a;
import mc.*;

import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class axy {
   private static final Logger LOGGER = LogManager.getLogger(axy.class);
   private int cmC = 0;
   private Random random = new Random();

   public void gJ(boolean var1) {
      axB var2 = new axB();
      var2.type = "shuffle";
      var2.cmz = var1;
      this.a(var2, LC.cW("change shuffle"));
   }

   public void blz() {
      axB var1 = new axB();
      var1.type = "previous";
      this.a(var1, LC.cW("go to previous song"));
   }

   public void next() {
      axB var1 = new axB();
      var1.type = "skip";
      this.a(var1, LC.cW("skip to next song"));
   }

   public void gK(boolean var1) {
      if (var1) {
         axB var2 = new axB();
         var2.type = "start_music";
         this.a(var2, LC.cW("unpause"));
      } else {
         axB var3 = new axB();
         var3.type = "stop_music";
         this.a(var3, LC.cW("pause"));
      }
   }

   public void kX(String var1) {
      axB var2 = new axB();
      var2.type = "repeat";
      var2.cmy = var1;
      this.a(var2, LC.cW("change repeat status"));
   }

   public void ht(int var1) {
      axB var2 = new axB();
      var2.type = "volume";
      var2.volume = var1;
      this.a(var2, LC.cW("change volume"));
   }

   public void seek(int var1) {
      axB var2 = new axB();
      var2.type = "seek";
      var2.cmG = var1;
      this.a(var2, LC.cW("seek"));
   }

   public void blA() {
      this.cmC = this.random.nextInt(10000);
      db.jp.l(new axz(this));
   }

   private void a(axB var1, String var2) {
      this.cmC = this.random.nextInt(10000);
      var1.cmH = this.cmC;
      db.jp.l(new axA(this, var1, var2));
   }

   private void kY(String var1) {
      db.getInstance().fJ().a(new aHI().lM(LC.b("Spotify Error")).lN(var1).a(aHH.a.ERROR).byS());
   }

   public int blB() {
      return this.cmC;
   }
}
