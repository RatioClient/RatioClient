package net.badlion.client.mods.misc;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aag;

@aBP
public class AntiXray extends aag {
   @Override
   protected void set(boolean var1) {
      ave.A().aP.setAntiXray(var1);
   }
}
