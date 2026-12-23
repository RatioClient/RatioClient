package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;

public class aMR {
   public static final String cRH = "\\.\\s+";
   public static final String TRUE = "ON";
   public static final String FALSE = "OFF";
   public final String fieldName;
   public final String defaultValue;
   @Nullable
   public final String[] cRI;
   @Nullable
   public final String[] cRJ;
   private String cRK;
   private boolean cRL = false;

   public aMR(String var1, String var2, String var3, String[] var4) {
      this.fieldName = var1;
      this.defaultValue = var2;
      this.cRI = var3 == null ? null : var3.split("\\.\\s+");
      this.cRJ = var4;
      this.cRK = var2;
   }

   public void setValue(String var1) {
      this.cRK = var1;
   }

   public String bGO() {
      return this.cRK;
   }

   public boolean bGP() {
      return this.cRI != null && this.cRI.length != 0;
   }

   public boolean bGQ() {
      return this.cRL;
   }

   public void hI(boolean var1) {
      this.cRL = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aMR var2 = (aMR)var1;
         return this.fieldName.equals(var2.fieldName) && this.defaultValue.equals(var2.defaultValue);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.fieldName, this.defaultValue);
   }

   @Override
   public String toString() {
      return "OFShaderOption{fieldName='"
         + this.fieldName
         + '\''
         + ", defaultValue='"
         + this.defaultValue
         + '\''
         + ", tooltipLines["
         + (this.cRI == null ? 0 : this.cRI.length)
         + "]="
         + Arrays.toString((Object[])this.cRI)
         + ", possibleValues="
         + Arrays.toString((Object[])this.cRJ)
         + '}';
   }
}
