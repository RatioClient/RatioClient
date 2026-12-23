package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;



import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class aqU extends ait {
   private static final Map<String, String> bQM = new HashMap<>();

   static {
      bQM.put("Life", "V");
      bQM.put("Power", "II");
      bQM.put("Wisdom", "VII");
      bQM.put("Stone", "V");
      bQM.put("Time", "X");
   }
   private final Map<aqW, aqV> enabledStateByBlessing;
   private final transient Map<String, String> bQN;
   private final transient MutableInt[] bHL;
   private transient String bQO;

   public aqU() {
      super("BlessingDisplay", "", true, new Yv[0]);
      this.enabledStateByBlessing = new HashMap<>();
      this.bQN = new HashMap<>();
      this.bHL = new MutableInt[7];
      this.bQO = "";
      this.setShowInModslist(false);
      this.h(new b(l.TOP_LEFT, 0.5F, 0.5F, 340.0F, 160.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();

      for (aqW var4 : aqW.values()) {
         aqV var5 = (aqV)this.enabledStateByBlessing.get(var4);
         if (var5 == null) {
            this.enabledStateByBlessing.put(var4, new aqV(var4));
         }
      }

      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void reset() {
      this.enabledStateByBlessing.values().forEach(aqV::reset);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1.getEventType() == net.badlion.clientcommon.event.a.TICK_EVENT) {
         this.aXI();
      } else if (var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_GAME) {
         boolean var2 = db.getInstance().fD().isOpen();
         this.eF(var2);
      }
   }

   protected void eF(boolean var1) {
      if (!var1 && !asw.isInDungeon()) {
         return;
      }

      ais var2 = this.getSkyblockAddons();
      Map<String, String> var3 = var1 && this.bQN.isEmpty() ? bQM : this.bQN;
      this.aDY();
      boolean var4 = var2.fancyFont.isTrue();
      boolean var5 = this.graphicModeSettings.jp().booleanValue();
      int var6 = var4 ? 1 : 2;
      int var7 = var6;
      int var8 = var4 ? 12 : 11;
      boolean var9 = var2.showBlessingDisplayTitle.isTrue();
      if (var9) {
         String var10 = LC.b("{0}Blessings:", var2.blessingDisplayTitleColor + "" + WY.BOLD);
         this.a(this.bHL[0], (float)var6, (float)var7, var10, var4, var5, aCN.afV);
         var7 += var4 ? 4 : 3;
      }

      if (var3.isEmpty()) {
         var7 += var8;
         String var10 = LC.b("{0}No active blessings", WY.GRAY + "");
         this.a(this.bHL[1], (float)var6, (float)var7, var10, var4, var5, aCN.afV);
      } else {
         WY var10 = var2.blessingNameColor;
         WY var11 = var2.blessingLevelColor;
         boolean var12 = var2.showBlessingLevelsRoman.isTrue();
         int var13 = 1;
         for (Entry<String, String> var15 : var3.entrySet()) {
            if (var13 >= this.bHL.length) {
               break;
            }

            String var16 = (String)var15.getKey();
            if (!this.jD(var16)) {
               continue;
            }

            if (!var9 && var13 > 1) {
               var7 += var8;
            }

            String var17 = (String)var15.getValue();
            String var18 = var12 ? var17 : "" + net.badlion.clientcommon.util.bZ.mF(var17);
            String var19 = var10 + " - " + var16 + ":" + var11 + var18;
            this.a(this.bHL[var13], (float)var6, (float)var7, var19, var4, var5, aCN.afV);
            var13++;
         }

         if (var13 == 1) {
            var7 += var8;
            String var20 = LC.b("{0}No displayable blessings", WY.GRAY + "");
            this.a(this.bHL[1], (float)var6, (float)var7, var20, var4, var5, aCN.afV);
         }
      }
   }

   private void aXI() {
      if (!asw.isInDungeon()) {
         return;
      }

      Wo var1 = db.minecraft.UT().afv();
      Xl var2 = var1.afB();
      String var3 = var2 == null ? "" : WY.getTextWithoutFormattingCodes(var2.ajo());
      if (var3.isEmpty() || var3.equals(this.bQO)) {
         return;
      }

      this.bQO = var3;
      if (!this.bQO.contains("Dungeon Buffs")) {
         this.bQN.clear();
         return;
      }

      String[] var4 = this.bQO.split("Dungeon Buffs");
      if (var4.length > 1) {
         String var5 = var4[1];
         String[] var6 = var5.split("\n");
         for (String var9 : var6) {
            String var10 = "Blessing of";
            if (var9.startsWith(var10)) {
               String var11 = var9.replace(var10, "");
               String[] var12 = var11.split("");
               if (var12.length == 2) {
                  this.bQN.put(var12[0], var12[1]);
               }
            }
         }
      }
   }

   private boolean jD(String var1) {
      Optional<aqW> var2 = aqW.getByDisplayName(var1);
      if (!var2.isPresent()) {
         return false;
      }

      aqV var3 = (aqV)this.enabledStateByBlessing.get(var2.get());
      return var3 != null && var3.getEnabled().isTrue();
   }

   public Map<aqW, aqV> aXJ() {
      return this.enabledStateByBlessing;
   }

   private ais getSkyblockAddons() {
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
   }

   @Override
   public String aDP() {
      return "Blessing Display";
   }

   @Override
   public boolean isEnabled() {
      ais var1 = this.getSkyblockAddons();
      return var1.isEnabled() && var1.enableDungeonBlessingDisplay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      this.getSkyblockAddons().enableDungeonBlessingDisplay.setFalse();
   }
}
