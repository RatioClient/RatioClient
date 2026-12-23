package net.badlion.a;
import mc.*;

public class FR extends Ab<FR> {
   private final mF agU;
   private final aud agV;
   private final auc agW;
   private final EI<?> Bp;

   public FR(mF var1, aud var2, auc var3, boolean var4) {
      this.a(new Kc[]{Kc.MOUSE_CLICK});
      this.agU = var1;
      this.agV = var2;
      this.agW = var3;
      this.bT("insider-customize-text-menu-mod-text-element-container");
      zt var5 = new zt().bT("insider-customize-text-menu-mod-text-element-row-1-anchor");
      if (var3.bhH()) {
         var5.y(this.Bp = new EI<EI<?>>(LC.b("Click to type"), var3.getText(), var1x -> {
            this.agW.setText(var1x);
            this.agU.rS();
         }, null, null).bT("insider-customize-text-menu-mod-text-element-input-field"));
         this.Bp.Eg().bT("insider-customize-text-menu-mod-text-element-input-field-input");
         this.Bp.ch(true).bk(120);
      } else {
         this.Bp = null;
         var5.y(new Ah(var3.bhJ().getNiceName()).bT("insider-customize-text-menu-mod-text-element-variable-text"));
      }

      this.y(var5);
      if (var4) {
         zt var6 = new zt().bT("insider-customize-text-menu-mod-text-element-row-2-anchor");
         var6.y(new AY(var3.getModColor()).bT("insider-customize-text-menu-mod-text-element-color-picker"));
         var6.y(
            ((AC)new AC(gP.vk).bT("insider-customize-text-menu-mod-text-element-delete-icon"))
               .f(
                  () -> {
                     qk var1x = new qk(
                        LC.b("Delete text section"),
                        LC.b("Are you sure you want to delete the text section {0}", this.agW.bhH() ? this.agW.getText() : this.agW.bhJ().getNiceName()),
                        LC.b("Delete"),
                        LC.b("Cancel"),
                        qk.a.DELETE,
                        new FS(this)
                     );
                     db.getInstance().fI().a(var1x, true);
                  }
               )
         );
         this.y(var6);
      }
   }

   public auc EM() {
      return this.agW;
   }
}
