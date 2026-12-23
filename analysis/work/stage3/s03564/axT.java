package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.Collection;
import java.util.Optional;
import net.badlion.clientcommon.util.Pair;

public abstract class axT {
   private static final Pair<String, Class<axT>>[] cno = new Pair[]{
      Pair.of("BLC", axU.class),
      Pair.of("CSV", axY.class),
      Pair.of("Simplified CSV", axZ.class),
      Pair.of("Old Skytils", net.badlion.a.ayb.class),
      Pair.of("Old Skytils 2", net.badlion.a.ayd.class),
      Pair.of("Skytils V1", aye.class),
      Pair.of("SBE", aya.class),
      Pair.of("Soopy Old", net.badlion.a.ayl.class),
      Pair.of("Coleweight (Based on Soopy Old)", net.badlion.a.ayi.class),
      Pair.of("Soopy New", ayk.class)
   };
   protected final String data;

   public axT(String var1) {
      this.data = var1;
   }

   public Collection<axS> bmz() {
      try {
         return this.bmA();
      } catch (Throwable var2) {
         throw new axT.a();
      }
   }

   protected abstract Collection<axS> bmA();

   public static Optional<Collection<axS>> ld(String var0) {
      for (Pair var4 : cno) {
         try {
            axT var5 = (axT)((Class)var4.getB()).getConstructor(String.class).newInstance(var0);
            return Optional.of(var5.bmz());
         } catch (Exception var8) {
         }
      }

      String var9 = var0.trim();

      for (Pair var13 : cno) {
         try {
            axT var6 = (axT)((Class)var13.getB()).getConstructor(String.class).newInstance(var9);
            return Optional.of(var6.bmz());
         } catch (Exception var7) {
         }
      }

      return Optional.empty();
   }

   public static class a extends IOException {
   }
}
