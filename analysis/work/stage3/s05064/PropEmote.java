package net.badlion.clientcommon.emotes.emotes;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eH;

@aBP
public class PropEmote extends Emote {
   @aBP
   public List<String> props = new ArrayList<>();

   public PropEmote() {
   }

   public PropEmote props(String... var1) {
      this.props.addAll(Arrays.asList(var1));
      return this;
   }

   public PropEmote(String var1, String var2, List<String> var3) {
      this.title = var1;
      this.id = var2;
      this.props.addAll(var3);
   }

   @Override
   public void startAnimation(eH var1) {
      super.startAnimation(var1);
      this.setVisible(var1, true);
   }

   @Override
   public void stopAnimation(eH var1) {
      super.stopAnimation(var1);
      this.setVisible(var1, false);
   }

   public void setVisible(eH var1, boolean var2) {
      for (String var4 : this.props) {
         db.getInstance().fk().ah(var4);
         net.badlion.a.eq var5 = var1.q(var4);
         if (var5 != null) {
            var5.visible = var2;
         }
      }
   }
}
