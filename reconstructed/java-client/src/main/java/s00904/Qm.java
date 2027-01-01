package net.badlion.a;
import mc.*;


public class Qm extends ST {
   static void a(Qm var0, boolean var1) {
      var0.ds(var1);
   }

   public Qm(Wr var1) {
      Uh var2 = PP.aGA;
      PP var3 = db.jd.abS().Tn().dw(var2.translate("of.options.animationsTitle"));
      Qm.a[] var5 = Qm.a.values();
      azX var6 = db.getInstance().fK();

      int var4;
      for (var4 = 0; var4 < var5.length; var4++) {
         Qm.a var7 = var5[var4];
         if (var7 != null) {
            Object var8 = null;
            switch (var7) {
               case ANIMATED_LAVA:
               case ANIMATED_WATER:
                  var8 = var3.b(
                        new Qa(new SY(-155 + var4 % 2 * 160, 21 * (var4 / 2) - 12)),
                        PP.a.aGH,
                        net.badlion.clientcommon.util.s.bU(0, var7.getSettings().length),
                        new Qn(this, var7),
                        new Qo(this, var6, var7)
                     )
                     .Tp();
                  ((Qd)var8).s(var6.C(Qm.a.access$000(var7), 0));
                  break;
               default:
                  var8 = var3.b(
                        var7 + ": ", new Qa(new SY(-155 + var4 % 2 * 160, 21 * (var4 / 2) - 12)), PP.a.aGH, var7.getSettings(), new Qp(this, var6, var7, var2)
                     )
                     .Tp();
                  ((Qd)var8).cB(var6.q(Qm.a.access$000(var7), true) ? 0 : 1);
            }
         }
      }

      String[] var10 = new String[]{
         var2.translate("options.particles.all"), var2.translate("options.particles.decreased"), var2.translate("options.particles.minimal")
      };
      PY var13 = var3.b(
            var2.translate("options.particles") + ": ", new Qa(new SY(-155 + var4 % 2 * 160, 21 * (var4 / 2) - 12)), PP.a.aGH, var10, new Qq(this, var10)
         )
         .Tp();
      ((Qd)var13).cB(db.minecraft.getGameSettings().ahp());
      var3.a(var2.translate("of.options.animation.allOn"), new Qa(new SY(-155, 179)), PP.a.aGM, new Qr(this, var3, var1));
      var3.a(var2.translate("of.options.animation.allOff"), new Qa(new SY(-75, 179)), PP.a.aGM, new Qs(this, var3, var1));
      var3.a(var2.translate("gui.done"), new Qa(new SY(5, 179)), PP.a.aGH, new Qu(this, var3, var1)).b(new Qt(this));
      PO var9 = var3.Tq();
      db.minecraft.k(var9.dd());
   }

   private void ds(boolean var1) {
      Qm.a[] var2 = Qm.a.values();
      azX var3 = db.getInstance().fK();

      for (int var4 = 0; var4 < var2.length; var4++) {
         Qm.a var5 = var2[var4];
         if (Qm.a.access$200(var5) == Integer.class) {
            if (var1) {
               var3.k(Qm.a.access$000(var5), 0);
            } else {
               var3.k(Qm.a.access$000(var5), 1);
            }
         } else {
            var3.k(Qm.a.access$000(var5), var1);
         }
      }
   }

   public static enum a {
      ANIMATED_WATER(PP.aGA.translate("of.options.ANIMATED_WATER"), "ofAnimatedWater", Integer.class),
      ANIMATED_LAVA(PP.aGA.translate("of.options.ANIMATED_LAVA"), "ofAnimatedLava", Integer.class),
      ANIMATED_FIRE(PP.aGA.translate("of.options.ANIMATED_FIRE"), "ofAnimatedFire", Boolean.class),
      ANIMATED_PORTAL(PP.aGA.translate("of.options.ANIMATED_PORTAL"), "ofAnimatedPortal", Boolean.class),
      ANIMATED_REDSTONE(PP.aGA.translate("of.options.ANIMATED_REDSTONE"), "ofAnimatedRedstone", Boolean.class),
      ANIMATED_EXPLOSION(PP.aGA.translate("of.options.ANIMATED_EXPLOSION"), "ofAnimatedExplosion", Boolean.class),
      ANIMATED_FLAME(PP.aGA.translate("of.options.ANIMATED_FLAME"), "ofAnimatedFlame", Boolean.class),
      ANIMATED_SMOKE(PP.aGA.translate("of.options.ANIMATED_SMOKE"), "ofAnimatedSmoke", Boolean.class),
      VOID_PARTICLES(PP.aGA.translate("of.options.VOID_PARTICLES"), "ofVoidParticles", Boolean.class),
      WATER_PARTICLES(PP.aGA.translate("of.options.WATER_PARTICLES"), "ofWaterParticles", Boolean.class),
      RAIN_SPLASH(PP.aGA.translate("of.options.RAIN_SPLASH"), "ofRainSplash", Boolean.class),
      PORTAL_PARTICLES(PP.aGA.translate("of.options.PORTAL_PARTICLES"), "ofPortalParticles", Boolean.class),
      POTION_PARTICLES(PP.aGA.translate("of.options.POTION_PARTICLES"), "ofPotionParticles", Boolean.class),
      DRIPPING_WATER_LAVA(PP.aGA.translate("of.options.DRIPPING_WATER_LAVA"), "ofDrippingWaterLava", Boolean.class),
      ANIMATED_TERRAIN(PP.aGA.translate("of.options.ANIMATED_TERRAIN"), "ofAnimatedTerrain", Boolean.class),
      ANIMATED_TEXTURES(PP.aGA.translate("of.options.ANIMATED_TEXTURES"), "ofAnimatedTextures", Boolean.class),
      FIREWORK_PARTICLES(PP.aGA.translate("of.options.FIREWORK_PARTICLES"), "ofFireworkParticles", Boolean.class);

      private final String name;
      private final String optionName;
      private final Class<?> optionType;

      private a(String var3, String var4, Class<?> var5) {
         this.name = var3;
         this.optionName = var4;
         this.optionType = var5;
      }

      static String access$000(a var0) {
         return var0.optionName;
      }

      static Class<?> access$200(a var0) {
         return var0.optionType;
      }


      @Override
      public String toString() {
         return this.name;
      }

      public String[] getSettings() {
         Uh var1 = PP.aGA;
         return new String[]{var1.translate("options.on"), var1.translate("options.off")};
      }
   }
}
