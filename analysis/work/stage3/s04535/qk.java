package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;

public class qk extends qH {
   private net.badlion.clientcommon.util.cx<Boolean> Ln;
   private boolean Lo = false;

   public qk(String var1, String var2, String var3, String var4, net.badlion.clientcommon.util.cx<Boolean> var5) {
      this(var1, var2, var3, var4, qk.a.CONFIRM, var5);
   }

   public qk(String var1, String var2, String var3, String var4, qk.a var5, net.badlion.clientcommon.util.cx<Boolean> var6) {
      this.Ln = var6;
      String var7 = "";
      if (db.eX()) {
         var7 = "lite";
      }

      Ay var8 = null;
      zu var9 = ((Ab)((Ab)new Ab().bT("popup-menu")).bT(var7 + "-popup-menu"))
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(var7 + "-popup-menu-header"))
                  .d(
                     new zu[]{
                        var5 == qk.a.INSIDER ? new Ae(gP.wo).bT("popup-menu-header-icon") : null,
                        ((Ah)new Ah(var1).bT("popup-menu-header-title")).bT(var7 + "-popup-menu-header-title"),
                        new AB(var7.isEmpty() ? "popup-menu" : var7 + "-popup-menu").f(new ql(this))
                     }
                  ),
               new zt().bT("popup-menu-anchor").bT(var7 + "-popup-menu-anchor").l(this.h(var7, var2)),
               ((Ab)((Ab)new Ab().bT("popup-menu-footer")).bT(var7 + "-popup-menu-footer"))
                  .d(
                     new zu[]{
                        var3 != null
                           ? (var8 = (Ay)((AO)new AO(LC.translate(var3)).f(new qm(this))).c(new String[]{"popup-menu-btn", var7 + "-popup-menu-btn"}))
                           : null,
                        var4 != null ? ((AO)new AO(LC.translate(var4)).f(new qn(this))).c(new String[]{"popup-menu-btn", var7 + "-popup-menu-btn"}) : null
                     }
                  )
            }
         );
      if (var8 != null) {
         switch (var5) {
            case CONFIRM:
            case INSIDER:
               var8.c(new String[]{"popup-confirm", var7 + "-popup-menu-confirm"});
               break;
            case DELETE:
               var8.c(new String[]{"popup-delete", var7 + "-popup-menu-delete"});
         }
      }

      this.p(var9);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (this.Ln != null) {
         this.Ln.update(this.Lo);
      }
   }

   protected List<zu<?>> h(String var1, String var2) {
      return Collections.singletonList(((Ah)new Ah(var2).bT("popup-menu-label")).bT(var1 + "-popup-menu-label"));
   }

   public void c(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.Ln = var1;
   }

   public static enum a {
      CONFIRM,
      DELETE,
      INSIDER;
   }
}
