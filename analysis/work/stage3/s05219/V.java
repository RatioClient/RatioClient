package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.LC;
import net.badlion.a.UF;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.anO;
import net.badlion.a.aoH;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.co;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.Nullable;

public class V extends ait {
   private final transient auh bFM = new auh(this);
   private final transient List<V.b> bIN = Lists.newArrayList(new V.b[]{new V.b("PHOENIX;4", "Your Phoenix Pet saved you from certain death!", () -> {
      anO var1 = this.aUm();
      return var1 == null ? 7000L : var1.aQz() * 7000L / 100L;
   }, () -> 60000L), new V.b("BONZO_MASK", "Your Bonzo's Mask saved your life!", () -> 3000L, () -> {
      UP var0 = db.minecraft.UP();
      if (var0 != null && !var0.a(UF.HEAD).isEmpty()) {
         Vg var1 = var0.a(UF.HEAD);

         for (String var3 : var1.dB(false)) {
            String var4 = WY.getTextWithoutFormattingCodes(var3);
            if (var4.startsWith("Cooldown: ")) {
               String var5 = var4.replace("Cooldown: ", "").replace("s", "");

               try {
                  return Long.parseLong(var5) * 1000L;
               } catch (NumberFormatException var7) {
               }
            }
         }

         return 360000L;
      } else {
         return 360000L;
      }
   }), new V.b("SPIRIT_MASK", "Second Wind Activated! Your Spirit Mask saved your life!", () -> 3000L, () -> 30000L)});
   private final transient Map<String, V.b> bIO = new HashMap<>();
   private final transient List<V.b> bIP = Lists.newArrayList(
      new V.b[]{new V.a("PHOENIX;4", 30000L, 2000L), new V.a("BONZO_MASK", 173000L, -1L), new V.a("SPIRIT_MASK", -1L, -1L)}
   );
   private transient int adj = 0;

   public V() {
      super("Invincibility Timer", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.d(net.badlion.a.l.TOP_RIGHT, 0.6594F, 0.375F, 1.0F));

      for (V.b var2 : this.bIN) {
         this.bIO.put(var2.getId(), var2);
      }
   }

   @Override
   public void init() {
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = this.getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.invinciblilityHud.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showAbilityCooldownTimer.setValue(false);
      super.setDisabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            boolean var2 = db.getInstance().fD().isOpen();
            this.eF(var2);
         } else if (var1 instanceof fT) {
            this.adj++;
            if (this.adj >= 20) {
               this.adj = 0;
               this.update();
            }
         } else if (var1 instanceof eO) {
            this.e((eO)var1);
         }
      }
   }

   private void update() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         if (ais.aCv()) {
            for (V.b var3 : this.bIN) {
               if (!var3.aUv() && !var3.aUw()) {
                  var3.fP(false);
               }
            }

            anO var7 = this.aUm();
            if (var7 != null) {
               this.iS("PHOENIX;4").fP(true);
            }

            ArrayList var8 = new ArrayList();
            var8.addAll(var1.YF().getContents());
            var8.addAll(var1.YF().abk());

            for (Vg var5 : var8) {
               String var6 = asA.ad(var5);
               if (("BONZO_MASK".equals(var6) || "STARRED_BONZO_MASK".equals(var6)) && asw.isInDungeon()) {
                  this.iS("BONZO_MASK").fP(true);
               }

               if ("SPIRIT_MASK".equals(var6) || "STARRED_SPIRIT_MASK".equals(var6)) {
                  this.iS("SPIRIT_MASK").fP(true);
               }
            }
         }
      }
   }

   private anO aUm() {
      anO var1 = ais.bhJ.aQf().orElse(null);
      if (var1 != null && var1.aQB().gS("PHEONIX")) {
         return var1;
      } else if (db.getInstance().getActiveModProfile().getSkyblockAddons().invinciblilityHudPheonixPetOnlyWhenEquipped.isTrue()) {
         return null;
      } else {
         for (anO var3 : ais.bhJ.aQg()) {
            if (!var3.aQB().gS("PHOENIX")) {
               return var3;
            }
         }

         return null;
      }
   }

   @Override
   public void eF(boolean var1) {
      List var2;
      if (var1) {
         var2 = this.bIP.stream().filter(V.b::asf).collect(Collectors.toList());
      } else {
         var2 = this.bIN.stream().filter(V.b::asf).collect(Collectors.toList());
      }

      if (!var2.isEmpty()) {
         ais var3 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         int var4 = 0;

         for (V.b var6 : var2) {
            String var7 = WY.GREEN + "READY!";
            if (var6.aUv()) {
               var7 = WY.YELLOW + asA.an(var6.aUt());
            } else if (var6.aUw()) {
               var7 = WY.RED + asA.an(var6.aUu()) + " CD!";
            }

            int var8 = var3.fancyFont.isTrue() ? db.badlionFontRenderer.a(var7, 15.0F, net.badlion.clientcommon.util.h.a.TEXT) : db.minecraft.UO().cq(var7);
            int var9 = (14 + var8) * 2;
            if (var9 > var4) {
               var4 = var9;
            }
         }

         int var11 = var2.size() * 22 + 2;
         this.bn(var4, var11);
         this.bFM.c(0.0F, 0.0F, var4, var11, this.graphicModeSettings.jg());
         byte var12 = 0;

         for (V.b var14 : var2) {
            String var15 = WY.GREEN + "READY!";
            if (var14.aUv()) {
               var15 = WY.YELLOW + asA.an(var14.aUt());
            } else if (var14.aUw()) {
               var15 = WY.RED + asA.an(var14.aUu()) + " CD!";
            }

            Vg var10 = var14.getItem();
            if (var10 != null) {
               db.iW.aes();
               db.iW.y(1.5, 1.5, 1.0);
               this.a(var10, 0, (int)(var12 / 1.5));
               db.iW.aet();
            }

            this.a(var14.aUx(), 11.0F, var12 / 2.0F + (var3.fancyFont.isTrue() ? 0 : 2), var15, new aCN(-1));
            var12 += 22;
         }

         this.aDZ();
      }
   }

   private void e(eO var1) {
      if (this.isEnabled()) {
         String var2 = WY.getTextWithoutFormattingCodes(var1.kE().ajo());

         for (V.b var4 : this.bIN) {
            var4.hB(var2);
         }
      }
   }

   @Override
   public String aDP() {
      return LC.b("Invincibility HUD");
   }

   private V.b iS(String var1) {
      return this.bIO.get(var1);
   }

   private static class a extends V.b {
      private final long bIQ;
      private final long bIR;

      public a(String var1, long var2, long var4) {
         super(var1, null, null, null);
         this.fP(true);
         this.bIQ = var2;
         this.bIR = var4;
      }

      @Override
      public long aUt() {
         return this.bIR;
      }

      @Override
      public long aUu() {
         return this.bIQ;
      }
   }

   private static class b {
      private final String bIS;
      private final String bIT;
      private final co<Long> bIU;
      private final co<Long> bIV;
      private final MutableInt bIW = new MutableInt(-1);
      private boolean bIX = false;
      private long bIY = 0L;
      private long bIZ = 0L;
      private long bJa = 0L;

      public b(String var1, String var2, co<Long> var3, co<Long> var4) {
         this.bIS = var1;
         this.bIT = var2;
         this.bIU = var3;
         this.bIV = var4;
      }

      public void hB(String var1) {
         if (this.bIT.equals(var1.replace("⚚ ", ""))) {
            this.bIY = System.currentTimeMillis();
            this.bJa = this.bIV.get();
            this.bIZ = this.bIU.get();
         }
      }

      public long aUt() {
         long var1 = System.currentTimeMillis() - this.bIY;
         return this.bIZ - var1;
      }

      public boolean aUv() {
         return this.aUt() > 0L;
      }

      public long aUu() {
         long var1 = System.currentTimeMillis() - this.bIY;
         return this.bJa - var1;
      }

      public boolean aUw() {
         return this.aUu() > 0L;
      }

      @Nullable
      public Vg getItem() {
         aoH var1 = ais.bhx.aFK().get(this.bIS);
         return var1 == null ? null : var1.BB();
      }

      public boolean asf() {
         return !this.aUw() && db.getInstance().getActiveModProfile().getSkyblockAddons().invinciblilityHudHideWhenReady.isTrue() ? false : this.bIX;
      }

      public void fP(boolean var1) {
         this.bIX = var1;
      }

      public String getId() {
         return this.bIS;
      }

      public MutableInt aUx() {
         return this.bIW;
      }
   }
}
