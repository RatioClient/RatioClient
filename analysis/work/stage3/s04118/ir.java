package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class ir extends qH {
   private final Map<String, Function<String, zu<?>>> Bj = new HashMap<>();

   public ir() {
      this.pA();
      JsonObject var1 = db.getInstance().fv().bpS();
      String var2 = var1.has("title") ? var1.get("title").getAsString() : LC.b("Badlion Client Patch Notes");
      String var3 = var1.get("name").getAsString();
      String var4 = var1.has("link") ? var1.get("link").getAsString() : "https://www.badlion.net/forum/category/2";
      zt var5;
      Ab var6 = (Ab)((Ab)new Ab().bT("patch-notes-menu-container"))
         .d(
            new zu[]{
               new Aa().bT("patch-notes-menu-header-container"),
               new CW(3.0F).bT("patch-notes-menu-badlion-divider"),
               var5 = new zt()
                  .bT("patch-notes-menu-main-container")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("patch-notes-menu-title-container")
                           .d(
                              new zu[]{
                                 new zt().bT("patch-notes-menu-title-left-container").d(new zu[]{new Ah(var2).bT("patch-notes-menu-title-text")}),
                                 new zt()
                                    .bT("patch-notes-menu-title-right-container")
                                    .d(
                                       new zu[]{
                                          new Ah(var3).bT("patch-notes-menu-title-date"),
                                          ((AC)((AC)new AC(gP.vs).bT("patch-notes-menu-title-link-icon")).f(new is(this, var4)))
                                             .d(new zu[]{new II(LC.b("View on forum")).a(IJ.a.LEFT)})
                                       }
                                    )
                              }
                           ),
                        new CX().bT("patch-notes-menu-title-divider")
                     }
                  ),
               ((Ab)new Ab().bT("patch-notes-menu-footer-container"))
                  .d(new zu[]{((AO)new AO(LC.b("Full Patch Notes")).bT("patch-notes-menu-footer-button")).f(new iw(this, var4))})
            }
         );

      for (JsonElement var9 : var1.get("text").getAsJsonArray()) {
         String var10 = var9.getAsString();
         boolean var11 = false;

         for (Entry var13 : this.Bj.entrySet()) {
            if (var10.startsWith((String)var13.getKey())) {
               var10 = var10.replace((CharSequence)var13.getKey(), "");
               var5.y((zu<?>)((Function)var13.getValue()).apply(var10));
               var11 = true;
               break;
            }
         }

         if (!var11) {
            var5.y(new Ah(var10).bT("patch-notes-menu-line"));
         }
      }

      this.p(var6);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void pA() {
      this.Bj.put("[h1]", new ix(this));
      this.Bj.put("[h2]", new iy(this));
      this.Bj.put("[h3]", new iz(this));
      this.Bj.put("[h4]", new iA(this));
      this.Bj.put("[h5]", new iB(this));
      this.Bj.put("[h6]", new iC(this));
      this.Bj.put("[ul]", new iD(this));
      this.Bj.put("[i]", new it(this));
      this.Bj.put("[b]", new iu(this));
      this.Bj.put("[u]", new iv(this));
   }
}
