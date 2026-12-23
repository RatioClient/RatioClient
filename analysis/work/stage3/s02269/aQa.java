package net.badlion.a;
import mc.*;

public class aQa implements Wz {
   private final auq cWo;

   public aQa(auq var1) {
      this.cWo = var1;
   }

   @Override
   public String getName() {
      return this.cWo.b();
   }

   @Override
   public Wz.a agl() {
      return Wz.a.values()[this.cWo.i().ordinal()];
   }

   @Override
   public boolean a(Wz var1) {
      return this.cWo.a(((aQa)var1).cWo);
   }

   @Override
   public String bd(String var1) {
      return this.cWo.d(var1);
   }

   @Override
   public boolean agm() {
      return this.cWo.h();
   }

   @Override
   public WY getColor() {
      return WY.fromMinecraftEnum(((aul)this.cWo).l());
   }

   @Override
   public Xl l(Xl var1) {
      return net.badlion.clientcommon.util.ab.mr(this.bd(net.badlion.clientcommon.util.Z.F(var1)));
   }

   @Override
   public void m(Xl var1) {
      ((aul)this.cWo).b(net.badlion.clientcommon.util.Z.F(var1));
   }

   @Override
   public void n(Xl var1) {
      ((aul)this.cWo).c(net.badlion.clientcommon.util.Z.F(var1));
   }

   public aul bJB() {
      return (aul)this.cWo;
   }
}
