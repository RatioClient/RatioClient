package net.badlion.a;
import mc.*;

public class eq {
   public WJ texture;
   public WJ po;
   public boolean pp = false;
   public boolean visible = true;
   public boolean smooth = false;
   public int color = 16777215;
   public float alpha = 1.0F;
   public boolean pq;
   public float cH;
   public float cI;

   public void ka() {
      if (this.texture != null) {
         db.minecraft.UM().q(this.texture);
      }
   }

   public void kb() {
      if (this.po != null) {
         db.iW.dh(33988);
         db.minecraft.UM().q(this.po);
      }
   }

   public net.badlion.a.eq kc() {
      net.badlion.a.eq var1 = new net.badlion.a.eq();
      var1.texture = this.texture;
      var1.pp = this.pp;
      var1.smooth = this.smooth;
      var1.visible = this.visible;
      var1.color = this.color;
      var1.alpha = this.alpha;
      return var1;
   }
}
