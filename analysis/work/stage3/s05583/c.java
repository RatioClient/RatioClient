package net.badlion.clientcommon.type.cosmetics.response;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aCU;
import net.badlion.a.aNH;

@aBN
public class c {
   private int i;
   private String t;
   private JsonObject o;
   private JsonObject h;
   private List<c.a> d;

   public boolean bwR() {
      return this.d != null;
   }

   public aCU bwS() {
      return new aCU(this.i, aNH.valueOf(this.t), this.o, this.h);
   }

   public List<aCU> bwT() {
      ArrayList var1 = new ArrayList();
      if (!this.bwR()) {
         var1.add(this.bwS());
         var1.forEach(var0 -> var0.setActive(true));
         return var1;
      } else if (this.d.isEmpty()) {
         return var1;
      } else {
         for (c.a var3 : this.d) {
            var1.add(var3.bwS());
         }

         var1.forEach(var0 -> var0.setActive(true));
         return var1;
      }
   }

   @aBN
   public class a {
      private int i;
      private String t;
      private JsonObject o;
      private JsonObject h;

      public aCU bwS() {
         return new aCU(this.i, aNH.valueOf(this.t), this.o, this.h);
      }
   }
}
