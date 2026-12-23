package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import net.badlion.a.OG;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Xk;
import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.aHY;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fo;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.ci;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;

public class b extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.class);
   private static final aCN bjw = new aCN(1.0F, 0.0F, 0.0F, 0.0F);
   private final ArrayList<net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a> bjx = new ArrayList<>();
   @aiG
   private final ajZ.a bjy = new ajZ.a()
      .aHW()
      .a(ake.EQUALS, "A Vanquisher is spawning nearby!")
      .a((var1, var2) -> this.b(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR.VANQUISHER));
   @aiG
   private final ajZ.a bjz = new ajZ.a()
      .aHW()
      .a(ake.EQUALS, "RARE DROP! Nether Star")
      .a((var1, var2) -> this.d(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR.VANQUISHER));

   @aiG
   private void a(fY var1) {
      float var2 = db.minecraft.UR().ake();

      for (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a var4 : this.bjx) {
         var4.cM(var2);
      }
   }

   @aiG
   private void d(fT var1) {
      Iterator var2 = this.bjx.iterator();

      while (var2.hasNext()) {
         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a var3 = (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a)var2.next();
         if (var3.aEk() || this.a(var3.bjC)) {
            var2.remove();
         }
      }
   }

   @aiG
   private void a(fo var1) {
      if (var1.kw().lb()) {
         this.bjx.clear();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      switch (var1) {
         case SLAYER_BOSS:
            return !var2.locationShareShareSlayers.isTrue();
         case VANQUISHER:
            return !var2.locationShareShareVanquishers.isTrue();
         case INQUISITOR:
            return !var2.locationShareShareInquisitors.isTrue();
         default:
            throw new IllegalStateException();
      }
   }

   public void b(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR var1) {
      if (!this.a(var1)) {
         if (!this.c(var1)) {
            Xk var2 = this.aEh();
            UP var3 = db.minecraft.UP();
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a var4 = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a(
               var3.getName(), var2, var1
            );
            this.bjx.add(var4);
            OG var5 = db.getInstance().fl();
            boolean var6 = var5.Ru() != null && var5.Rv() != null;
            if (var6) {
               net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.c var7 = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.c(
                  true, var3.getName(), var1, new Vector3i(var2.getX(), var2.getY(), var2.getZ())
               );
               var5.Rx().a(var5.Rv(), new aHY("skyblock-auto-location-share", db.iR.toJson(var7)));
            }
         }
      }
   }

   private boolean c(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR var1) {
      UP var2 = db.minecraft.UP();

      for (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a var4 : this.bjx) {
         if (var4.bjC == var1 && var4.user.equals(var2.getName())) {
            return true;
         }
      }

      return false;
   }

   public void d(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR var1) {
      if (!this.a(var1)) {
         UP var2 = db.minecraft.UP();
         boolean var3 = false;
         Iterator var4 = this.bjx.iterator();

         while (var4.hasNext()) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a var5 = (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a)var4.next();
            if (var5.bjC == var1 && var5.user.equals(var2.getName())) {
               var4.remove();
               var3 = true;
            }
         }

         if (var3) {
            OG var7 = db.getInstance().fl();
            boolean var8 = var7.Ru() != null && var7.Rv() != null;
            if (var8) {
               net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.c var6 = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.c(
                  false, var2.getName(), var1, null
               );
               var7.Rx().a(var7.Rv(), new aHY("skyblock-auto-location-share", db.iR.toJson(var6)));
            }
         }
      }
   }

   private Xk aEh() {
      UP var1 = db.minecraft.UP();
      return db.minecraft.Vr().T((int)Math.floor(var1.lO()), (int)Math.floor(var1.lP()), (int)Math.floor(var1.lQ()));
   }

   public void h(UUID var1, String var2) {
      boolean var3 = var1.equals(Launch.BADLION_UUID);
      if (!var3) {
         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.c var4;
         try {
            var4 = (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.c)db.iR
               .fromJson(var2, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.c.class);
         } catch (Exception var6) {
            LOGGER.info("Party member version mismatch!");
            LOGGER.catching(var6);
            return;
         }

         db.jp
            .b(
               () -> {
                  if (var4.isNewWaypoint) {
                     Xk var2x = db.minecraft.Vr().T(var4.waypointPosition.get(0), var4.waypointPosition.get(1), var4.waypointPosition.get(2));
                     this.bjx.add(new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a(var4.ownerName, var2x, var4.waypointType));
                     ais var3x = db.getInstance().getActiveModProfile().getSkyblockAddons();
                     if (var4.waypointType == net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR.INQUISITOR
                        && var3x.locationShareShareInquisitors.isTrue()
                        && var3x.locationShareAlertOnInquis.isTrue()) {
                        ais.bha.a(u.a.INQUISITOR_SPAWN, System.currentTimeMillis());
                     }
                  } else {
                     Iterator var4x = this.bjx.iterator();

                     while (var4x.hasNext()) {
                        net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a var5 = (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.a)var4x.next();
                        if (var5.bjC == var4.waypointType && var5.user.equals(var4.ownerName)) {
                           var4x.remove();
                        }
                     }
                  }
               },
               0L
            );
      }
   }

   public static class a {
      private final String user;
      private final Xk bjB;
      private final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR bjC;
      private final long bjD;

      public a(String var1, Xk var2, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR var3) {
         this.user = var1;
         this.bjB = var2;
         this.bjC = var3;
         this.bjD = System.currentTimeMillis();
      }

      public void cM(float var1) {
         double var2 = this.aEj();
         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bjw.dL(XG.O((int)(var2 - 5.0) * 20, 100, 255));
         ci.a(this.bjB, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bjw, false, true, var1);
         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bjw.dL(XG.O((int)(var2 - 5.0) * 10, 50, 100));
         ci.a(this.bjB, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bjw, true, true, var1);
         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bjw.dL(XG.O((int)(var2 - 5.0) * 10, 0, 100));
         ci.b(this.bjB, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bjw, true, true, var1);
         String var4 = WY.GOLD + this.user + "'s " + WY.WHITE + this.bjC.getRenderString();
         ci.a(this.bjB.getX() + 0.5, this.bjB.getY() + 1.5, this.bjB.getZ() + 0.5, var4, false, true, false, true, var1);
      }

      private double aEj() {
         UP var1 = db.minecraft.UP();
         return XG.distance(this.bjB.getX(), this.bjB.getY(), this.bjB.getZ(), var1.lO(), var1.lP(), var1.lQ());
      }

      public boolean aEk() {
         return System.currentTimeMillis() - this.bjD > 180000L;
      }
   }

   public static enum bR {
      SLAYER_BOSS,
      INQUISITOR,
      VANQUISHER;

      // $VF: Unable to simplify switch on enum
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public String getRenderString() {
         switch (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.c.bjA[this.ordinal()]) {
            case 1:
               return "Slayer Boss";
            case 2:
               return "Vanquisher";
            case 3:
               return "Inquisitor";
            default:
               throw new IllegalStateException();
         }
      }
   }

   @aBN
   private static class c {
      public final boolean isNewWaypoint;
      public final String ownerName;
      public final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR waypointType;
      public final Vector3i waypointPosition;

      public c(boolean var1, String var2, net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b.bR var3, Vector3i var4) {
         this.isNewWaypoint = var1;
         this.ownerName = var2;
         this.waypointType = var3;
         this.waypointPosition = var4;
      }
   }
}
