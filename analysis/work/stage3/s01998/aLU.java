package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.joml.Vector3d;
import org.joml.Vector3i;

public class aLU {
   private final Vector3d cPI = new Vector3d();
   private final List<Vector3i> cPJ = new ArrayList<>(8);
   private final List<Vector3i> cPK = new ArrayList<>(8);
   private boolean cPL = true;
   private boolean cPM = false;
   private final UI qw;
   private int cPN;

   public aLU(UI var1, int var2) {
      this.qw = var1;
      this.jc(var2);
   }

   public void update(boolean var1) {
      if (!this.isDead()) {
         double var2 = this.qw.lO() - 0.5;
         double var4 = this.qw.lP() - 0.5;
         double var6 = this.qw.lQ() - 0.5;
         double var8 = var1 ? 0.125 : 0.25;
         if (Math.abs(var2 - this.cPI.x()) >= var8 || Math.abs(var4 - this.cPI.y()) >= var8 || Math.abs(var6 - this.cPI.z()) >= var8) {
            this.cPI.set(var2, var4, var6);
            this.cPL = true;
            this.cPK.clear();
            this.cPK.addAll(this.cPJ);
            this.cPJ.clear();
            int var10 = ((int)var2 & 15) > 7 ? 1 : -1;
            int var11 = ((int)var4 & 15) > 7 ? 1 : -1;
            int var12 = ((int)var6 & 15) > 7 ? 1 : -1;
            int var13 = (int)var2 >> 4;
            int var14 = (int)var4 >> 4;
            int var15 = (int)var6 >> 4;

            for (int var16 = 0; var16 < 2; var16++) {
               for (int var17 = 0; var17 < 2; var17++) {
                  for (int var18 = 0; var18 < 2; var18++) {
                     this.cPJ.add(new Vector3i(var13 + var10 * var16, var14 + var11 * var17, var15 + var12 * var18));
                  }
               }
            }
         }

         if (this.qw.isDead()) {
            this.kill();
         }
      }
   }

   public boolean bGc() {
      boolean var1 = this.cPL;
      this.cPL = false;
      return var1;
   }

   public void kill() {
      this.cPM = true;
      this.forceUpdate();
   }

   public boolean isDead() {
      return this.cPM;
   }

   public List<Vector3i> bGd() {
      return this.cPJ;
   }

   public List<Vector3i> bGe() {
      return this.cPK;
   }

   public int bGf() {
      return this.isDead() ? 0 : this.cPN;
   }

   public void forceUpdate() {
      this.cPL = true;
   }

   public boolean jc(int var1) {
      int var2 = this.cPN;
      this.cPN = Math.min(15, var1);
      return var2 != this.cPN;
   }

   public Vector3d bGg() {
      return this.cPI;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         aLU var2 = (aLU)var1;
         return Objects.equals(this.qw, var2.qw);
      }
   }

   @Override
   public int hashCode() {
      return this.qw.hashCode();
   }
}
