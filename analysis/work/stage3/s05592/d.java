package net.badlion.clientcommon.type.transformer;
import mc.*;

public class d {
   private final String name;
   private final String outerName;
   private final String innerName;
   private final int access;

   public d(String var1, String var2, String var3, int var4) {
      this.name = var1;
      this.outerName = var2;
      this.innerName = var3;
      this.access = var4;
   }

   public String getName() {
      return this.name;
   }

   public String bzL() {
      return this.outerName;
   }

   public String bzM() {
      return this.innerName;
   }

   public int getAccess() {
      return this.access;
   }
}
