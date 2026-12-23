package net.badlion.a;
import mc.*;

import mc.tv.twitch.chat.ChatUserInfo;

public class aPf implements Vz {
   @Override
   public Wr a(Wt var1, String var2, String var3, int var4) {
      return new aPS(new awy(new aPg(this, var1), var2, var3, var4));
   }

   @Override
   public Wr l(Wr var1) {
      axu var2;
      if (var1 instanceof aPS) {
         var2 = ((aPS)var1).bJw();
      } else {
         var2 = (axu)var1;
      }

      return new aPS(new axl(var2, ave.A().t, ave.A().S()));
   }

   @Override
   public Wr m(Wr var1) {
      axu var2;
      if (var1 instanceof aPS) {
         var2 = ((aPS)var1).bJw();
      } else {
         var2 = (axu)var1;
      }

      return new aPS(new axn(var2, ave.A().t));
   }

   @Override
   public Wr n(Wr var1) {
      return new aPS(new azh(((aPS)var1).bJw()));
   }

   @Override
   public Wr a(Wr var1, String var2, boolean var3) {
      axu var4;
      if (var1 instanceof aPS) {
         var4 = ((aPS)var1).bJw();
      } else {
         var4 = (axu)var1;
      }

      return new aPS(new awz(var4, ave.A(), new bde("", var2, false)));
   }

   @Override
   public Wr o(Wr var1) {
      axu var2;
      if (var1 instanceof aPS) {
         var2 = ((aPS)var1).bJw();
      } else {
         var2 = (axu)var1;
      }

      return new aPS(new axv(var2));
   }

   @Override
   public Wr a(Wt var1, String var2, int var3, boolean var4) {
      return new aPS(new aww(new aPh(this, var1), var2, var3, var4));
   }

   @Override
   public Wr a(UV var1) {
      ChatUserInfo var2 = ave.A().Y().e(var1.getValue());
      return var2 != null ? new aPS(new bab(ave.A().Y(), var2)) : null;
   }

   @Override
   public Wr acK() {
      return new aPS(new aya());
   }

   @Override
   public Wr acL() {
      return new aPS(new axp());
   }

   @Override
   public Ws acM() {
      return new aPT();
   }

   @Override
   public Ws u(Class<? extends yM> var1) {
      return new aPT(var1);
   }
}
