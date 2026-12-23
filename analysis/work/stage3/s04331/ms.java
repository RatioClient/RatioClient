package net.badlion.a;
import mc.*;

import org.joml.Vector2i;

class ms implements At.a {
   ms(mp var1, awk var2) {
      this.FF = var1;
      this.FE = var2;
   }

   @Override
   public void onClick() {
      this.FE.a(new Vector2i((int)db.minecraft.UP().lO(), (int)db.minecraft.UP().lQ()));
   }
}
