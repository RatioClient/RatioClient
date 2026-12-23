package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class asd extends ait {
   private static final aCN bIq = new aCN(-1);
   private final transient MutableInt[] bHL = new MutableInt[20];
   private final transient auh bFM = new auh(this);
   private final transient net.badlion.clientcommon.util.cx bLI = new ase(this);
   private transient int bGI = 0;
   private transient int bGG;
   private transient int bGH;
   private transient asf bVZ;
   @aBP
   private final MutableBoolean showDungeonStats = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showSeparateBox = new MutableBoolean(false);

   public asd() {
      super("Floor Stats Display", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.MIDDLE_LEFT, 0.5F, 0.5F, 375.0F, 205.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public boolean isEnabled() {
      if (this.bVZ == null) {
         this.bVZ = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCY();
      }

      return this.getActiveModProfile().getSkyblockAddons().isEnabled()
         && this.showDungeonStats.isTrue()
         && this.showSeparateBox.isTrue()
         && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      if (this.showSeparateBox.booleanValue()) {
         this.showDungeonStats.setValue(false);
         super.setDisabled();
      }
   }

   @Override
   public String aDP() {
      return LC.b("Stats Showcase - Separate Dungeon Stats");
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_SET_SLOT);
   }

   @Override
   public void reset() {
      super.reset();
      this.graphicModeSettings.jh().setEnabled(false);
      this.graphicModeSettings.jg().setEnabled(false);
      this.showDungeonStats.setValue(false);
      this.showSeparateBox.setValue(false);
   }

   @Override
   public void onEvent(Event var1) {
      if (asw.isInDungeon() && var1 instanceof fK) {
         akB var2 = ais.bhD.aJe();
         if (var2 == null) {
            return;
         }

         Wr var3 = db.minecraft.US();
         if (var3 != null && !var3.afU()) {
            return;
         }

         fK var4 = (fK)var1;
         Vg var5 = var4.lA();
         Vg var6 = var4.lB();
         if (var5.isEmpty() && !var6.isEmpty() || !var5.isEmpty() && !var6.isEmpty() && var6.getStackSize() > var5.getStackSize()) {
            Optional var7 = var6.aaO();
            if (!var7.isPresent()) {
               return;
            }

            VN var8 = (VN)var7.get();
            String var9 = var8.getString("id");

            for (ast var11 : var2.getDrops()) {
               if (var11.getSkyblockID().equals(var9) && !a(var8, var9, var11)) {
                  asf.aRT().aRO().a(var2).b(var11);
                  if (asf.bas()) {
                     asf.aRT().fJ(true).a(var2).b(var11);
                  }
                  break;
               }
            }
         }
      }

      super.onEvent(var1);
   }

   private static boolean a(VN var0, String var1, ast var2) {
      if (var2.getExtraId() != null) {
         switch (var1) {
            case "RUNE":
               VN var9 = var0.en("runes");
               Set var11 = var9.ady();
               if (var11.isEmpty() || !var2.getExtraId().equals(var11.iterator().next())) {
                  return true;
               }
               break;
            case "ENCHANTED_BOOK":
               VN var8 = var0.en("enchantments");
               if (var8 != null) {
                  Set var10 = var8.ady();
                  if (var10.size() == 1) {
                     String var12 = (String)var10.iterator().next();
                     var12 = var12 + ";" + var8.ek(var12);
                     if (!var12.equals(var2.getExtraId())) {
                        return true;
                     }
                  }
               }
               break;
            case "POTION":
               VO var5 = var0.n("effects", 10);
               if (var5 != null && var5.adA() == 1) {
                  VN var6 = var5.cY(0);
                  String var7 = var6.getString("effect") + ";" + var6.ek("level");
                  if (!var7.equals(var2.getExtraId())) {
                     return true;
                  }
               }
         }
      }

      return false;
   }

   @Override
   protected void eF(boolean var1) {
      if (ais.bhA.getProfileName() != null && !this.showSeparateBox.isFalse()) {
         if (this.graphicModeSettings.jp().isFalse()) {
            this.graphicModeSettings.jp().setValue(true);
         }

         asf.a var2 = this.bVZ.bal();
         boolean var3 = db.getInstance().fD().isOpen();
         if (var3) {
            var2 = asf.a.FLOOR_I;
         }

         if (var2 != null && var2.name().startsWith("FLOOR")) {
            List var4 = this.gc(var3);
            byte var5 = 3;
            byte var6 = 3;
            double var7 = 0.0;
            double var9 = 0.0;
            boolean var11 = db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
            this.bn(this.bGG, this.bGH);

            for (Pair var13 : var4) {
               String var14 = (String)var13.getA();
               String var15 = (String)var13.getB();
               double var16 = this.a(this.bHL[this.bGI++], var5, var6, var14, var11, bIq);
               if (var16 > var7) {
                  var7 = var16;
               }

               if (!var15.isEmpty()) {
                  double var18 = this.a(this.bHL[this.bGI++], (float)(var5 + var7), var6, var15, var11, bIq);
                  if (var18 > var9) {
                     var9 = var18;
                  }
               }

               var6 += 10;
            }

            double var20 = var5 + var7 + var9 + 5.0;
            int var21 = var6 * 2 + 10;
            int var22 = (int)(var20 * 2.0);
            if (this.graphicModeSettings.jg().isEnabled()) {
               this.bFM.c(0.0F, 0.0F, var22, var21, this.graphicModeSettings.jg());
            }

            if (this.bGG == 0 && this.bGH == 0) {
               this.bGG = var22;
               this.bGH = var21;
               this.bLI.update("init");
            } else if (var22 != this.bGG || var21 != this.bGH) {
               this.bGG = var22;
               this.bGH = var21;
               this.bLI.update(null);
            }

            this.bGI = 0;
            this.aDZ();
         }
      }
   }

   public List<Pair<String, String>> gc(boolean var1) {
      ArrayList var2 = new ArrayList();
      boolean var3 = this.bVZ.baq().booleanValue();
      akG var4 = asf.aRT().fJ(var3);
      boolean var5 = ais.bhD.aJe() != null;
      akC var6 = ais.bhD;
      this.a(var2, "§c§l" + (var5 ? LC.b("Dungeon Stats") : LC.b("Your Dungeon Stats")), "");
      if (var5) {
         this.a(var2, WY.GRAY + LC.b("Wither Doors Opened") + ": ", "§7" + (var1 ? "Preview" : var6.aJn()));
         this.a(var2, WY.GOLD + LC.b("Time Elapsed") + ": ", "§6" + (var1 ? "Preview" : asf.formatTime(var6.aJl())));
         this.a(
            var2,
            WY.DARK_RED + LC.b("Blood Room Opened") + ": ",
            "§4" + (var1 ? "Preview" : (var6.aJf() <= 0L ? LC.b("No") : asf.formatTime(var6.aJf() - var6.aJs())))
         );
         String var7 = var1 ? "Preview" : (var6.aJf() <= 0L ? LC.b("No") : asf.formatTime(var6.aJg() - var6.aJf()));
         this.a(var2, WY.DARK_RED + LC.b("Blood Room Cleared") + ": ", "§4" + var7);
         if (var6.aJe() != null && var6.aJe() != akB.FLOOR_0) {
            String var8 = var1 ? "Preview" : (var6.aJh() != -1L && var6.aJj() != -1L ? asf.formatTime(var6.aJj() - var6.aJh()) : LC.b("No"));
            this.a(var2, WY.DARK_RED + LC.b("Boss Clear Time") + ": ", "§4" + var8);
         }
      } else {
         this.a(var2, WY.GRAY + LC.b("Wither Doors Opened") + ": ", "§7" + (var1 ? "Preview" : var4.aJn()));
         this.a(var2, WY.DARK_RED + LC.b("Blood Rooms Opened") + ": ", "§4" + (var1 ? "Preview" : var4.aJH()));
      }

      this.a(var2, WY.RED + LC.b("Puzzle Fails") + ": ", "§c" + (var1 ? "Preview" : var5 ? var6.aJo() : var4.aJo()));
      this.a(var2, WY.RED + LC.b("Deaths") + ": ", "§c" + (var1 ? "Preview" : var5 ? var6.aIJ() : var4.aJJ()));
      return var2;
   }

   private void a(List<Pair<String, String>> var1, String var2, String var3) {
      var1.add(Pair.of(var2, var3));
   }

   public MutableBoolean bai() {
      return this.showDungeonStats;
   }

   public MutableBoolean baj() {
      return this.showSeparateBox;
   }
}
