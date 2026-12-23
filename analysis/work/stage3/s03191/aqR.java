package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aqR extends aiP {
   private final transient List<aqR.a> bxm = new ArrayList<>();
   @aiM
   @aBP
   private MutableBoolean enabled = new MutableBoolean(false);

   public aqR() {
      super(aiO.SECRETS_OTHER);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Show Indicator When Secret Is Interacted With"), this.enabled);
   }

   @aiG
   private void d(fY var1) {
      long var2 = System.currentTimeMillis();
      Iterator var4 = this.bxm.iterator();

      while (var4.hasNext()) {
         aqR.a var5 = (aqR.a)var4.next();
         if (var5.ah(var2)) {
            var4.remove();
            return;
         }

         var5.cM(var1.lY());
      }
   }

   public void b(int[] var1, aml var2) {
      if (this.isEnabled()) {
         for (aqR.a var4 : this.bxm) {
            if (var4.p(var1)) {
               return;
            }
         }

         this.bxm.add(new aqR.a(var1, var2));
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && asw.isInDungeon() && this.enabled.getValue();
   }

   public static aqR aXG() {
      return aiP.getSkyblockAddons().secretCollectIndicator;
   }

   private static class a {
      private final int[] bQF;
      private final aml bQG;
      private final long time;

      public a(int[] var1, aml var2) {
         this.bQF = var1;
         this.bQG = var2;
         this.time = System.currentTimeMillis();
      }

      public void cM(float var1) {
         net.badlion.clientcommon.util.ci.a(this.bQF[0], this.bQF[1], this.bQF[2], 1.0, 1.0, 1.0, this.bQG.getColor(), false, false, var1);
         net.badlion.clientcommon.util.ci.a(this.bQF[0], this.bQF[1], this.bQF[2], 1.0, 1.0, 1.0, this.bQG.getColorAlpha(), true, false, var1);
      }

      public boolean ah(long var1) {
         return var1 - this.time > 5000L;
      }

      public boolean p(int[] var1) {
         return this.bQF[0] == var1[0] && this.bQF[1] == var1[1] && this.bQF[2] == var1[2];
      }
   }
}
