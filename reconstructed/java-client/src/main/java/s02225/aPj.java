package net.badlion.a;

import mc.jy;
import mc.*;


import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;

class aPj implements bnp.a {
   private final aPi cUZ;
   private final VA.a cUY;
   aPj(aPi var1, VA.a var2) {
      this.cUZ = var1;
      this.cUY = var2;
   }

   @Override
   public void a(Type var1, jy var2, MinecraftProfileTexture var3) {
      this.cUY.a(VA.b.values()[var1.ordinal()], new aQl(var2), aPi.a(this.cUZ, var3));
   }
}
