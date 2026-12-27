package mc;
import com.mojang.authlib.GameProfile;
import mc.bgr.b;
import java.util.UUID;

public class bks implements blb<pr> {
   public final bct a;

   public bks(bct var1) {
      this.a = var1;
   }

   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      zx var9 = var1.q(3);
      if (var9 != null && var9.b() != null) {
         zw var10 = var9.b();
         ave var11 = ave.A();
         bfl.E();
         if (var1.av()) {
            bfl.b(0.0F, 0.2F, 0.0F);
         }

         boolean var12 = var1 instanceof wi || var1 instanceof we && ((we)var1).co();
         if (!var12 && var1.j_()) {
            float var13 = 2.0F;
            float var14 = 1.4F;
            bfl.a(var14 / var13, var14 / var13, var14 / var13);
            bfl.b(0.0F, 16.0F * var8, 0.0F);
         }

         this.a.c(0.0625F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         if (var10 instanceof yo) {
            float var17 = 0.625F;
            bfl.b(0.0F, -0.25F, 0.0F);
            bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            bfl.a(var17, -var17, -var17);
            if (var12) {
               bfl.b(0.0F, 0.1875F, 0.0F);
            }

            var11.ah().a(var1, var9, b.d);
         } else if (var10 == zy.bX) {
            float var18 = 1.1875F;
            bfl.a(var18, -var18, -var18);
            if (var12) {
               bfl.b(0.0F, 0.0625F, 0.0F);
            }

            GameProfile var19 = null;
            if (var9.n()) {
               dn var15 = var9.o();
               if (var15.b("SkullOwner", 10)) {
                  var19 = var9.getGameProfileCache();
                  if (var19 == null) {
                     var19 = dy.a(var15.m("SkullOwner"));
                     var9.setGameProfileCache(var19);
                  }
               } else if (var15.b("SkullOwner", 8)) {
                  String var16 = var15.j("SkullOwner");
                  if (!nx.b(var16)) {
                     var19 = alo.b(new GameProfile((UUID)null, var16));
                     var15.a("SkullOwner", dy.a(new dn(), var19));
                  }
               }
            }

            bhk.c.a(-0.5F, 0.0F, -0.5F, cq.b, 180.0F, var9.i(), var19, -1);
         }

         bfl.F();
      }
   }

   public boolean b() {
      return true;
   }
}
