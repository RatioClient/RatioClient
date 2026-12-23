package net.badlion.a;
import mc.*;

class arW extends arV.b {
   arW(arV var1, int var2, int var3) {
      super(var2);
      this.bVI = var1;
      this.LC = var3;
   }

   @Override
   public boolean b(XH var1) {
      switch (this.LC) {
         case 1:
            return db.minecraft.kA().k(db.minecraft.Vr().T(var1.getX(), var1.getY() + 4, var1.getZ())).ame();
         case 2:
            return db.minecraft.kA().k(db.minecraft.Vr().T(var1.getX(), var1.getY() + 4, var1.getZ())).alW().akK();
         case 3:
            return db.minecraft.kA().k(db.minecraft.Vr().T(var1.getX(), var1.getY() + 3, var1.getZ())).amd();
         case 4:
            return db.minecraft.kA().k(db.minecraft.Vr().T(var1.getX(), var1.getY() + 3, var1.getZ())).amc();
         default:
            return false;
      }
   }
}
