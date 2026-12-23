package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

@aBN
public class aDt {
   private String name;
   private List<aCU> cosmetics = new ArrayList<>();

   public aDt(String var1) {
      this.name = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getName() {
      return this.name;
   }

   public List<aCU> buK() {
      return this.cosmetics;
   }
}
