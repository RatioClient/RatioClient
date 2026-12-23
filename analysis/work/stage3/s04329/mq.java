package net.badlion.a;
import mc.*;

import org.joml.Vector2f;
import org.joml.Vector2ic;

class mq implements net.badlion.clientcommon.util.ac<Vector2ic> {
   mq(mp var1, awk var2) {
      this.FF = var1;
      this.FE = var2;
   }

   public void a(Vector2ic var1) {
      mo var2 = mp.a(this.FF);
      Yc var3 = db.minecraft.kA();
      Vector2f var4 = this.FE.b(new Vector2f(var1.x(), var1.y()), (int)var2.width, (int)var2.height);
      String var5 = LC.b("X: {0}, Z: {1}", (int)var4.x(), (int)var4.y());
      if (var3.ani() == this.FE.bka()) {
         String var6 = var3.R((int)var4.x(), 100, (int)var4.y());
         var5 = var5 + " " + LC.b("(Biome: {0})", var6);
      }

      mp.b(this.FF).ca(var5);
      mp.c(this.FF).bm(true);
   }
}
