package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class yr extends qH {
   private final Map<String, Function<String, zu<?>>> Bj = new HashMap<>();

   public yr(yM var1) {
      this(var1, null);
   }

   public yr(yM var1, JsonObject var2) {
      super(false);
      this.pA();
      this.b(var1);
      if (var2 == null) {
         var2 = db.getInstance().fv().bpS();
      }

      String var3 = var2.has("link") ? var2.get("link").getAsString() : "https://www.badlion.net/forum/category/2";
      Ab var4 = (Ab)((Ab)new Ab().bT("patchnotes-popup-container"))
         .d(
            new zu[]{
               ((Aa)new Aa().bT("patchnotes-popup-container-header")).BU(),
               ((Ab)new Ab().bT("patchnotes-popup-container-content")).l(this.e(var2)),
               ((Ab)new Ab().bT("patchnotes-popup-container-footer"))
                  .d(new zu[]{((AO)new AO(LC.b("View More")).bT("patchnotes-popup-container-footer-button")).f(() -> db.minecraft.dI(var3))})
            }
         );
      Ab var5 = (Ab)((Ab)new Ab().y(var4)).a(new Kr(true, 1.0F), new Kr(false, 1.0F));
      this.p(var5);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      db.getInstance().fu().D(var2.get("name").getAsString());
   }

   private List<zu<?>> e(JsonObject var1) {
      ArrayList var2 = new ArrayList();
      Ae var3 = new Ae(gP.uQ);
      if (var1.has("banner")) {
         String var4 = var1.get("banner").getAsString();
         var3 = new Ae("patchnotes-popup-banner").d(var1x -> {
            try {
               db.jl.d("patchnotes-popup-banner", var4, true);
            } catch (Exception var3x) {
            }
         });
      }

      var2.add(var3.bx(true).a(Ae.a.VERTICAL).p(1020.0F, 224.0F));
      if (var1.has("text")) {
         for (JsonElement var6 : var1.get("text").getAsJsonArray()) {
            String var7 = var6.getAsString();
            boolean var8 = false;

            for (Entry var10 : this.Bj.entrySet()) {
               if (var7.startsWith((String)var10.getKey())) {
                  var7 = var7.replace((CharSequence)var10.getKey(), "");
                  var2.add(((Function)var10.getValue()).apply(var7));
                  var8 = true;
                  break;
               }
            }

            if (!var8) {
               var2.add(new Ah(var7).bT("patch-notes-menu-line"));
            }
         }
      }

      return var2;
   }

   private void pA() {
      this.Bj.put("[h1]", var0 -> (Ah)new Ah(var0).bT("patch-notes-menu-h1"));
      this.Bj.put("[h2]", var0 -> (Ah)new Ah(var0).bT("patch-notes-menu-h2"));
      this.Bj.put("[h3]", var0 -> (Ah)new Ah(var0).bT("patch-notes-menu-h3"));
      this.Bj.put("[h4]", var0 -> (Ah)new Ah(var0).bT("patch-notes-menu-h4"));
      this.Bj.put("[h5]", var0 -> (Ah)new Ah(var0).bT("patch-notes-menu-h5"));
      this.Bj.put("[h6]", var0 -> (Ah)new Ah(var0).bT("patch-notes-menu-h6"));
      this.Bj.put("[ul]", GS::new);
      this.Bj.put("[i]", var0 -> (Ah)new Ah("§o" + var0).bT("patch-notes-menu-i"));
      this.Bj.put("[b]", var0 -> (Ah)new Ah("§l" + var0).bT("patch-notes-menu-b"));
      this.Bj.put("[u]", var0 -> (Ah)new Ah("§n" + var0).bT("patch-notes-menu-u"));
   }
}
