package net.badlion.a;
import mc.*;

import java.util.List;

public class CN extends Ab<CN> {
   private final CV abC;

   public CN(UE var1, List<UD> var2, Jm var3) {
      this.bT("data-pack-file-tree");
      this.y(this.abC = new CV(var1, var2, var3));
   }

   public void a(UE var1, List<UD> var2) {
      this.abC.c(var1);
      this.abC.a(var2, false);
   }
}
