package net.badlion.client.mods.misc;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Xl;
import net.badlion.a.aQu;
import net.badlion.a.aaj;
import net.badlion.clientcommon.util.Pair;

public class a extends aaj {
   @Override
   public List<Pair<Xl, Float>> dr() {
      ArrayList var1 = new ArrayList();
      if (bfc.b > 0) {
         String var2 = bfc.c == null ? "" : bfc.c;
         var1.add(new Pair<>(new aQu(new fa(var2)), bfc.a));
      }

      return var1;
   }
}
