package net.badlion.clientcommon.type.cosmetics.load;
import mc.*;

import java.util.Objects;
import net.badlion.a.aNH;
import net.badlion.a.gN;

public final class e implements gN {
   private final aNH type;
   private final int id;
   private final String cuV;
   private final int cuW;
   private final String suffix;
   private String cuX;

   public e(aNH var1, int var2, String var3, int var4, String var5) {
      this.type = var1;
      this.id = var2;
      this.cuV = var3;
      this.cuW = var4;
      this.suffix = var5;
   }

   public e(aNH var1, int var2, String var3, String var4) {
      this(var1, var2, var3, -1, var4);
   }

   public e(aNH var1, int var2, String var3, int var4) {
      this(var1, var2, var3, var4, null);
   }

   public e(aNH var1, int var2, String var3) {
      this(var1, var2, var3, -1, null);
   }

   public aNH buI() {
      return this.type;
   }

   public int getId() {
      return this.id;
   }

   public String getModel() {
      return this.cuV;
   }

   public int buJ() {
      return this.cuW;
   }

   public String getSuffix() {
      return this.suffix;
   }

   public String getAsString() {
      String var1 = this.cuX;
      if (var1 == null) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.type.name()).append('-').append(this.id);
         String var3 = this.cuV;
         if (var3 != null) {
            var2.append('-').append(var3);
         }

         String var4 = this.suffix;
         if (var4 != null) {
            var2.append('-').append(var4);
         }

         int var5 = this.cuW;
         if (var5 != -1) {
            var2.append('-').append(var5);
         }

         return this.cuX = var2.toString();
      } else {
         return var1;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         e var2 = (e)var1;
         if (this.id != var2.id) {
            return false;
         } else if (this.cuW != var2.cuW) {
            return false;
         } else if (this.type != var2.type) {
            return false;
         } else {
            return !Objects.equals(this.cuV, var2.cuV) ? false : Objects.equals(this.suffix, var2.suffix);
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.type.hashCode();
      var1 = 31 * var1 + this.id;
      var1 = 31 * var1 + Objects.hashCode(this.cuV);
      var1 = 31 * var1 + this.cuW;
      return 31 * var1 + Objects.hashCode(this.suffix);
   }

   @Override
   public String nz() {
      return this.getAsString();
   }
}
