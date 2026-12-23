package net.badlion.a;
import mc.*;

public class aqA extends zt {
   private final alw bwJ;
   private final alj bOM;
   private final aqB bON;

   public aqA(alw var1, alj var2, aqB var3) {
      this.bON = var3;
      this.bT("spirit-leap-map");
      this.bwJ = var1;
      this.bOM = var2;
      this.c(Kc.RENDER);
      this.c(Kc.MOUSE_CLICK);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      akV var2 = ais.bhD.aJC();
      double var3 = db.minecraft.kY();
      double var5 = (double)db.minecraft.UI() - db.minecraft.kZ();
      int var7 = net.badlion.clientcommon.util.cb.bCT();
      db.iW.aes();
      db.iW.r(var7, var7, 1.0F);
      var2.a(this.bOM, this.bwJ, (this.np() + 5.0F) / var7, this.nq() / var7, (this.getHeight() - 10.0F) / 100.0F / var7, var3 / var7, var5 / var7);
      db.iW.aet();
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2) && ais.bhD.aJC().aKo() != null) {
         this.bON.onPlayerClick(ais.bhD.aJC().aKo());
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }
}
