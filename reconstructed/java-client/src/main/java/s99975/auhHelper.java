package mc;

import static mc.auh.a.b;

// Static-method bridge for the mc.auh$a (EnumArt) constant b: inside package
// mc the bare name 'a' binds to mc.a (an unrelated class), and even qualified
// forms hit the mc.auh field-vs-nested-class name ambiguity. The static-import
// channel resolves the qualifier as a type and is immune to both shadows.
final class auhHelper {
   private auhHelper() {
   }

   static auh.a b() {
      return b;
   }
}
