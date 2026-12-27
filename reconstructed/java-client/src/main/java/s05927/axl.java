package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.badlion.a.db;

public class axl extends axu {
   protected axu a;
   private axl.a f;
   private final avh g;
   private final bns h;
   private awe i;
   private awe r;

   public axl(axu var1, avh var2, bns var3) {
      this.a = var1;
      this.g = var2;
      this.h = var3;
   }

   @Override
   public void b() {
      this.n.add(this.i = new awe(100, this.l / 2 - 155, this.m - 38, avh.a.E, this.g.c(avh.a.E)));
      this.n.add(this.r = new awe(6, this.l / 2 - 155 + 160, this.m - 38, bnq.a("gui.done", new Object[0])));
      this.f = new axl.a(this.j);
      this.f.d(7, 8);
   }

   @Override
   public void k() {
      super.k();
      this.f.p();
   }

   @Override
   protected void a(avs var1) {
      if (var1.l) {
         switch (var1.k) {
            case 5:
               break;
            case 6:
               this.j.a(this.a);
               break;
            case 100:
               if (var1 instanceof awe) {
                  this.g.a(((awe)var1).c(), 1);
                  var1.j = this.g.c(avh.a.E);
                  avr var2 = new avr(this.j);
                  int var3 = var2.a();
                  int var4 = var2.b();
                  this.a(this.j, var3, var4);
               }
               break;
            default:
               this.f.a(var1);
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.f.a(var1, var2, var3);
      this.a(this.q, bnq.a("options.language", new Object[0]), this.l / 2, 16, 16777215);
      this.a(this.q, "(" + bnq.a("options.languageWarning", new Object[0]) + ")", this.l / 2, this.m - 56, 8421504);
      super.a(var1, var2, var3);
   }

   class a extends awi {
      private final List<String> v = Lists.newArrayList();
      private final Map<String, bnr> w = Maps.newHashMap();

      public a(ave var2) {
         super(var2, axl.this.l, axl.this.m, 32, axl.this.m - 65 + 4, 18);

         for (bnr var4 : axl.this.h.d()) {
            this.w.put(var4.a(), var4);
            this.v.add(var4.a());
         }
      }

      @Override
      protected int b() {
         return this.v.size();
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         bnr var5 = this.w.get(this.v.get(var1));
         axl.this.h.a(var5);
         axl.this.g.aN = var5.a();
         this.a.e();
         axl.this.q.a(axl.this.h.a() || axl.this.g.aO);
         axl.this.q.b(axl.this.h.b());
         axl.this.r.j = bnq.a("gui.done", new Object[0]);
         axl.this.i.j = axl.this.g.c(avh.a.E);
         axl.this.g.b();
         db.jM.Mh();
      }

      @Override
      protected boolean a(int var1) {
         return this.v.get(var1).equals(axl.this.h.c().a());
      }

      @Override
      protected int k() {
         return this.b() * 18;
      }

      @Override
      protected void a() {
         axl.this.c();
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         axl.this.q.b(true);
         axl.this.a(axl.this.q, this.w.get(this.v.get(var1)).toString(), this.b / 2, var3 + 1, 16777215);
         axl.this.q.b(axl.this.h.c().b());
      }
   }
}
