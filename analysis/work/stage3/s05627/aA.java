package net.badlion.clientcommon.util;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class aA extends net.badlion.clientcommon.mods.render.bF {
   private static aA cFk;
   private final MutableInt cFl = new MutableInt(-1);
   private final net.badlion.clientcommon.util.cq cFm = new net.badlion.clientcommon.util.cq(this.cFl, "Frame Analytics:");
   private final MutableInt cFn = new MutableInt(-1);
   private final MutableInt cFo = new MutableInt(-1);
   private final MutableInt cFp = new MutableInt(-1);
   private int cFq = 0;
   private final MutableInt cFr = new MutableInt(-1);
   private final MutableInt cFs = new MutableInt(-1);
   private final MutableInt cFt = new MutableInt(-1);
   private final MutableInt cFu = new MutableInt(-1);
   private List<aA.a> cAq = new LinkedList<>();
   private long cFv = 0L;
   private long cFw = 0L;
   private long cFx = 0L;
   private long cFy = 0L;
   private long cFz = 0L;

   private aA() {
      super("Frame Analytics", "", false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.9953125F, 0.46944445F, 130.0F, 30.0F, 1920, 1080));
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.aDY();
         String var2 = String.format("%.2f %%", this.cFq * 100.0F / this.cAq.size());
         net.badlion.clientcommon.util.cq var3 = new net.badlion.clientcommon.util.cq(this.cFp, "Stalling: " + this.cFq + " / " + var2);
         ArrayList var4 = new ArrayList();
         long var5 = this.cFv / Math.max(1, this.cAq.size());
         net.badlion.clientcommon.util.cq var7 = new net.badlion.clientcommon.util.cq(this.cFn, var5 + " Commands Per Frame");
         long var8 = this.cFw / Math.max(1, this.cAq.size());
         net.badlion.clientcommon.util.cq var10 = new net.badlion.clientcommon.util.cq(this.cFo, "Swap " + var8 / 1000L + " KB Per Frame");
         long var11 = this.cFx / Math.max(1, this.cAq.size());
         net.badlion.clientcommon.util.cq var13 = new net.badlion.clientcommon.util.cq(this.cFr, "Buffers Swapped: " + var11);
         long var14 = this.cFy / Math.max(1, this.cAq.size());
         net.badlion.clientcommon.util.cq var16 = new net.badlion.clientcommon.util.cq(this.cFt, "Args size: " + var14 / 1000L + " KB Per Frame");
         long var17 = this.cFz / Math.max(1, this.cAq.size());
         net.badlion.clientcommon.util.cq var19 = new net.badlion.clientcommon.util.cq(this.cFu, "Objects Pushed: " + var17 + " Objects Per Frame");
         this.l(new Object[]{this.cFm, var7, var10, var13, var16, var19, var3, var4});
         this.aDZ();
      }
   }

   public void a(boolean var1, int var2, int var3, int var4, long var5, long var7, int var9) {
      long var10 = System.currentTimeMillis();
      if (var1) {
         this.cFq++;
      }

      this.cFv += var2;
      this.cFw += var3;
      this.cFx += var4;
      this.cFy += var7;
      this.cFz += var9;
      aA.a var12 = new aA.a(var1, var2, var3, var4, var10, var7, var9);
      this.cAq.add(var12);

      for (Iterator var13 = this.cAq.iterator(); var13.hasNext(); var13.remove()) {
         aA.a var14 = (aA.a)var13.next();
         if (!var14.aj(var10)) {
            break;
         }

         this.cFv = this.cFv - var14.cFB;
         this.cFw = this.cFw - var14.cFC;
         this.cFx = this.cFx - var14.cFD;
         this.cFy = this.cFy - var14.cFE;
         this.cFz = this.cFz - var14.cFF;
         if (var14.cFA) {
            this.cFq--;
         }
      }
   }

   public static aA bBw() {
      if (cFk == null) {
         cFk = new aA();
      }

      return cFk;
   }

   private static class a {
      boolean cFA;
      int cFB;
      int cFC;
      long WT;
      int cFD;
      long cFE;
      int cFF;

      public a(boolean var1, int var2, int var3, int var4, long var5, long var7, int var9) {
         this.cFA = var1;
         this.cFB = var2;
         this.cFC = var3;
         this.cFD = var4;
         this.WT = var5;
         this.cFE = var7;
         this.cFF = var9;
      }

      public boolean aj(long var1) {
         return var1 - this.WT > 1000L;
      }
   }
}
