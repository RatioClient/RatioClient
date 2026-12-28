package mc;
import com.google.common.collect.Lists;
import java.util.List;

public class bkm extends bje {  // raw bje: jar has void b(we) + inherited b(we):boolean - obfuscator return-type-distinct overloads javac cannot express
   private static final jy j = new jy("textures/entity/zombie/zombie.png");
   private static final jy k = new jy("textures/entity/zombie/zombie_villager.png");
   private final bbj l;
   private final bcj m;
   private final List<blb<we>> n;
   private final List<blb<we>> o;

   public bkm(biu var1) {
      super(var1, new bcn(), 0.5F, 1.0F);
      blb var2 = (blb)this.h.get(0);
      this.l = this.a;
      this.m = new bcj();
      this.a(new bky(this));
      bkm$1 var3 = new bkm$1(this, this);
      this.a(var3);
      this.o = Lists.newArrayList(this.h);
      if (var2 instanceof bks) {
         this.b(var2);
         this.a(new bks(this.m.e));
      }

      this.b(var3);
      this.a(new blg(this));
      this.n = Lists.newArrayList(this.h);
   }

   public void a(we var1, double var2, double var4, double var6, float var8, float var9) {
      this.b(var1);
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected jy a(we var1) {
      return var1.co() ? k : j;
   }

   public void b(we var1) {
      if (var1.co()) {
         this.f = this.m;
         this.h = this.n;
      } else {
         this.f = this.l;
         this.h = this.o;
      }

      this.a = (bbj)this.f;
   }

   protected void a(we var1, float var2, float var3, float var4) {
      if (var1.cp()) {
         var3 += (float)(Math.cos(var1.W * 3.25) * Math.PI * 0.25);
      }

      super.a(var1, var2, var3, var4);
   }
}
