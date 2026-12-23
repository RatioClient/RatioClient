package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

@aBX(
   bpW = "3.18.2"
)
public class abh extends Ys {
   @aBP
   private MutableFloat itemSize = new MutableFloat(1.0F);
   @aBP
   private MutableFloat itemPosX = new MutableFloat(1.0F);
   @aBP
   private MutableFloat itemPosY = new MutableFloat(1.0F);
   @aBP
   private MutableFloat itemPosZ = new MutableFloat(1.0F);
   @aBP
   private MutableBoolean ignoreHaste = new MutableBoolean(false);
   @aBP
   private MutableBoolean scaleSwing = new MutableBoolean(false);
   @aBP
   private MutableFloat rotateYaw = new MutableFloat(0.0F);
   @aBP
   private MutableFloat rotatePitch = new MutableFloat(0.0F);
   @aBP
   private MutableFloat rotateRoll = new MutableFloat(0.0F);
   @aBP
   private MutableFloat swingSpeed = new MutableFloat(1.0F);
   @aBP
   private final Map<String, abh.a> customItemSettingsMap = new LinkedHashMap<>();
   private transient Vg aUE;

   public abh() {
      super(LC.cW("Item Size"), LC.cW("Change the appearance of held items in first person."), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(58, 58);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.fg(LC.b("Global"));
      YQ var5 = var4.fi(LC.b("Size"));
      var5.a(new Zl(LC.b("Item Size"), this.itemSize, 0.2F, 1.5F, 0.01F), new Zh(LC.b("Scale Swing"), this.scaleSwing, this.refreshSettingsPageCallback()));
      YQ var6 = var4.fi(LC.b("Position"));
      var6.a(
         new Zl(LC.b("X Position"), this.itemPosX, 0.0F, 2.0F, 0.01F),
         new Zl(LC.b("Y Position"), this.itemPosY, 0.0F, 2.0F, 0.01F),
         new Zl(LC.b("Z Position"), this.itemPosZ, 0.0F, 2.0F, 0.01F)
      );
      YQ var7 = var4.fi(LC.b("Rotation"));
      var7.a(
         new Zl(LC.b("Yaw Rotation"), this.rotateYaw, -1.0F, 1.0F, 0.01F),
         new Zl(LC.b("Pitch Rotation"), this.rotatePitch, -1.0F, 1.0F, 0.01F),
         new Zl(LC.b("Roll Rotation"), this.rotateRoll, -1.0F, 1.0F, 0.01F)
      );
      YQ var8 = var4.fi(LC.b("Swing"));
      var8.a(new Zh(LC.b("Ignore Haste"), this.ignoreHaste), new Zl(LC.b("Swing Speed"), this.swingSpeed, 0.25F, 3.0F, 0.25F));
      YQ var9 = var3.fg(LC.b("Custom Items"));
      ArrayList var10 = new ArrayList<>(this.customItemSettingsMap.values());
      var9.K(
         new FC(
            this,
            var2,
            var10,
            var1x -> {
               if (var1x instanceof abh.a) {
                  this.customItemSettingsMap.remove(((abh.a)var1x).itemKey);
                  this.refreshSettingsPage();
               }
            },
            (var1x, var2x) -> {
               if (!(var1x instanceof abh.a)) {
                  return new ArrayList<>();
               } else {
                  abh.a var3x = (abh.a)var1x;
                  ArrayList var4x = new ArrayList();
                  var4x.add(
                     new zt()
                        .bT("mod-list-options-option-sub-option-anchor")
                        .h(var2x - 20.0F, 30.0F, var2x - 20.0F, 300.0F)
                        .d(
                           new zu[]{
                              new Ah(LC.b("Item")).bT("mod-list-options-option-sub-option-label"),
                              ((EI)new EI().bT("mod-list-options-option-sub-option-input-container"))
                                 .f("mod-list-options-option-sub-option-input-container-text")
                                 .z(var2xx -> {
                                    try {
                                       String var3xx = var2xx.toLowerCase(Locale.ROOT).replace(" ", "_");
                                       Vg var4xx = net.badlion.clientcommon.util.aW.H(var3xx, 0);
                                       if (var4xx.isEmpty()) {
                                          var3xx = this.fo(var3xx);
                                          var4xx = net.badlion.clientcommon.util.aW.H(var3xx, 0);
                                          if (var4xx.isEmpty()) {
                                             var4xx = db.minecraft.UW().c(var3xx, 1, 0);
                                          }
                                       }

                                       if (!var4xx.isEmpty()) {
                                          Ve var5x = var4xx.kC();
                                          if (var5x != null && var5x.aap() != 0) {
                                             String var6x = var3x.aqL();
                                             String var7x = this.p(var4xx);
                                             if (!var6x.equals(var7x)) {
                                                var3x.fp(var7x);
                                                this.refreshSettingsPage();
                                             }
                                          }
                                       }
                                    } catch (Exception var8x) {
                                    }
                                 })
                                 .ck(var3x.apv())
                           }
                        )
                  );
                  var4x.add(new AO("mod-list-options-option-sub-option-button", LC.b("Use held item")).f(() -> {
                     Vg var2xx = db.minecraft.UP().YD();
                     if (!var2xx.isEmpty()) {
                        Ve var3xx = var2xx.kC();
                        if (var3xx != null && var3xx.aap() != 0) {
                           var3x.fp(this.p(var2xx));
                           this.refreshSettingsPage();
                        }
                     }
                  }));
                  var4x.add(new Ah(LC.b("Size")).bT("mod-list-options-option-sub-option-header"));
                  var4x.add(this.a(LC.b("Item Size"), var2x, 0.2F, 1.5F, var3x.itemSize));
                  var4x.add(this.a("Scale Swing", var2x, var3x.scaleSwing));
                  var4x.add(new Ah(LC.b("Position")).bT("mod-list-options-option-sub-option-header"));
                  var4x.add(this.a(LC.b("X Position"), var2x, 0.0F, 2.0F, var3x.itemPosX));
                  var4x.add(this.a(LC.b("Y Position"), var2x, 0.0F, 2.0F, var3x.itemPosY));
                  var4x.add(this.a(LC.b("Z Position"), var2x, 0.0F, 2.0F, var3x.itemPosZ));
                  var4x.add(new Ah(LC.b("Rotation")).bT("mod-list-options-option-sub-option-header"));
                  var4x.add(this.a(LC.b("Yaw Rotation"), var2x, -1.0F, 1.0F, var3x.rotateYaw));
                  var4x.add(this.a(LC.b("Pitch Rotation"), var2x, -1.0F, 1.0F, var3x.rotatePitch));
                  var4x.add(this.a(LC.b("Roll Rotation"), var2x, -1.0F, 1.0F, var3x.rotateRoll));
                  var4x.add(new Ah(LC.b("Swing")).bT("mod-list-options-option-sub-option-header"));
                  var4x.add(this.a("Ignore Haste", var2x, var3x.ignoreHaste));
                  var4x.add(this.a(LC.b("Swing Speed"), var2x, 0.25F, 3.0F, 0.25F, var3x.swingSpeed));
                  return var4x;
               }
            }
         )
      );
      var9.a(LC.b("Add Custom Item"), () -> {
         abh.a var1x = this.aqw();
         this.customItemSettingsMap.put(var1x.itemKey, var1x);
         this.refreshSettingsPage();
      });
      return var3.r(this);
   }

   @Override
   public void reset() {
      this.itemSize.setValue(1.0F);
      this.scaleSwing.setValue(false);
      this.itemPosX.setValue(1.0F);
      this.itemPosY.setValue(1.0F);
      this.itemPosZ.setValue(1.0F);
      this.rotateYaw.setValue(0.0F);
      this.rotatePitch.setValue(0.0F);
      this.rotateRoll.setValue(0.0F);
      this.ignoreHaste.setValue(false);
      this.swingSpeed.setValue(1.0F);
      this.customItemSettingsMap.clear();
      super.reset();
   }

   public void cI(float var1) {
      this.cK(var1).ifPresent(var1x -> {
         Optional var2 = this.fn(this.p(var1x));
         if (var2.isPresent() && ((abh.a)var2.get()).isEnabled()) {
            ((abh.a)var2.get()).aqM();
         } else {
            float var3 = this.itemPosX.floatValue() - 1.0F;
            float var4 = this.itemPosY.floatValue() - 1.0F;
            float var5 = this.itemPosZ.floatValue() - 1.0F;
            db.iW.s(var3, var4, var5);
         }
      });
   }

   public void cJ(float var1) {
      this.cK(var1).ifPresent(var1x -> {
         Optional var2 = this.fn(this.p(var1x));
         if (var2.isPresent() && ((abh.a)var2.get()).isEnabled()) {
            ((abh.a)var2.get()).aqN();
         } else {
            float var3 = this.itemSize.floatValue();
            db.iW.r(var3, var3, var3);
            float var4 = 180.0F * this.rotateYaw.floatValue();
            db.iW.A(var4, 0.0F, 1.0F, 0.0F);
            float var5 = 180.0F * this.rotatePitch.floatValue();
            db.iW.A(var5, 0.0F, 0.0F, 1.0F);
            float var6 = 180.0F * this.rotateRoll.floatValue();
            db.iW.A(var6, 1.0F, 0.0F, 0.0F);
         }
      });
   }

   public int n(UI var1) {
      Us var2 = db.minecraft;
      UP var3 = var2.UP();
      if (var3 == null) {
         return -1;
      } else {
         Vj var4 = var2.Ve().cV(3);
         Vj var5 = var2.Ve().cV(4);
         Vg var6 = var3.YD();
         if (this.isEnabled() && var2.getGameSettings().ahf() == 0 && var1.WI().equals(var3.WI()) && !var6.isEmpty()) {
            Optional var7 = this.fn(this.p(var6));
            boolean var8 = this.ignoreHaste.booleanValue();
            float var9 = this.swingSpeed.floatValue();
            if (var7.isPresent()) {
               abh.a var10 = (abh.a)var7.get();
               var8 = var10.ignoreHaste.booleanValue();
               var9 = var10.swingSpeed.floatValue();
            }

            int var11 = 6;
            if (!var8 && var3.a(var4)) {
               var11 -= 1 + var3.b(var4).ajZ();
            } else if (!var8 && var3.a(var5)) {
               var11 += (1 + var3.b(var5).ajZ()) * 2;
            }

            return (int)(var11 / var9);
         } else {
            return -1;
         }
      }
   }

   public float aqt() {
      if (!this.isEnabled()) {
         return 1.0F;
      } else {
         UP var1 = db.minecraft.UP();
         if (var1 == null) {
            return 1.0F;
         } else {
            Vg var2 = var1.YD();
            if (var2.isEmpty()) {
               return 1.0F;
            } else {
               Optional var3 = this.fn(this.p(var2));
               return var3.map(abh.a::aqu).orElseGet(this::aqu);
            }
         }
      }
   }

   private float aqu() {
      return !this.scaleSwing.booleanValue() ? 1.0F : this.itemSize.floatValue();
   }

   private Optional<Vg> cK(float var1) {
      UP var2 = db.minecraft.UP();
      if (var2 == null) {
         return Optional.empty();
      } else {
         if (this.aUE == null || var1 < 0.1F) {
            this.aUE = var2.YD();
         }

         return this.aUE.isEmpty() ? Optional.empty() : Optional.of(this.aUE);
      }
   }

   public Optional<abh.a> o(Vg var1) {
      return this.fn(this.p(var1));
   }

   private Optional<abh.a> fn(String var1) {
      abh.a var2 = this.customItemSettingsMap.get(var1);
      return var2 != null ? Optional.of(var2) : Optional.empty();
   }

   private Optional<abh.a> aqv() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return Optional.empty();
      } else {
         Vg var2 = this.aUE;
         return var2 != null && !var2.isEmpty() ? this.fn(this.p(var2)) : Optional.empty();
      }
   }

   private String p(Vg var1) {
      String var2 = var1.aaF().replace("minecraft:", "").toLowerCase(Locale.ROOT);
      return this.fo(var2);
   }

   private String fo(String var1) {
      aBS var2 = db.getInstance().fr();
      if (var2.is1_14AndUp()) {
         switch (var1) {
            case "enchanted_golden_apple":
               var1 = "golden_apple";
               break;
            case "oak_planks":
            case "spruce_planks":
            case "birch_planks":
            case "jungle_planks":
            case "acacia_planks":
            case "dark_oak_planks":
               var1 = "planks";
               break;
            case "oak_log":
            case "spruce_log":
            case "birch_log":
            case "jungle_log":
            case "acacia_log":
            case "dark_oak_log":
               var1 = "log";
               break;
            case "splash_potion":
               var1 = "potion";
         }
      } else {
         switch (var1) {
            case "splash_potion":
               var1 = "potion";
               break;
            case "oak_wood":
            case "spruce_wood":
            case "birch_wood":
            case "jungle_wood":
            case "acacia_wood":
            case "dark_oak_wood":
               var1 = "log";
               break;
            case "oak_wood_planks":
            case "spruce_wood_planks":
            case "birch_wood_planks":
            case "jungle_wood_planks":
            case "acacia_wood_planks":
            case "dark_oak_wood_planks":
               var1 = "planks";
         }
      }

      return var1;
   }

   private zu<?> a(String var1, float var2, float var3, float var4, MutableFloat var5) {
      return this.a(var1, var2, var3, var4, 0.01F, var5);
   }

   private zu<?> a(String var1, float var2, float var3, float var4, float var5, MutableFloat var6) {
      return new zt()
         .bT("mod-list-options-option-sub-option-anchor")
         .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
         .d(
            new zu[]{
               new Ah(var1).bT("mod-list-options-option-sub-option-label"),
               new Iw((Iq.a)((var1x, var2x) -> var6.setValue(var2x))).bT("mod-option-slider").D(var3, var4).aM(var5).aN(var6.floatValue())
            }
         );
   }

   private zu<?> a(String var1, float var2, MutableBoolean var3) {
      return new zt()
         .bT("mod-list-options-option-sub-option-anchor")
         .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
         .d(new zu[]{new Aw(var3).bT("mod-list-options-option-sub-option-toggle-switch"), new Ah(var1).bT("mod-list-options-option-sub-option-label")});
   }

   private abh.a aqw() {
      abh.a var1 = new abh.a();
      var1.setEnabled(true);
      var1.itemSize.setValue(this.itemSize.getValue());
      var1.itemPosX.setValue(this.itemPosX.floatValue());
      var1.itemPosY.setValue(this.itemPosY.floatValue());
      var1.itemPosZ.setValue(this.itemPosZ.floatValue());
      var1.ignoreHaste.setValue(this.ignoreHaste.getValue());
      var1.scaleSwing.setValue(this.scaleSwing.getValue());
      var1.rotateYaw.setValue(this.rotateYaw.getValue());
      var1.rotatePitch.setValue(this.rotatePitch.getValue());
      var1.rotateRoll.setValue(this.rotateRoll.getValue());
      var1.swingSpeed.setValue(this.swingSpeed.getValue());
      UP var2 = db.minecraft.UP();
      if (var2 == null) {
         return var1;
      } else {
         Vg var3 = var2.YD();
         if (!var3.isEmpty()) {
            var1.fp(this.p(var3));
         }

         return var1;
      }
   }

   public MutableFloat aqx() {
      MutableFloat var1 = this.itemSize;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).itemSize : var1;
   }

   public MutableFloat aqy() {
      MutableFloat var1 = this.itemPosX;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).itemPosX : var1;
   }

   public MutableFloat aqz() {
      MutableFloat var1 = this.itemPosY;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).itemPosY : var1;
   }

   public MutableFloat aqA() {
      MutableFloat var1 = this.itemPosZ;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).itemPosZ : var1;
   }

   public MutableBoolean aqB() {
      MutableBoolean var1 = this.ignoreHaste;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).ignoreHaste : var1;
   }

   public MutableBoolean aqC() {
      MutableBoolean var1 = this.scaleSwing;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).scaleSwing : var1;
   }

   public MutableFloat aqD() {
      MutableFloat var1 = this.rotateYaw;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).rotateYaw : var1;
   }

   public MutableFloat aqE() {
      MutableFloat var1 = this.rotatePitch;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).rotatePitch : var1;
   }

   public MutableFloat aqF() {
      MutableFloat var1 = this.rotateRoll;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).rotateRoll : var1;
   }

   public MutableFloat aqG() {
      MutableFloat var1 = this.swingSpeed;
      Optional var2 = this.aqv();
      return var2.isPresent() ? ((abh.a)var2.get()).swingSpeed : var1;
   }

   public Vg aqH() {
      return this.aUE;
   }

   public void q(Vg var1) {
      this.aUE = var1;
   }

   public static class a implements aHf {
      @aBP
      private String itemKey = "golden_apple";
      @aBP
      private MutableFloat itemSize = new MutableFloat(1.0F);
      @aBP
      private MutableFloat itemPosX = new MutableFloat(1.0F);
      @aBP
      private MutableFloat itemPosY = new MutableFloat(1.0F);
      @aBP
      private MutableFloat itemPosZ = new MutableFloat(1.0F);
      @aBP
      private MutableBoolean ignoreHaste = new MutableBoolean(false);
      @aBP
      private MutableBoolean scaleSwing = new MutableBoolean(false);
      @aBP
      private MutableFloat rotateYaw = new MutableFloat(0.0F);
      @aBP
      private MutableFloat rotatePitch = new MutableFloat(0.0F);
      @aBP
      private MutableFloat rotateRoll = new MutableFloat(0.0F);
      @aBP
      private MutableFloat swingSpeed = new MutableFloat(1.0F);
      @aBP
      private boolean enabled;
      private transient boolean subMenuOpen = false;
      private transient boolean confirmingDeletion = false;

      @Override
      public boolean isEnabled() {
         return this.enabled;
      }

      @Override
      public void setEnabled(boolean var1) {
         this.enabled = var1;
      }

      public float aqu() {
         return !this.scaleSwing.booleanValue() ? 1.0F : this.itemSize.floatValue();
      }

      @Override
      public String apv() {
         StringBuilder var1 = new StringBuilder();

         for (String var5 : this.itemKey.split("_")) {
            var1.append(StringUtils.capitalize(var5)).append(" ");
         }

         return var1.toString().trim();
      }

      @Override
      public String aqI() {
         return this.apv();
      }

      @Override
      public String getName() {
         return "ItemSize-Item-" + this.itemKey;
      }

      @Override
      public void setName(String var1) {
      }

      @Override
      public boolean aqJ() {
         return this.subMenuOpen;
      }

      @Override
      public void eH(boolean var1) {
         this.subMenuOpen = var1;
      }

      @Override
      public boolean aqK() {
         return this.confirmingDeletion;
      }

      @Override
      public void eI(boolean var1) {
         this.confirmingDeletion = var1;
      }

      public String aqL() {
         return this.itemKey;
      }

      public void fp(String var1) {
         this.itemKey = var1;
      }

      public void aqM() {
         float var1 = this.itemPosX.floatValue() - 1.0F;
         float var2 = this.itemPosY.floatValue() - 1.0F;
         float var3 = this.itemPosZ.floatValue() - 1.0F;
         db.iW.s(var1, var2, var3);
      }

      public void aqN() {
         float var1 = this.itemSize.floatValue();
         db.iW.r(var1, var1, var1);
         float var2 = 180.0F * this.rotateYaw.floatValue();
         db.iW.A(var2, 0.0F, 1.0F, 0.0F);
         float var3 = 180.0F * this.rotatePitch.floatValue();
         db.iW.A(var3, 0.0F, 0.0F, 1.0F);
         float var4 = 180.0F * this.rotateRoll.floatValue();
         db.iW.A(var4, 1.0F, 0.0F, 0.0F);
      }
   }
}
