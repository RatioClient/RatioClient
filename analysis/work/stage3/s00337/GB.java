package net.badlion.a;
import mc.*;

public class GB extends Ay<GB> {
   private Ae<?> CF;
   private GB.a aim;
   private At.a Yw;
   private net.badlion.clientcommon.util.co<Boolean> ain;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public GB(GB.a var1) {
      this.aim = var1;
      this.ain = new GC(this);
      this.bT("page-button-element-page");
      gN var2;
      switch (this.aim) {
         case BACKWARDS:
            this.bT("page-button-element-prev");
            var2 = gP.vg;
            break;
         case FORWARDS:
            this.bT("page-button-element-next");
            var2 = gP.vh;
            break;
         default:
            return;
      }

      this.y(this.CF = new Ae<Ae<Ae<Ae<?>>>>(var2).bT("page-button-element-icon").bx(true).a(Ae.a.BOTH));
   }

   @Override
   public void a(IR var1) {
      if (this.ain.get()) {
         if (!this.CF.getClasses().contains("page-button-element-clickable")) {
            this.CF.bU("page-button-element-unclickable");
            this.CF.bT("page-button-element-clickable");
            this.CF.nx();
         }
      } else if (!this.CF.getClasses().contains("page-button-element-unclickable")) {
         this.CF.bU("page-button-element-clickable");
         this.CF.bT("page-button-element-unclickable");
         this.CF.nx();
      }

      super.a(var1);
   }

   @Override
   public void onClick() {
      if (this.Yw != null) {
         this.Yw.onClick();
      }
   }

   public GB k(At.a var1) {
      this.Yw = var1;
      return this;
   }

   public GB a(GB.a var1) {
      this.aim = var1;
      return this;
   }

   public GB o(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.ain = var1;
      return this;
   }

   public static enum a {
      FORWARDS,
      BACKWARDS;
   }
}
