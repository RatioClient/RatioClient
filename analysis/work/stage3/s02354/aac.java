package net.badlion.a;
import mc.*;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aac implements ZS {
   private static final Logger LOGGER = LogManager.getLogger(aac.class);

   @Override
   public Yl r(Yl var1) {
      var1.registerMods();
      var1.clearBoxes();
      int var2 = var1.getLastDisplayWidth();
      int var3 = var1.getLastDisplayHeight();
      db.getInstance().getModProfileManager().aon().j(var2, var3);
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();

      for (Yq var7 : var1.getAllMods()) {
         if (!var7.getName().isEmpty()) {
            if (var7 instanceof net.badlion.clientcommon.mods.render.aO) {
               net.badlion.clientcommon.mods.render.aO var8 = (net.badlion.clientcommon.mods.render.aO)var7;
               if (var8.isLocked()) {
                  var4.add(var8);
               } else {
                  var5.addAll(var8.getChildMods());
               }
            } else if (var7 instanceof net.badlion.clientcommon.mods.render.bF) {
               var5.add((net.badlion.clientcommon.mods.render.bF)var7);
            }
         }
      }

      for (net.badlion.clientcommon.mods.render.aO var16 : var4) {
         ArrayList var19 = new ArrayList();

         try {
            Field var9 = Ys.class.getDeclaredField("enabled");
            if (!var9.isAccessible()) {
               var9.setAccessible(true);
            }

            for (net.badlion.clientcommon.mods.render.bF var11 : var16.getChildMods()) {
               if (var9.getBoolean(var11)) {
                  var19.add(var11);
               }
            }

            if (var19.size() > 0) {
               h var24 = this.a(var19, new ArrayList<>(), var2, var3);
               var24.setIdentifier(var16.getName());
               var24.setEditable(false);
               var1.addBox(var24);
            }
         } catch (Exception var13) {
            LOGGER.error(var13);
         }
      }

      HashMap var15 = new HashMap();

      for (net.badlion.clientcommon.mods.render.bF var20 : var5) {
         if (var20.mz() == null && var20.bfu() != null && var20.bfv() != null) {
            int var22 = (int)Math.round(var20.gW(var2));
            int var25 = (int)Math.round(var20.gX(var3));
            int var27 = (int)Math.round(var20.gY(var2));
            int var12 = (int)Math.round(var20.gZ(var3));
            if (var22 + var27 <= var1.getLastDisplayWidth() && var25 + var12 <= var1.getLastDisplayHeight()) {
               if (var20.bfw().nd().size() != 0 && var20.apI()) {
                  var15.put(var20.getName(), var20);
               } else {
                  this.a(var1, var20, var2, var3);
               }
            }
         }
      }

      ArrayList var18 = new ArrayList(var15.keySet());

      while (!var18.isEmpty()) {
         ArrayList var21 = new ArrayList();
         net.badlion.clientcommon.mods.render.bF var23 = (net.badlion.clientcommon.mods.render.bF)var15.get(var18.get(0));
         var18.remove(var23.getName());
         this.a(var21, var15, var23);
         if (var21.size() > 1) {
            h var26 = this.a(var21, var18, var2, var3);
            var1.addBox(var26);
         } else if (var21.size() == 1) {
            this.a(var1, (net.badlion.clientcommon.mods.render.bF)var21.get(0), var2, var3);
         }
      }

      return var1;
   }

   private void a(Yl var1, net.badlion.clientcommon.mods.render.bF var2, int var3, int var4) {
      int var5 = (int)Math.round(var2.gW(var3));
      int var6 = (int)Math.round(var2.gX(var4));
      int var7 = (int)Math.round(var2.gY(var3));
      int var8 = (int)Math.round(var2.gZ(var4));
      l var9 = l.fromDisplay(var5 + var7 / 2.0, var6 + var8 / 2.0);
      float var10 = var9.getRelativeX(var5, var7);
      float var11 = var9.getRelativeY(var6, var8);
      LOGGER.debug("Old Width: " + var2.gY(var3) + " Old Height: " + var2.gZ(var4) + " screenWidth: " + var3 + " screenHeight: " + var4);
      LOGGER.debug(
         "Moving "
            + var2.getName()
            + " Quadrant: "
            + var9.name()
            + " x: "
            + var5
            + " y: "
            + var6
            + " width: "
            + var7
            + " height: "
            + var8
            + " xPos: "
            + var10
            + " yPos: "
            + var11
      );
      net.badlion.a.b var12 = new net.badlion.a.b(var9, var10, var11, var7, var8, var3, var4);
      var12.setSize(this.a(var2, var8, var7), var8);
      var12.setIdentifier(var2.getName());
      var2.g(var12);
      var1.addBox(var12);
   }

   private void a(
      List<net.badlion.clientcommon.mods.render.bF> var1,
      Map<String, net.badlion.clientcommon.mods.render.bF> var2,
      net.badlion.clientcommon.mods.render.bF var3
   ) {
      var1.add(var3);

      for (String var5 : var3.bfw().nd().keySet()) {
         if (var5.equals("ItemInfo")) {
            var5 = "Item Info";
         }

         net.badlion.clientcommon.mods.render.bF var6 = (net.badlion.clientcommon.mods.render.bF)var2.get(var5);
         if (var6 != null && var6.apI() && !var1.contains(var6)) {
            this.a(var1, var2, var6);
         }
      }
   }

   private h a(List<? extends net.badlion.clientcommon.mods.render.bF> var1, List<String> var2, int var3, int var4) {
      int var5 = Integer.MAX_VALUE;
      int var6 = Integer.MIN_VALUE;
      int var7 = Integer.MAX_VALUE;
      int var8 = Integer.MIN_VALUE;

      for (net.badlion.clientcommon.mods.render.bF var10 : var1) {
         int var11 = (int)Math.round(var10.gW(var3));
         int var12 = (int)Math.round(var10.gX(var4));
         int var13 = (int)Math.round(var10.gY(var3));
         int var14 = (int)Math.round(var10.gZ(var4));
         var13 = this.a(var10, var14, var13);
         var5 = Math.min(var5, var11);
         var7 = Math.min(var7, var12);
         var6 = Math.max(var6, var11 + var13);
         var8 = Math.max(var8, var12 + var14);
         var2.remove(var10.getName());
      }

      int var27 = var6 - var5;
      int var28 = var8 - var7;
      int var29 = var5 + var27 / 2;
      int var30 = var7 + var28 / 2;
      ArrayList var32 = new ArrayList();

      for (net.badlion.clientcommon.mods.render.bF var15 : var1) {
         double var16 = var15.gW(var3) - var5;
         double var18 = var15.gX(var4) - var7;
         int var20 = (int)Math.round(var15.gZ(var4));
         int var21 = (int)Math.round(var15.gY(var3));
         var21 = this.a(var15, var20, var21);
         float var22 = (float)var16 / var27;
         float var23 = (float)var18 / var28;
         float var24 = (float)var21 / var27;
         float var25 = (float)var20 / var28;
         i var26 = new i(var22, var23, var24, var25);
         var32.add(var26);
         var26.setIdentifier(var15.getName());
         LOGGER.debug("Moving " + var15.getName() + " Grouped x: " + var22 + " y: " + var23 + " width: " + var24 + " height: " + var25);
      }

      l var34 = l.fromDisplay(var29, var30);
      float var35 = var34.getRelativeX(var5, var27);
      float var36 = var34.getRelativeY(var7, var28);
      LOGGER.debug("Moving Grouped Quadrant: " + var34.name() + " minX: " + var5 + " minY: " + var7 + " x: " + var35 + " y: " + var36);
      return new h(var32, var34, var35, var36, var27, var28, var3, var4);
   }

   private int a(net.badlion.clientcommon.mods.render.bF var1, int var2, int var3) {
      if (var1.bfB() == gb.TEXT && var1.aSu().size() == 2) {
         var1.aSw();
         f var4 = var1.aDS();
         double var5 = (double)var4.getWidth() / var4.getHeight();
         return (int)Math.round(var2 * var5);
      } else {
         return var3;
      }
   }
}
