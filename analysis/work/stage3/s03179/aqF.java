package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class aqF {
   private final transient net.badlion.clientcommon.util.p bOT = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_IN_OUT);
   private final transient net.badlion.clientcommon.util.p bOU = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_IN_OUT);
   private transient boolean bOV = false;
   @aBP
   private final List<String> itemNbts = new ArrayList<>();
   private transient List<Vg> bOW = null;
   @aBP
   private int menuIndex;
   @aBP
   private boolean isEnderChestPage;
   @aBP
   private boolean itemsKnown = false;
   @aBP
   private String name = "";
   private transient boolean bOX = false;
   private transient String bOY = "";
   private boolean bOZ = false;
   public boolean bPa = false;

   public aqF(int var1, boolean var2) {
      this.menuIndex = var1;
      this.isEnderChestPage = var2;
   }

   public aqF() {
   }

   public List<Vg> aWH() {
      if (this.bOW == null) {
         this.bOW = new ArrayList<>();

         for (String var2 : this.itemNbts) {
            if (var2 == null) {
               this.bOW.add(db.minecraft.UW().aaD());
            } else {
               this.bOW.add(db.minecraft.UW().dQ(var2));
            }
         }
      }

      return this.bOW;
   }

   public void aWI() {
      if (this.bOZ && this.bOW != null) {
         this.bOZ = false;
         this.itemNbts.clear();

         for (Vg var2 : this.bOW) {
            if (var2.isEmpty()) {
               this.itemNbts.add(null);
            } else {
               this.itemNbts.add(var2.aaP().toString());
            }
         }
      }
   }

   public boolean jt(String var1) {
      if (var1 == null) {
         return false;
      } else {
         var1 = WY.getTextWithoutFormattingCodes(var1);
         return !this.isEnderChestPage && var1.contains(" Backpack ") && var1.endsWith("(Slot #" + this.menuIndex + ")")
            ? true
            : this.isEnderChestPage && var1.startsWith("Ender Chest (" + this.menuIndex + "/");
      }
   }

   public boolean aWJ() {
      UZ var1 = (UZ)db.minecraft.UP().Zb();
      if (!this.jt(var1.ZQ())) {
         return false;
      } else {
         this.name = WY.getTextWithoutFormattingCodes(var1.ZQ());
         this.itemsKnown = true;
         if (this.bOW == null) {
            this.bOW = new ArrayList<>();
         } else {
            this.bOW.clear();
         }

         for (int var2 = 9; var2 < var1.ZR(); var2++) {
            Vg var3 = var1.cJ(var2);
            if (this.bOW.size() <= var2 - 9) {
               this.bOW.add(var3);
            } else {
               this.bOW.set(var2 - 9, var3);
            }
         }

         this.bOY = "";
         this.bOZ = true;
         return true;
      }
   }

   public List<Vk> aWK() {
      UZ var1 = (UZ)db.minecraft.UP().Zb();
      if (!this.jt(var1.ZQ())) {
         return new ArrayList<>();
      } else {
         ArrayList var2 = new ArrayList();

         for (int var3 = 9; var3 < var1.ZR(); var3++) {
            Vk var4 = var1.cK(var3);
            var2.add(var4);
         }

         return var2;
      }
   }

   public boolean ju(String var1) {
      var1 = var1.toLowerCase(Locale.ROOT);
      if (var1.equals(this.bOY)) {
         return this.bOX;
      } else {
         this.bOY = var1;
         this.bOX = false;

         for (Vg var3 : this.aWH()) {
            if (!var3.isEmpty() && WY.getTextWithoutFormattingCodes(var3.getDisplayName()).toLowerCase(Locale.ROOT).contains(var1)) {
               this.bOX = true;
            }
         }

         return this.bOX;
      }
   }

   public void av(List<Vg> var1) {
      if (this.bOW == null) {
         this.bOW = new ArrayList<>();
      } else {
         this.bOW.clear();
      }

      this.bOW.addAll(var1);

      while (this.bOW.size() % 9 != 0) {
         this.bOW.add(db.minecraft.UW().aaD());
      }
   }

   public net.badlion.clientcommon.util.p aWL() {
      return this.bOT;
   }

   public net.badlion.clientcommon.util.p aWM() {
      return this.bOU;
   }

   public boolean aWN() {
      return this.isEnderChestPage;
   }

   public int aWO() {
      return this.menuIndex;
   }

   public void gb(boolean var1) {
      this.bOV = var1;
   }

   public boolean aWP() {
      return this.bOV;
   }

   public boolean aWQ() {
      return this.itemsKnown;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }
}
