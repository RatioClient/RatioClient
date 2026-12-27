package mc;
// Static-method bridge for crash-report class mc.c: callers (e.g. biu) hold a
// local variable of type c named 'c' that shadows the class in simple-name
// expression context; static import inside this helper avoids that.
import static mc.c.a;

final class cHelper {
   private cHelper() {
   }

   static String a(double var0, double var2, double var4) {
      return a(var0, var2, var4);
   }
}
