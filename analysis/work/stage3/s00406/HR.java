package net.badlion.a;
import mc.*;

public class HR extends Id {
   public HR(BW var1, aAn var2, xa var3) {
      super(var1, var2, var3);
   }

   @Override
   protected void Gf() {
      this.bT("skin-element-skin-container").od();
      this.d(
         new zu[]{
            new zt()
               .bT("skin-element-title-container")
               .d(new zu[]{new Ah(LC.b("Current Skin")).bT("skin-element-title"), new zt().bT("skin-element-favorite-icon")}),
            new zt().bT("skin-element-skin-preview-container").d(new zu[]{this.BO}),
            this.akm = new zt().bT("skin-element-bottom-row").d(new zu[]{(zu)((AO)((AO)new AO(LC.b("Save")).f(this.akl)).bT("skin-element-skin-btn")).nX()})
         }
      );
   }
}
