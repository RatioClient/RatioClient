package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import org.joml.Vector3d;

public abstract class uv<T extends aia> extends tX {
   private Collection<ahD> Pm = new ArrayList<>();

   public uv(String var1) {
      super(var1, LC.b("Cancel"), LC.b("Finish"), true);
   }

   protected void update() {
      this.update(false);
   }

   protected void update(boolean var1) {
      this.cleanUp();
      aia var2 = this.wP();
      if (var2 != null) {
         agC var3 = db.getInstance().fC().ayj().azl();
         var2.init();
         this.Pm = var2.c(var3);
      } else if (var1) {
         db.getInstance().fI().f(new qC(LC.b("Failed to build preset! Please verify the values you entered.")));
      }
   }

   private void cleanUp() {
      agC var1 = db.getInstance().fC().ayj().azl();

      for (ahD var3 : this.Pm) {
         var1.b(var1.aAo(), var3);
      }
   }

   @Override
   public void wK() {
      this.cleanUp();
      super.wK();
   }

   @Override
   public void wL() {
      this.update(true);
      super.wL();
   }

   @Override
   public void open() {
      super.open();
      this.update();
   }

   @Override
   public void close(boolean var1) {
      if (this.wM()) {
         super.close(var1);
      }
   }

   protected abstract T wP();

   protected agw wt() {
      UP var1 = db.minecraft.UP();
      Object var2;
      float var3;
      float var4;
      if (var1 != null) {
         var2 = var1.bU(1.0F);
         var3 = var1.WG();
         var4 = var1.WH();
      } else {
         var2 = new Vector3d(0.0, 0.0, 0.0);
         var3 = 0.0F;
         var4 = 0.0F;
      }

      return new agw(var2.x(), var2.y(), var2.z(), var3, var4, ahU.aBC());
   }
}
