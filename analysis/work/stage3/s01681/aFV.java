package net.badlion.a;
import mc.*;

import java.util.Collection;

@aBN
public class aFV {
   private String filter;
   private Collection<String> versions;
   private Collection<String> tags;
   private int page;

   public aFV(String var1, Collection<String> var2, Collection<String> var3, int var4) {
      this.filter = var1;
      this.versions = var2;
      this.tags = var3;
      this.page = var4;
   }
}
