package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class Tn implements Um<String> {
   Tn(Tl var1) {
      this.aJV = var1;
   }

   public String format(@Nullable String var1) {
      return "Profile: " + SZ.a(this.aJV.aJK, "profile." + var1, var1, this.aJV.aHG);
   }
}
