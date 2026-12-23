package net.badlion.a;
import mc.*;

public abstract class Mt {
   final Nd awz;
   final Py awA;
   private boolean awB = false;
   private boolean Sb = false;

   protected Mt() {
      int var1 = db.minecraft.UH();
      int var2 = db.minecraft.UI();
      this.awz = db.jm.ax(var1, var2);
      this.awA = new Py();
      Mu.awC.a(this);
   }

   public boolean NY() {
      if (Mu.awC.isEnabled() && !this.da()) {
         this.Sb = true;
         if (!this.awB) {
            this.bind();
            return true;
         } else {
            return false;
         }
      } else {
         this.awB = false;
         this.Sb = false;
         return true;
      }
   }

   public void endSection() {
      if (this.Sb && !this.awB) {
         this.My();
      }

      if (this.Sb) {
         this.render();
      }
   }

   public void bind() {
      db.jm.a(this.awz, false);
      db.iW.z(0.0F, 0.0F, 0.0F, 0.0F);
      db.iW.clear(16640);
      db.minecraft.Va().adK();
   }

   public void My() {
      db.jm.dl(false);
   }

   public void resize(int var1, int var2) {
      this.awz.as(var1, var2);
      this.awB = false;
   }

   public void cleanUp() {
      Mu.awC.b(this);
      db.jm.c(this.awz);
   }

   public void render() {
      db.iW.adZ();
      Py var1 = Mu.awC.NZ();
      int var2 = this.awz.cd(0).getId();
      int var3 = this.awz.cd(1).getId();
      var1.render(var2, var3);
      this.awB = true;
   }

   protected abstract boolean da();
}
