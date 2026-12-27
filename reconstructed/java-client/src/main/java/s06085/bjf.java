package mc;
import java.util.Random;
import static mc.bgr.f;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.render.ItemPhysic;
import net.badlion.clientcommon.mods.render.f;

public class bjf extends biv<uz> {
   private final bjh a;
   private Random e = new Random();

   public bjf(biu var1, bjh var2) {
      super(var1);
      this.a = var2;
      this.c = 0.15F;
      this.d = 0.75F;
   }

   private int a(uz var1, double var2, double var4, double var6, float var8, boq var9) {
      zx var10 = var1.l();
      zw var11 = var10.b();
      if (var11 == null) {
         return 0;
      } else {
         boolean var12 = var9.c();
         int var13 = this.a(var10);
         float var14 = 0.25F;
         float var15 = ns.a((var1.o() + var8) / 10.0F + var1.a) * 0.1F + 0.1F;
         float var16 = var9.f().b(eB.f).d.y;
         bfl.b((float)var2, (float)var4 + var15 + 0.25F * var16, (float)var6);
         if (var12 || this.b.g != null) {
            f var17 = Wrapper.getInstance().getActiveModProfile().getAnimations();
            boolean var18 = var17.isEnabled() && var17.bcN().isTrue();
            if (var18) {
               bfl.b(180.0F - this.b.e, 0.0F, 1.0F, 0.0F);
               bfl.b(-this.b.f, 1.0F, 0.0F, 0.0F);
            } else {
               float var19 = ((var1.o() + var8) / 20.0F + var1.a) * (180.0F / (float)Math.PI);
               bfl.b(var19, 0.0F, 1.0F, 0.0F);
            }
         }

         if (!var12) {
            float var20 = -0.0F * (var13 - 1) * 0.5F;
            float var21 = -0.0F * (var13 - 1) * 0.5F;
            float var22 = -0.046875F * (var13 - 1) * 0.5F;
            bfl.b(var20, var21, var22);
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         return var13;
      }
   }

   private int a(zx var1) {
      byte var2 = 1;
      if (var1.b > 48) {
         var2 = 5;
      } else if (var1.b > 32) {
         var2 = 4;
      } else if (var1.b > 16) {
         var2 = 3;
      } else if (var1.b > 1) {
         var2 = 2;
      }

      return var2;
   }

   public void a(uz var1, double var2, double var4, double var6, float var8, float var9) {
      ItemPhysic var10 = (ItemPhysic)Wrapper.getInstance().getActiveModProfile().getItemPhysic();
      if (var10.isEnabled() && var10.doRender(this, var1, var2, var4, var6)) {
         super.a(var1, var2, var4, var6, var8, var9);
      } else {
         zx var11 = var1.l();
         this.e.setSeed(187L);
         boolean var12 = false;
         if (this.c(var1)) {
            this.b.a.b(this.a(var1)).b(false, false);
            var12 = true;
         }

         bfl.B();
         bfl.a(516, 0.1F);
         bfl.l();
         bfl.a(770, 771, 1, 0);
         bfl.E();
         boq var13 = this.a.a().a(var11);
         int var14 = this.a(var1, var2, var4, var6, var9, var13);

         for (int var15 = 0; var15 < var14; var15++) {
            if (var13.c()) {
               bfl.E();
               if (var15 > 0) {
                  float var16 = (this.e.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var17 = (this.e.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var18 = (this.e.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  bfl.b(var16, var17, var18);
               }

               float var21 = db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().u(var1.l().getBadlionItemStack());
               float var23 = var21 == 0.5F ? 0.0F : 0.3F;
               bfl.a(var21, var21, var21);
               bfl.b(0.0F, var23, 0.0F);
               var13.f().a(eB.f);
               this.a.a(var11, var13);
               bfl.F();
            } else {
               bfl.E();
               float var22 = db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().v(var1.l().getBadlionItemStack());
               float var24 = var22 == 1.0F ? 0.0F : 0.2F;
               bfl.a(var22, var22, var22);
               bfl.b(0.0F, var24, 0.0F);
               var13.f().a(eB.f);
               this.a.a(var11, var13);
               bfl.F();
               float var25 = var13.f().o.d.x;
               float var19 = var13.f().o.d.y;
               float var20 = var13.f().o.d.z;
               bfl.b(0.0F * var25, 0.0F * var19, 0.046875F * var20);
            }
         }

         bfl.F();
         bfl.C();
         bfl.k();
         this.c(var1);
         if (var12) {
            this.b.a.b(this.a(var1)).a();
         }

         super.a(var1, var2, var4, var6, var8, var9);
      }
   }

   protected jy a(uz var1) {
      return bmh.g;
   }
}
