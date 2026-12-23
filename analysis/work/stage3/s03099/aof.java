package net.badlion.a;
import mc.*;

import java.util.Objects;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aof extends aiP {
   private final transient KJ bDt = new KJ().l(3.0);
   private transient aok bDu;
   private transient aof.a bDv;
   @aiM
   @aBP
   private MutableBoolean enabled = new MutableBoolean(true);

   private boolean aQY() {
      return "Quad Link Legacy - Wizardman".equals(asA.bbb().orElse(null));
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Rift Wizardman 4 In A Row Solver"), this.enabled);
   }

   @aiK(
      aDT = 5
   )
   private void aQZ() {
      if (!this.aQY()) {
         this.bDv = null;
         this.bDu = null;
      } else {
         aok var1 = this.aRa();
         if (!var1.equals(this.bDu) && (this.bDu == null || this.bDu.aRj() <= var1.aRj())) {
            this.bDu = var1;
            this.bDv = null;
            if (this.bDu.aRj() % 2 != 0) {
               db.jp.l(() -> {
                  aoj var2 = new aoj();
                  int var3 = var2.b(var1);
                  int var4 = var2.d(var1);
                  db.jp.m(() -> {
                     if (Objects.equals(this.bDu, var1)) {
                        this.bDv = new aof.a(var4, var3, var1.aRj(), null);
                     }
                  });
               });
            }
         }
      }
   }

   private aok aRa() {
      aok var1 = new aok();
      UZ var2 = asA.bba().orElse(null);
      Vg var3 = var2.cJ(18);
      if (var3.isEmpty()) {
         return var1;
      } else {
         String var4 = WY.getTextWithoutFormattingCodes(var3.getDisplayName()).split(":")[0].split(" ")[0];

         for (int var5 = 0; var5 < 6; var5++) {
            for (int var6 = 0; var6 < 7; var6++) {
               Vg var7 = var2.cJ(var6 + 46 - 9 * var5);
               if (!var7.isEmpty() && var7.kC().aaB().orElse(null) != Vl.ITEM_FRAME && var7.kC().aaB().orElse(null) != Vl.PAINTING) {
                  String var8 = WY.getTextWithoutFormattingCodes(var7.getDisplayName()).split(" ")[0];
                  if (var4.equals(var8)) {
                     var1.gh(var6);
                     var1.aRh();
                  } else {
                     var1.aRh();
                     var1.gh(var6);
                  }
               }
            }
         }

         var1.aRh();
         return var1;
      }
   }

   @aiG
   private void c(fe var1) {
      if (this.aQY()) {
         if (this.bDu != null) {
            if (this.bDu.aRj() % 2 == 0) {
               this.bDt.cL("Wizardman's move!");
            } else if (this.bDv == null) {
               this.bDt.cL("Loading best move...");
            } else {
               this.bDt.cL(this.bDv.getString());
            }

            this.bDt.clearCache();
            this.bDt.r(db.minecraft.UJ() / 2.0F - this.bDt.getWidth() / 2.0F, db.minecraft.UK() - this.bDt.getHeight() - 30.0F, -1.0F, -1.0F);
         }
      }
   }

   @Override
   public boolean isEnabled() {
      if (!super.isEnabled() || asw.getCurrentLocation() != asw.WIZARDMAN_BUREAU || this.enabled.isFalse()) {
         return false;
      } else if (!this.aQY()) {
         this.bDv = null;
         this.bDu = null;
         return false;
      } else {
         return true;
      }
   }

   public void a(int var1, float var2, float var3, Vg var4) {
      if (this.isEnabled() && this.bDv != null) {
         int var5 = var1 % 9;
         int var6 = var1 / 9;
         if (var5 == this.bDv.aRc() + 1 && var6 <= 6) {
            gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, aCN.bAK);
         }
      }
   }

   private static class a {
      private final int bDw;
      private final int bDx;
      private final int bDy;

      private a(int var1, int var2, int var3) {
         this.bDw = var1;
         this.bDx = var2;
         this.bDy = var3;
      }

      public int aRb() {
         return this.bDw;
      }

      public int aRc() {
         return this.bDx;
      }

      public String getString() {
         if (this.bDw == 0) {
            return "Draw (if no blunder)";
         } else {
            int var1 = 22 - Math.abs(this.bDw) - this.bDy / 2;
            return this.bDw > 0 ? "Player win in " + var1 + " moves!" : "Wizardman win in " + var1 + " moves!";
         }
      }
   }
}
