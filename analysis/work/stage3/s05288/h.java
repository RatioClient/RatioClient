package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.badlion.a.UP;
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.Ys;
import net.badlion.a.aCN;
import net.badlion.a.afn;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.eP;
import net.badlion.a.fY;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.cB;
import net.badlion.clientcommon.util.ci;

public class h extends Ys {
   private transient ais bGf;
   private final transient List<h.a> bGg = new ArrayList<>();
   private transient boolean bGh = false;
   private transient boolean bGi = false;

   public h() {
      super("Chat Location Mod", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public boolean isEnabled() {
      return this.bGf.isEnabled() && this.bGf.enableSendChatLocation.isTrue();
   }

   @Override
   public void init() {
      this.bGf = this.getActiveModProfile().getSkyblockAddons();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_SENT);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof eO && this.bGi) {
         String var2 = ((eO)var1).kE().ajo();
         if (var2.equals("Unknown command. Type \"/help\" for help.")) {
            var1.setCancelled(true);
            this.bGi = false;
         }
      }

      if (var1 instanceof eP) {
         String var8 = ((eP)var1).kH();
         if (var8.replace("/", "").toLowerCase(Locale.ROOT).equals(this.bGf.sendChatLocationCommand.toLowerCase(Locale.ROOT))) {
            this.aTd();
            this.bGi = true;
         }
      }

      if (var1 instanceof fY && !this.bGg.isEmpty() && (this.bGh || this.bGf.enableChatLocationWaypoints.isTrue())) {
         float var9 = db.minecraft.UR().ake();
         Vw var3 = db.minecraft.getRenderManager();
         Iterator var4 = this.bGg.iterator();

         while (var4.hasNext()) {
            h.a var5 = (h.a)var4.next();
            long var6 = System.currentTimeMillis();
            if (var5.bGj + this.bGf.waypointLength.doubleValue() * 60000.0 < var6) {
               var4.remove();
            } else {
               ci.a(var5.x, var5.y, var5.z, 1.0, 1.0, 1.0, this.bGf.dwarvenMinesWaypointBackground, true, false, var9);
               ci.a(var5.x, var5.y, var5.z, this.bGf.dwarvenMinesWaypointBackground, true, var9);
               this.a(var3, var5);
            }
         }
      }
   }

   private void a(Vw var1, h.a var2) {
      double var3 = var2.x - var1.acs();
      double var5 = var2.y - var1.act();
      double var7 = var2.z - var1.acu();
      double var9 = Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
      String var11 = "[" + (int)var9 + "m§r";
      double var12 = db.minecraft.getGameSettings().agq() * 12;
      if (var9 > var12) {
         var3 = var3 / var9 * var12;
         var5 = var5 / var9 * var12;
         var7 = var7 / var9 * var12;
         var9 = var12;
      }

      float var14 = ((float)var9 * 0.1F + 1.0F) * 0.0266F;
      aCN var15 = this.bGf.dwarvenMinesWaypointText;
      aCN var16 = this.bGf.dwarvenMinesWaypointBackground;
      ArrayList var17 = new ArrayList();
      String var18 = var2.name;
      var17.add(new cB.a(var18, var15));
      var18 = WY.getTextWithoutFormattingCodes(var11);
      var17.add(new cB.a(var18, this.bGf.dwarvenMinesWaypointsDistanceColor));
      var18 = "]";
      var17.add(new cB.a(var18, var15));
      cB.a(
         var17,
         this.bGf.dwarvenMinesWaypointsBadlionFont.booleanValue(),
         this.bGf.dwarvenMinesWaypointsTextShadow.booleanValue(),
         var3 + 0.5,
         var5 + 2.5,
         var7 + 0.5,
         var14 / 1.5,
         var16
      );
      if (var2.location != null) {
         ArrayList var19 = new ArrayList();
         var19.add(new cB.a(var2.location, var15));
         cB.a(
            var19,
            this.bGf.dwarvenMinesWaypointsBadlionFont.booleanValue(),
            this.bGf.dwarvenMinesWaypointsTextShadow.booleanValue(),
            var3 + 0.5,
            var5 + 1.8F,
            var7 + 0.5,
            var14 / 2.0F,
            var16
         );
      }
   }

   public void aTd() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         var1.dP("x: " + (int)var1.lO() + ", y: " + (int)var1.lP() + ", z: " + (int)var1.lQ());
      }
   }

   public void a(String var1, float var2, float var3, float var4, String var5) {
      UP var6 = db.minecraft.UP();
      if (var6 == null || !this.bGf.enableAddOwnChatLocation.isFalse() || !var1.equals(var6.getName())) {
         var1 = afn.nickManager.apply(var1);
         this.bGg.add(new h.a(var1, (int)var2, (int)var3, (int)var4, var5));
         var6.f(net.badlion.clientcommon.util.ab.mp(WY.GRAY + "Loaded waypoint from " + WY.GOLD + var1));
      }
   }

   public void fN(boolean var1) {
      this.bGh = var1;
   }

   public boolean aTe() {
      return this.bGh;
   }

   public class a {
      public String name;
      public String location;
      public int x;
      public int y;
      public int z;
      public long bGj;

      public a(String var2, int var3, int var4, int var5, String var6) {
         this.name = var2;
         this.x = var3;
         this.y = var4;
         this.z = var5;
         this.bGj = System.currentTimeMillis();
         this.location = var6;
      }
   }
}
