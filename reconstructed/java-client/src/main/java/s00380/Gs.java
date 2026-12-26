package net.badlion.a;
import mc.*;


import java.util.Collection;

public class Gs extends Gv<Gs> {
   static net.badlion.clientcommon.util.cx<Float> a(Gs var0) {
      return var0.aic;
   }

   private final Ah<?> CG;
   private final zu<?> aia;
   private final zu<?> aib;
   private net.badlion.clientcommon.util.cx<Float> aic;

   public Gs() {
      this(40.0F);
   }

   public Gs(float var1) {
      super(var1);
      this.bT("image-carousel")
         .d(
            new zu[]{
               this.aia = new zt().bT("image-carousel-top"),
               new zt()
                  .bT("image-carousel-middle")
                  .d(
                     new zu[]{
                        ((AC)new AC(gP.uX).c(new String[]{"image-carousel-middle-navigation", "image-carousel-middle-navigation-left"})).f(new Gt(this)),
                        ((AC)new AC(gP.uY).c(new String[]{"image-carousel-middle-navigation", "image-carousel-middle-navigation-right"})).f(new Gu(this))
                     }
                  ),
               this.aib = new zt()
                  .bT("image-carousel-bottom")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("image-carousel-bottom-container")).d(new zu[]{this.CG = new Ah<Ah<?>>("1/1").bT("image-carousel-bottom-text")})
                     }
                  )
            }
         );
   }

   public Gs F(net.badlion.clientcommon.util.cx<Float> var1) {
      this.aic = var1;
      return this;
   }

   @Override
   public void a(String var1, Runnable var2) {
      super.a(var1, var2);
      this.EZ();
   }

   @Override
   public void cw(String var1) {
      super.cw(var1);
      this.EZ();
   }

   @Override
   public void p(Collection<String> var1) {
      super.p(var1);
      this.EZ();
   }

   @Override
   public void b(Collection<String> var1, Collection<Runnable> var2) {
      super.b(var1, var2);
      this.EZ();
   }

   @Override
   public void aI(float var1) {
      super.aI(var1);
      this.EZ();
   }

   private void EZ() {
      int var1 = (int)this.Fd() + 1;
      int var2 = this.Fe().size();
      this.CG.ca(var1 + "/" + var2);
   }

   public zu<?> Fa() {
      return this.aia;
   }

   public zu<?> Fb() {
      return this.aib;
   }
}
