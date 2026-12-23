package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.Map.Entry;
import org.joml.Vector2i;
import org.joml.Vector3dc;

public class akQ {
   public long btJ = 0L;

   public void aKj() {
      akM.bty = true;
   }

   public void a(alB var1, alH var2, boolean var3) {
      if (var1 != null && var2 != null && !var2.aLA().is0Secrets() && (var2.aLA() != alL.UNKNOWN || !var3)) {
         Map var4 = this.d(var2);
         akQ.a var5 = this.a(var1, var4, var2);
         if (var5 != null && var5.btK != null) {
            this.a(var5, var2);
         }
      }
   }

   private void a(akQ.a var1, alH var2) {
      ArrayList var3 = new ArrayList();
      TreeSet var4 = new TreeSet();

      for (Entry var6 : var1.btK.entrySet()) {
         List var7 = (List)var6.getValue();
         if (!var7.isEmpty()) {
            var4.add(var6.getKey());
         }

         var3.addAll(var7);
      }

      if (var3.isEmpty()) {
         this.btJ = System.currentTimeMillis() + 300L;
      } else if (var3.size() == 1 && var4.size() == 1) {
         akQ.b var8 = (akQ.b)var3.get(0);
         var2.hF(var8.name);
         var2.a((alJ)var4.first());
         if (ais.bhD.aJA().isPresent()) {
            alw var9 = ais.bhD.aJA().get();
            alL var10 = this.a(var8);
            if (!var2.getComponents().isEmpty()) {
               var9.aLe().i("ROOMID_ROT", new alY(var2.getComponents().get(0).aMc(), var2.getComponents().get(0).aMd(), var8.name, (alJ)var4.first(), var10));
            }

            if (ais.bhD.aJA().get().bvi == null) {
               var2.a(var10);
               if (var2.aLH() == alK.ONE_BY_ONE && !var2.aLE().isEmpty()) {
                  var2.aLE().get(0).a(var10);
               }
            }
         }
      } else {
         this.btJ = System.currentTimeMillis() + 200L;
      }
   }

   private alL a(akQ.b var1) {
      if (var1.name.startsWith("Blood")) {
         return alL.BLOOD;
      } else if (var1.name.startsWith("Miniboss")) {
         return alL.MINIBOSS;
      } else if (var1.name.equals("Fairy")) {
         return alL.FAIRY;
      } else {
         switch (var1.btM) {
            case PUZZLE:
               return alL.PUZZLE;
            case TRAP:
               return alL.TRAP;
            default:
               return alL.NORMAL;
         }
      }
   }

   private Map<Xk, Integer> d(alH var1) {
      HashMap var2 = new HashMap();
      List var3 = this.fw(32);
      UP var4 = db.minecraft.UP();
      Yc var5 = db.minecraft.kA();
      if (var4 != null && var5 != null) {
         Vector3dc var6 = var4.bU(db.minecraft.UR().ake());
         HashSet var7 = new HashSet();

         for (Vector3dc var9 : var3) {
            Xw var10 = var5.a(var4, var6, var9, 64, false);
            if (var10 != null && var10.ajU() != null && var10.ajU() == Xw.a.BLOCK) {
               Xk var11 = var10.kx();
               if (var7.add(var11) && !akS.v(var11)) {
                  XX var12 = db.minecraft.kA().k(var11);
                  int var13 = akS.c(var12, var11);
                  if (akS.btN.contains(var13)) {
                     var2.put(var11, var13);
                  }
               }
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   private List<Vector3dc> fw(int var1) {
      ArrayList var2 = new ArrayList();
      UP var3 = db.minecraft.UP();
      if (var3 == null) {
         return var2;
      } else {
         float var4 = (float)db.minecraft.UF() / db.minecraft.UG();
         double var5 = db.minecraft.getGameSettings().ahm() * var3.Zp();
         double var7 = Math.atan(var4 * Math.tan(var5 * (Math.PI / 180.0) / 2.0)) * 2.0 * (180.0 / Math.PI);
         float var9 = (float)(var5 * 0.8 / var1);
         float var10 = (float)(var7 * 0.9 / var1);
         float var11 = var3.WG();
         float var12 = var3.WH();
         if (db.minecraft.getGameSettings().ahf() == 2) {
            var11 += 180.0F;
            var12 = -var12;
         }

         for (float var13 = -(var1 - 1) / 2.0F; var13 <= (var1 - 1) / 2.0F; var13++) {
            for (float var14 = -(var1 - 1) / 2.0F; var14 <= (var1 - 1) / 2.0F; var14++) {
               float var15 = var13 * var10;
               float var16 = var14 * var9;
               float var17 = var15 * (var12 * var12 / 8100.0F + 1.0F) / (Math.abs(var14 / var1) + 1.0F);
               var2.add(XG.M(var17 + var11, var16 + var12));
            }
         }

         return var2;
      }
   }

   private Map<alJ, List<akQ.b>> a(alH var1, Map<Xk, Integer> var2, alK... var3) {
      HashMap var4 = new HashMap();
      if (var2.isEmpty()) {
         return var4;
      } else {
         Map var5 = akM.aKe();
         if (var5.isEmpty()) {
            ais.bhD.bsW.aKf();
         }

         ArrayList var6 = new ArrayList();

         for (alK var10 : var3) {
            var6.addAll(this.a(var5, var10));
         }

         List var27 = akS.e(var1);
         Map var28 = akS.a(var27, var1);

         for (alJ var31 : var27) {
            var4.put(var31, var6);
         }

         for (Entry var32 : var2.entrySet()) {
            Xk var11 = (Xk)var32.getKey();

            for (alJ var13 : var27) {
               Xk var14 = akS.b(var11, var13, (Vector2i)var28.get(var13));
               long var15 = akS.a((short)var14.getX(), (short)var14.getY(), (short)var14.getZ(), ((Integer)var32.getValue()).shortValue());
               ArrayList var17 = new ArrayList();

               for (akQ.b var19 : (List)var4.get(var13)) {
                  for (alK var23 : var3) {
                     Map var24 = (Map)var5.get(var23);
                     if (var24 != null) {
                        long[] var25 = (long[])var24.get(var19.name);
                        if (var25 != null) {
                           int var26 = Arrays.binarySearch(var25, var15);
                           if (var26 > -1) {
                              var17.add(var19);
                           }
                        }
                     }
                  }
               }

               var4.put(var13, var17);
            }
         }

         return var4;
      }
   }

   private List<akQ.b> a(Map<alK, Map<String, long[]>> var1, alK var2) {
      ArrayList var3 = new ArrayList();
      if (var1 != null && var1.get(var2) != null) {
         for (String var5 : ((Map)var1.get(var2)).keySet()) {
            var3.add(new akQ.b(var2, var5));
         }

         return var3;
      } else {
         return var3;
      }
   }

   private akQ.a a(alB var1, Map<Xk, Integer> var2, alH var3) {
      if (var1 != null && var3 != null && ais.bhD.aJA().isPresent()) {
         alK var4 = var3.aLH();
         akQ.a var5 = new akQ.a();
         if (var3.aLA() == alL.PUZZLE) {
            var5.btK = this.a(var3, var2, alK.PUZZLE);
         } else if (var3.aLA() == alL.TRAP) {
            var5.btK = this.a(var3, var2, alK.TRAP);
         } else if (var3.aLH() == alK.ONE_BY_ONE && ais.bhD.aJA().get().bvi == null) {
            var5.btK = this.a(var3, var2, alK.ONE_BY_ONE, alK.TRAP, alK.PUZZLE);
         } else {
            var5.btK = this.a(var3, var2, var4);
         }

         return var5;
      } else {
         return null;
      }
   }

   public void a(alH var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      String var3 = var1.aLL();
      switch (var3) {
         case "Ice-Path":
            var2.aDm().k(var1);
            break;
         case "Water Board":
         case "Water-Puzzle":
            var2.aDn().j(var1);
            break;
         case "Boulder":
         case "Boxes-Room":
            var2.aCx().j(var1);
      }
   }

   private class a {
      public Map<alJ, List<akQ.b>> btK = new HashMap<>();

      public a() {
      }

      @Override
      public String toString() {
         return "PotentialRooms{roomNames=" + this.btK + '}';
      }
   }

   private class b {
      public String name;
      public alK btM;

      public b(alK var2, String var3) {
         this.btM = var2;
         this.name = var3;
      }

      @Override
      public String toString() {
         return "RoomTypeAndName{name='" + this.name + '\'' + ", type=" + this.btM + '}';
      }
   }
}
