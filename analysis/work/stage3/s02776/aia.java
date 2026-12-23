package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;

public abstract class aia {
   private Collection<aia.a> bgo;
   protected long startTime;
   protected long endTime;

   public aia(long var1, long var3) {
      this.startTime = var1;
      this.endTime = var3;
   }

   public final void init() {
      this.bgo = this.aBU();
   }

   public final Collection<ahD> c(agC var1) {
      ArrayList var2 = new ArrayList();
      int var3 = db.minecraft.kA().ani().getId();

      for (aia.a var5 : this.bgo) {
         ahD var6 = var1.aAo().B(var5.time);
         if (var6 == null) {
            var1.a(var5.time, var5.bdK, -1, var3);
            var2.add(var1.aAo().B(var5.time));
         }
      }

      var1.aAo().aBa();
      return var2;
   }

   public Collection<aia.a> aBT() {
      return this.bgo;
   }

   protected abstract Collection<aia.a> aBU();

   public static class a {
      private long time;
      private agw bdK;

      public a(long var1, agw var3) {
         this.time = var1;
         this.bdK = var3;
      }

      public long getTime() {
         return this.time;
      }

      public agw aBV() {
         return this.bdK;
      }
   }
}
