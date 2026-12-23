package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;

@aBP
public class RockPaperScissorsEmote extends Emote {
   @aBP
   public String suffix = "";

   @Override
   public void startAnimation(eH var1) {
      super.startAnimation(var1);
      int var3 = Emote.rand.nextInt(3);
      Vg var2;
      if (var3 == 0) {
         var2 = db.minecraft.UW().b(UX.STONE);
      } else if (var3 == 1) {
         var2 = db.minecraft.UW().b(Vl.PAPER);
      } else {
         var2 = db.minecraft.UW().b(Vl.SHEARS);
      }

      var1.a(var2);
      var1.o(0.0F);
   }

   @Override
   public void stopAnimation(eH var1) {
      super.stopAnimation(var1);
      var1.a(null);
      var1.o(0.0F);
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      var1.o(agv.f(var3 + var4, 25.0F, 30.0F, 50.0F, 55.0F));
   }
}
