package mc;
public class bjx extends bje<wa> {
   private static final jy j = new jy("textures/entity/skeleton/skeleton.png");
   private static final jy k = new jy("textures/entity/skeleton/wither_skeleton.png");

   public bjx(biu var1) {
      super(var1, new bca(), 0.5F);
      this.a(new bjx$1(this, this));
   }

   // Public per javac: the parent bjo.a(T,float) is public (obfuscator left the
   // subclass method protected in the class file — legal in bytecode, illegal in
   // source). Dispatch is identical; javac regenerates the override pair.
   public void a(wa var1, float var2) {
      if (var1.cm() == 1) {
         bfl.a(1.2F, 1.2F, 1.2F);
      }
   }

   public void C_() {
      bfl.b(0.09375F, 0.1875F, 0.0F);
   }

   protected jy a(wa var1) {
      return var1.cm() == 1 ? k : j;
   }
}
