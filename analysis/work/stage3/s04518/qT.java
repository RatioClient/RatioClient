package net.badlion.a;
import mc.*;

public class qT extends qH {
   private final String LM;
   private final String LN;
   private final AO<?> LO;
   private final AO<?> LP;
   private final net.badlion.clientcommon.util.cx<Boolean> Ln;
   private final long LQ;
   private final boolean LR;
   private long LS;

   public qT(String var1, String var2, String var3, net.badlion.clientcommon.util.cx<Boolean> var4, long var5) {
      this(var1, var2, var3, null, var4, var5, false);
   }

   public qT(String var1, String var2, String var3, String var4, net.badlion.clientcommon.util.cx<Boolean> var5, long var6, boolean var8) {
      super(false);
      this.LM = var3;
      this.LN = var4;
      this.Ln = var5;
      this.LQ = var6;
      this.LR = this.LN != null && var8;
      if (var4 != null) {
         this.LP = new AO<AO<AO<?>>>(var4).f(new qU(this)).bT("popup-menu-btn");
      } else {
         this.LP = null;
      }

      if (var3 != null) {
         this.LO = new AO<AO<AO<?>>>(var3).f(new qV(this)).bT("popup-menu-btn");
      } else {
         this.LO = null;
      }

      zu var9 = ((Ab)new Ab().bT("popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(var1).bT("popup-menu-header-title")}),
               new zt().bT("popup-menu-anchor").y(new Ah(var2).bT("popup-menu-label")),
               ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{this.LP, this.LO})
            }
         );
      this.p(var9);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void render() {
      long var1 = System.currentTimeMillis();
      String var3;
      if (var1 - this.LS > this.LQ) {
         if (this.LR) {
            var3 = this.LN;
         } else {
            var3 = this.LM;
         }
      } else {
         var3 = LC.b("Please Wait ...") + "  " + (int)Math.ceil((this.LQ - (var1 - this.LS)) / 1000.0);
      }

      if (this.LR) {
         this.LP.setLabel(var3);
         this.LP.bm(true);
      } else {
         this.LO.setLabel(var3);
         this.LO.bm(true);
      }

      super.render();
   }

   @Override
   protected void open() {
      this.LS = System.currentTimeMillis();
      super.open();
   }

   public void at(boolean var1) {
      long var2 = System.currentTimeMillis();
      boolean var4 = !this.LR || !var1;
      if (!var4 || var2 - this.LS > this.LQ) {
         super.close(true);
         if (this.Ln != null) {
            this.Ln.update(var1);
         }
      }
   }
}
