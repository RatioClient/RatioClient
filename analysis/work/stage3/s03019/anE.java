package net.badlion.a;
import mc.*;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class anE implements Iterator<anF> {
   private final Deque<anF> bBt = new ArrayDeque<>();
   private final int bBu;
   private final int bBv;
   private int x;
   private int z;
   private int bBw;
   private int bBx;
   private int bBy;
   private int bBz;
   private int bBA;
   private boolean bBB;

   public anE() {
      UP var1 = db.minecraft.UP();
      this.bBu = (int)var1.lO();
      this.bBv = (int)var1.lQ();
      this.x = -8;
      this.z = -8;
      XH var2 = new XH(this.bBu + this.x * 16, 0, this.bBv + this.z * 15);
      Yg var3 = db.minecraft.kA().m(var2);
      this.bBw = var3.anq().anu();
      this.bBx = var3.anq().anv();
      this.bBy = var3.anq().anv();
      this.bBz = var3.anq().anw();
      this.bBA = var3.anq().anx();
   }

   @Override
   public boolean hasNext() {
      if (!this.bBt.isEmpty()) {
         return true;
      } else {
         if (!this.bBB) {
            this.aQc();
         }

         return !this.bBt.isEmpty();
      }
   }

   public anF aQb() {
      return !this.hasNext() ? null : this.bBt.pollLast();
   }

   private void aQc() {
      this.bBx++;
      if (this.bBx <= this.bBA) {
         this.aQd();
      } else {
         this.bBx = this.bBy;
         this.bBw++;
         if (this.bBw <= this.bBz) {
            this.aQd();
         } else {
            Yg var1;
            do {
               this.z++;
               if (this.z > 8) {
                  this.z = -8;
                  this.x++;
                  if (this.x > 8) {
                     this.bBB = true;
                     return;
                  }
               }

               XH var2 = new XH(this.bBu + this.x * 16, 0, this.bBv + this.z * 15);
               var1 = db.minecraft.kA().m(var2);
            } while (!var1.isLoaded());

            this.bBw = var1.anq().anu();
            this.bBx = var1.anq().anv();
            this.bBy = var1.anq().anv();
            this.bBz = var1.anq().anw();
            this.bBA = var1.anq().anx();
         }
      }
   }

   private void aQd() {
      XH var1 = new XH(0, 0, 0);
      this.bBt.clear();

      for (int var2 = 0; var2 <= 255; var2++) {
         var1.Q(this.bBw, var2, this.bBx);
         XX var3 = db.minecraft.kA().k(var1);
         if (var3.akK()) {
            this.bBt.add(new anF(this.bBw, var2, this.bBx));
         }
      }
   }
}
