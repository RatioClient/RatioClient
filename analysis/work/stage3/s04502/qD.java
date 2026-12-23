package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;

public class qD extends qH {
   public qD(yM var1) {
      this.b(var1);
      this.aN(true);
      this.aM(true);
      zu var2 = ((Ab)new Ab().bT("product-popup-main"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("product-popup-header"))
                  .d(new zu[]{new Ah(LC.b("NVIDIA Driver Update")).bT("product-popup-header-text"), new AB("product").f(new qE(this))}),
               ((Ab)new Ab().bT("product-popup-content"))
                  .d(
                     new zu[]{
                        (zu)((Ah)((Ah)new Ah(
                                    LC.b(
                                       "Please update your NVIDIA drivers to the latest version. As this will fix Minecraft related rendering issues present on older drivers."
                                    )
                                 )
                                 .N(true))
                              .aa(600.0F))
                           .t(4.0F, 0.0F),
                        new Ah(LC.b("You are on {0}, the latest is 535.98", GL11.glGetString(7938))).bT("product-popup-content-text")
                     }
                  ),
               ((Ab)new Ab().bT("product-popup-footer"))
                  .d(new zu[]{new AO("product-submit", LC.b("Download")).f(new qF(this)), new AO("product-skip", LC.b("Skip")).f(new qG(this))})
            }
         );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
