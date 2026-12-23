package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class asG extends Ys {
   private final transient asI soundsMod;
   private transient asH bXp;
   private final transient List<String> bXq = new ArrayList<>();
   private transient asG.a bXr;

   public asG(asI var1) {
      super(LC.cW("Sounds Mod"), LC.cW("Sounds"), false);
      this.soundsMod = var1;
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getWrapper().getActiveModProfile().getSoundsMod();
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void a(String var1, asH var2) {
      this.name = var1;
      this.bXp = var2;
   }

   @Override
   public void reset() {
      if (this.bXp != null) {
         this.bXp.subCategories.forEach(var0 -> var0.volume.setValue(1.0));
         super.reset();
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      nc var3 = db.getInstance().fI().r(nc.rb());
      boolean var4 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares().getValue();
      YO var5 = new YO(this, var2);
      YQ var6 = var5.a(YJ.NONE);
      FN var7 = new FN(this, var3, LC.b("Nested"), var2);
      FN var8 = new FN(this, var3, LC.b("Sounds"), var2);
      boolean var9 = false;

      for (asH var11 : this.bXp.subCategories) {
         if (var11.subCategories != null && !var11.subCategories.isEmpty()) {
            var9 = true;
            var7.a(var11.bXw, this.soundsMod.a(var3, var11, var4, false, () -> {
               if (this.bXr == null) {
                  this.bXr = new asG.a(null, this.bXp.bXv);
               } else {
                  this.bXr = new asG.a(this.bXr, this.bXp.bXv);
               }
            }));
         } else {
            var8.a(var11.bXw, this.c(var11));
         }
      }

      if (var9) {
         var6.K(var7);
      }

      var6.K(var8);
      return var5.r(this);
   }

   private zu<?> b(asH var1) {
      WJ var2 = var1.getResourceLocation();
      return ((AC)new AC(gP.wh).f(() -> {
         asI.bXA = true;
         if (db.minecraft.b(var2, var1.volume.floatValue())) {
            db.minecraft.q(() -> db.minecraft.c(var2, var1.volume.floatValue()));
         } else {
            db.minecraft.q(() -> db.minecraft.a(var2, var1.volume.floatValue()));
         }
      })).i(() -> db.minecraft.b(var2, var1.volume.floatValue()) ? gP.xh : gP.wh);
   }

   private zu<?> c(asH var1) {
      String var2 = var1.bbj();
      return ((Ab)new Ab().bT("sounds-mod-sound-element-container"))
         .d(
            new zu[]{
               new Ah(WY.AQUA + var1.bbi()).bT("sounds-mod-sound-title"),
               new zt().bT("sounds-mod-sound-slider-container").d(new zu[]{this.b(var1), new Ir((Iq.a)((var3, var4) -> {
                  var1.volume.setValue(var4);
                  if (!this.bXq.contains(var2)) {
                     this.bXq.add(var2);
                  }
               })).D(0.0F, 1.0F).aR(0.1F).aQ(var1.volume.floatValue()).bT("sounds-mod-sound-slider")})
            }
         );
   }

   @Override
   public At.a getCustomBackButtonCallback() {
      if (!this.bXq.isEmpty()) {
         this.soundsMod.az(this.bXq);
         this.bXq.clear();
      }

      nc var1 = db.getInstance().fI().r(nc.rb());
      return () -> {
         if (this.bXr != null) {
            this.a(this.bXr.bXt.bXw, this.bXr.bXt);
            var1.d(this);
            this.bXr = this.bXr.bXs;
         } else {
            var1.d(this.getParentMod());
         }
      };
   }

   @Override
   public boolean isEnabled() {
      return this.getParentMod().isEnabled();
   }

   @Override
   public void setEnabled(boolean var1) {
      this.getParentMod().setEnabled(var1);
   }

   public class a {
      public asG.a bXs;
      public asH bXt;

      public a(asG.a var2, asH var3) {
         this.bXs = var2;
         this.bXt = var3;
      }
   }
}
