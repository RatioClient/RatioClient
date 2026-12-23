package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class aNr {
   @Nullable
   public final String name;
   List<aNs> Ea = new ArrayList<>();
   int cTa = -1;
   private Boolean cTb = null;

   public aNr(String var1) {
      this.name = var1;
   }

   public List<aNs> Ga() {
      return this.Ea;
   }

   public boolean bGX() {
      if (this.cTb != null) {
         return this.cTb;
      } else {
         boolean var1 = false;

         for (aNs var3 : this.Ea) {
            if (var3.cTc == aNs.a.ALL) {
               var1 = true;
               break;
            }
         }

         return this.cTb = var1;
      }
   }

   public int getColumns() {
      int var1 = this.cTa;
      if (var1 == -1) {
         var1 = 2;
      }

      return var1;
   }
}
