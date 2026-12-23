package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import org.joml.Vector2i;

public class akS {
   public static final HashSet<Integer> btN = new HashSet<>(
      Arrays.asList(100, 103, 104, 105, 106, 200, 300, 301, 400, 700, 1800, 3507, 4300, 4800, 7900, 8200, 9800, 9801, 9803, 15907, 15909, 15915)
   );
   public static final double btO = Math.PI / 180.0;
   public static final double btP = 180.0 / Math.PI;
   private static final Ve btQ = db.minecraft.UW().b(UX.OBSIDIAN).kC();
   private static final Ve btR = db.minecraft.UW().b(UX.STONE).kC();

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Vector2i a(alJ var0, List<net.badlion.a.ama> var1) {
      if (var0 == null) {
         return null;
      } else {
         TreeSet var2 = new TreeSet();
         TreeSet var3 = new TreeSet();

         for (net.badlion.a.ama var5 : var1) {
            var2.add((int)var5.aMa());
            var3.add((int)var5.aMb());
         }

         switch (var0) {
            case NORTH_WEST:
               return new Vector2i((Integer)var2.first(), (Integer)var3.first());
            case NORTH_EAST:
               return new Vector2i((Integer)var2.last() + 30, (Integer)var3.first());
            case SOUTH_EAST:
               return new Vector2i((Integer)var2.last() + 30, (Integer)var3.last() + 30);
            case SOUTH_WEST:
               return new Vector2i((Integer)var2.first(), (Integer)var3.last() + 30);
            default:
               return null;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Xk a(Xk var0, alJ var1, Vector2i var2) {
      double var3 = 0.0;
      double var5 = 0.0;
      switch (var1) {
         case NORTH_WEST:
            var3 = var0.getX() + var2.x();
            var5 = var0.getZ() + var2.y();
            break;
         case NORTH_EAST:
            var3 = -(var0.getZ() - var2.x());
            var5 = var0.getX() + var2.y();
            break;
         case SOUTH_EAST:
            var3 = -(var0.getX() - var2.x());
            var5 = -(var0.getZ() - var2.y());
            break;
         case SOUTH_WEST:
            var3 = var0.getZ() + var2.x();
            var5 = -(var0.getX() - var2.y());
      }

      return db.minecraft.Vr().T((int)var3, var0.getY(), (int)var5);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Xk b(Xk var0, alJ var1, Vector2i var2) {
      double var3 = 0.0;
      double var5 = 0.0;
      switch (var1) {
         case NORTH_WEST:
            var3 = var0.getX() - var2.x();
            var5 = var0.getZ() - var2.y();
            break;
         case NORTH_EAST:
            var3 = var0.getZ() - var2.y();
            var5 = -(var0.getX() - var2.x());
            break;
         case SOUTH_EAST:
            var3 = -(var0.getX() - var2.x());
            var5 = -(var0.getZ() - var2.y());
            break;
         case SOUTH_WEST:
            var3 = -(var0.getZ() - var2.y());
            var5 = var0.getX() - var2.x();
      }

      return db.minecraft.Vr().T((int)var3, var0.getY(), (int)var5);
   }

   public static long a(short var0, short var1, short var2, short var3) {
      return (long)(var0 << 16 | var1 & '\uffff') << 32 | (var2 << 16 | var3 & '\uffff') & 4294967295L;
   }

   public static List<alJ> a(alK var0, List<Vector2i> var1) {
      ArrayList var2 = new ArrayList();
      if (var0 != alK.ONE_BY_ONE && var0 != alK.ONE_BY_TWO && var0 != alK.TWO_BY_TWO) {
         TreeSet var3 = new TreeSet();
         TreeSet var4 = new TreeSet();

         for (Vector2i var6 : var1) {
            var3.add(var6.x);
            var4.add(var6.y);
         }

         if (var0 == alK.L_SHAPE) {
            ArrayList var7 = new ArrayList(var3);
            ArrayList var8 = new ArrayList(var4);
            if (var7.size() == 1 || var8.size() == 1) {
               return var2;
            }

            if (!var1.contains(new Vector2i((Integer)var7.get(0), (Integer)var8.get(0)))) {
               var2.add(alJ.SOUTH_WEST);
            } else if (!var1.contains(new Vector2i((Integer)var7.get(0), (Integer)var8.get(1)))) {
               var2.add(alJ.SOUTH_EAST);
            } else if (!var1.contains(new Vector2i((Integer)var7.get(1), (Integer)var8.get(0)))) {
               var2.add(alJ.NORTH_WEST);
            } else if (!var1.contains(new Vector2i((Integer)var7.get(1), (Integer)var8.get(1)))) {
               var2.add(alJ.NORTH_EAST);
            }
         } else if (var0.toString().startsWith("ONE")) {
            if (var3.size() >= 2 && var4.size() == 1) {
               var2.add(alJ.NORTH_WEST);
               var2.add(alJ.SOUTH_EAST);
            } else if (var3.size() == 1 && var4.size() >= 2) {
               var2.add(alJ.NORTH_EAST);
               var2.add(alJ.SOUTH_WEST);
            }
         }
      } else {
         var2.add(alJ.NORTH_WEST);
         var2.add(alJ.NORTH_EAST);
         var2.add(alJ.SOUTH_EAST);
         var2.add(alJ.SOUTH_WEST);
      }

      return var2;
   }

   public static boolean v(Xk var0) {
      Yc var1 = db.minecraft.kA();
      if (var1 != null && !var1.k(var0).akK()) {
         if (var0.getY() >= 66 && var0.getY() <= 73) {
            int var2 = bo(var0.getX() - 8, 32);
            int var3 = bo(var0.getZ() - 8, 32);
            if (var2 >= 13 && var2 <= 17) {
               if (var3 <= 2) {
                  return true;
               }

               if (var3 >= 28) {
                  return true;
               }
            }

            if (var3 < 13 || var3 > 17) {
               return false;
            } else {
               return var2 <= 2 ? true : var2 >= 28;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static int mod(int var0, int var1) {
      return var0 < 0 ? (var0 % var1 + var1) % var1 : var0 % var1;
   }

   public static int bo(int var0, int var1) {
      return var1 < 0 ? -bo(-var0, -var1) : mod(var0, var1);
   }

   public static int c(XX var0, Xk var1) {
      int var2 = var0.amf();
      if (var2 == -1) {
         if (db.getInstance().fr().is1_14AndUp()) {
            String var7 = var0.alW().e(var1);
            if (var0.alW().alP()) {
               return 15900;
            } else if (var7.equals("Smooth Stone Slab")) {
               return 4300;
            } else {
               try {
                  return net.badlion.clientcommon.util.ba.valueOf(var0.alW().e(var1).replace(" ", "_").toUpperCase(Locale.ROOT)).getID() * 100;
               } catch (Exception var5) {
                  return -1;
               }
            }
         } else {
            return var0.alW().akD().aap() * 100;
         }
      } else if (db.getInstance().fr().is1_14AndUp()) {
         String var3 = var0.alW().e(var1);
         if (var0.alW().alP()) {
            return 15900 + var2;
         } else if (var3.equals("Smooth Stone Slab")) {
            return 4300;
         } else {
            try {
               return net.badlion.clientcommon.util.ba.valueOf(var0.alW().e(var1).replace(" ", "_").toUpperCase(Locale.ROOT)).getID() * 100 + var2;
            } catch (Exception var6) {
               return -1;
            }
         }
      } else {
         return var0.alW().akD().aap() * 100 + var0.amf();
      }
   }

   public static int bp(int var0, int var1) {
      Yc var2 = db.minecraft.kA();
      return var2 == null ? -1 : b(var2, var0, var1) - a(var2, var0, var1);
   }

   public static int a(Yc var0, int var1, int var2) {
      XH var3 = new XH();

      for (int var4 = 0; var4 < 69; var4++) {
         XH var5 = var3.Q(var1, var4, var2);
         XW var6 = var0.k(var5).alW();
         if (var6.akD() == btR || var6.akD() == btQ) {
            return var4;
         }
      }

      return -1;
   }

   public static int a(Yc var0, Vector2i var1) {
      return b(var0, var1.x, var1.y);
   }

   public static int b(Yc var0, int var1, int var2) {
      XH var3 = new XH();

      for (int var4 = 254; var4 > 77; var4--) {
         XH var5 = var3.Q(var1, var4, var2);
         XX var6 = var0.k(var5);
         if (var6 == null) {
            return -1;
         }

         XW var7 = var6.alW();
         if (!var7.akK() && a(var0, var1, var4, var2)) {
            return var4;
         }
      }

      return -1;
   }

   public static Vector2i a(alw var0, int var1, int var2) {
      return new Vector2i(var0.bvj.x + var1 * 32 + 15, var0.bvj.y + var2 * 32 + 15);
   }

   public static Vector2i a(alw var0, Vector2i var1) {
      return new Vector2i(var0.bvj.x + var1.x * 32 + 15, var0.bvj.y + var1.y * 32 + 15);
   }

   public static Vector2i b(alw var0, int var1, int var2) {
      return a(var0, (200 + var1) / 32, (200 + var2) / 32);
   }

   public static Vector2i b(alw var0, Vector2i var1) {
      return a(var0, (200 + var1.x) / 32, (200 + var1.y) / 32);
   }

   public static Vector2i w(Xk var0) {
      return new Vector2i((200 + var0.getX()) / 32, (200 + var0.getZ()) / 32);
   }

   public static Vector2i bq(int var0, int var1) {
      return new Vector2i((200 + var0) / 32, (200 + var1) / 32);
   }

   public static Vector2i aKk() {
      UP var0 = db.minecraft.UP();
      return var0 == null ? null : bq((int)var0.lO(), (int)var0.lQ());
   }

   public static Vector2i c(alw var0, Vector2i var1) {
      int var2 = var1.x * 32 + var0.bvj.x();
      int var3 = var1.y * 32 + var0.bvj.y();
      if (var2 < -200) {
         var2 = -201;
      }

      if (var3 < -200) {
         var3 = -201;
      }

      return new Vector2i(var2, var3);
   }

   private static boolean a(Yc var0, int var1, int var2, int var3) {
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      Xk var8 = db.minecraft.Vr().T(var1, var2, var3);

      for (int var9 = 0; var9 < 10; var9++) {
         if (!var0.k(var8.M(0, 0, -var9)).alW().akK()) {
            var4++;
         }

         if (!var0.k(var8.M(0, 0, var9)).alW().akK()) {
            var5++;
         }

         if (!var0.k(var8.M(var9, 0, 0)).alW().akK()) {
            var6++;
         }

         if (!var0.k(var8.M(-var9, 0, 0)).alW().akK()) {
            var7++;
         }
      }

      return var4 == 10 || var5 == 10 || var6 == 10 || var7 == 10;
   }

   public static List<alJ> e(alH var0) {
      ArrayList var1 = new ArrayList();

      for (net.badlion.a.ama var3 : var0.getComponents()) {
         var1.add(new Vector2i(var3.aMc(), var3.aMd()));
      }

      return a(var0.aLH(), var1);
   }

   public static Map<alJ, Vector2i> a(List<alJ> var0, alH var1) {
      HashMap var2 = new HashMap();

      for (alJ var4 : var0) {
         var2.put(var4, a(var4, var1.getComponents()));
      }

      return var2;
   }
}
