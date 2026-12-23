package net.badlion.a;
import mc.*;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.Map;
import java.util.Optional;

public class aOy implements UT {
   private final akw cUj;

   public aOy(akw var1) {
      this.cUj = var1;
   }

   @Override
   public Xk ZB() {
      return new aQt(this.cUj.v());
   }

   @Override
   public void c(Xk var1) {
      if (var1 instanceof aQt) {
         this.cUj.a(((aQt)var1).bJG());
      } else if (var1 instanceof XH) {
         if (this.cUj.v() instanceof cj.a) {
            ((cj.a)this.cUj.v()).c(var1.getX(), var1.getY(), var1.getZ());
         } else {
            this.cUj.a(new cj.a(var1.getX(), var1.getY(), var1.getZ()));
         }
      }
   }

   public akw bJg() {
      return this.cUj;
   }

   @Override
   public boolean ZC() {
      return this.cUj instanceof aky ? ((aky)this.cUj).l >= 1 : false;
   }

   @Override
   public Integer ZD() {
      return this.cUj instanceof alo ? ((alo)this.cUj).d() : null;
   }

   @Override
   public Optional<String> ZE() {
      if (this.cUj instanceof alo) {
         alo var1 = (alo)this.cUj;
         if (var1.b() != null) {
            Map var2 = ave.A().ab().a(var1.b());
            if (var2.containsKey(Type.SKIN)) {
               return Optional.of(((MinecraftProfileTexture)var2.get(Type.SKIN)).getHash());
            }
         }
      }

      return Optional.empty();
   }
}
