package com.mlomb.freetypejni;
import mc.*;

public class LibraryVersion {
   private int major;
   private int minor;
   private int patch;

   public LibraryVersion(int var1, int var2, int var3) {
      this.major = var1;
      this.minor = var2;
      this.patch = var3;
   }

   public int getMajor() {
      return this.major;
   }

   public int getMinor() {
      return this.minor;
   }

   public int getPatch() {
      return this.patch;
   }

   @Override
   public String toString() {
      return this.major + "." + this.minor + "." + this.patch;
   }
}
