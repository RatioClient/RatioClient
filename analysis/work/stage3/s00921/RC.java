package net.badlion.a;
import mc.*;

import java.util.Locale;

public class RC extends ST {
   private static final int aIp = db.getInstance().fK().C("ofAaLevel", 0);
   private static final Float[] aIq = new Float[]{0.0F, 2.0F, 4.0F, 6.0F, 8.0F, 12.0F, 16.0F};
   private static final Um<Float> aIr = new RD();
   private static final Ui<Float> aIs = new RO();
   private static final Ui<RC.a> aIt = new RY();
   private static final Um<Float> aIu = new RZ();
   private static final Ui<Float> aIv = new Sa();
   private static final Um<Float> aIw = new Sb();
   private static final Ui<Float> aIx = new Sc();
   private static final Ui<Boolean> aIy = new Sd();
   private static final Ui<Boolean> aIz = new Se();
   private static final Ui<Integer> aIA = new RE();
   private static final Ui<Boolean> aIB = new RF();
   private static final Ui<Boolean> aIC = new RG();
   private static final Ui<Integer> aID = new RH();
   private static final Ui<Boolean> aIE = new RI();
   private static final Ui<Boolean> aIF = new RJ();
   private static final Ui<Boolean> aIG = new RK();
   private static final Ui<Boolean> aIH = new RL();
   private static final Ui<Boolean> aII = new RM();
   private static final Um<Float> aIJ = new RN();
   private static final Ui<Float> aIK = new RP();
   private static final Um<Float> aIL = new RQ();
   private static final Ui<Float> aIM = new RR();

   public RC(Wr var1) {
      Uh var2 = PP.aGA;
      PP var3;
      this.a(var3 = db.jd.abS().Tn().dw(var2.translate("of.options.qualityTitle")));
      Boolean[] var4 = new Boolean[]{Boolean.FALSE, Boolean.TRUE};
      this.a(
         var2.translate("options.mipmapLevels"),
         PP.h("options.mipmapLevels", 6),
         true,
         aIr,
         aIs,
         new Float[]{0.0F, 4.0F},
         (float)db.minecraft.getGameSettings().ahN()
      );
      this.aJB.b(new RS(this));
      this.a(
         var2.translate("of.options.MIPMAP_TYPE"),
         PP.h("of.options.MIPMAP_TYPE", 6),
         true,
         null,
         aIt,
         RC.a.values(),
         RC.a.values()[db.getInstance().fK().C("ofMipmapType", 0)]
      );
      this.aJB.b(new RT(this));
      this.a(var2.translate("of.options.AF_LEVEL"), PP.h("of.options.AF_LEVEL", 6), true, aIu, aIv, new Float[]{0.0F, 2.0F, 4.0F, 8.0F, 16.0F}, 0.0F);
      int var5 = db.getInstance().fK().C("ofAaLevel", 0);
      if (var5 >= aIq.length || var5 < 0) {
         var5 = 0;
      }

      this.a(var2.translate("of.options.AA_LEVEL"), PP.h("of.options.AA_LEVEL", 8), true, aIw, aIx, aIq, aIq[var5]);
      this.a(
         var2.translate("of.options.EMISSIVE_TEXTURES"),
         PP.h("of.options.EMISSIVE_TEXTURES", 8),
         false,
         this.dz("of.options.EMISSIVE_TEXTURES"),
         aIy,
         var4,
         db.jW.isActive() ? var4[1] : var4[0]
      );
      this.a(
         var2.translate("of.options.RANDOM_ENTITIES"),
         PP.h("of.options.RANDOM_ENTITIES", 5),
         false,
         this.dz("of.options.RANDOM_ENTITIES"),
         aIz,
         var4,
         db.jT.isActive() ? var4[1] : var4[0]
      );
      this.a(
         var2.translate("of.options.BETTER_GRASS"),
         PP.h("of.options.BETTER_GRASS", 4),
         false,
         this.dA("of.options.BETTER_GRASS"),
         aIA,
         new Integer[]{1, 2, 3},
         aKF.bEH()
      );
      this.a(var2.translate("of.options.BETTER_SNOW"), PP.h("of.options.BETTER_SNOW", 5), false, this.dz("of.options.BETTER_SNOW"), aIB, var4, aKN.isActive());
      this.a(var2.translate("of.options.CUSTOM_FONTS"), PP.h("of.options.CUSTOM_FONTS", 5), false, this.dz("of.options.CUSTOM_FONTS"), null, var4, var4[0]);
      PY var6 = this.aJB.Tp();
      var6.setDisabled(true);
      var6.b(false, new String[]{LC.b("This feature is no longer supported and is obsolete.")});
      this.a(
         var2.translate("of.options.CUSTOM_COLORS"),
         PP.h("of.options.CUSTOM_COLORS", 5),
         false,
         this.dz("of.options.CUSTOM_COLORS"),
         aIC,
         var4,
         db.jU.isActive() ? var4[1] : var4[0]
      );
      this.a(
         var2.translate("of.options.CONNECTED_TEXTURES"),
         PP.h("of.options.CONNECTED_TEXTURES", 8),
         false,
         this.dA("of.options.CONNECTED_TEXTURES"),
         aID,
         new Integer[]{1, 2, 3},
         db.getInstance().fK().C("ofConnectedTextures", 3)
      );
      this.a(
         var2.translate("of.options.NATURAL_TEXTURES"),
         PP.h("of.options.NATURAL_TEXTURES", 8),
         false,
         this.dz("of.options.NATURAL_TEXTURES"),
         aIE,
         var4,
         aMa.bGo() ? var4[1] : var4[0]
      );
      Yl var7 = db.getInstance().getWrapper().getActiveModProfile();
      if (var7 != null) {
         abq var8 = var7.getPackTweaks();
         boolean var9 = db.getInstance().fK().q("ofCustomSky", true);
         var8.ars().setValue(var9);
      }

      this.a(
         var2.translate("of.options.CUSTOM_SKY"),
         PP.h("of.options.CUSTOM_SKY", 5),
         false,
         this.dz("of.options.CUSTOM_SKY"),
         aII,
         var4,
         db.getInstance().fK().q("ofCustomSky", true) ? var4[1] : var4[0]
      );
      if (!db.iW.aeC()) {
         PY var10 = this.aJB.Tp();
         var10.setDisabled(true);
         var10.b(false, new String[]{LC.b("Your GPU doesn't support this feature (OpenGL 3.2 is needed)")});
      }

      this.a(
         var2.translate("of.options.CUSTOM_ITEMS"),
         PP.h("of.options.CUSTOM_ITEMS", 5),
         false,
         this.dz("of.options.CUSTOM_ITEMS"),
         aIF,
         var4,
         db.jX.isActive() ? var4[1] : var4[0]
      );
      this.a(
         var2.translate("of.options.CUSTOM_ENTITY_MODELS"),
         PP.h("of.options.CUSTOM_ENTITY_MODELS", 5),
         false,
         this.dz("of.options.CUSTOM_ENTITY_MODELS"),
         aIG,
         var4,
         var4[0]
      );
      this.a(
         var2.translate("of.options.CUSTOM_GUIS"),
         PP.h("of.options.CUSTOM_GUIS", 4),
         false,
         this.dz("of.options.CUSTOM_GUIS"),
         aIH,
         var4,
         db.getInstance().fK().q("ofCustomGuis", true) ? var4[1] : var4[0]
      );
      this.a(
         var2.translate("options.screenEffectScale"),
         PP.h("options.screenEffectScale", 5),
         true,
         aIJ,
         aIK,
         new Float[]{0.0F, 100.0F},
         (float)db.minecraft.getGameSettings().ahP() * 100.0F
      );
      this.a(
         var2.translate("options.fovEffectScale"),
         PP.h("options.fovEffectScale", 5),
         true,
         aIL,
         aIM,
         new Float[]{0.0F, 100.0F},
         (float)db.minecraft.getGameSettings().ahQ() * 100.0F
      );
      var3.a(var2.translate("gui.done"), new Qa(new SY(-100, 179)), PP.a.aGI, new RU(this, var3, var1));
      var3.b(new RV(this));
      PO var11 = var3.Tq();
      db.minecraft.k(var11.dd());
   }

   private Um<Boolean> dz(String var1) {
      return new RW(this, var1);
   }

   private Um<Integer> dA(String var1) {
      return new RX(this, var1);
   }

   public static enum a {
      NEAREST,
      LINEAR,
      BILINEAR,
      TRILINEAR;

      @Override
      public String toString() {
         return PP.aGA.translate("of.options.mipmap." + this.name().toLowerCase(Locale.ROOT));
      }

      public static int getGlConstant() {
         if (!aKC.bEy()) {
            return 9986;
         } else {
            azX var0 = db.getInstance().fK();
            int var1 = var0.C("ofMipmapType", 0);
            boolean var2 = var0.C("ofAfLevel", 1) > 1 || var0.C("ofAaLevel", 0) > 0;
            switch (var1) {
               case 0:
                  return 9984;
               case 1:
                  return 9986;
               case 2:
                  return var2 ? 9985 : 9986;
               case 3:
                  return var2 ? 9987 : 9986;
               default:
                  return 9986;
            }
         }
      }
   }
}
