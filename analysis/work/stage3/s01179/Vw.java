package net.badlion.a;
import mc.*;

import java.util.List;
import net.badlion.clientcommon.util.Pair;

public interface Vw {
   double acs();

   double act();

   double acu();

   @aBP
   float getPlayerViewY();

   @aBP
   float getPlayerViewX();

   float acv();

   float acw();

   float acx();

   float acy();

   void dG(boolean var1);

   Wa acz();

   double g(UI var1);

   boolean h(UI var1);

   boolean a(Xi var1);

   boolean c(float var1, float var2, float var3, float var4, float var5, float var6);

   boolean d(float var1, float var2, float var3, float var4, float var5, float var6);

   int i(UI var1);

   List<Pair<Xk, Integer>> acA();

   double acB();
}
