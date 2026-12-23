package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class GE extends Ab<GE> {
   private final List<Gy> buttons = new ArrayList<>();
   private final boolean aiq;
   private final int air;
   private int ais = 1;
   private int ait = 1;
   private net.badlion.clientcommon.util.cx<Integer> aiu;

   public GE(int var1) {
      this(true, var1);
   }

   public GE(boolean var1, int var2) {
      this.aiq = var1;
      this.air = var2;
      this.bT("page-navigation")
         .d(new zu[]{new GB(GB.a.BACKWARDS).k(new GI(this)).o(new GH(this))})
         .l(this.bp(var2))
         .d(new zu[]{new GB(GB.a.FORWARDS).k(new GG(this)).o(new GF(this))});
   }

   private List<Gy> bp(int var1) {
      for (int var2 = 1; var2 <= var1; var2++) {
         this.buttons.add(new Gy(var2).G(new GJ(this)).cq(var2 == this.ais).cr(var2 > this.ait));
      }

      return this.buttons;
   }

   public void bq(int var1) {
      var1 = XG.O(var1, 1, this.ait);
      this.ais = var1;
      int var2 = (int)Math.floor(this.air / 2.0F);
      boolean var4 = this.aiq && this.air >= 5;
      boolean var5 = this.aiq && this.air >= 5;
      int var3;
      if (var1 <= var2 + 1) {
         var3 = 1;
         var4 = false;
      } else if (var1 + this.air - var2 > this.ait) {
         var3 = this.ait - this.air + 1;
         var5 = false;
      } else {
         var3 = var1 - var2;
      }

      int var6 = 1;

      for (Gy var8 : this.buttons) {
         int var9 = var3;
         if (var4) {
            if (var6 == 2) {
               var9 = -1;
            } else if (var6 == 1) {
               var9 = 1;
            }
         }

         if (var5) {
            if (var6 == this.air - 1) {
               var9 = -1;
            } else if (var6 == this.air) {
               var9 = this.ait;
            }
         }

         var8.bo(var9).cq(var9 == var1).cr(var9 > this.ait);
         var3++;
         var6++;
      }

      if (this.aiu != null) {
         this.aiu.update(var1);
      }
   }

   public GE br(int var1) {
      this.ait = var1;
      this.bq(this.ais);
      return this;
   }

   public GE H(net.badlion.clientcommon.util.cx<Integer> var1) {
      this.aiu = var1;
      return this;
   }

   public int Fk() {
      return this.ais;
   }

   public int Fl() {
      return this.ait;
   }
}
