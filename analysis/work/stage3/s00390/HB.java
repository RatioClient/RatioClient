package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

public class HB extends HA {
   private final WK ajv;

   public HB(uT var1, WK var2, int var3, MutableInt var4) {
      this("", var1, var2, var3, var4);
   }

   public HB(String var1, uT var2, WK var3, int var4, MutableInt var5) {
      super(var2);
      this.ajv = var3;
      zt var6;
      this.bT("resource-pack-menu-column-resource-pack-container")
         .d(
            new zu[]{
               new HI(new HD(this), var4, var5, var3).by(true).bT("resource-pack-menu-column-resource-pack-image"),
               new zt()
                  .bT("resource-pack-menu-column-resource-pack-info")
                  .d(
                     new zu[]{
                        ((Ah)new Ah(this.ajv.aix()).bT("resource-pack-menu-column-resource-pack-title")).bT(var1),
                        ((Ah)new Ah(this.ajv.aiz()).bT("resource-pack-menu-column-resource-pack-description")).bT(var1)
                     }
                  ),
               var6 = new zt()
                  .bT("resource-pack-menu-column-resource-pack-right-container")
                  .d(
                     new zu[]{
                        new AJ(gP.vy, gP.vx, db.getInstance().fu().M(this.ajv.aix()), new HC(this, var2))
                           .bT("resource-pack-menu-column-resource-pack-favorite")
                     }
                  )
            }
         );
      if (this.ajv.aiy() != 1) {
         this.bT("resource-pack-menu-column-resource-pack-container-incompatible");
         var6.d(
            new zu[]{
               ((Ae)new Ae(gP.vl).bT("resource-pack-menu-column-resource-pack-warning"))
                  .y(
                     new II(LC.b("This resource pack is not compatible with this version of Minecraft"), "resource-pack-menu-column-resource-pack-warning")
                        .a(IJ.a.DOWN)
                  )
            }
         );
      }
   }

   public WK FT() {
      return this.ajv;
   }

   public boolean isFavorite() {
      String var1 = this.ajv.aix();
      return db.getInstance().fu().hf().contains(var1);
   }
}
