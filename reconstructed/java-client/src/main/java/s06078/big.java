package mc;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;

public class big extends bjl {  // raw: jar sig bjl<um>; javac-21 erasure-overload fix (see bjl)
   public static final jy a = new jy("textures/entity/armorstand/wood.png");
   public bky heldItem;
   public bks getHead;

   public big(biu var1) {
      super(var1, new bat(), 0.0F);
      big$1 var2 = new big$1(this, this);
      this.a(var2);
      this.heldItem = new bky(this);
      this.a(this.heldItem);
      this.getHead = new bks(this.a().e);
      this.a(this.getHead);
   }

   protected jy a(pk var1) {
      return this.a((um)var1);
   }

   protected jy a(um var1) {
      return a;
   }

   public bat a() {
      return (bat)super.b();
   }

   protected void a(um var1, float var2, float var3, float var4) {
      bfl.b(180.0F - var3, 0.0F, 1.0F, 0.0F);
   }

   protected boolean b(um var1) {
      return !ais.bhn.aGA() || !var1.aM().startsWith("§cThis location isn't perfect! :(") && !var1.aM().startsWith("§c/!\\") ? var1.aN() : false;
   }

   public void doRender(um var1, double var2, double var4, double var6, float var8, float var9) {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideArmorStands().isTrue()) {
         if (!aF.cFR) {
            this.b(var1, var2, var4, var6);
         }
      } else {
         if (var1.ax()) {
            for (zx var13 : var1.as()) {
               if (var13 != null) {
                  super.a(var1, var2, var4, var6, var8, var9);
                  return;
               }
            }

            if (!aF.cFR) {
               this.b(var1, var2, var4, var6);
            }
         } else {
            super.a(var1, var2, var4, var6, var8, var9);
         }
      }
   }
}
