package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.emotes.emotes.Emote;

public class Ea extends Ei<Ea> {
   private final Emote emote;

   public Ea(Emote var1) {
      super(var1.icon == null ? "" : var1.icon.ks(), var1.title, null);
      this.emote = var1;
      this.f(new Eb(this, var1));
   }

   @Override
   public void a(IR var1) {
      this.emote.icon.jI();
      super.a(var1);
   }
}
