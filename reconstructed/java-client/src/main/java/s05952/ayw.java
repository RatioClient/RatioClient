package mc;
import java.util.Collection;
import net.badlion.a.WJ;
import net.badlion.a.XR;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.nX;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.bs;

public abstract class ayw extends ayl {
   private boolean u;

   public ayw(xi var1) {
      super(var1);
   }

   @Override
   public void b() {
      super.b();
      this.a();
   }

   protected void a() {
      if (!this.j.h.bl().isEmpty()) {
         if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getCenteredPotionInventory().isFalse()
            && Wrapper.getInstance().getActiveModProfile().getPotionStatus().bfi()) {
            this.i = 160 + (this.l - this.f - 200) / 2;
         } else {
            this.i = (this.l - this.f) / 2;
         }

         this.u = true;
      } else {
         this.i = (this.l - this.f) / 2;
         this.u = false;
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (!db.getInstance().fI().p(nX.class) || !asw.isOnSkyblock()) {
         super.a(var1, var2, var3);
         if (this.u && Wrapper.getInstance().getActiveModProfile().getPotionStatus().bfi()) {
            this.f();
         }
      }
   }

   private void f() {
      int var1 = this.i - 124;
      int var2 = this.r;
      short var3 = 166;
      Collection var4 = this.j.h.bl();
      if (!var4.isEmpty()) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.f();
         int var5 = 33;
         if (var4.size() > 5) {
            var5 = 132 / (var4.size() - 1);
         }

         for (pf var7 : this.j.h.bl()) {
            pe var8 = pe.a[var7.a()];
            db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
            this.j.P().a(a);
            this.b(var1, var2, 0, 166, 140, 32);
            if (var8.e()) {
               int var9 = var8.f();
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               this.b(var1 + 6, var2 + 7, 0 + var9 % 8 * 18, 198 + var9 / 8 * 18, 18, 18);
            } else if (var8 == pe.h || var8 == pe.i || var8 == pe.y && var8.a().contains(".")) {
               WJ var11 = bs.ccr.get(var8.a().split("\\.")[1]);
               if (var11 != null) {
                  this.j.P().a((jy)var11.getResourceLocation());
                  boolean var10 = var8 == pe.y;
                  bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
                  gI.b(var1 + (var10 ? 3 : 2), var2 + (var10 ? 3 : 2), 0.0F, 0.0F, var10 ? 23.0F : 27.0F, var10 ? 23.0F : 27.0F);
               }
            }

            String var12 = bnq.a(var8.a(), new Object[0]);
            if (var7.c() == 1) {
               var12 = var12 + " " + bnq.a("enchantment.level.2", new Object[0]);
            } else if (var7.c() == 2) {
               var12 = var12 + " " + bnq.a("enchantment.level.3", new Object[0]);
            } else if (var7.c() == 3) {
               var12 = var12 + " " + bnq.a("enchantment.level.4", new Object[0]);
            } else if (var7.c() > 3) {
               var12 = var12 + " " + XR.dZ(var7.c() + 1);
            }

            this.q.a(var12, (float)(var1 + 10 + 18), (float)(var2 + 6), 16777215);
            String var13 = XR.t(pe.a(var7), var7.b());
            this.q.a(var13, (float)(var1 + 10 + 18), (float)(var2 + 6 + 10), 8355711);
            var2 += var5;
         }
      }
   }
}
