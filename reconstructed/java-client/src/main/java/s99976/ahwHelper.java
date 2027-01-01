package net.badlion.a;

import mc.ahw.a;
import mc.cq;

// Static-method bridge for mc.ahw$a.a(cq$a): in expression position the
// qualifier 'ahw.a' binds to mc.ahw's static field a (Lamm, the property key),
// never to the nested enum class — fields beat nested classes for qualified
// expressions, so the enum factory is unreachable by its source name here.
final class ahwHelper {
   private ahwHelper() {
   }

   static a a(cq.a var0) {
      return a.a(var0);
   }
}
