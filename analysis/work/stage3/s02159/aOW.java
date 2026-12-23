package net.badlion.a;
import mc.*;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.Bidi;
import java.io.IOException;
import java.util.List;

public class aOW implements Vt {
   public static aCN cUI = null;
   private final avn cUJ;
   private int cUK = -1;
   private boolean cIQ = false;

   public aOW(avn var1) {
      this.cUJ = var1;
   }

   @Override
   public int abU() {
      return this.cUJ.a;
   }

   @Override
   public int cq(String var1) {
      return this.cUJ.a(var1);
   }

   @Override
   public int g(Xl var1) {
      return net.badlion.clientcommon.util.Z.E(var1);
   }

   @Override
   public int h(char var1) {
      return this.cUJ.a(var1);
   }

   @Override
   public List<String> l(String var1, int var2) {
      return this.cUJ.c(var1, var2);
   }

   @Override
   public int c(String var1, float var2, float var3, int var4, boolean var5) {
      return this.cUJ.a(var1, var2, var3, var4, var5);
   }

   @Override
   public int a(Xl var1, float var2, float var3, int var4, boolean var5) {
      return this.cUJ.a(net.badlion.clientcommon.util.Z.F(var1), var2, var3, var4, var5);
   }

   @Override
   public int a(String var1, float var2, float var3, int var4, boolean var5, int var6) {
      this.c(var1, var2, var3, var4 & 16777215 | 536870912, var5);
      db.iW.adY();
      db.iW.dM(true);
      this.c(var1, var2, var3, var4, var5);
      return 0;
   }

   @Override
   public int a(Xl var1, float var2, float var3, int var4, boolean var5, int var6) {
      return this.a(net.badlion.clientcommon.util.Z.F(var1), var2, var3, var4, var5, var6);
   }

   @Override
   public int a(Xl var1, int var2, int var3, int var4) {
      return this.cUJ.a(net.badlion.clientcommon.util.Z.F(var1), var2, var3, var4);
   }

   @Override
   public int a(String var1, int var2, int var3, aCN var4, boolean var5, boolean var6) {
      if (var4.bqU() != aCN.a.CHROMA && var4.bqU() != aCN.a.GRADIENT) {
         int var8 = net.badlion.clientcommon.util.W.c(var4.Ay());
         if (var4.Ay().getAlpha() < 4) {
            var8 = net.badlion.clientcommon.util.V.ARGB.replaceAlpha(var8, 4);
         }

         return this.cUJ.a(var1, var2, var3, var8, var5);
      } else {
         cUI = var4;
         int var7 = this.cUJ.a(var1, var2, var3, -1, var5);
         cUI = null;
         return var7;
      }
   }

   @Override
   public int a(String var1, int var2, int var3, aCN var4, float var5, boolean var6) {
      if (var4 == null || !var4.isEnabled()) {
         var4 = new aCN(-1);
      }

      return this.a(var1, var2, var3, var4, var6, false);
   }

   @Override
   public int a(Xl var1, int var2, int var3, aCN var4, float var5) {
      if (var1 == null) {
         return 0;
      } else {
         if (var4 == null || !var4.isEnabled()) {
            var4 = new aCN(-1);
         }

         return this.cUJ.a(net.badlion.clientcommon.util.Z.F(var1), (float)var2, (float)var3, net.badlion.clientcommon.util.W.c(var4.Ay()));
      }
   }

   @Override
   public int a(Xl var1, int var2, int var3, aCN var4, boolean var5) {
      if (var1 == null) {
         return 0;
      } else {
         if (var4 == null || !var4.isEnabled()) {
            var4 = new aCN(-1);
         }

         boolean var7 = var4.bqU() == aCN.a.CHROMA || var4.bqU() == aCN.a.GRADIENT;
         if (var7) {
            cUI = var4;
         }

         int var6;
         if (var5) {
            var6 = this.cUJ.a(net.badlion.clientcommon.util.Z.F(var1), (float)var2, (float)var3, net.badlion.clientcommon.util.W.c(var4.Ay()));
         } else {
            var6 = this.cUJ.a(net.badlion.clientcommon.util.Z.F(var1), var2, var3, net.badlion.clientcommon.util.W.c(var4.Ay()));
         }

         if (var7) {
            cUI = null;
         }

         return var6;
      }
   }

   @Override
   public int a(Xl var1, int var2, int var3, int var4, boolean var5) {
      if (var1 == null) {
         return 0;
      } else {
         return var5
            ? this.cUJ.a(net.badlion.clientcommon.util.Z.F(var1), (float)var2, (float)var3, var4)
            : this.cUJ.a(net.badlion.clientcommon.util.Z.F(var1), var2, var3, var4);
      }
   }

   @Override
   public void b(String var1, int var2, int var3, int var4) {
   }

   @Override
   public float abV() {
      return this.cUJ.i;
   }

   @Override
   public float abW() {
      return this.cUJ.j;
   }

   @Override
   public byte[] abX() {
      return this.cUJ.e;
   }

   @Override
   public void cU(int var1) {
      this.cUJ.b(var1);
   }

   @Override
   public void abY() {
      ave.A().P().a(this.cUJ.g);
   }

   @Override
   public void abZ() {
      if (this.cUK == -1) {
         net.badlion.clientcommon.util.aT var1;
         try {
            var1 = ave.A().getMcDefaultResourcePack().getImageDataIfExists(new jy("textures/font/ascii.png"));
         } catch (IOException var3) {
            var3.printStackTrace();
            this.abY();
            return;
         }

         this.cUK = bml.a();
         bml.uploadTextureImageAllocate(this.cUK, var1.bBL(), var1.getWidth(), var1.getHeight(), false, false);
      }

      bfl.i(this.cUK);
   }

   @Override
   public float aca() {
      return this.cUJ.offsetBold;
   }

   @Override
   public float acb() {
      avn var1 = this.cUJ;
      return var1.a() ? 1.0F : var1.offsetBold;
   }

   @Override
   public void dD(boolean var1) {
      this.cUJ.rendering3D = var1;
   }

   @Override
   public int dE(boolean var1) {
      return 0;
   }

   @Override
   public boolean acc() {
      return true;
   }

   @Override
   public boolean acd() {
      return true;
   }

   @Override
   public void dF(boolean var1) {
      this.cIQ = var1;
   }

   @Override
   public boolean ace() {
      return this.cIQ;
   }

   @Override
   public boolean acf() {
      return this.cUJ.b();
   }

   @Override
   public String dZ(String var1) {
      try {
         String var2 = new ArabicShaping(8).shape(var1);
         Bidi var3 = new Bidi(var2, 127);
         var3.setReorderingMode(0);
         return var3.writeReordered(2);
      } catch (Exception var4) {
         var4.printStackTrace();
         return var1;
      }
   }

   public avn bJk() {
      return this.cUJ;
   }
}
