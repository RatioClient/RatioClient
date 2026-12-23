package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.apache.commons.lang3.mutable.MutableDouble;

public class asH {
   public asH bXv;
   public List<asH> subCategories;
   public String bXw;
   public MutableDouble volume = new MutableDouble(1.0);
   private String bXx;
   private String bXy;

   public asH(asH var1, List<asH> var2, String var3) {
      this.bXv = var1;
      this.subCategories = var2;
      this.bXw = var3;
   }

   public int bbg() {
      return this.bXv != null ? 1 + this.bXv.bbg() : 1;
   }

   public asH bbh() {
      return this.bXv == null ? this : this.bXv.bbh();
   }

   public String bbi() {
      return this.p(true, true);
   }

   public String p(boolean var1, boolean var2) {
      if (this.bXx != null) {
         return this.bXx;
      } else {
         asL var3 = asL.OLD_NAME_TO_NEW_NAME.get(this.bXw.toLowerCase(Locale.ROOT));
         String var4 = this.bXw;
         if (var3 != null && (var3.parentCategory.equals("") || this.bXv != null && this.bXv.bXw.equals(var3.parentCategory))) {
            var4 = var3.newName;
         }

         if (!var1) {
            return this.bXx = var4;
         } else {
            StringBuilder var5 = new StringBuilder();
            if (!var2) {
               return var5.append(Character.toUpperCase(var4.charAt(0))).append(var4.substring(1)).toString();
            } else {
               var4 = var4.replace("_", " ");
               String[] var6 = var4.split(" ");

               for (String var10 : var6) {
                  var5.append(Character.toUpperCase(var10.charAt(0))).append(var10.substring(1)).append(" ");
               }

               return var5.toString();
            }
         }
      }
   }

   public String bbj() {
      if (this.bXy != null) {
         return this.bXy;
      } else {
         ArrayList var1 = new ArrayList();
         asH var2 = this;

         for (int var3 = 0; var3 < this.bbg(); var3++) {
            String var4 = var2.bXw;
            if (var4 != null) {
               var1.add(var4);
               var2 = var2.bXv;
            }
         }

         Collections.reverse(var1);
         StringBuilder var6 = new StringBuilder();

         for (String var5 : var1) {
            var6.append(var5).append(".");
         }

         var6.deleteCharAt(var6.length() - 1);
         String var8 = var6.toString();
         asJ var9 = asJ.FIXED_SOUND_MAPPING.get(var8);
         return this.bXy = var9 == null ? var8 : var9.fixedResourceName;
      }
   }

   public String bbk() {
      return asK.getUniversalNameForSound(this.bbj());
   }

   public WJ getResourceLocation() {
      String var1 = this.bbj().replace("none.", "");
      return db.jd.dY(var1);
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof asH ? Objects.equals(this.bXw, ((asH)var1).bXw) : false;
   }

   @Override
   public int hashCode() {
      return this.bXw.hashCode();
   }
}
