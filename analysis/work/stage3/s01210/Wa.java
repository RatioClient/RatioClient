package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;

public interface Wa {
   void b(String var1, int var2, int var3);

   void a(Wa.a var1, float var2);

   void b(Wa.a var1, float var2);

   void a(Wb var1);

   Wb a(Wa.a var1);

   Matrix4f p(String var1);

   public static enum a {
      BIPED_HEAD,
      BIPED_HEADWEAR,
      BIPED_BODY,
      BIPED_RIGHT_ARM,
      BIPED_LEFT_ARM,
      BIPED_RIGHT_LEG,
      BIPED_LEFT_LEG,
      PLAYER_LEFT_ARMWEAR,
      PLAYER_RIGHT_ARMWEAR,
      PLAYER_LEFT_LEGWEAR,
      PLAYER_RIGHT_LEGWEAR,
      PLAYER_BODY_WEAR,
      PLAYER_CLOAK;

      public static final Wa.a[] BODY_PARTS = values();
   }
}
