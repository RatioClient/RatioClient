package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.emotes.emotes.Emote;

public class aDq {
   @aBP
   private int cosmeticId;
   @aBP
   private Emote emote;

   public aDq(int var1, String var2, Emote var3) {
      this.cosmeticId = var1;
      this.emote = var3;
      this.emote.setClassImpl(var2);
   }

   public int bru() {
      return this.cosmeticId;
   }

   public Emote bci() {
      return this.emote;
   }

   public void e(Emote var1) {
      this.emote = var1;
   }
}
