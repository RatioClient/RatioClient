package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class akr extends akn {
   private final List<UI> bru = new ArrayList<>();

   public akr() {
      super(akp.DISCIPLINE);
   }

   @Override
   public void aIo() {
   }

   @Override
   public void aIp() {
      this.bru.clear();
   }

   @Override
   public void KO() {
      this.bru.clear();
      akr.a var1 = akr.a.getHeldColor();
      if (var1 != null) {
         for (UI var3 : db.minecraft.kA().getEntities()) {
            if (var1.matchesEntity(var3)) {
               this.bru.add(var3);
            }
         }
      }
   }

   @Override
   public void cM(float var1) {
      akr.a var2 = akr.a.getHeldColor();
      if (var2 != null) {
         for (UI var4 : this.bru) {
            net.badlion.clientcommon.util.ci.a(var4, 0.8, -2.0, var2.getColor(), 2.0F, false, true, var1);
         }
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.dojoDisciplineHelper.isTrue();
   }

   public static enum a {
      WOOD(196, 100, 0),
      IRON(194, 194, 194),
      GOLD(235, 182, 0),
      DIAMOND(0, 198, 229);

      private aCN color;

      private a(int var3, int var4, int var5) {
         this.color = new aCN(var3 / 255.0F, var4 / 255.0F, var5 / 255.0F, 1.0F);
      }

      public static akr.a getHeldColor() {
         Vg var0 = db.minecraft.UP().YD();
         if (!var0.isEmpty() && var0.kC() != null && var0.kC().aaj()) {
            String var1 = var0.kC().aaw();
            if (var1 == null) {
               return null;
            } else if (var1.equals("WOOD")) {
               return WOOD;
            } else if (var1.equals("IRON")) {
               return IRON;
            } else if (var1.equals("GOLD")) {
               return GOLD;
            } else {
               return !var1.equals("DIAMOND") && !var1.equals("EMERALD") ? null : DIAMOND;
            }
         } else {
            return null;
         }
      }

      public aCN getColor() {
         return this.color;
      }

      public boolean matchesEntity(UI var1) {
         if (var1.isDead()) {
            return false;
         } else if (!var1.WL()) {
            return false;
         } else {
            String var2 = WY.getTextWithoutFormattingCodes(var1.getName()).trim();
            switch (this) {
               case WOOD:
                  return var2.equals("Wood");
               case IRON:
                  return var2.equals("Iron");
               case GOLD:
                  return var2.equals("Gold");
               case DIAMOND:
                  return var2.equals("Diamond");
               default:
                  return false;
            }
         }
      }
   }
}
