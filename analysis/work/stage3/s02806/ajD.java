package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;

public class ajD extends ajE {
   public ajD() {
      super("Skill Stats", "pskills");
   }

   @Override
   public void a(List<Xl> var1, Pair<String, UUID> var2, aIR var3) {
      aIR.x var4 = var3.playerSkills;
      var1.add(this.a(LC.b("Social"), var4.social));
      var1.add(net.badlion.clientcommon.util.ab.bBa());
      var1.add(this.a(LC.b("Rune Crafting"), var4.runecrafting));
      var1.add(this.a(LC.b("Combat"), var4.combat));
      var1.add(this.a(LC.b("Mining"), var4.mining));
      var1.add(this.a(LC.b("Alchemy"), var4.alchemy));
      var1.add(this.a(LC.b("Farming"), var4.farming));
      var1.add(this.a(LC.b("Taming"), var4.taming));
      var1.add(this.a(LC.b("Enchanting"), var4.enchanting));
      var1.add(this.a(LC.b("Fishing"), var4.fishing));
      var1.add(this.a(LC.b("Foraging"), var4.foraging));
      var1.add(this.a(LC.b("Carpentry"), var4.carpentry));
   }
}
