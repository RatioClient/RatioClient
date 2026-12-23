package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class asN {
   private static final int bXK = 27;
   private static final Vg[] bXL = Vm.cT(27);
   private final Cache<VN, Vg[]> bXM = Caffeine.newBuilder().maximumSize(46L).initialCapacity(8).expireAfterAccess(15L, TimeUnit.SECONDS).build();
   private Vg[] bXN = bXL;

   public void al(Vg var1) {
      Ve var2 = var1.kC();
      Vg[] var3;
      if (var2.a(Vn.ENDER_CHEST)) {
         var3 = this.bXN;
      } else if (!var2.a(Vn.SHULKER_BOX) || !var1.aaM()) {
         var3 = bXL;
      } else if (db.getInstance().fr().is1_20_6AndUp()) {
         var3 = new Vg[27];
         List var4 = var1.abe();

         for (int var5 = 0; var5 < 27; var5++) {
            if (var4.size() > var5) {
               var3[var5] = (Vg)var4.get(var5);
            } else {
               var3[var5] = bXL[var5];
            }
         }
      } else if (var1.aaM()) {
         VN var6 = var1.aaN();
         VN var7 = var6.ej("BlockEntityTag") ? var6.en("BlockEntityTag") : null;
         var3 = (Vg[])this.bXM.getIfPresent(var6);
         if (var3 == null) {
            var3 = var7 != null && var7.ej("Items") ? db.minecraft.Vp().a(var7.n("Items", 10), 27) : bXL;
            this.bXM.put(var6, var3);
         }
      } else {
         var3 = bXL;
      }

      net.badlion.clientcommon.mods.misc.skyblockaddons.manager.d.a(var1.getDisplayName(), var3, 0, 0, 0, 0);
   }

   public void u(VN var1) {
      this.bXN = db.minecraft.Vp().a(var1.n("EnderChest", 10), 27);
   }

   public void aA(List<Vg> var1) {
      this.bXN = var1.toArray(new Vg[0]);
   }

   static {
      Arrays.fill(bXL, Vm.aLl);
   }
}
