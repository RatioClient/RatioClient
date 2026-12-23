package net.badlion.a;
import mc.*;

public class Ib extends Ic {
   public Ib(BW var1, aAn var2, xa var3) {
      super(var1, var2, var3);
   }

   @Override
   protected void Gf() {
      this.bT("lite-skin-element-skin-container").M(236.0F);
      this.d(
         new zu[]{
            new zt()
               .bT("lite-skin-element-title-container")
               .d(
                  new zu[]{
                     new zt().bT("lite-skin-element-favorite-icon"),
                     new Ah(LC.b("Current Skin")).bT("lite-skin-element-title"),
                     new zt().bT("lite-skin-element-favorite-icon")
                  }
               ),
            new zt().bT("skin-element-skin-preview-container").d(new zu[]{this.BO}),
            this.akm = new zt().bT("skin-element-bottom-row").d(new zu[]{((AO)new AO(LC.b("Save")).f(this.akl)).bT("lite-skin-element-skin-btn")})
         }
      );
   }
}
