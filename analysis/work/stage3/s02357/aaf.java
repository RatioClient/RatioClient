package net.badlion.a;
import mc.*;

public class aaf implements ZT<WY> {
   public WY g(Object[] var1) {
      if (var1.length == 0) {
         return WY.WHITE;
      } else {
         return !(var1[0] instanceof net.badlion.clientcommon.mods.render.I.e)
            ? WY.WHITE
            : WY.valueOf(((net.badlion.clientcommon.mods.render.I.e)var1[0]).name());
      }
   }
}
