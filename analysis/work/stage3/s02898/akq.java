package net.badlion.a;
import mc.*;

import org.joml.Vector3d;
import org.joml.Vector3dc;

public class akq extends akn {
   private static final aCN bro = new aCN(-65536);
   private static final aCN brp = new aCN(-16711936);
   private UI brq = null;
   private Vector3dc brr = null;
   private Vector3dc brs = null;
   private boolean brt = false;

   public akq() {
      super(akp.CONTROL);
   }

   @Override
   public void aIo() {
   }

   @Override
   public void aIp() {
      this.brq = null;
      this.brr = null;
      this.brs = null;
      this.brt = false;
   }

   @Override
   public void KO() {
      this.brs = this.brr;
      if (this.brq != null) {
         if (this.brr != null && this.brq.lO() == this.brq.Xu() && this.brq.lQ() == this.brq.Xw()) {
            return;
         }

         ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         int var2 = net.badlion.clientcommon.mods.render.cJ.bgo() + 100;
         if (var1.dojoControlHelperPingAccounting.isFalse()) {
            var2 = 0;
         }

         Vector3d var3 = new Vector3d(
            this.brq.lO() + (this.brq.lO() - this.brq.Xu()) * 20.0 * var2 / 1000.0,
            this.brq.lP() + (this.brq.lP() - this.brq.Xv()) * 20.0 * var2 / 1000.0,
            this.brq.lQ() + (this.brq.lQ() - this.brq.Xw()) * 20.0 * var2 / 1000.0
         );

         while (!db.minecraft.kA().k(db.minecraft.Vr().T((int)var3.x(), (int)var3.y(), (int)var3.z())).alW().akK()) {
            var3.add(0.0, 0.1, 0.0);
         }

         this.brr = var3;
         this.brt = var1.dojoControlHelperHighlightHover.isTrue() && this.d(this.brr.x() - 1.0, this.brr.y(), this.brr.z() - 1.0, 2.0, 2.0);
      }
   }

   @Override
   public void cM(float var1) {
      if (this.brs != null) {
         Vector3d var2 = this.brr.sub(this.brs, new Vector3d());
         Vector3d var3 = this.brs.add(var2.mul(var1), new Vector3d());
         net.badlion.clientcommon.util.ci.a(var3.x() - 0.5, var3.y(), var3.z() - 0.5, 1.0, 2.0, 1.0, this.brt ? brp : bro, false, 3.0F, true, var1);
      }
   }

   @Override
   public void b(eV var1) {
      if (this.brq == null) {
         if (var1.kw().WS()) {
            this.brq = var1.kw();
         }
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.dojoControlHelper.isTrue();
   }

   private boolean d(double var1, double var3, double var5, double var7, double var9) {
      UP var11 = db.minecraft.UP();
      if (var11 == null) {
         return false;
      } else {
         Vector3d var12 = var11.WJ().normalize(0.1, new Vector3d());
         Vector3d var13 = var11.Zm();
         if (!db.getInstance().fr().is1_16AndUp()) {
            var13.add(0.0, var11.Zq(), 0.0);
         }

         double var14 = var13.distance(var1 + var7 / 2.0, var3 + var9 / 2.0, var5 + var7 / 2.0);
         var13.add(var12.normalize(var14 - var7 - var9, new Vector3d()));

         for (double var16 = var14 - var7 - var9; var16 < var14 + var7 + var9; var16 += 0.1) {
            if (var1 < var13.x() && var1 + var7 > var13.x() && var3 < var13.y() && var3 + var9 > var13.y() && var5 < var13.z() && var5 + var7 > var13.z()) {
               return true;
            }

            var13.add(var12);
         }

         return false;
      }
   }
}
