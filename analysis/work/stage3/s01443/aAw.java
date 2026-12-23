package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.Map;
import org.joml.Vector3i;

public abstract class aAw {
   private final Map<aAC, aAt> cqI = new EnumMap<>(aAC.class);
   private final Wa.a cqJ;
   private final Vector3i cqK = new Vector3i();

   protected aAw(Wa.a var1) {
      this.cqJ = var1;

      for (aAC var5 : aAC.SKIN_FACE_TYPES) {
         aAt var6 = this.a(var5);
         this.cqI.put(var5, var6);
         Vector3i var7 = var5.getDirX().mul(var6.getSizeX(), new Vector3i()).absolute();
         Vector3i var8 = var5.getDirY().mul(var6.getSizeY(), new Vector3i()).absolute();
         this.cqK.max(var7.add(var8));
      }
   }

   public abstract aAt a(aAC var1);

   public abstract boolean a(aBo var1);

   public abstract float bpo();

   public abstract float bpp();

   public abstract float bpq();

   public float bil() {
      return (this.cqK.x + this.bpt()) / this.cqK.x;
   }

   public float bim() {
      return (this.cqK.y + this.bpt()) / this.cqK.y;
   }

   public float bpr() {
      return (this.cqK.z + this.bpt()) / this.cqK.z;
   }

   public void a(aAz var1, aAu var2, aBo var3) {
      aAH var4 = var2.e(this.cqJ);

      for (aAC var8 : aAC.SKIN_FACE_TYPES) {
         aAt var9 = this.b(var8);
         var9.a(var1, var4, this.cqK, var3);
      }

      var4.finish();
   }

   public aAt b(aAC var1) {
      return this.cqI.get(var1);
   }

   public Wa.a bps() {
      return this.cqJ;
   }

   protected float bpt() {
      return 0.5F;
   }
}
