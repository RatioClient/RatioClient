package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.List;

public class EB<T extends EB<?>> extends Ew<T> {
   protected Dg<?> adL;

   public <D extends Df> EB(String var1, D var2, D[] var3, net.badlion.clientcommon.util.cx<D> var4, Function<D, String> var5) {
      super(var1, var2, var3, var4, var5);
   }

   @Override
   protected <D> void b(String var1, D var2, D[] var3, net.badlion.clientcommon.util.cx<D> var4, Function<D, String> var5) {
      boolean var6 = db.minecraft.kA() != null;
      this.adI = new Ab<Ab<Ab<Ab<?>>>>()
         .bT("lite-left-igm-search-container")
         .aH(2)
         .d(new zu[]{this.adL = new Dg<>(var2, var3, var4, var5).bT("lite-left-igm-dropdown"), this.BI = new EN<EN<?>>().bT("lite-left-igm-search")});
      if (var6) {
         this.adI
            .y(
               ((AC)new AC("lite-left-igm-pencil", gP.wJ).f(() -> db.getInstance().fI().l(lB.qS())))
                  .d(new zu[]{new II(LC.b("Enable GUI Editing")).a(IJ.a.DOWN)})
            );
      }

      this.y(this.adI);
   }

   @Override
   public <D> void a(String var1, D var2, D[] var3, net.badlion.clientcommon.util.cx<D> var4, Function<D, String> var5) {
      List var6 = this.adI.getChildren();
      int var7 = var6.indexOf(this.adL);
      this.adL.rE();
      var6.remove(this.adL);
      this.adL = new Dg<>(var2, var3, var4, var5).bT("lite-left-igm-dropdown");
      this.adI.a(var7, this.adL);
      this.adL.k(this.Hv);
      this.adI.Bl();
   }
}
