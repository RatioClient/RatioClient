package net.badlion.a;
import mc.*;

public class yx {
   public static final int Td = 149;
   public static final int Te = 210;
   public static final int Tf = 33;
   public static final int Tg = 52;
   public static final int Th = 26;
   public static final int Ti = 39;
   public static final int Tj = 12;
   public static final int Tk = 4;
   public static final aCN Tl = new aCN(-14826497);
   public static final aCN Tm = new aCN(-11944737);
   public static final aCN Tn = new aCN(-2342848);
   public static final aCN To = new aCN(-39065);
   public static final aCN Tp = new aCN(-8355712);
   public static final Jj Tq = new Jj(aCN.csq, new aCN(-1437248171), Jj.a.DEFAULT, new Jg(false));
   public static final Jn Tr = new Jn(aCN.afV, Tp, Tl, Tm, aCN.csq, Tl, aCN.csq, aCN.csq);
   public static final int Ts = 54;

   public static AC<?> a(gN var0, boolean var1, At.a var2) {
      return a(var0, var1, 23, 32, var2);
   }

   public static AC<?> a(gN var0, boolean var1, int var2, int var3, At.a var4) {
      AC var5 = ((AC)((AC)((AC)((AC)new AC(var0).bT("voice-rounded-element-style")).f(var4)).oc()).p(39.0F, 39.0F)).S(var2, var3);
      if (var1) {
         var5.P(12.0F);
      } else {
         var5.R(12.0F);
      }

      return (AC<?>)var5.nx();
   }

   public static Ay<?> a(String var0, int var1, At.a var2) {
      AO var3 = (AO)((AO)((AO)((AO)((AO)((AO)new AO(var0).a(new Ji(4.0F))).a(new Jg(2.0F, Tp))).a(aCN.csq)).p(var1, 33.0F)).b(Ks.a.CENTER)).f(var2);
      var3.Ce().a(new Jm(aCN.afV, MT.ROBOTO_REGULAR, 16));
      var3.Ce().O(6.0F);
      return (Ay<?>)var3.nx();
   }

   public static zu<?>[] f(Runnable var0) {
      net.badlion.a.aza var1 = net.badlion.a.aza.bnA();
      return new zu[]{a(var1.bnh() ? gP.wg : gP.wf, false, () -> {
         var1.bnj();
         var0.run();
      }).y(new II(LC.b("Toggle Mute"))), a(var1.bni() ? gP.wi : gP.wh, false, () -> {
         var1.bnk();
         var0.run();
      }).y(new II(LC.b("Toggle Deafen")))};
   }
}
