package net.badlion.clientcommon.util;
import mc.*;

import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;
import net.badlion.a.VJ;
import net.badlion.a.aBS;
import net.badlion.a.db;

public class bI implements Runnable {
   private bJ cIu;
   private String currentConnection;
   private Deque<Integer> cer = new ConcurrentLinkedDeque<>();
   private volatile boolean cIv;

   public bI(boolean var1) {
      if (db.getInstance().fr() == aBS.v1_7) {
         this.cIv = false;
      } else {
         this.cIv = var1;
      }
   }

   public int bgo() {
      if (this.cIu == null) {
         this.cer.addLast(0);
      }

      return this.cer.getLast();
   }

   @Override
   public void run() {
      try {
         if (!this.cIv && this.currentConnection != null) {
            this.cIu = new bJ(this.currentConnection);
            this.currentConnection = null;
         }

         while (this.cer.size() >= 24) {
            this.cer.removeLast();
         }

         VJ var1 = db.getInstance().getWrapper().getActiveModProfile().getShowPing().bgn();
         boolean var2 = db.minecraft.Vy().equals("Not Connected");
         if (this.cIv && var1 != null && !var2) {
            var1.dJ(true);
            db.jf.c(var1);
            var1.dJ(false);
         } else if (this.cIu != null) {
            this.cer.addFirst(Integer.parseInt(String.valueOf(this.cIu.bCH())));
         }

         if (var2 && var1 != null) {
            db.getInstance().getWrapper().getActiveModProfile().getShowPing().d(null);
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public void reset() {
      this.cer.clear();
   }

   public void a(bJ var1) {
      this.cIu = var1;
   }

   public bJ bCE() {
      return this.cIu;
   }

   public void hC(boolean var1) {
      if (db.getInstance().fr() == aBS.v1_7) {
         this.cIv = false;
      } else {
         this.cIv = var1;
      }
   }

   public void setCurrentConnection(String var1) {
      this.currentConnection = var1;
   }

   public String getCurrentConnection() {
      return this.currentConnection;
   }

   public Deque<Integer> bCF() {
      return this.cer;
   }
}
