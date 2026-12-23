package net.badlion.a;
import mc.*;

import java.util.List;

public abstract class aEr {
   protected long ckq = System.currentTimeMillis();

   protected boolean a(List<aCU> var1, aCU var2) {
      for (aCU var4 : var1) {
         if (var4.bru() == var2.bru() && var4.brv() == var2.brv()) {
            return true;
         }
      }

      return false;
   }

   public boolean a(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4, aCU var5) {
      this.a(var3);
      return this.a(var1, var2, var3, var4);
   }

   public boolean b(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4, aCU var5) {
      return this.b(var1, var2, var3, var4);
   }

   protected void a(net.badlion.clientcommon.util.aV var1) {
      if (var1.isThirdPerson()) {
         this.bvH();
      } else if (var1.isFirstPerson()) {
         this.bvI();
      } else if (var1 == net.badlion.clientcommon.util.aV.NONE) {
         this.bvJ();
      } else if (var1 == net.badlion.clientcommon.util.aV.GUI) {
         this.bvC();
      } else if (var1 == net.badlion.clientcommon.util.aV.PREVIEW) {
         this.bvK();
      }
   }

   protected void bvH() {
   }

   protected void bvI() {
   }

   protected void bvJ() {
   }

   protected void bvC() {
   }

   protected void bvK() {
   }

   public boolean a(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4) {
      return false;
   }

   public boolean b(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4) {
      return false;
   }

   public String getName() {
      return "unknown_renderer";
   }

   public boolean bvD() {
      return true;
   }

   public void bvL() {
      this.ckq = System.currentTimeMillis();
   }

   public void bvM() {
   }
}
