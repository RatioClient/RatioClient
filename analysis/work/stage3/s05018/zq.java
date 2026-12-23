package net.badlion.a;
import mc.*;

public class zq extends zt {
   private final Ay<?>[] VO;
   private net.badlion.clientcommon.mods.render.aY horizontalAlignment;
   private net.badlion.clientcommon.mods.render.dq verticalAlignment;
   private net.badlion.a.zq.a VP;

   public zq(net.badlion.clientcommon.mods.render.aY var1, net.badlion.clientcommon.mods.render.dq var2) {
      this.horizontalAlignment = var1;
      this.verticalAlignment = var2;
      this.bT("editing-align-element");
      this.VO = new Ay[9];

      for (int var3 = 0; var3 < 9; var3++) {
         this.VO[var3] = new Ay<Ay<Ay<?>>>().bT(this.AN()).f(new zr(this, var3));
         this.y(this.VO[var3]);
      }

      this.a(new Kc[]{Kc.MOUSE_CLICK, Kc.CURSOR_TYPE, Kc.MOUSE_HOVER, Kc.RENDER});
   }

   public net.badlion.a.zq a(net.badlion.a.zq.a var1) {
      this.VP = var1;
      return this;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public net.badlion.a.zq b(net.badlion.clientcommon.mods.render.aY var1, net.badlion.clientcommon.mods.render.dq var2) {
      this.horizontalAlignment = var1;
      this.verticalAlignment = var2;
      byte var3 = -1;
      if (var1 != null && var2 != null) {
         switch (var1) {
            case LEFT:
               var3 = 0;
               break;
            case CENTER:
               var3 = 1;
               break;
            case RIGHT:
               var3 = 2;
         }

         switch (var2) {
            case TOP:
               var3 += 0;
               break;
            case MIDDLE:
               var3 += 3;
               break;
            case BOTTOM:
               var3 += 6;
         }
      }

      for (int var4 = 0; var4 < 9; var4++) {
         if (var4 == var3) {
            this.VO[var4].bT("tab-active");
         } else {
            this.VO[var4].bU("tab-active");
         }
      }

      return this;
   }

   private void aG(int var1) {
      net.badlion.clientcommon.mods.render.aY var2;
      switch (var1 % 3) {
         case 0:
         default:
            var2 = net.badlion.clientcommon.mods.render.aY.LEFT;
            break;
         case 1:
            var2 = net.badlion.clientcommon.mods.render.aY.CENTER;
            break;
         case 2:
            var2 = net.badlion.clientcommon.mods.render.aY.RIGHT;
      }

      net.badlion.clientcommon.mods.render.dq var3;
      switch ((int)Math.floor(var1 / 3.0F)) {
         case 0:
         default:
            var3 = net.badlion.clientcommon.mods.render.dq.TOP;
            break;
         case 1:
            var3 = net.badlion.clientcommon.mods.render.dq.MIDDLE;
            break;
         case 2:
            var3 = net.badlion.clientcommon.mods.render.dq.BOTTOM;
      }

      if (var2 == this.horizontalAlignment && var3 == this.verticalAlignment) {
         this.VO[var1].bU("tab-active");
         this.horizontalAlignment = null;
         this.verticalAlignment = null;
      } else {
         for (int var4 = 0; var4 < 9; var4++) {
            this.VO[var4].bU("tab-active");
         }

         this.VO[var1].bT("tab-active");
         this.horizontalAlignment = var2;
         this.verticalAlignment = var3;
      }

      if (this.VP != null) {
         this.VP.a(this.horizontalAlignment, this.verticalAlignment);
      }
   }

   protected String AN() {
      return "editing-align-button";
   }

   public interface a {
      void a(net.badlion.clientcommon.mods.render.aY var1, net.badlion.clientcommon.mods.render.dq var2);
   }
}
