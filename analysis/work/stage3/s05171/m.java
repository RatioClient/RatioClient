package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;
import net.badlion.a.UI;
import net.badlion.a.XH;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Yg;
import net.badlion.a.aBu;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.akc;
import net.badlion.a.ake;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fo;

public class m extends aiP {
   private boolean bkL = false;
   private m.a bkM = null;
   private int bkN = 0;

   @aiK(
      aDT = 5
   )
   private void aEM() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      Yc var2 = db.minecraft.kA();
      if (var2 != null
         && asw.getCurrentLocation() != null
         && asw.getCurrentLocation().isInEnd()
         && var1.isEnabled()
         && var1.showEndstoneProtectorDisplay.isTrue()) {
         Yg var3 = var2.m(new XH(-689, 5, -273));
         if (var3 == null || !var3.isLoaded()) {
            this.bkL = false;
            return;
         }

         m.a var4 = null;

         for (UI var6 : var2.getEntities()) {
            if (var6.Xp()) {
               var4 = m.a.GOLEM_ALIVE;
               break;
            }
         }

         if (var4 == null) {
            var4 = m.a.detectStage();
         }

         this.bkL = true;
         if (this.bkM != var4) {
            if (var4 == m.a.NO_HEAD) {
               this.bkN = 0;
            }

            this.bkM = var4;
         }
      } else {
         this.bkL = false;
      }
   }

   public void aEN() {
      this.bkN++;
   }

   @aiG
   private void c(fo var1) {
      if (var1.lb()) {
         this.aEO();
      }
   }

   private void aEO() {
      this.bkM = null;
      this.bkN = 0;
      this.bkL = false;
   }

   private static void aEP() {
      Supplier var0 = () -> ais.bhu;
      akc.biL
         .addAll(
            Arrays.asList(
               new ajZ.a()
                  .aHW()
                  .a(ake.EQUALS, "ENDSTONE PROTECTOR DOWN!")
                  .aHU()
                  .a(() -> !((m)var0.get()).bkL && ((m)var0.get()).bkM != null)
                  .a((var1, var2) -> {
                     m var3 = (m)var0.get();
                     var3.aEO();
                     var3.bkM = m.a.NO_HEAD;
                  })
                  .aIa(),
               new ajZ.a()
                  .a(ake.EQUALS, "You feel a tremor from beneath the earth!")
                  .aHU()
                  .a(
                     () -> !((m)var0.get()).bkL && ((m)var0.get()).bkM != null
                        ? ((m)var0.get()).bkM != m.a.STAGE_5 && ((m)var0.get()).bkM != m.a.GOLEM_ALIVE
                        : false
                  )
                  .a((var1, var2) -> ((m)var0.get()).bkM = m.a.values()[((m)var0.get()).bkM.ordinal() + 1])
                  .aIa(),
               new ajZ.a()
                  .a(ake.EQUALS, "BEWARE - An Endstone Protector has risen!")
                  .aHU()
                  .a(() -> !((m)var0.get()).bkL && ((m)var0.get()).bkM != null)
                  .a((var1, var2) -> ((m)var0.get()).bkM = m.a.GOLEM_ALIVE)
                  .aIa()
            )
         );
   }

   public boolean aEQ() {
      return this.bkL;
   }

   public m.a aER() {
      return this.bkM;
   }

   public int aES() {
      return this.bkN;
   }

   static {
      aEP();
   }

   public static enum a {
      NO_HEAD(-1),
      STAGE_1(0),
      STAGE_2(1),
      STAGE_3(2),
      STAGE_4(3),
      STAGE_5(4),
      GOLEM_ALIVE(-1);

      private int blocksUp;
      private static m.a lastStage = null;
      private static Xk lastPos = null;
      private static final ExecutorService EXECUTOR = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Stage Detection Thread").build());

      private a(int var3) {
         this.blocksUp = var3;
      }

      public static m.a detectStage() {
         Yc var0 = db.minecraft.kA();
         if (var0 == null) {
            return lastStage;
         } else {
            EXECUTOR.submit(() -> {
               try {
                  if (lastStage != null && lastPos != null && var0.k(lastPos).alW().aad()) {
                     return;
                  }

                  XH var1 = new XH();

                  for (m.a var5 : values()) {
                     if (var5.blocksUp != -1) {
                        for (int var6 = -749; var6 < -602; var6++) {
                           for (int var7 = -353; var7 < -202; var7++) {
                              var1.Q(var6, 5 + var5.blocksUp, var7);
                              if (var0.k(var1).alW().aad()) {
                                 lastStage = var5;
                                 lastPos = var1;
                                 return;
                              }
                           }
                        }
                     }
                  }

                  lastStage = NO_HEAD;
                  lastPos = null;
               } catch (Throwable var8) {
                  var8.printStackTrace();
               }
            });
            return lastStage;
         }
      }
   }
}
