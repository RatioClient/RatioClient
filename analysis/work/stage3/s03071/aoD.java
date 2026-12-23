package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class aoD {
   @aBP
   private Map<String, Double> skillExpByName = new HashMap<>();

   public double it(String var1) {
      return this.skillExpByName.get(var1.toLowerCase(Locale.ROOT));
   }

   public void b(String var1, double var2) {
      this.skillExpByName.put(var1, var2);
   }

   public double aRE() {
      return this.skillExpByName.get("runecrafting") == null ? 0.0 : this.skillExpByName.get("runecrafting");
   }

   public void T(double var1) {
      this.skillExpByName.put("runecrafting", var1);
   }

   public double aRF() {
      return this.skillExpByName.get("combat") == null ? 0.0 : this.skillExpByName.get("combat");
   }

   public void U(double var1) {
      this.skillExpByName.put("combat", var1);
   }

   public double aRG() {
      return this.skillExpByName.get("mining") == null ? 0.0 : this.skillExpByName.get("mining");
   }

   public void V(double var1) {
      this.skillExpByName.put("mining", var1);
   }

   public double aRH() {
      return this.skillExpByName.get("alchemy") == null ? 0.0 : this.skillExpByName.get("alchemy");
   }

   public void W(double var1) {
      this.skillExpByName.put("alchemy", var1);
   }

   public double aRI() {
      return this.skillExpByName.get("farming") == null ? 0.0 : this.skillExpByName.get("farming");
   }

   public void X(double var1) {
      this.skillExpByName.put("farming", var1);
   }

   public double aRJ() {
      return this.skillExpByName.get("taming") == null ? 0.0 : this.skillExpByName.get("taming");
   }

   public void Y(double var1) {
      this.skillExpByName.put("taming", var1);
   }

   public double aRK() {
      return this.skillExpByName.get("enchanting") == null ? 0.0 : this.skillExpByName.get("enchanting");
   }

   public void Z(double var1) {
      this.skillExpByName.put("enchanting", var1);
   }

   public double aRL() {
      return this.skillExpByName.get("fishing") == null ? 0.0 : this.skillExpByName.get("fishing");
   }

   public void aa(double var1) {
      this.skillExpByName.put("fishing", var1);
   }

   public double aRM() {
      return this.skillExpByName.get("foraging") == null ? 0.0 : this.skillExpByName.get("foraging");
   }

   public void ab(double var1) {
      this.skillExpByName.put("foraging", var1);
   }

   public double aRN() {
      return this.skillExpByName.get("carpentry") == null ? 0.0 : this.skillExpByName.get("carpentry");
   }

   public void ac(double var1) {
      this.skillExpByName.put("carpentry", var1);
   }
}
