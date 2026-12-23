package net.badlion.a;
import mc.*;

public class anq implements aQS {
   @Override
   public double getPrice(String var1) {
      net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var2 = ais.bhx.aGk().get(var1);
      return var2 == null ? 0.0 : var2.lowestBin;
   }
}
