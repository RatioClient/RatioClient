package net.badlion.clientcommon.emotes.emotes.christmas;
import mc.*;

import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;

@aBP
public class PresentEmote extends PropEmote {
   @aBP
   public int item = -1;

   public PresentEmote() {
      this.props(new String[]{"prop_present"});
   }

   public PresentEmote(int var1) {
      this.item = var1;
   }

   @Override
   public String getActionName() {
      return super.getActionName() + (this.item <= 3 ? ":bad" : ":good");
   }

   @Override
   public void startAnimation(eH var1) {
      super.startAnimation(var1);
      Vl var2 = Vl.COAL;
      if (this.item == 1) {
         var2 = Vl.FISH;
      } else if (this.item == 2) {
         var2 = Vl.STICK;
      } else if (this.item == 4) {
         var2 = Vl.DIAMOND;
      } else if (this.item == 5) {
         var2 = Vl.ENCHANTED_BOOK;
      } else if (this.item == 6) {
         var2 = Vl.NETHER_STAR;
      }

      Vg var3 = db.minecraft.UW().b(var2);
      if (this.item == 1) {
         var3 = db.minecraft.UW().j(this.version().is1_14AndUp() ? "cod" : "fish", false);
      }

      var1.a(var3);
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
      var1.o(agv.f(var3 + var4, 105.0F, 110.0F, 134.0F, 139.0F));
   }
}
