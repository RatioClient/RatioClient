package mc;
import net.badlion.a.aaW;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.yQ;
import net.badlion.clientcommon.util.h;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class aze extends axu {
   public aln a;
   private int f;
   private int g;
   private avs h;

   public aze(aln var1) {
      this.a = var1;
   }

   @Override
   public void b() {
      yQ.bc(true);
      this.n.clear();
      Keyboard.enableRepeatEvents(true);
      this.n.add(this.h = new avs(0, this.l / 2 - 100, this.m / 4 + 120, bnq.a("gui.done", new Object[0])));
      this.a.a(false);
   }

   @Override
   public void m() {
      Keyboard.enableRepeatEvents(false);
      bcy var1 = this.j.u();
      if (var1 != null) {
         ais.bid.aOt();
         var1.a(new ix(this.a.v(), this.a.a));
      }

      this.a.a(true);
      yQ.bc(false);
   }

   @Override
   public void e() {
      this.f++;
   }

   @Override
   protected void a(avs var1) {
      if (var1.l && var1.k == 0) {
         this.a.p_();

         for (int var2 = 0; var2 < 4; var2++) {
            this.a.formattedText[var2] = null;
            this.a.unformattedText[var2] = null;
         }

         this.j.a((axu)null);
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (var2 == 200) {
         this.g = this.g - 1 & 3;
      }

      if (var2 == 208 || var2 == 28 || var2 == 156) {
         this.g = this.g + 1 & 3;
      }

      String var3 = this.a.a[this.g].c();
      if (var2 == 14 && var3.length() > 0) {
         var3 = var3.substring(0, var3.length() - 1);
      }

      boolean var4 = net.badlion.clientcommon.util.h.cCx;
      net.badlion.clientcommon.util.h.cCx = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations();
      if (fHelper.fa(var1) && this.q.a(var3 + var1) <= 90) {
         var3 = var3 + var1;
      }

      net.badlion.clientcommon.util.h.cCx = var4;
      this.a.a[this.g] = new fa(var3);
      this.a.formattedText[this.g] = null;
      this.a.unformattedText[this.g] = null;
      if (var2 == 1) {
         this.a(this.h);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgV.aHu()) {
         boolean var4 = aaW.a(aaW.c.MISC_INVENTORY);
         if (var4) {
            var1 = Mouse.getX() * this.l / this.j.d;
            var2 = this.m - Mouse.getY() * this.m / this.j.e - 1;
         }

         this.c();
         this.a(this.q, bnq.a("sign.edit", new Object[0]), this.l / 2, 40, 16777215);
         ais.bid.bs(this.l / 2, 55);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.E();
         bfl.b((float)(this.l / 2), 0.0F, 50.0F);
         float var5 = 93.75F;
         bfl.a(-var5, -var5, -var5);
         bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
         afh var6 = this.a.w();
         if (var6 == afi.an) {
            float var7 = this.a.u() * 360 / 16.0F;
            bfl.b(var7, 0.0F, 1.0F, 0.0F);
            bfl.b(0.0F, -1.0625F, 0.0F);
         } else {
            int var9 = this.a.u();
            float var8 = 0.0F;
            if (var9 == 2) {
               var8 = 180.0F;
            }

            if (var9 == 4) {
               var8 = 90.0F;
            }

            if (var9 == 5) {
               var8 = -90.0F;
            }

            bfl.b(var8, 0.0F, 1.0F, 0.0F);
            bfl.b(0.0F, -1.0625F, 0.0F);
         }

         if (this.f / 6 % 2 == 0) {
            this.a.f = this.g;
         }

         bhc.a.a(this.a, -0.5, -0.75, -0.5, 0.0F);
         this.a.f = -1;
         bfl.F();
         super.a(var1, var2, var3);
         aaW.eG(var4);
      }
   }
}
