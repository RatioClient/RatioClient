package net.badlion.a;
import mc.*;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.UUID;

class ao implements bnp.a {
   ao(an var1, GameProfile var2, UUID var3) {
      this.eE = var1;
      this.eC = var2;
      this.eD = var3;
   }

   @Override
   public void a(Type var1, jy var2, MinecraftProfileTexture var3) {
      if (var1.equals(Type.SKIN)) {
         an.access$000().debug("Skin Lookup Finished: " + this.eC.getId().toString() + " file: " + var2);
         String var4 = var3.getMetadata("model");
         if (var4 == null) {
            var4 = "default";
         }

         this.eE.a(this.eD, new aQl(var2), var4);
      }
   }
}
