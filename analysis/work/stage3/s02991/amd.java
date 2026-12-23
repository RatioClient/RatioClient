package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

public class amd {
   private final ame bwP = new ame(this);
   private final amf bwQ = new amf(this);
   private final List<int[]> bwR = new ArrayList<>();
   private final ami bwS;
   private Map<String, List<amb>> bwT = new HashMap<>();
   private Map<String, List<amb>> bwU = new HashMap<>();
   @Nullable
   private amh bwV = null;
   private amg bwW = amg.bxj;
   public ams bwX = new ams();
   private boolean bwY = false;
   private amb bwZ = null;
   private long bxa;

   public amd() {
      this.bwS = new ami();
      db.jp.l(() -> {
         this.bwT = this.bwS.aNa();
         this.bwU = this.bwS.aMY();
      });
   }

   public void aMu() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         boolean var2 = false;
         boolean var3 = false;
         ams var4 = new ams();

         for (Vg var6 : var1.YF().getContents()) {
            String var7 = asA.ad(var6);
            if (var7 != null) {
               if (!var2
                  && (
                     var7.equals("ASPECT_OF_THE_END")
                        || var7.equals("ASPECT_OF_THE_VOID")
                        || var7.equals("NECRONS_BLADE")
                        || var7.equals("HYPERION")
                        || var7.equals("ASTRAEA")
                        || var7.equals("VALKYRIE")
                        || var7.equals("SCYLLA")
                  )) {
                  var2 = true;
               }

               Optional var8 = var6.aaO();
               if (var8.isPresent() && !var3 && ((VN)var8.get()).ek("ethermerge") == 1) {
                  var3 = true;
               }

               var4.O(var6);
            }
         }

         boolean var9 = db.getInstance().getActiveModProfile().getSkyblockAddons().secretRoutesAllowPearling.isTrue();
         this.bwW = new amg(var2, var3, var9);
         this.bwX = var4;
      }
   }

   public Stream<amb> aMv() {
      if (!this.aMw()) {
         return Stream.empty();
      } else {
         List var1 = this.aMx()
            .filter(var0 -> !var0.aMo().hidden)
            .filter(var1x -> var1x.a(this.bwW))
            .filter(var1x -> this.bwX.h(var1x))
            .collect(Collectors.toList());
         amg var2 = var1.stream().map(amb::aMl).reduce(amg.bxj, amg::a);
         List var3 = var1.stream().filter(var1x -> var1x.aMl().equals(var2)).collect(Collectors.toList());
         return var1.stream().filter(var1x -> var1x.aMl().d(var2)).filter(var2x -> var2x.aMl().equals(var2) || !var3.stream().anyMatch(var1xx -> {
            if (var1xx.aMf() != null && !var1xx.aMf().aMU().isEmpty() && var2x.aMf() != null && !var2x.aMf().aMU().isEmpty()) {
               int[] var2xx = var1xx.aMf().aMU().get(0);
               int[] var3x = var2x.aMf().aMU().get(0);
               return Math.pow(var2xx[0] - var3x[0], 2.0) + Math.pow(var2xx[1] - var3x[1], 2.0) + Math.pow(var2xx[2] - var3x[2], 2.0) < 225.0;
            } else {
               return false;
            }
         }));
      }
   }

   private boolean aMw() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      Optional var2 = this.aMF();
      if (var2.isPresent() && ((alH)var2.get()).aLS()) {
         return !var1.dungeonRoutesRoomWhitelist.isEmpty() && !var1.dungeonRoutesRoomWhitelist.contains(((alH)var2.get()).aLM())
            ? false
            : var1.dungeonRoutesRoomBlacklist.isEmpty() || !var1.dungeonRoutesRoomBlacklist.contains(((alH)var2.get()).aLM());
      } else {
         return false;
      }
   }

   public Stream<amb> aMx() {
      return this.fv(false);
   }

   public Stream<amb> fv(boolean var1) {
      Optional var2 = this.aMF();
      if (var2.isPresent() && ((alH)var2.get()).aLS()) {
         Object var3 = this.bwT.get(((alH)var2.get()).aLM());
         if (var3 != null && var1) {
            List var4 = this.bwU.get(((alH)var2.get()).aLM());
            if (var4 != null) {
               var3 = new ArrayList((Collection)var3);
               var3.addAll(var4);
            }
         } else if ((var3 == null || var3.isEmpty()) && this.aMH()) {
            var3 = this.bwU.get(((alH)var2.get()).aLM());
         }

         return var3 == null ? Stream.empty() : var3.stream();
      } else {
         return Stream.empty();
      }
   }

   public Stream<amb> aMy() {
      Optional var1 = this.aMF();
      if (var1.isPresent() && ((alH)var1.get()).aLS()) {
         List var2 = this.bwT.get(((alH)var1.get()).aLM());
         return var2 == null ? Stream.empty() : var2.stream();
      } else {
         return Stream.empty();
      }
   }

   public Stream<amh> aMz() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (var1.secretRoutesEnabled.isFalse()) {
         return Stream.empty();
      } else if (this.bwY) {
         return this.aMx().map(amb::aMf);
      } else if (this.aMB().aMO().isPresent()) {
         return Stream.of(this.aMB().aMO().get().aMe());
      } else if (this.bwV == null) {
         return this.aMF().map(alH::aLG).orElse(null) == alE.COMPLETED ? Stream.empty() : this.aMv().map(amb::aMf);
      } else {
         if (this.bwV == this.bwV.aMW().aMe()) {
            List var2 = this.bwV.aMW().aMo().aNb();
            if (var2 != null) {
               Optional var3 = this.ah(var2);
               if (var3.isPresent()) {
                  return Stream.of(this.bwV, (amh)var3.get());
               }
            }
         }

         return Stream.of(this.bwV);
      }
   }

   public Optional<amh> ah(List<amr> var1) {
      return var1.stream()
         .map(var1x -> var1x.a(this))
         .filter(Optional::isPresent)
         .map(Optional::get)
         .filter(var1x -> var1x.aMW().a(this.bwW))
         .filter(var1x -> this.bwX.a(var1x.aMW(), var1x))
         .findFirst();
   }

   public boolean aMA() {
      return this.bwY;
   }

   public ame aMB() {
      return this.bwP;
   }

   public amf aMC() {
      return this.bwQ;
   }

   public void a(amb var1, String var2, String var3) {
      var1.setName(var3);
      List var4 = this.bwT.computeIfAbsent(var2, var0 -> new ArrayList<>());
      if (!var4.contains(var1)) {
         var4.add(var1);
      }

      this.bwV = null;
      amn var5 = new amn(var1);
      String var6 = db.iR.toJson(var5);
      File var7 = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + var2 + File.separator);
      var7.mkdirs();
      File var8 = new File(
         db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + var2 + File.separator + var3 + ".blcroute"
      );

      for (int var9 = 1;
         !var8.createNewFile();
         var8 = new File(
            db.minecraft.UE(),
            "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + var2 + File.separator + var3 + "-(" + var9 + ").blcroute"
         )
      ) {
         var1.setName(var3 + "-(" + ++var9 + ")");
      }

      FileWriter var10 = new FileWriter(var8);
      var10.write(var6);
      var10.close();
   }

   public List<int[]> aMD() {
      return this.bwR;
   }

   public void m(int[] var1) {
      this.a(var1, false);
   }

   public void a(int[] var1, boolean var2) {
      if (!this.aMB().aMP()) {
         Object var3 = null;

         do {
            var3 = this.bwV;
            this.b(var1, var2);
         } while (this.bwV != var3);
      }
   }

   private void b(int[] var1, boolean var2) {
      this.bwR.add(var1);
      Optional var3 = this.aMF();
      if (var3.isPresent() && ((alH)var3.get()).aLS()) {
         int[] var4 = ((alH)var3.get()).i(var1);
         if (this.bwV == null) {
            this.aMv().forEach(var2x -> {
               List var3x = var2x.aMf().aMV();
               if (var2x.aMh().size() > 1 && !var3x.isEmpty()) {
                  for (Pair var5x : var3x) {
                     int[] var6x = (int[])var5x.getB();
                     if (var6x[0] == var4[0] && var6x[1] == var4[1] && var6x[2] == var4[2]) {
                        boolean var7x = var3x.indexOf(var5x) == var3x.size() - 1;
                        this.bwV = var2x.aMh().get(var7x ? 1 : 0);
                        break;
                     }
                  }
               }
            });
         } else {
            amh var5 = this.bwV;
            if (var5 == var5.aMW().aMe()) {
               List var6 = var5.aMW().aMo().aNb();
               if (var6 != null) {
                  Optional var7 = this.ah(var6);
                  if (var7.isPresent()) {
                     var5 = (amh)var7.get();
                  }
               }
            }

            List var13 = var5.aMV();
            int var14 = var5.getIndex();
            if (var14 < var5.aMW().aMh().size() - 1 && !var13.isEmpty()) {
               int[] var8 = (int[])((Pair)var13.get(var13.size() - 1)).getB();
               if (var8[0] == var4[0] && var8[1] == var4[1] && var8[2] == var4[2]) {
                  this.bwV = var5.aMW().aMh().get(var14 + 1);
                  this.bxa = System.currentTimeMillis();
               } else if (var2) {
                  int[] var9 = ((alH)var3.get()).h(var8);
                  boolean var10 = false;

                  for (int[] var12 : this.aMD()) {
                     if (var9[0] == var12[0] && var9[1] == var12[1] && var9[2] == var12[2]) {
                        var10 = true;
                        break;
                     }
                  }

                  UP var15 = db.minecraft.UP();
                  if (var10 && var15 != null && var15.a(new Vector3i(var9[0], var9[1], var9[2])) < 49.0) {
                     this.bwV = var5.aMW().aMh().get(var14 + 1);
                     this.bxa = System.currentTimeMillis();
                  }
               }
            }
         }
      }
   }

   public void aMr() {
      if (this.bwV != null && System.currentTimeMillis() - this.bxa <= 1000L) {
         List var1 = this.bwV.aMX().aNc();
         if (var1 != null) {
            Optional var2 = this.ah(var1);
            if (var2.isPresent()) {
               this.bwV = (amh)var2.get();
            }
         }
      }
   }

   public void aME() {
      this.bwR.clear();
      this.bwV = null;
   }

   public Optional<alH> aMF() {
      return ais.bhD.aJA().map(alw::aKV).map(alB::aLk);
   }

   public boolean aMG() {
      this.bwY = !this.bwY;
      return this.bwY;
   }

   public boolean a(String var1, amb var2) {
      File var3 = new File(
         db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + var1 + File.separator + var2.aMm() + ".blcroute"
      );
      if (!var3.exists()) {
         return false;
      } else {
         List var4 = this.bwT.computeIfAbsent(var1, var0 -> new ArrayList<>());
         var4.remove(var2);
         return var3.delete();
      }
   }

   public boolean I(String var1, String var2) {
      File var3 = new File(
         db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + var1 + File.separator + var2 + ".blcroute"
      );
      if (!var3.exists()) {
         return false;
      } else {
         List var4 = this.bwT.computeIfAbsent(var1, var0 -> new ArrayList<>());
         var4.removeIf(var1x -> var1x.aMm().equals(var2));
         return var3.delete();
      }
   }

   private boolean aMH() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.defaultSecretRoutesEnabled.isTrue();
   }

   public Optional<amb> hH(String var1) {
      return this.fv(true).filter(var1x -> var1x.aMm().equals(var1)).findFirst();
   }

   public void b(amb var1) {
      this.bwZ = var1;
   }

   public Optional<amb> aMI() {
      return Optional.ofNullable(this.bwZ);
   }

   public Optional<amh> aMJ() {
      return Optional.ofNullable(this.bwV);
   }

   public void f(amh var1) {
      this.bwV = var1;
   }
}
