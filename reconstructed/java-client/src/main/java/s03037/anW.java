package net.badlion.a;
import mc.*;


import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;

public class anW extends aiP {
   private static final String bCN = "blc/skyblock/rift/buttonlocations.json";
   private static final Logger LOGGER = LogManager.getLogger(anW.class);
   private static final aCN bqK = new aCN(-65536);
   private static final aCN bCO = new aCN(1694433280);
   private final List<Vector3i> buttons = new ArrayList<>();
   private final Set<Vector3i> bCP = new HashSet<>();
   private boolean bCQ = false;
   @aiG
   private final ajZ.a bCR = new ajZ.a().aHW().b(Pattern.compile("You have hit \\d{1,2}/56 of the wooden buttons!")).a((java.util.function.BiConsumer<net.badlion.a.aka, java.util.regex.Matcher>)(var1x, var2x) -> this.aQU());
   @aiG
   private final ajZ.a bCS = new ajZ.a().aHW().a(ake.EQUALS, "You've hit all 56 wooden buttons!").a((java.util.function.BiConsumer<net.badlion.a.aka, java.util.regex.Matcher>)(var1x, var2x) -> this.aQU());

   public anW() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/rift/buttonlocations.json");
      if (var1 != null) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            for (int[] var6 : (List<int[]>)db.iQ.fromJson(var2, new anX(this).getType())) {
               this.buttons.add(new Vector3i(var6[0], var6[1], var6[2]));
            }
         } catch (Exception var17) {
            LOGGER.error("An error occurred while trying to load the buttons enigma file!", var17);
         }
      } else {
         LOGGER.error("Unable to load the buttons enigma file!");
      }
   }

   @aiG
   private void e(fY var1) {
      float var2 = var1.lY();
      if (this.bCQ) {
         ais var3 = aiP.getSkyblockAddons();
         if (!var3.riftButtonsHelper.isFalse()) {
            for (Vector3i var5 : this.buttons) {
               if (!this.bCP.contains(var5)) {
                  net.badlion.clientcommon.util.ci.a(var5.x, var5.y, var5.z, 1.0, 1.0, 1.0, bCO, true, 1.0F, true, var2);
                  net.badlion.clientcommon.util.ci.a(var5.x, var5.y, var5.z, 1.0, 1.0, 1.0, bqK, false, 3.0F, false, var2);
               }
            }
         }
      }
   }

   private void aQU() {
      this.bCQ = true;
      db.jp.b(() -> {
         Yc var1 = db.minecraft.kA();
         if (var1 != null) {
            for (Vector3i var3 : this.buttons) {
               if (!this.bCP.contains(var3) && var1.k(db.minecraft.Vr().T(var3.x, var3.y, var3.z)).amb()) {
                  this.bCP.add(var3);
               }
            }
         }
      }, 100L);
   }

   public void B(Xk var1) {
      if (var1 != null) {
         Vector3i var2 = new Vector3i(var1.getX(), var1.getY(), var1.getZ());
         if (this.buttons.contains(var2)) {
            this.bCP.add(var2);
         }
      }
   }

   @aiG
   private void b(fo var1) {
      if (var1.lb()) {
         this.bCP.clear();
         this.bCQ = false;
      }
   }
}
