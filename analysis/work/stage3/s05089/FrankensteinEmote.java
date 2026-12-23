package net.badlion.clientcommon.emotes.emotes.halloween;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import net.badlion.clientcommon.emotes.emotes.emoticons.LightningEmote;

@aBP
public class FrankensteinEmote extends PropEmote {
   public FrankensteinEmote() {
      this.props(new String[]{"prop_table", "prop_frankenstein_bolts"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 > 5 && var3 < 25) {
         LightningEmote.renderLightning(-1.3F, 0.0, -0.5);
      }
   }
}
