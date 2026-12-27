package mc;
// Enum-constant holder for mc.bgr$b (ambient-occlusion levels). Both the
// qualified name 'bgr.b' (shadowed by bgr's own 'public static float b') and
// the simple names 'b'/'f' (shadowed by inherited biv fields in callers like
// bjf) are unusable at those sites, so the constants are re-exported here.
// The single-type import below resolves through the package (not hijacked).
import mc.bgr.b;

final class eB {
   private eB() {
   }

   static final b f = b.f;
   static final b g = b.g;
}
