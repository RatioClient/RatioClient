package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class anj implements Iterator<ani> {
   public static final int bAF = 9;
   public static final int bAG = 6;
   private final List<anh> bAH = Lists.newArrayList(anh.values());
   private final List<ank> bAI = this.aPz();
   private int acb = 0;
   private int acc = 0;

   @Override
   public boolean hasNext() {
      return !this.bAH.isEmpty();
   }

   public ani aPy() {
      anh var1 = this.bAH.get(this.bAH.size() - 1);
      ank var2 = this.bAI.get(this.bAI.size() - 1);
      int var3 = this.acb;
      int var4 = this.acc;
      ani var5 = new ani(var1, var3, var4, var2);
      this.acb++;
      if (this.acb + var5.getWidth() > 9) {
         this.acb = 0;
         this.acc++;
         if (this.acc + var5.getHeight() > 6) {
            this.acc = 0;
            this.bAI.remove(this.bAI.size() - 1);
            if (this.bAI.isEmpty()) {
               this.bAH.remove(this.bAH.size() - 1);
               if (!this.bAH.isEmpty()) {
                  anh var6 = this.bAH.get(this.bAH.size() - 1);
                  this.bAI.addAll(this.aPz());
                  this.bAI.removeIf(var1x -> 6 < (var1x.isSwapXY() ? var6.getWidth() : var6.getHeight()));
               }
            }
         }
      }

      return var5;
   }

   private List<ank> aPz() {
      anh var1 = this.bAH.get(this.bAH.size() - 1);
      ArrayList var2 = new ArrayList();

      label23:
      for (ank var6 : ank.values()) {
         ani var7 = new ani(var1, 0, 0, var6);

         for (ank var9 : var2) {
            ani var10 = new ani(var1, 0, 0, var9);
            if (var7.equals(var10)) {
               continue label23;
            }
         }

         var2.add(var6);
      }

      return var2;
   }
}
