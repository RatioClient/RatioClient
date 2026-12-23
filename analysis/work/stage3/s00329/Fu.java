package net.badlion.a;
import mc.*;

public class Fu extends FW {
   private final boolean age = false;
   private AJ<?> agf;
   private AJ<?> GU;

   public Fu(nc var1, Yq var2, net.badlion.clientcommon.util.bo var3, String var4) {
      this(false, var1, var2, var3, var4, false);
   }

   public Fu(boolean var1, nc var2, Yq var3, net.badlion.clientcommon.util.bo var4, String var5, boolean var6) {
      super(var2, var3, var4, var5);
      if (var6 || var1) {
         this.x(this.agf);
         this.agf = null;
      }

      if (var1) {
         this.x(this.GU);
         this.GU = null;
      }
   }

   @Override
   protected void a(nc var1, net.badlion.clientcommon.util.bo var2, String var3, boolean var4, boolean var5) {
      this.d(
         new zu[]{
            new zt()
               .bT("lite-mods-container-anchor")
               .d(new zu[]{((Ah)new Ah(this.GR.getDisplayName()).bT("mods-container-mod-text")).bT(var3 + "-mods-container-mod-text")}),
            !var4 && !var5
               ? null
               : (
                  this.aha = new Ab<Ab<Ab<?>>>()
                     .bT("mods-container-mod-text-new-container")
                     .d(new zu[]{new Ah(var4 ? LC.b("New") : LC.b("Updated")).bT("mods-container-mod-text-new")})
               ),
            this.CF = new Ae<Ae<Ae<Ae<Ae<Ae<?>>>>>>(this.GR.getIconTextureKey())
               .bT("mods-container-mod-icon")
               .bT(var3 + "-mods-container-mod-icon")
               .bx(true)
               .a(Ae.a.BOTH)
               .O(!var4 && !var5 ? 0.0F : -15.0F),
            this.c(var2),
            new II(this.GR.getDescription()).a(IJ.a.MOUSE_BOTTOM)
         }
      );
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      boolean var4 = this.H(var1, var2);
      boolean var5 = this.getCategory().getName().equals("Favorites");
      if (this.GU != null && var4 == this.GU.isHidden()) {
         this.GU.bj(!var4 && !var5);
         this.GU.nL();
      }

      if (this.agf != null && this.age && var4 == this.agf.isHidden()) {
         this.agf.bj(!var4);
         this.agf.nL();
      }

      return super.d(var1, var2, var3);
   }

   protected zt c(net.badlion.clientcommon.util.bo var1) {
      zt var2 = new zt()
         .bT("lite-mods-container-anchor")
         .d(
            new zu[]{
               this.agf = new AJ<AJ<AJ<?>>>(gP.vk, gP.vk, false, new Fv(this)).bT("mods-container-mod-delete").bj(true),
               this.agY = new Aw(this.enabled, new Fx(this)).bT("lite-mods-container-mod-toggle"),
               this.GU = new AJ<AJ<AJ<?>>>(gP.vy, gP.vx, var1.getName().equals("Favorites"), new Fy(this, var1))
                  .bT("mods-container-mod-favorite")
                  .bj(!var1.getName().equals("Favorites"))
            }
         );
      if (this.enabled.bBu()) {
         this.agY.y(new II(LC.translate(this.GR.getForceReason())).a(IJ.a.UP).cC(true));
      }

      return var2;
   }
}
