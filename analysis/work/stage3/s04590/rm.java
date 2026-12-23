package net.badlion.a;
import mc.*;

class rm implements At.a {
   rm(ri var1, YB var2, int var3) {
      this.Mc = var1;
      this.Md = var2;
      this.LC = var3;
   }

   @Override
   public void onClick() {
      ri.b(this.Mc, this.Md);
      ri.b(this.Mc).setIndex(this.LC);
      ri.b(this.Mc).Bl();
   }
}
