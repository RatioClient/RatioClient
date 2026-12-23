package net.badlion.a;
import mc.*;

import java.util.List;

public interface Vt {
   int abU();

   int cq(String var1);

   int g(Xl var1);

   int h(char var1);

   default float a(char var1, Xu var2) {
      return this.h(var1);
   }

   List<String> l(String var1, int var2);

   int c(String var1, float var2, float var3, int var4, boolean var5);

   default int a(String var1, float var2, float var3, int var4, boolean var5, int var6, boolean var7) {
      return this.c(var1, var2, var3, var4, var5);
   }

   int a(String var1, int var2, int var3, aCN var4, boolean var5, boolean var6);

   int a(Xl var1, float var2, float var3, int var4, boolean var5);

   int a(String var1, float var2, float var3, int var4, boolean var5, int var6);

   int a(Xl var1, float var2, float var3, int var4, boolean var5, int var6);

   int a(Xl var1, int var2, int var3, int var4);

   default int a(String var1, int var2, int var3, aCN var4, boolean var5) {
      return this.a(var1, var2, var3, var4, var5, false);
   }

   default int a(Xl var1, float var2, float var3, int var4, boolean var5, int var6, boolean var7) {
      return this.a(var1, var2, var3, var4, var5);
   }

   int a(String var1, int var2, int var3, aCN var4, float var5, boolean var6);

   int a(Xl var1, int var2, int var3, aCN var4, float var5);

   void b(String var1, int var2, int var3, int var4);

   int a(Xl var1, int var2, int var3, aCN var4, boolean var5);

   int a(Xl var1, int var2, int var3, int var4, boolean var5);

   float abV();

   float abW();

   byte[] abX();

   void cU(int var1);

   void abY();

   void abZ();

   float aca();

   float acb();

   void dD(boolean var1);

   int dE(boolean var1);

   boolean acc();

   boolean acd();

   void dF(boolean var1);

   boolean ace();

   boolean acf();

   String dZ(String var1);

   default int h(Xl var1) {
      return this.abU();
   }
}
