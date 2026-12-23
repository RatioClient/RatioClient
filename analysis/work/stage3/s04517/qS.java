package net.badlion.a;
import mc.*;

public class qS extends qk {
   public qS(Yq var1) {
      this(var1, null);
   }

   public qS(Yq var1, net.badlion.clientcommon.util.cx<Boolean> var2) {
      super(LC.b("Reset Mod"), LC.b("Are you sure you want to reset {0}", var1.getDisplayName()), LC.b("Reset"), LC.b("Cancel"), qk.a.DELETE, var2x -> {
         if (var2x) {
            var1.reset();
         }

         if (var2 != null) {
            var2.update(var2x);
         }
      });
   }
}
