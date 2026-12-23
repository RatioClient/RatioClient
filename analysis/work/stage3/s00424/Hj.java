package net.badlion.a;
import mc.*;

public class Hj<T extends Hj<T>> extends AM<T> {
   private final sg.a aiV;

   public Hj(sg.a var1) {
      this.aiV = var1;
      this.c(Kc.MOUSE_DOUBLE_CLICK);
      String var2;
      String var3;
      if (var1.Ne) {
         var2 = LC.b("Invalid or corrupt!");
         var3 = "replay-loading-menu-replay-font-alert";
      } else if (var1.Nf) {
         var2 = LC.b("Incompatible version");
         var3 = "replay-loading-menu-replay-font-alert";
      } else {
         var2 = var1.Na.getServerName();
         var3 = "replay-loading-menu-replay-font";
      }

      Object var4 = new Ae(var1.Ne ? gP.vG : gP.xb);
      if (this.aiV.MY != null) {
         var4 = new zD(this.aiV.MY);
         this.aiV.MY = null;
      }

      ((zu)var4).aH(this.getLayer() + 1).bT("replay-loading-menu-replay-icon");
      this.Bc()
         .bT("replay-loading-menu-replay")
         .d(
            new zu[]{
               (zu)var4,
               (zu)((Ah)new Ah(var1.Nb).bT("replay-loading-menu-replay-font")).oc(),
               new zt()
                  .bT("replay-loading-menu-replay-inner")
                  .d(
                     new zu[]{
                        new Ah(var1.name).bT("replay-loading-menu-replay-font"), new Ah(var2).bT(var3), new Ah(var1.Nc).bT("replay-loading-menu-replay-font")
                     }
                  ),
               this.aiV.Nf ? new II(LC.b("Incompatible version {0}", var1.Na.aCo())).a(IJ.a.UP) : null
            }
         );
      if (var1.Nf) {
         this.a(new Jg(new aCN(-57312)));
      }
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      super.n(var1, var2, var3);
      if (!this.aiV.Ne) {
         ((sg)this.Hv).wi();
      }

      return true;
   }

   public sg.a FL() {
      return this.aiV;
   }
}
