package net.badlion.a;
import mc.*;

public class qp extends qH {
   private final EI<?> Lr;
   private String text;

   public qp(String var1, String var2, String var3, String var4, net.badlion.clientcommon.util.cx<String> var5, net.badlion.clientcommon.util.cx<String> var6) {
      this("", var1, var2, var3, var4, var5, var6);
   }

   public qp(String var1, String var2, String var3, String var4, net.badlion.clientcommon.util.cx<String> var5) {
      this("", var1, var2, var3, var4, null, var5);
   }

   public qp(
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      net.badlion.clientcommon.util.cx<String> var6,
      net.badlion.clientcommon.util.cx<String> var7
   ) {
      this.text = var1;
      qq var8 = new qq(this, var6);
      qr var9 = new qr(this, var7);
      zu var10 = ((Ab)new Ab().bT("popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.translate(var2)).bT("popup-menu-header-title"), new AB("popup-menu").f(var8)}),
               new zt()
                  .bT("popup-menu-anchor")
                  .d(
                     new zu[]{
                        var3 != null ? new Ah(LC.translate(var3)).bT("popup-menu-label") : null,
                        this.Lr = new EI<EI<EI<?>>>(new qs(this)).bT("popup-menu-input-field").ck(var1)
                     }
                  ),
               ((Ab)new Ab().bT("popup-menu-footer"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.translate(var4)).f(var8)).bT("popup-menu-btn"),
                        ((AO)new AO(LC.translate(var5)).f(var9)).bT("popup-menu-btn popup-confirm")
                     }
                  )
            }
         );
      this.p(var10);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public qp ay(int var1) {
      this.Lr.bk(var1);
      this.Lr.Eg().cf(true);
      return this;
   }

   @Override
   public void open() {
      super.open();
      this.Lr.Eg().cb(true);
   }
}
