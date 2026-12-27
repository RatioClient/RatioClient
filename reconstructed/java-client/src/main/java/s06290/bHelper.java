package mc;
// Static-method bridge for mc.b (crash report): the qualified name 'mc.b' is
// shadowed by callers' own fields named 'b' (e.g. bhc.public static double b),
// and import-static 'a' is itself shadowed by those classes' many 'a' methods.
import static mc.b.a;

final class bHelper {
   private bHelper() {
   }

   static b ba(Throwable var0, String var1) {
      return a(var0, var1);
   }
}
