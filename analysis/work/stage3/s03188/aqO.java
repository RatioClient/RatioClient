package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aqO extends aiP {
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(false);
   @aBP
   @aiM
   private aCN color = new aCN(-256);
   @aBX(
      bpW = "4.4.1"
   )
   @aBP
   @aiM
   private MutableBoolean hideNonStarredMobsNametags = new MutableBoolean(false);
   private final transient List<UI> bQp = new ArrayList<>();

   public aqO() {
      super(aiO.DUNGEONS);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Highlight Starred Mobs"), this.enabled, var1x -> var1.run()), this.aDV(), var1)
         .b(new Zh(LC.b("Hide Non-Starred Mobs Nametags"), this.hideNonStarredMobsNametags))
         .b(this.enabled.isTrue(), new Zj(LC.b("Color"), this.color));
   }

   @aiG
   private void b(fX var1) {
      this.bQp.clear();
   }

   @aiK(
      aDT = 5
   )
   private void aXE() {
      this.bQp.clear();
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         for (UI var3 : db.minecraft.kA().getEntities()) {
            if (var3.XO() && var3.WL() && var3.WM() && var3.WN().contains("✯") && var3.WN().contains("❤")) {
               this.bQp.add(var3);
            }
         }
      }
   }

   @aiG
   private void c(fY var1) {
      this.color.awq();

      for (UI var3 : this.bQp) {
         if (!var3.isDead()) {
            double var4 = -2.09;
            if (var3.WN().contains("Fels")) {
               var4 = -3.09;
            } else if (var3.WN().contains("Wither")) {
               var4 = -2.49;
            }

            net.badlion.clientcommon.util.ci.a(var3, 1.0, var4, this.color, 2.0F, false, true, var1.lY());
         }
      }
   }

   public boolean U(UI var1) {
      if (asw.isInDungeon() && var1 != null && var1.WL() && !ais.bhD.aJC().aKq() && this.hideNonStarredMobsNametags.isTrue() && var1.WM()) {
         String var2 = WY.getTextWithoutFormattingCodes(var1.WN());
         return !var2.startsWith("✯") && var2.contains("❤") && !var2.contains("Shadow Assassin");
      } else {
         return false;
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.getValue() && asw.isInDungeon();
   }
}
