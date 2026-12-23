package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;

public class bO extends bN {
   @Override
   public void a(adf var1) {
      if (this.b) {
         for (bht var3 : this.a) {
            bhs var4 = (bhs)var3;
            bfl.E();
            this.a(var3);
            GL11.glCallList(var4.a(var1, var4.g()));
            bfl.F();
         }

         bfl.G();
         this.a.clear();
      }
   }

   @Override
   public void ee() {
      if (this.b) {
         for (bS var2 : this.gD) {
            bT var3 = (bT)var2;
            bfl.E();
            this.a(var2);
            GL11.glCallList(var3.a(adf.d, var3.g()));
            bfl.F();
         }
      }

      bfl.G();
      this.gD.clear();
   }
}
