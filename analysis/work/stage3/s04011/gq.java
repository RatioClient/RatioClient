package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class gq {
   private f box;
   private double sc;
   private double sd;
   private List<f> se = new ArrayList<>();
   private Map<gD.a, net.badlion.clientcommon.util.cv<gC, gD.a, Double>> sf = new HashMap<>();

   gq(f var1, double var2, double var4) {
      this.box = var1;
      this.sc = var2;
      this.sd = var4;
   }

   public f mz() {
      return this.box;
   }

   public double mA() {
      return this.sc;
   }

   public double mB() {
      return this.sd;
   }

   protected void q(int var1, int var2) {
      this.sc = -(var1 - this.box.getX());
      this.sd = -(var2 - this.box.getY());
   }

   public void e(Map<gD.a, net.badlion.clientcommon.util.cv<gC, gD.a, Double>> var1) {
      this.sf = var1;
   }

   public Map<gD.a, net.badlion.clientcommon.util.cv<gC, gD.a, Double>> mC() {
      return this.sf;
   }

   public void c(f var1) {
      this.se.add(var1);
   }

   public List<f> mD() {
      return this.se;
   }

   @Override
   public int hashCode() {
      return this.box.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return var1.equals(this.box) || super.equals(var1);
   }
}
