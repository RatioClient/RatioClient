package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class aeX implements Vq.a {
   public final abk nameHistory;

   public aeX(abk var1) {
      this.nameHistory = var1;
   }

   @Override
   public String getCommandName() {
      return "namehistory";
   }

   @Override
   public int abK() {
      return 0;
   }

   @Override
   public String abL() {
      return LC.b("{0} <Player Name>", "/" + this.getCommandName());
   }

   @Override
   public List<String> abM() {
      return Arrays.asList("namehist", "nickhist", "nh");
   }

   @Override
   public void i(String[] var1) {
      UP var2 = db.minecraft.UP();
      if (var1.length == 0) {
         Xl var3 = net.badlion.clientcommon.util.ab.a(LC.b("Usage: {0}", this.abL()), WY.RED);
         var2.f(var3);
         Xl var4 = net.badlion.clientcommon.util.ab.a(LC.b("Aliases: {0}", this.abM().toString().replace("[", "").replace("]", "")), WY.RED);
         var2.f(var4);
      } else {
         db.jp.l(new aeY(this, var1));
      }
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      return Collections.emptyList();
   }

   @Override
   public boolean isEnabled() {
      return this.nameHistory.isEnabled() && this.nameHistory.aqR().getValue();
   }
}
