package net.badlion.a;
import mc.*;

import java.util.List;

@aNJ
public class aOh {
   private final List<String> particles;
   private final boolean hasGlow;
   private final boolean moveDown;
   private final int maxAge;
   private final float spawnRate;
   private final aOj moveType;
   private final boolean colorFromSetting;
   private final List<aOi> colors;
   private final List<aOk> minecraftParticles;

   public aOh(List<String> var1, boolean var2, boolean var3, int var4, float var5, aOj var6, boolean var7, List<aOi> var8, List<aOk> var9) {
      this.particles = var1;
      this.hasGlow = var2;
      this.moveDown = var3;
      this.maxAge = var4;
      this.spawnRate = var5;
      this.moveType = var6;
      this.colorFromSetting = var7;
      this.colors = var8;
      this.minecraftParticles = var9;
   }

   public aOj bIS() {
      return this.moveType == null ? aOj.NORMAL : this.moveType;
   }

   public boolean bIT() {
      return this.minecraftParticles != null && !this.minecraftParticles.isEmpty();
   }

   public List<String> bIU() {
      return this.particles;
   }

   public boolean bIV() {
      return this.hasGlow;
   }

   public boolean bIW() {
      return this.moveDown;
   }

   public int bIX() {
      return this.maxAge;
   }

   public float bIY() {
      return this.spawnRate;
   }

   public boolean bIZ() {
      return this.colorFromSetting;
   }

   public List<aOi> bJa() {
      return this.colors;
   }

   public List<aOk> bJb() {
      return this.minecraftParticles;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aOh)) {
         return false;
      } else {
         aOh var2 = (aOh)var1;
         if (!var2.G(this)) {
            return false;
         } else if (this.bIV() != var2.bIV()) {
            return false;
         } else if (this.bIW() != var2.bIW()) {
            return false;
         } else if (this.bIX() != var2.bIX()) {
            return false;
         } else if (Float.compare(this.bIY(), var2.bIY()) != 0) {
            return false;
         } else if (this.bIZ() != var2.bIZ()) {
            return false;
         } else {
            List var3 = this.bIU();
            List var4 = var2.bIU();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               aOj var5 = this.bIS();
               aOj var6 = var2.bIS();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  List var7 = this.bJa();
                  List var8 = var2.bJa();
                  if (var7 == null ? var8 == null : var7.equals(var8)) {
                     List var9 = this.bJb();
                     List var10 = var2.bJb();
                     return var9 == null ? var10 == null : var9.equals(var10);
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aOh;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + (this.bIV() ? 79 : 97);
      var2 = var2 * 59 + (this.bIW() ? 79 : 97);
      var2 = var2 * 59 + this.bIX();
      var2 = var2 * 59 + Float.floatToIntBits(this.bIY());
      var2 = var2 * 59 + (this.bIZ() ? 79 : 97);
      List var3 = this.bIU();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      aOj var4 = this.bIS();
      var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      List var5 = this.bJa();
      var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
      List var6 = this.bJb();
      return var2 * 59 + (var6 == null ? 43 : var6.hashCode());
   }

   @Override
   public String toString() {
      return "CloakParticleData(particles="
         + this.bIU()
         + ", hasGlow="
         + this.bIV()
         + ", moveDown="
         + this.bIW()
         + ", maxAge="
         + this.bIX()
         + ", spawnRate="
         + this.bIY()
         + ", moveType="
         + this.bIS()
         + ", colorFromSetting="
         + this.bIZ()
         + ", colors="
         + this.bJa()
         + ", minecraftParticles="
         + this.bJb()
         + ")";
   }
}
