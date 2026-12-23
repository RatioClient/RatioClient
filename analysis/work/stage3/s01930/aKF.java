package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class aKF extends aMd {
   private static final aKF cLe = new aKF();
   private static volatile int cLf = 3;
   private static aKF cLg = null;
   public final aMe<Boolean> cLh = new aMe<Boolean>().Y(true);
   public final aMe<Boolean> cLi = new aMe<Boolean>().Y(true);
   public final aMe<Boolean> cLj = new aMe<Boolean>().Y(true);
   public final aMe<Boolean> cLk = new aMe<Boolean>().Y(true);
   public final aMe<Boolean> cLl = new aMe<Boolean>().Y(true);
   public final aMe<Boolean> cLm = new aMe<Boolean>().Y(true);
   public final aMe<Boolean> cLn = new aMe<Boolean>().Y(true);
   public final aMe<Boolean> cLo = new aMe<Boolean>().Y(true);
   public final aMe<Boolean> cLp = new aMe<Boolean>().Y(true);
   public final aMe<WJ> cLq = new aMe<WJ>().Y(aMb.ak("minecraft", "block/grass_block_top"));
   public final aMe<WJ> cLr = new aMe<WJ>().Y(aMb.ak("minecraft", "block/dirt_path_top"));
   public final aMe<WJ> cLs = new aMe<WJ>().Y(aMb.ak("minecraft", "block/mycelium_top"));
   public final aMe<WJ> cLt = new aMe<WJ>().Y(aMb.ak("minecraft", "block/podzol_top"));
   public final aMe<WJ> cLu = new aMe<WJ>().Y(aMb.ak("minecraft", "block/crimson_nylium"));
   public final aMe<WJ> cLv = new aMe<WJ>().Y(aMb.ak("minecraft", "block/warped_nylium"));
   public final aMe<WJ> cLw = new aMe<WJ>().Y(aMb.ak("minecraft", "block/snow"));
   private final Map<aKF.a, VC> cLx = new ConcurrentHashMap<>();
   private final AtomicBoolean cLy = new AtomicBoolean(false);

   @Override
   protected void bEC() {
      this.a("grass", this.cLh, aMp.cQn);
      this.a("dirt_path", this.cLi, aMp.cQn);
      this.a("mycelium", this.cLj, aMp.cQn);
      this.a("podzol", this.cLk, aMp.cQn);
      this.a("crimson_nylium", this.cLl, aMp.cQn);
      this.a("warped_nylium", this.cLm, aMp.cQn);
      this.a("grass.snow", this.cLn, aMp.cQn);
      this.a("mycelium.snow", this.cLo, aMp.cQn);
      this.a("podzol.snow", this.cLp, aMp.cQn);
      this.a("texture.grass", this.cLq, aMp.cQs);
      this.a("texture.dirt_path", this.cLr, aMp.cQs);
      this.a("texture.mycelium", this.cLs, aMp.cQs);
      this.a("texture.podzol", this.cLt, aMp.cQs);
      this.a("texture.crimson_nylium", this.cLu, aMp.cQs);
      this.a("texture.warped_nylium", this.cLv, aMp.cQs);
      this.a("texture.snow", this.cLw, aMp.cQs);
   }

   public static void update(int var0) {
      cLf = var0;
   }

   public static void clearCache() {
      db.minecraft.q(() -> {
         if (cLg != null) {
            cLg.cLx.clear();
         }

         cLg = bED();
      });
   }

   private static aKF bED() {
      aKF var0 = aMb.b("bettergrass.properties", aKF.class);
      return var0 == null ? cLe : var0;
   }

   public VC a(aKF.a var1, Xk var2, Xe var3, Xj var4) {
      if (var1 == null) {
         return null;
      } else if (var3 == Xe.DOWN || var3 == Xe.UP) {
         return null;
      } else if (this.cLy.get()) {
         return null;
      } else if (this.cLx.isEmpty()) {
         this.a(var4);
         return null;
      } else {
         aKG var5 = var1.strategyInstance;
         if (var5 == null) {
            return null;
         } else {
            boolean var6 = this.a(var2, Xe.UP, var4).alt();
            return var5.a(var2, var4, var3, var6, this);
         }
      }
   }

   private void a(Xj var1) {
      if (this.cLx.isEmpty()) {
         if (this.cLy.compareAndSet(false, true)) {
            try {
               this.cLx.put(aKF.a.GRASS_BLOCK, var1.a(this.cLq.get(), 0));
               this.cLx.put(aKF.a.DIRT_PATH_BLOCK, var1.a(this.cLr.get(), -1));
               this.cLx.put(aKF.a.MYCELIUM_BLOCK, var1.a(this.cLs.get(), -1));
               this.cLx.put(aKF.a.PODZOL_BLOCK, var1.a(this.cLt.get(), 0));
               this.cLx.put(aKF.a.CRIMSON_NYLIUM_BLOCK, var1.a(this.cLu.get(), -1));
               this.cLx.put(aKF.a.WARPED_NYLIUM_BLOCK, var1.a(this.cLv.get(), -1));
               this.cLx.put(aKF.a.SNOW_BLOCK, var1.a(this.cLw.get(), -1));
            } catch (Exception var6) {
               this.cLx.clear();
            } finally {
               this.cLy.set(false);
            }
         }
      }
   }

   XW a(Xk var1, Xe var2, Xj var3) {
      return var3.d(var2 == null ? var1 : var1.a(var2, 1)).alW();
   }

   VC a(aKF.a var1) {
      return this.cLx.get(var1);
   }

   public boolean bEE() {
      return cLf == 2;
   }

   public static aKF bEF() {
      aKF var0 = cLg;
      return var0 == null ? bED() : var0;
   }

   public static boolean bEG() {
      int var0 = cLf;
      return var0 == 1 || var0 == 2;
   }

   public static int bEH() {
      return cLf;
   }

   public static enum a {
      GRASS_BLOCK(new aKJ()),
      DIRT_PATH_BLOCK(new aKI()),
      MYCELIUM_BLOCK(new aKK()),
      PODZOL_BLOCK(new aKL()),
      CRIMSON_NYLIUM_BLOCK(new aKH()),
      WARPED_NYLIUM_BLOCK(new aKM()),
      SNOW_BLOCK(null);

      private final aKG strategyInstance;

      private a(aKG var3) {
         this.strategyInstance = var3;
      }
   }
}
