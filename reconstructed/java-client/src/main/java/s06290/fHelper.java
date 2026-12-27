package mc;
// Static-method bridge for mc.f whose qualified name 'mc.f' is shadowed by the
// Badlion-patched top-level class mc/mc.class on the analysis classpath
// (same package name). Import-static works inside this helper because the
// helper declares no members named 'a'.
import static mc.f.a;

final class fHelper {
   private fHelper() {
   }

   static String fa(String var0) {
      return a(var0);
   }

   static boolean fa(char var0) {
      return a(var0);
   }
}
