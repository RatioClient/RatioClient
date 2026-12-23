package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class awX extends awW {
   private static final Logger LOGGER = LogManager.getLogger(awX.class);

   @Override
   public awF v(VN var1) {
      Vg var2 = awY.w(var1);
      Ya var3 = db.minecraft.Vq().anb();
      var3.h(var1);
      net.badlion.a.axa var4 = new net.badlion.a.axa(var2, var3.amX().getX(), var3.amX().getY(), var3.amX().getZ(), var3.amY());

      for (Ya.a var6 : var3.amW()) {
         Xk var7 = var6.ZB();
         VN var8 = var6.ana();
         var4.a(var7, var6.amZ());
         if (var8 != null) {
            try {
               var8.o("x", var7.getX());
               var8.o("y", var7.getY());
               var8.o("z", var7.getZ());
               UT var9 = db.minecraft.Vp().f(var8);
               if (var9 != null) {
                  var4.a(var7, var9);
               }
            } catch (Exception var10) {
               LOGGER.error("TileEntity failed to load properly!", var10);
            }
         }
      }

      return var4;
   }

   @Override
   public boolean a(VN var1, awF var2) {
      Ya var3 = db.minecraft.Vq().anb();
      var3.j(db.minecraft.Vr().T(var2.getWidth(), var2.getHeight(), var2.getLength()));
      var3.eT(var2.amY());

      for (Xk var5 : db.minecraft.Vr().c(db.minecraft.Vr().ano(), var3.amX().M(-1, -1, -1))) {
         UT var6 = var2.l(var5);
         VN var7;
         if (var6 != null) {
            var7 = db.minecraft.Vp().b(var6);
            var7.eo("x");
            var7.eo("y");
            var7.eo("z");
         } else {
            var7 = null;
         }

         var3.a(db.minecraft.Vq().a(var5, var2.k(var5), var7));
      }

      for (UI var10 : var2.getEntities()) {
         try {
            VN var11 = db.minecraft.Vp().adw();
            var10.b(var11);
            Xk var12 = db.minecraft.Vr().T(XG.w(var10.lO()), XG.w(var10.lP()), XG.w(var10.lQ()));
            var3.a(db.minecraft.Vq().a(new Vector3d(var10.lO(), var10.lP(), var10.lQ()), var12, var11));
         } catch (Throwable var8) {
            LOGGER.error("Entity {} failed to save, skipping!", var10, var8);
         }
      }

      var3.d(var1);
      return true;
   }

   @Override
   public String getName() {
      return "Structure";
   }

   @Override
   public String getExtension() {
      return ".nbt";
   }
}
