package net.badlion.a;
import mc.*;

public enum aLz {
   UNDEFINED("", null),
   CTM("ctm", new aLc()),
   CTM_COMPACT("ctm_compact", new aLd()),
   HORIZONTAL("horizontal", new aLh()),
   VERTICAL("vertical", new aLq()),
   HORIZONTAL_AND_VERTICAL("horizontal+vertical", new aLg()),
   VERTICAL_AND_HORIZONTAL("vertical+horizontal", new aLp()),
   TOP("top", new aLo()),
   RANDOM("random", new aLl()),
   REPEAT("repeat", new aLm()),
   FIXED("fixed", new aLf()),
   OVERLAY("overlay", new aLi()),
   OVERLAY_CTM("overlay_ctm", new aLj()),
   OVERLAY_RANDOM("overlay_random", new aLj()),
   OVERLAY_REPEAT("overlay_repeat", new aLj()),
   OVERLAY_FIXED("overlay_fixed", new aLj());

   final String key;
   public final aLa strategyInstance;

   private aLz(String var3, aLa var4) {
      this.key = var3;
      this.strategyInstance = var4;
   }

   @Override
   public String toString() {
      return this.key;
   }

   public boolean isOverlay() {
      return this == OVERLAY || this == OVERLAY_CTM || this == OVERLAY_RANDOM || this == OVERLAY_REPEAT || this == OVERLAY_FIXED;
   }
}
