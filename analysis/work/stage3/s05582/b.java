package net.badlion.clientcommon.type.cosmetics.response;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aCU;

@aBN
public class b {
   private List<aCU> cosmetics = new ArrayList<>();
   private List<Integer> latestProductIds = new ArrayList<>();

   public b() {
      this.cosmetics = new ArrayList<>();
   }

   public List<aCU> buK() {
      return this.cosmetics;
   }

   public List<Integer> bwQ() {
      return this.latestProductIds;
   }
}
