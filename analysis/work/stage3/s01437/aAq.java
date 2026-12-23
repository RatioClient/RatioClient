package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;

class aAq implements Callable<Set<aAn>> {
   aAq(aAo var1) {
      this.cqq = var1;
   }

   public Set<aAn> bpg() {
      if (!aAo.xs().isFile()) {
         return Collections.emptySet();
      } else {
         try (BufferedReader var1 = net.badlion.clientcommon.util.x.w(aAo.xs())) {
            return (Set<aAn>)db.iR.fromJson(var1, new aAr(this).getType());
         } catch (Exception var15) {
            aAo.eR().error("Failed to load skins", var15);
            return Collections.emptySet();
         }
      }
   }
}
