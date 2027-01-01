package net.badlion.a;

import mc.ahu.a;
import mc.cq;

// Static-method bridge for mc.ahu$a.a(cq, cq): the qualified form 'ahu.a.a'
// resolves its middle name to a member of mc.ahu (field or nested), and the
// bare imported name would collide with net.badlion.a's own members at call
// sites; the helper's clean scope resolves the enum class unambiguously.
final class ahuHelper {
   private ahuHelper() {
   }

   static a a(cq var0, cq var1) {
      return a.a(var0, var1);
   }
}
