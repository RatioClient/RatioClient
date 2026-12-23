package net.badlion.a;
import mc.*;

public class aqX extends aiP {
   @aiR
   @aBP
   private final aqY countingTerminal = new aqY();
   @aiR
   @aBP
   private final arc startsWithTerminal = new arc();
   @aiR
   @aBP
   private final aqZ sameColorTerminal = new aqZ();
   @aiR
   @aBP
   private final arb selectColorTerminal = new arb();

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && aiP.getSkyblockAddons().enableTerminalSolver.isTrue() && asw.isInDungeon();
   }

   public boolean aUK() {
      return this.countingTerminal.aUK() || this.startsWithTerminal.aUK() || this.sameColorTerminal.aUK() || this.selectColorTerminal.aUK();
   }

   public static void a(Vk var0, aCN var1, int var2) {
      int var3 = db.minecraft.US().getGuiLeft();
      int var4 = db.minecraft.US().afT();
      db.iW.aes();
      db.iW.adX();
      db.iW.adZ();
      db.iW.adT();
      if (var1 != null) {
         db.iY.a(var0.getX() + var3, var0.getY() + var4, var0.getX() + var3 + 16, var0.getY() + var4 + 16, var1);
      }

      if (var2 != 0) {
         String var5 = String.valueOf(var2);
         int var6 = 0;

         for (int var7 = 0; var7 < var5.length(); var7++) {
            var6 += db.minecraft.UO().h(var5.charAt(var7));
         }

         var6 = var5.length() >= 2 ? var6 / var5.length() / 2 : var6;
         if (db.getInstance().fr().is1_15AndUp()) {
            db.iW.s(0.0F, 0.0F, 500.0F);
         }

         db.minecraft.UO().c(var5, var0.getX() + var3 + var6, var0.getY() + var4 + 4, WY.BLACK.getColor(), false);
         if (db.getInstance().fr().is1_15AndUp()) {
            db.iW.s(0.0F, 0.0F, -500.0F);
         }
      }

      db.iW.adS();
      db.iW.aea();
      db.iW.adY();
      db.iW.aet();
   }
}
