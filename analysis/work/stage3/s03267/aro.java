package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.clientcommon.event.Event;

public class aro extends ait {
   private static final aCN bSB = new aCN(1.0F, 0.0F, 0.0F, 1.0F);
   private static final aCN bSC = new aCN(Integer.MIN_VALUE);
   private static final aRe bSD = new aRe().id(true).ie(false);
   private final transient List<aro.a> bSE = new ArrayList<>();
   private final transient List<aro.a> bSF = new ArrayList<>();
   private final transient KG bSG;
   private final transient KJ bSH;
   private final transient KJ bSI;
   private final transient KJ bSJ;
   private final transient Ky bHD;
   private transient aro.a bSK;
   private transient boolean aql;
   private transient boolean bSL;

   public aro() {
      super("Chest Worth", "", true);
      this.bHD = new KG(true)
         .b(new KG().b(new KJ("Estimated Chest Value ")).b(this.bSI = new KJ().c(WY.GRAY)).b(new KJ(": ").c(WY.GRAY)).b(this.bSJ = new KJ().c(WY.GOLD)))
         .b(new KG().b(new KJ("Sorted By: ")).b(new KE(this.bSH = new KJ("[Price Descending]").c(WY.AQUA)).cI("Click to edit!").h(() -> {
            this.bSL = !this.bSL;
            this.aql = true;
            this.bSH.cL(this.bSL ? "[Price Ascending]" : "[Price Descending]");
         })))
         .b(this.bSG = new KG(true));
      this.bSK = null;
      this.bSL = false;
      this.setShowInModslist(false);
      this.h(new d(l.MIDDLE_LEFT, 0.1F, 0.5F, 2.0F));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_SET_SLOT);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
      this.bSE.clear();
      this.bSE.addAll(this.aZe());
   }

   private List<aro.a> aZe() {
      aRh var1 = new aRh(null, false, bSD);
      var1.ceJ = 1000000.0;
      return Lists.newArrayList(
         new aro.a[]{
            new aro.a(db.minecraft.UW().b(Vl.IRON_SWORD), var1, 0),
            new aro.a(db.minecraft.UW().b(Vl.ENDER_PEARL), var1, 0),
            new aro.a(db.minecraft.UW().b(Vl.ENDER_PEARL), var1, 0),
            new aro.a(db.minecraft.UW().b(Vl.ENDER_PEARL), var1, 0),
            new aro.a(db.minecraft.UW().b(Vl.ENDER_PEARL), var1, 0)
         }
      );
   }

   @Override
   public void onEvent(Event var1) {
      boolean var2 = db.getInstance().fD().isOpen();
      if (var1 instanceof fC && var2) {
         this.a(this.bHD, false);
      }

      if (var1 instanceof fe && !this.bSF.isEmpty()) {
         this.a(this.bHD, true);
         KE.Lf();
      }

      if (var1 instanceof fK || var1 instanceof fd) {
         this.aql = true;
      }

      if (var1 instanceof fT) {
         this.KO();
      }

      super.onEvent(var1);
   }

   private void KO() {
      boolean var1 = db.getInstance().fD().isOpen();
      if (var1) {
         this.aql = true;
         this.bSG.Lh();
         this.bSE.forEach(var1x -> this.bSG.b(var1x.aZg()));
         this.bSI.cL("(" + this.bSE.size() + " items)");
         double var9 = this.bSE.stream().mapToDouble(aro.a::aZh).sum();
         this.bSJ.cL(net.badlion.clientcommon.util.bv.ax(var9));
      } else if (db.minecraft.UP() != null && db.minecraft.UP().Zb() instanceof UZ) {
         UZ var2 = (UZ)db.minecraft.UP().Zb();
         aro.b var3 = db.getInstance().getActiveModProfile().getSkyblockAddons().enableChestWorthWhere;
         if (var3 == aro.b.CHESTS
            && var2.ZQ() != null
            && !WY.getTextWithoutFormattingCodes(var2.ZQ()).equals("Chest")
            && !WY.getTextWithoutFormattingCodes(var2.ZQ()).equals("Large Chest")) {
            this.bSK = null;
            this.aql = true;
            this.bSF.clear();
         } else if (var3 == aro.b.WHITELIST && var2.ZQ() != null && !this.jR(WY.getTextWithoutFormattingCodes(var2.ZQ()))) {
            this.bSK = null;
            this.aql = true;
            this.bSF.clear();
         } else if (this.aql) {
            this.aql = false;
            this.bSF.clear();

            label68:
            for (int var4 = 0; var4 < var2.ZR(); var4++) {
               Vg var5 = var2.cJ(var4);
               if (!var5.isEmpty()) {
                  aRh var6 = ais.bgX.a(var5.aaN(), bSD);
                  if (var6 != null) {
                     for (aro.a var8 : this.bSF) {
                        if (var8.a(var5, var6)) {
                           var8.a(var5, var4);
                           continue label68;
                        }
                     }

                     this.bSF.add(new aro.a(var5, var6, var4));
                  }
               }
            }

            this.bSF.sort(Comparator.comparingDouble(aro.a::aZh));
            if (!this.bSL) {
               Collections.reverse(this.bSF);
            }

            this.bSG.Lh();
            this.bSF.stream().limit(15L).forEach(var1x -> this.bSG.b(var1x.aZg()));
            if (this.bSF.size() > 15) {
               this.bSI.cL("(15/" + this.bSF.size() + " items)");
            } else {
               this.bSI.cL("(" + this.bSF.size() + " items)");
            }

            double var10 = this.bSF.stream().mapToDouble(aro.a::aZh).sum();
            this.bSJ.cL(net.badlion.clientcommon.util.bv.ax(var10));
         }
      } else {
         this.bSK = null;
         this.aql = true;
         this.bSF.clear();
      }
   }

   private boolean jR(String var1) {
      return var1.equals("Chest")
         || var1.equals("Large Chest")
         || var1.contains("(Slot #")
         || var1.startsWith("Ender Chest")
         || var1.equals("Manage Auctions")
         || var1.startsWith("Pets")
         || var1.startsWith("Wardrobe")
         || var1.startsWith("Accessory Bag") && !var1.equals("Accessory Bag Thaumaturgy")
         || var1.equals("Fishing Bag")
         || var1.equals("Quiver")
         || var1.equals("Sack of Sacks")
         || var1.equals("Potion Bag")
         || var1.equals("Salvage Items")
         || var1.equals("View Stash")
         || var1.equals("Your Equipment and Stats");
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableChestWorth.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableChestWorth.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Chest Value");
   }

   public void a(int var1, float var2, float var3, Vg var4) {
      if (this.bSK != null) {
         if (this.bSK.gH(var1)) {
            gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, bSB);
         } else {
            gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, bSC);
         }
      }
   }

   private class a {
      private final Set<Integer> bSM = new HashSet<>();
      private final KF bSN = new KF();
      private final KJ bSO = new KJ();
      private final KD bSP;
      private final KE bSQ;
      private final Vg item;
      private final aRh bSR;
      private int count;

      public a(Vg var2, aRh var3, int var4) {
         this.bSQ = new KE(this.bSP = new KD(new KI(new KG(KG.a.CENTER).b(new KJ(" - ").c(WY.GRAY)).b(this.bSN).b(this.bSO))).z(new aCN(0))).j(() -> {
            this.bSP.z(new aCN(-2130706433));
            aro.this.bSK = this;
         }).k(() -> {
            if (aro.this.bSK == this) {
               aro.this.bSK = null;
            }

            this.bSP.z(new aCN(0));
         });
         this.count = var2.getStackSize();
         this.item = var2;
         this.bSR = var3;
         this.bSN.d(var2);
         this.bSO.cL(this.getText());
         this.bSQ.cI(this.aZf());
         this.bSM.add(var4);
      }

      private String getText() {
         return " " + this.item.getDisplayName() + WY.GRAY + " x" + this.count + ": " + WY.GOLD + net.badlion.clientcommon.util.bv.ax(this.aZh());
      }

      private String aZf() {
         StringBuilder var1 = new StringBuilder();
         ArrayList var2 = new ArrayList<>(this.bSR.cZe.keySet());
         EnumMap var3 = new EnumMap<>(aRg.class);

         for (aRg var5 : var2) {
            double var6 = 0.0;

            for (aRh.a var9 : this.bSR.cZe.get(var5)) {
               var6 += var9.cZh;
            }

            var3.put(var5, var6);
         }

         var2.sort((var1x, var2x) -> {
            double var3x = (Double)var3.get(var1x);
            double var5x = (Double)var3.get(var2x);
            return Double.compare(var5x, var3x);
         });

         for (aRg var13 : var2) {
            var1.append("\n");
            var1.append(WY.LIGHT_PURPLE);
            var1.append(asA.kg(var13.name()));
            var1.append(WY.GRAY);
            var1.append(": $");
            var1.append(WY.GOLD);
            var1.append(String.format(Locale.ROOT, "%,.0f", var3.get(var13)));
            List var14 = this.bSR.cZe.get(var13);
            var14.sort((var0, var1x) -> Double.compare(var1x.cZh, var0.cZh));
            double var7 = 0.0;
            int var15 = 0;

            for (aRh.a var11 : var14) {
               if (var15++ >= 3) {
                  var7 += var11.cZh;
               } else {
                  var1.append("\n");
                  var1.append(WY.GRAY);
                  var1.append(" - ");
                  var1.append(WY.WHITE);
                  var1.append(asA.kg(var11.cZg));
                  var1.append(WY.GRAY);
                  if (var11.count != 1) {
                     var1.append(" x");
                     var1.append(var11.count);
                  }

                  var1.append(": $");
                  var1.append(WY.GOLD);
                  var1.append(String.format(Locale.ROOT, "%,.0f", var11.cZh));
               }
            }

            if (var7 >= 1.0) {
               var1.append("\n");
               var1.append(WY.GRAY);
               var1.append(" - ");
               var1.append("... (other): $");
               var1.append(WY.GOLD);
               var1.append(String.format(Locale.ROOT, "%,.0f", var7));
            }
         }

         return var1.toString().trim();
      }

      public boolean a(Vg var1, aRh var2) {
         return this.item.l(var1) && this.bSR.equals(var2);
      }

      public void a(Vg var1, int var2) {
         this.bSM.add(var2);
         this.count = this.count + var1.getStackSize();
         this.bSO.cL(this.getText());
         this.bSQ.cI(this.aZf());
      }

      public Ky aZg() {
         return this.bSQ;
      }

      public boolean gH(int var1) {
         return this.bSM.contains(var1);
      }

      public double aZh() {
         return this.count * this.bSR.ceJ;
      }
   }

   public static enum b {
      CHESTS(LC.cW("Chests Only")),
      WHITELIST(LC.cW("Whitelisted Guis Only")),
      EVERYWHERE(LC.cW("Everywhere"));

      private final String where;

      private b(String var3) {
         this.where = var3;
      }

      public String getText() {
         return LC.translate(this.where);
      }
   }
}
