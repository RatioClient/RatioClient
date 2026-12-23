package net.badlion.a;
import mc.*;

import java.util.LinkedList;
import java.util.List;
import org.lwjgl.opengl.GL11;

public class aPz implements VU {
   private bfk cVF;

   public aPz(bfk var1) {
      this.cVF = var1;
   }

   @Override
   public void adH() {
      this.cVF.b();
   }

   @Override
   public int getShaderIndex() {
      return this.cVF.ac;
   }

   @Override
   public void setShaderIndex(int var1) {
      this.cVF.ac = var1;
   }

   @Override
   public void loadShader(WJ var1) {
      this.cVF.a(((aQl)var1).getResourceLocation());
   }

   @Override
   public List<WL> adI() {
      LinkedList var1 = new LinkedList();
      if (this.cVF.f() == null) {
         return var1;
      } else {
         for (bls var3 : this.cVF.f().getListShaders()) {
            var1.add(new aQn(var3));
         }

         return var1;
      }
   }

   @Override
   public void adJ() {
      this.cVF.j();
   }

   @Override
   public void ch(float var1) {
      this.cVF.a(var1, System.nanoTime());
   }

   @Override
   public void adK() {
      GL11.glClearColor(this.cVF.Q, this.cVF.R, this.cVF.S, 0.0F);
   }

   @Override
   public void adL() {
      this.cVF.J = true;
   }

   @Override
   public void dK(boolean var1) {
      if (var1) {
         this.cVF.i();
      } else {
         this.cVF.h();
      }
   }

   @Override
   public boolean adM() {
      return this.cVF.lightmap;
   }
}
