package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3d;

public class amX extends aiP {
   private static final Pattern aVv = Pattern.compile("Party ?> (?:\\[[\\w+]+\\] )?(?<name>\\w{3,16}): (?<msg>.+)");
   private static final aCN bzr = new aCN(0.0F, 1.0F, 0.0F, 1.0F);
   private final List<amY> bzs = new ArrayList<>();
   private final List<amZ> bzt = new ArrayList<>();
   private amW bzu = null;
   private int adj = 0;
   private Pair<asq.a, asq.a> bzv = null;
   private List<amX.a> bzw = new ArrayList<>();
   private UI bzx = null;
   private float bzy = -1.0F;

   public amX() {
      this.bzt.add(new amZ(-110, -106));
      this.bzt.add(new amZ(-106, -99));
      this.bzt.add(new amZ(-98, -99));
      this.bzt.add(new amZ(-106, -113));
      this.bzt.add(new amZ(-98, -113));
      this.bzt.add(new amZ(-94, -106));
   }

   @aiG
   private void e(fT var1) {
      if (db.minecraft.kA() == null) {
         this.bzu = null;
      }

      if (this.bzu == null) {
         this.bzv = null;
         this.bzw.clear();
      } else {
         if (aiP.getSkyblockAddons().showKuudraPearlMarkers.isTrue()
            && (this.bzu == amW.SUPPLIES || this.bzu == amW.FUEL_BALLISTA)
            && db.minecraft.UP() != null) {
            String var2 = asA.ad(db.minecraft.UP().YD());
            if (!"ENDER_PEARL".equals(var2) && !"ELLE_SUPPLIES".equals(var2)) {
               this.bzv = null;
            } else {
               this.bzv = this.aOF();
            }
         } else {
            this.bzv = null;
         }

         this.adj++;
         if (this.adj >= 5) {
            this.adj = 0;
            this.aOE();
            this.aOG();
            if (this.bzu == amW.SUPPLIES) {
               this.aOH();
            } else {
               this.bzs.clear();
            }
         }

         if (this.bzu == amW.BUILD_BALLISTA) {
            this.bzw.retainAll(this.bzw.stream().filter(amX.a::isActive).collect(Collectors.toList()));
         } else {
            this.bzw.clear();
         }
      }
   }

   private void aOE() {
      if (this.bzx != null && this.bzx.isDead()) {
         this.bzx = null;
         this.bzy = -1.0F;
      }

      double var1 = Double.NEGATIVE_INFINITY;

      for (UI var4 : db.minecraft.kA().getEntities()) {
         if (var4.WO() && var4.WP() == 30 && !(var4.lP() < var1)) {
            var1 = var4.lP();
            this.bzx = var4;
            if (this.bzx.Xs() != 1024.0F) {
               this.bzy = this.bzx.Xs();
            } else if (this.bzy == -1.0F) {
               this.bzy = 100000.0F;
            }
         }
      }
   }

   @aiG
   private void c(fY var1) {
      float var2 = var1.lY();
      if (this.bzu != null) {
         if (this.bzu == amW.SUPPLIES || this.bzu == amW.BUILD_BALLISTA) {
            for (amY var4 : this.bzs) {
               var4.cM(var2);
            }

            for (amZ var7 : this.bzt) {
               var7.cM(var2);
            }

            for (amZ var8 : this.bzt) {
               var8.dg(var2);
            }
         }

         if (this.bzu == amW.SUPPLIES) {
            this.df(var2);
         }

         if (this.bzu == amW.BUILD_BALLISTA) {
            this.de(var2);
            this.dd(var2);
         }

         if (db.minecraft.UP() != null && this.bzv != null) {
            this.a(this.bzv.getA().baH(), this.bzv.getA().baI(), var2);
            this.a(this.bzv.getB().baH(), this.bzv.getB().baI(), var2);
         }

         this.dc(var2);
      }
   }

   private void dc(float var1) {
      if (this.bzx != null && !aiP.getSkyblockAddons().showKuudraHp.isFalse()) {
         float var2 = this.bzy == -1.0F ? this.bzx.Xs() : this.bzy;
         String var3 = String.format("§c%,.0f / 100,000 ❤", var2);
         Xi var4 = this.bzx.XC();
         net.badlion.clientcommon.util.ci.a(
            (var4.aje() + var4.ajh()) / 2.0, (var4.ajf() + var4.aji()) / 2.0, (var4.ajg() + var4.ajj()) / 2.0, var3, false, true, false, true, var1
         );
      }
   }

   private void dd(float var1) {
      for (amX.a var3 : this.bzw) {
         var3.cM(var1);
      }
   }

   private void a(Vector3d var1, Integer var2, float var3) {
      double var4 = db.minecraft.UP().bV(var3) + var1.get(0);
      double var6 = db.minecraft.UP().bW(var3) + db.minecraft.UP().Zq() + var1.get(1);
      double var8 = db.minecraft.UP().bX(var3) + var1.get(2);
      net.badlion.clientcommon.util.ci.a(var4 - 0.1, var6 - 0.1, var8 - 0.1, 0.2, 0.2, 0.2, new aCN(0.0F, 0.0F, 1.0F, 1.0F), true, false, var3);
      net.badlion.clientcommon.util.ci.a(var4, var6, var8, var2.intValue() / 20.0F + "s", false, true, false, true, var3);
   }

   private Pair<asq.a, asq.a> aOF() {
      amZ var1 = null;
      double var2 = Double.MAX_VALUE;

      for (amZ var5 : this.bzt) {
         if (!var5.aOI()) {
            double var6 = var5.g(db.minecraft.UP().lO(), db.minecraft.UP().lQ());
            if (var6 < var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      return var1 == null ? null : asq.i(new Vector3d(var1.getX(), 79.0, var1.lg()));
   }

   private void de(float var1) {
      if (!aiP.getSkyblockAddons().kuudraCleanVisuals.isFalse()) {
         int var2 = 0;

         for (amZ var4 : this.bzt) {
            var2 += var4.aOJ();
         }

         var2 /= 6;
         String var6 = WY.RED.toString();
         if (var2 > 50) {
            var6 = WY.GOLD.toString();
         }

         if (var2 > 65) {
            var6 = WY.YELLOW.toString();
         }

         if (var2 > 90) {
            var6 = WY.GREEN.toString();
         }

         net.badlion.clientcommon.util.ci.a(-101.5, 82.0, -105.5, var6 + var2 + "%", false, true, false, true, 4.0F, var1);
      }
   }

   private void df(float var1) {
      if (!aiP.getSkyblockAddons().kuudraCleanVisuals.isFalse()) {
         int var2 = 0;

         for (amZ var4 : this.bzt) {
            if (var4.aOI()) {
               var2++;
            }
         }

         net.badlion.clientcommon.util.ci.a(-101.5, 80.0, -105.5, WY.YELLOW + "Collected: " + WY.GRAY + var2 + "/6", false, true, false, true, 2.0F, var1);
      }
   }

   public boolean x(UI var1) {
      if (!aiP.getSkyblockAddons().kuudraCleanVisuals.isFalse() && this.bzu != null && var1 != null && var1.WN() != null) {
         String var2 = WY.getTextWithoutFormattingCodes(var1.WN());
         return var2.equals("SUPPLIES")
            || var2.equals("HOOK CLOSER")
            || var2.equals("CLICK TO PICK UP")
            || var2.equals("Collect supply chests from the")
            || var2.equals("lava and bring them to the")
            || var2.equals("center!")
            || var2.equals("✓ SUPPLIES RECEIVED ✓")
            || var2.startsWith("PROGRESS: ")
            || var2.equals("BRING SUPPLY CHEST HERE")
            || var2.equals("SUPPLY PILE")
            || var2.equals("SNEAK + PUNCH")
            || var2.equals("CANNON")
            || var2.equals("RIGHT-CLICK TO MOUNT")
            || var2.startsWith("[Lv")
            || var2.equals("Perk Shop")
            || var2.equals("Collected: 0/6")
            || var2.equals("Collected: 1/6")
            || var2.equals("Collected: 2/6")
            || var2.equals("Collected: 3/6")
            || var2.equals("Collected: 4/6")
            || var2.equals("Collected: 5/6")
            || var2.equals("Collected: 6/6");
      } else {
         return false;
      }
   }

   private void aOG() {
      for (amZ var2 : this.bzt) {
         var2.update();
      }
   }

   public void aOH() {
      this.bzs.clear();

      for (UI var2 : db.minecraft.kA().getEntities()) {
         if (var2.zM()
            && var2.Xf()
            && !var2.isDead()
            && var2.Xs() == 20.0F
            && var2.getHeight() == 1.95F
            && var2.WH() == 0.0F
            && !(var2.lP() > 77.0)
            && !(var2.lP() < 75.0)) {
            boolean var3 = false;

            for (amY var5 : this.bzs) {
               if (var5.F(var2)) {
                  var3 = true;
                  break;
               }
            }

            if (!var3) {
               this.bzs.add(new amY(var2));
            }
         }
      }
   }

   @aiG
   private void g(eO var1) {
      String var2 = var1.kE().ajp();
      if (var2.equals("[NPC] Elle: Okay adventurers, I will go and fish up Kuudra!")) {
         this.bzu = amW.SUPPLIES;
      }

      if (var2.equals("[NPC] Elle: OMG! Great work collecting my supplies!")) {
         this.bzu = amW.BUILD_BALLISTA;
      }

      if (var2.equals("[NPC] Elle: Phew! The Ballista is finally ready! It should be strong enough to tank Kuudra's blows now!")) {
         this.bzu = amW.FUEL_BALLISTA;
      }

      if (var2.endsWith("recovered a Fuel Cell and charged the Ballista! (100%)")) {
         this.bzu = amW.SHOOT_KUUDRA;
      }

      if (var2.equals("[NPC] Elle: What just happened!? Is this Kuudra's real lair?")) {
         this.bzu = amW.KILL_KUUDRA;
      }

      if (var2.equals("[NPC] Elle: POW! SURELY THAT'S IT! I don't think he has any more in him!")
         || var2.contains("        KUUDRA DOWN!")
         || var2.contains("        DEFEAT")) {
         this.bzu = null;

         for (amZ var4 : this.bzt) {
            var4.reset();
         }
      }

      if (var2.equals("Your Fresh Tools Perk bonus doubles your building speed for the next 10 seconds!")
         && aiP.getSkyblockAddons().kuudraFreshToolsVisual.isTrue()) {
         db.minecraft.UP().dP("/pc FRESH!");
      }

      if (this.bzu == amW.BUILD_BALLISTA && aiP.getSkyblockAddons().kuudraFreshToolsVisual.isTrue()) {
         Matcher var7 = aVv.matcher(var2);
         if (var7.matches()) {
            String var8 = var7.group("name");
            String var5 = var7.group("msg");
            if (var5.startsWith("FRESH!")) {
               UP var6 = db.minecraft.kA().eU(var8);
               if (var6 != null) {
                  this.bzw.add(new amX.a(var6, System.currentTimeMillis() + 10000L));
               }
            }
         }
      }
   }

   private static class a {
      private final UP ri;
      private final long bzz;

      public a(UP var1, long var2) {
         this.ri = var1;
         this.bzz = var2;
      }

      public boolean isActive() {
         return System.currentTimeMillis() < this.bzz;
      }

      public void cM(float var1) {
         if (!this.ri.lb()) {
            net.badlion.clientcommon.util.ci.a(this.ri, 1.0, 2.0, amX.bzr, 3.0F, false, false, var1);
         }
      }
   }
}
