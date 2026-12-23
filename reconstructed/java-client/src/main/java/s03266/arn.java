package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

public class arn extends aiP {
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);
   @aiG
   private final transient ajZ.a bMQ = new ajZ.a()
      .aHW()
      .hq("> Your bottle of thunder has fully charged!")
      .a((java.util.function.BiConsumer<net.badlion.a.aka, java.util.regex.Matcher>)(var0, var1) -> ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.a.THUNDER_BOTTLE_FULL, System.currentTimeMillis()));

   public arn() {
      super(aiO.FISHING_OTHER);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Full Thunder Bottle Alert"), this.enabled);
   }
}
