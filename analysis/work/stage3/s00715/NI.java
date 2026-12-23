package net.badlion.a;
import mc.*;

import org.joml.Vector4f;

public class NI extends Lk {
   public static final PM aCx = NJ.dk("blur");
   public static final Vector4f aCy = new Vector4f(1.0F, 1.0F, 1.0F, 0.5F);
   public static final float aCz = 1.5F;
   private static NI aCA;

   public static NI QX() {
      if (aCA == null) {
         aCA = new NI();
      }

      return aCA;
   }

   private NI() {
      super(4.0F);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && this.isEnabled() && db.jt.QS();
   }

   private boolean isEnabled() {
      net.badlion.clientcommon.mods.render.d var1 = db.getInstance().getWrapper().getActiveModProfile().getParticles();
      return super.isSupported() && var1.hasParticleGlow() && var1.getGlowCloakParticles().booleanValue();
   }
}
