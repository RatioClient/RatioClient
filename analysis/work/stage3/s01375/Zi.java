package net.badlion.a;
import mc.*;

public class Zi extends YN<Zi, WY> {
   private final WY aSr;
   private final net.badlion.clientcommon.util.cx<WY> Pk;

   public Zi(String var1, WY var2, net.badlion.clientcommon.util.cx<WY> var3) {
      super(var1);
      this.aSr = var2;
      this.Pk = var3;
   }

   public WY aoH() {
      return this.aSr;
   }

   public net.badlion.clientcommon.util.cx<WY> aoI() {
      return this.Pk;
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }
}
