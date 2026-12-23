package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3d;

public class amc {
   private static final List<amc.a> bwM = new ArrayList<>();
   private static int adj = 0;
   private static alH bvZ = null;

   public static void cZ(float var0) {
      List var1 = ais.biq.aMD();
      ais.biq.aMz().forEach(var2 -> ais.biq.aMC().a(var2, var0, var1));
      ais.biq.aMI().ifPresent(var2 -> var2.aMh().forEach(var2x -> ais.biq.aMC().a(var2x, var0, var1)));
   }

   public static void KO() {
      Yc var0 = db.minecraft.kA();
      if (var0 == null) {
         aMq();
      } else if (db.minecraft.UP() != null) {
         UP var1 = db.minecraft.UP();
         alH var2 = ais.biq.aMF().orElse(null);
         if (var2 != bvZ) {
            bvZ = var2;
            aMq();
         }

         ais.biq.aMB().KO();
         adj++;
         if (adj > 100) {
            ais.biq.aMu();
            adj = 0;
         }

         if (adj % 5 == 0) {
            ais.biq.aMz().forEach(var0x -> ais.biq.aMC().i(var0x));
            ais.biq.aMI().ifPresent(var0x -> var0x.aMh().forEach(var0xx -> ais.biq.aMC().i(var0xx)));
            if (!ais.biq.aMB().aMP() && var2 != null && var2.aLS()) {
               ais.biq.aMz().forEach(var3x -> {
                  if (!var3x.aMV().isEmpty()) {
                     Pair var4x = var3x.aMV().get(var3x.aMV().size() - 1);
                     aml var5x = (aml)var4x.getA();
                     boolean var6 = var5x == aml.SKULL;
                     if (var5x == aml.ITEM_DROP || var6) {
                        int[] var7 = var2.h((int[])var4x.getB());
                        double var8 = Math.pow(var1.lO() - var7[0], 2.0) + Math.pow(var1.lP() - var7[1], 2.0) + Math.pow(var1.lQ() - var7[2], 2.0);
                        if (var8 < 25.0) {
                           if (var6) {
                              XX var10 = var0.k(db.minecraft.Vr().T(var7[0], var7[1], var7[2]));
                              if (!var10.akK()) {
                                 return;
                              }
                           }

                           ais.biq.a(var7, var6);
                        }
                     }
                  }
               });
            }
         }

         Iterator var3 = bwM.iterator();

         while (var3.hasNext()) {
            amc.a var4 = (amc.a)var3.next();
            if (var4.aMs().isDead()) {
               var3.remove();
               int[] var5 = new int[]{(int)Math.floor(var1.lO()), (int)var1.lP(), (int)Math.floor(var1.lQ())};
               a(var5, var4.aMt());
            }
         }
      }
   }

   public static void aMq() {
      if (ais.biq.aMB().aMP()) {
         ais.biq.aMB().aMK();
         if (db.minecraft.UP() != null) {
            Xl var0 = net.badlion.clientcommon.util.ab.a(LC.b("{0}[BLC] {1}✕ Cancelled route recording: No longer in room", WY.AQUA, WY.RED), WY.RED);
            db.minecraft.UP().f(var0);
         }
      }

      ais.biq.aME();
      ais.biq.b(null);
   }

   public static void a(Xk var0, XW var1) {
      if (!var1.akK()) {
         Optional var2 = var1.alU();
         if (var2.isPresent()) {
            UX var3 = (UX)var2.get();
            amu var4 = amu.from(var3);
            int[] var5 = new int[]{var0.getX(), var0.getY(), var0.getZ()};
            ais.biq.aMB().a(var5, aml.BREAK_BLOCK);
            ais.biq.aMB().a(var4, var5);
            ais.biq.m(var5);
         }
      }
   }

   public static void x(Xk var0) {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         String var2 = asA.ad(var1.YD());
         if (var2 != null
            && (
               var2.equals("ASPECT_OF_THE_END")
                  || var2.equals("ASPECT_OF_THE_VOID")
                  || var2.equals("NECRONS_BLADE")
                  || var2.equals("HYPERION")
                  || var2.equals("ASTRAEA")
                  || var2.equals("VALKYRIE")
                  || var2.equals("SCYLLA")
            )) {
            ais.biq.aMB().aMM();
         }

         if (var0 != null) {
            XX var3 = db.minecraft.kA().k(var0);
            int[] var4 = new int[]{var0.getX(), var0.getY(), var0.getZ()};
            if (var3.amx()) {
               ais.biq.aMB().a(var4, aml.CHEST);
               ais.biq.a(var4, true);
               aqR.aXG().b(var4, aml.CHEST);
            }

            if (var3.alW().aad()) {
               ais.biq.aMB().a(var4, aml.SKULL);
               ais.biq.a(var4, true);
               aqR.aXG().b(var4, aml.SKULL);
            }

            if (var3.alW().alk()) {
               ais.biq.aMB().a(var4, aml.LEVER);
               ais.biq.m(var4);
               aqR.aXG().b(var4, aml.LEVER);
            }

            if (var3.alW().ali()) {
               ais.biq.aMB().a(var4, aml.MUSHROOM);
               ais.biq.m(var4);
               aqR.aXG().b(var4, aml.MUSHROOM);
            }
         }
      }
   }

   public static void B(UI var0) {
      if (var0.WW()) {
         Vg var1 = var0.WY();
         if (var1 != null) {
            String var2 = var1.getDisplayName();

            for (String var4 : net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.bGX) {
               if (var2.contains(var4)) {
                  C(var0);
               }
            }
         }
      }
   }

   public static void C(UI var0) {
      int[] var1 = new int[]{(int)var0.lO(), (int)var0.lP(), (int)var0.lQ()};
      ais.biq.aMB().a(var1, aml.ITEM_DROP);
      alH var2 = ais.biq.aMF().orElse(null);
      if (!ais.biq.aMB().aMP() && var2 != null && var2.aLS()) {
         int[][] var3 = new int[][]{null};
         double[] var4 = new double[]{100.0};
         ais.biq.aMz().forEach(var4x -> {
            if (!var4x.aMV().isEmpty()) {
               Pair var5 = var4x.aMV().get(var4x.aMV().size() - 1);
               if (var5.getA() == aml.ITEM_DROP) {
                  int[] var6 = var2.h((int[])var5.getB());
                  double var7 = Math.pow(var1[0] - var6[0], 2.0) + Math.pow(var1[1] - var6[1], 2.0) + Math.pow(var1[2] - var6[2], 2.0);
                  if (var7 < var4[0]) {
                     var3[0] = var6;
                     var4[0] = var7;
                  }
               }
            }
         });
         if (var3[0] == null) {
            ais.biq.m(var1);
            aqR.aXG().b(var1, aml.ITEM_DROP);
         } else {
            ais.biq.m(var3[0]);
            aqR.aXG().b(new int[]{var3[0][0], var3[0][1], var3[0][2]}, aml.ITEM_DROP);
         }
      }
   }

   public static void b(fR var0) {
      if (var0.lR() == 1.0F
         && XG.F(var0.lS(), 0.53968, 1.0E-4)
         && (var0.lM().equals("mob.enderdragon.hit") || var0.lM().equals("entity.ender_dragon.hurt") || var0.lM().equals("entity.enderdragon.hurt"))) {
         int[] var1 = new int[]{(int)Math.round(var0.lO()) - 1, (int)var0.lP() - 1, (int)Math.round(var0.lQ()) - 1};
         j(var1);
      }

      if (var0.lR() == 1.0F && var0.lS() != 1.0F && var0.lS() > 0.76 && (var0.lM().equals("random.explode") || var0.lM().equals("entity.generic.explode"))) {
         int[] var2 = new int[]{(int)Math.round(var0.lO()) - 1, (int)var0.lP(), (int)Math.round(var0.lQ()) - 1};
         k(var2);
      }

      if (var0.lM().equals("mob.bat.death") || var0.lM().equals("entity.bat.death")) {
         int[] var3 = new int[]{(int)Math.round(var0.lO()) - 1, (int)var0.lP(), (int)Math.round(var0.lQ()) - 1};
         l(var3);
         aqR.aXG().b(var3, aml.BAT);
      }
   }

   public static void aMr() {
      ais.biq.aMr();
   }

   public static void d(fo var0) {
      UP var1 = db.minecraft.UP();
      UI var2 = var0.kw();
      if (var2.XK() && var1 != null) {
         if (!(var2.a(new Vector3d(asA.bbe())) > 25.0)) {
            ais.biq.aMB().aMQ().ifPresent(var1x -> bwM.add(new amc.a(var2, var1x)));
         }
      }
   }

   private static void j(int[] var0) {
      ais.biq.aMB().a(var0, aml.ETHERWARP);
      ais.biq.m(var0);
   }

   private static void k(int[] var0) {
      ais.biq.aMB().a(var0, aml.TNT);
      ais.biq.m(var0);
   }

   private static void l(int[] var0) {
      ais.biq.aMB().a(var0, aml.BAT);
      ais.biq.m(var0);
   }

   private static void a(int[] var0, amh var1) {
      ais.biq.aMB().a(var0, aml.PEARL, var1);
      ais.biq.m(var0);
      ais.biq.aMB().aMN();
   }

   private static class a {
      private final UI bwN;
      private final amh bwO;

      public a(UI var1, amh var2) {
         this.bwN = var1;
         this.bwO = var2;
      }

      public UI aMs() {
         return this.bwN;
      }

      public amh aMt() {
         return this.bwO;
      }
   }
}
