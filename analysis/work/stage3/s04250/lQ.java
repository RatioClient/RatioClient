package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.util.Pair;

public class lQ extends yM {
   public static final float DX = 1000.0F;
   public static final float DY = 1000.0F;
   private static final Map<Class<? extends yM>, Pair<String, String>> DZ = new LinkedHashMap<>();
   private final List<Ei<?>> Ea = new ArrayList<>();
   private final EN<?> BY;
   private final zt Eb;
   private boolean Ec = false;
   private String CU = " ";

   public lQ() {
      this.qU();
      this.aM(true);
      Ab var1 = (Ab)((Ab)new Ab().bT("gsm-container"))
         .d(new zu[]{this.BY = new EN<EN<?>>(new lR(this)).bT("gsm-search"), this.Eb = new zt().bT("gsm-results")});
      this.Eb.Bj().Bz().tu = 8.0F;
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.aK("");
      db.jp.l(new lS(this));
      JsonObject var2 = new JsonObject();
      var2.addProperty("type", "keybind");
      db.getInstance().fn().a(No.CLIENT_GLOBAL_SEARCH_OPENED, var2);
   }

   @Override
   public void tick() {
      super.tick();
      if (!this.Ec) {
         this.BY.Eg().cb(true);
         this.Ec = true;
      }
   }

   public static void a(List<Ei<?>> var0, IR var1) {
      ArrayList var2 = new ArrayList();
      boolean var3 = db.getInstance().getWrapper().getActiveModProfile().getSchematica().isForceDisabled();

      try {
         for (Entry var5 : DZ.entrySet()) {
            if (!var3 || !((String)((Pair)var5.getValue()).getA()).equals(gP.xq)) {
               for (Field var9 : ((Class)var5.getKey()).getDeclaredFields()) {
                  if (var9.isAnnotationPresent(aBV.class)) {
                     String var10 = (String)var9.get(null);
                     var2.add(
                        new lQ.b((String)((Pair)var5.getValue()).getA(), (String)((Pair)var5.getValue()).getB(), var10, (Class<? extends yM>)var5.getKey())
                     );
                  }
               }
            }
         }
      } catch (Exception var11) {
      }

      dI var12 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();

      for (String var16 : var12.iU()) {
         Emote var19 = db.getInstance().fk().ad(var16);
         if (var19 != null && ej.V(var19.id)) {
            var2.add(new lQ.a(var19));
         }
      }

      for (aFJ var17 : db.getInstance().eY().bsE().bwJ().values()) {
         if (aFL.X(var17.bru())) {
            var2.add(new lQ.e(var17));
         }
      }

      ArrayList var15 = new ArrayList();

      for (Yq var20 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
         if (var20.isShowInModslist() && !var20.isForceDisabled()) {
            var15.add(var20);
         }
      }

      db.minecraft.q(new lT(var2));
      db.minecraft.q(new lU(var2, var0, var15, var1));
   }

   private void aK(String var1) {
      var1 = var1.toLowerCase(Locale.ROOT);
      if (!this.CU.equalsIgnoreCase(var1)) {
         this.CU = var1;

         for (zu var3 : this.Eb.getChildren()) {
            var3.rE();
         }

         this.Eb.getChildren().clear();
         if (var1.isEmpty()) {
            this.Eb.y(new Ah(LC.b("Start typing to search...")).bT("gsm-no-results"));
         } else {
            for (Ei var7 : this.Ea) {
               if (var7.getText().toLowerCase(Locale.ROOT).contains(var1)) {
                  this.Eb.y(var7);
               }
            }
         }

         for (zu var8 : this.Eb.getChildren()) {
            var8.k(this);
         }

         this.Eb.Bl();
      }
   }

   public String qT() {
      return this.CU;
   }

   private void qU() {
      DZ.remove(xa.class);
      DZ.remove(wZ.class);
      DZ.put(db.eX() ? wZ.class : xa.class, Pair.of(gP.uM, xa.RK));
   }

   static {
      String var0 = db.jl.ad("spray-example-icon", "blc/textures/cosmetics/spray/spray_40.png");
      String var1 = db.jl.ad("mod-profile-menu", "blc/textures/gui/icon/profiles.png");
      DZ.put(lV.class, Pair.of(gP.zJ.nz(), LC.b("Premium Menu")));
      DZ.put(wQ.class, Pair.of(db.jl.ad("hd-skin-menu", "blc/textures/gui/icon/hd_skins.png"), LC.b("HD Skin Menu")));
      DZ.put(gQ.class, Pair.of(db.jl.ad("controls-menu", "blc/textures/gui/icon/controller.png"), LC.b("Controls Menu")));
      DZ.put(im.class, Pair.of(gP.ws.nz(), LC.b("Friends Menu")));
      DZ.put(kv.class, Pair.of(net.badlion.clientcommon.emotes.emotes.a.qr.kr(), LC.b("Emote Menu")));
      DZ.put(kw.class, Pair.of(net.badlion.clientcommon.emotes.emotes.a.qr.kr(), LC.b("Emote Wheel")));
      DZ.put(kx.class, Pair.of(var0, LC.b("Sprays Menu")));
      DZ.put(ky.class, Pair.of(var0, LC.b("Sprays Wheel")));
      DZ.put(uT.class, Pair.of(db.jl.ad("resource-pack-menu", "blc/textures/gui/icon/resource_packs.png"), LC.b("Resource Pack Menu")));
      DZ.put(ry.class, Pair.of(var1, LC.b("Preset Profile Menu")));
      DZ.put(rM.class, Pair.of(var1, LC.b("Search Profile Menu")));
      DZ.put(rP.class, Pair.of(var1, LC.b("Uploaded Profile Menu")));
      DZ.put(rE.class, Pair.of(var1, LC.b("Profile Settings")));
      DZ.put(vC.class, Pair.of(gP.xq.nz(), LC.b("Export Schematic")));
      DZ.put(vP.class, Pair.of(gP.xq.nz(), LC.b("Load Schematic")));
      DZ.put(vY.class, Pair.of(gP.xq.nz(), LC.b("Schematic Material")));
      DZ.put(wf.class, Pair.of(gP.xq.nz(), LC.b("Move Schematic")));
      DZ.put(pL.class, Pair.of(gP.ws.nz(), LC.b("Party Menu")));
   }

   private static class a implements lQ.c {
      private final Emote emote;

      public a(Emote var1) {
         this.emote = var1;
      }

      @Override
      public Ei<?> qV() {
         return new Ea(this.emote);
      }
   }

   private static class b implements lQ.c {
      private final String iconKey;
      private final String Ei;
      private final String text;
      private final Class<? extends yM> Ej;

      public b(String var1, String var2, String var3, Class<? extends yM> var4) {
         this.iconKey = var1;
         this.Ei = var2;
         this.text = var3;
         this.Ej = var4;
      }

      @Override
      public Ei<?> qV() {
         return new Ej(this.iconKey, this.Ei, this.text, this.Ej);
      }
   }

   private interface c {
      Ei<?> qV();
   }

   private static class d implements lQ.c {
      private final wF Ek;
      private final String El;

      public d(wF var1) {
         this(var1, null);
      }

      public d(wF var1, String var2) {
         this.Ek = var1;
         this.El = var2;
      }

      @Override
      public Ei<?> qV() {
         return new En(this.Ek, this.El);
      }
   }

   private static class e implements lQ.c {
      private final aFJ Em;

      public e(aFJ var1) {
         this.Em = var1;
      }

      @Override
      public Ei<?> qV() {
         return new Ep(this.Em.bwj(), this.Em);
      }
   }
}
