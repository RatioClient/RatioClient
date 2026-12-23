package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Optional;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class al extends aiP {
   @aBP
   @aiM
   private MutableBoolean showBankBalance = new MutableBoolean(false);
   private transient String bKo;

   public al() {
      super(aiO.OTHER_OTHER);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Show Bank Balance In Sidebar"), this.showBankBalance);
   }

   @aiK(
      aDT = 5
   )
   public void aUG() {
      ais.bhA.iA("Profile").flatMap(var0 -> var0.iF("Bank")).ifPresent(var1 -> this.bKo = "Bank: " + WY.GOLD + var1);
   }

   public Optional<String> aUH() {
      return !this.isEnabled() ? Optional.empty() : Optional.ofNullable(this.bKo);
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.showBankBalance.isTrue();
   }
}
