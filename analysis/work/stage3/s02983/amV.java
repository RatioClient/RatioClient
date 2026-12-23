package net.badlion.a;
import mc.*;

import java.util.Optional;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class amV extends aiP {
   private static final Vector3f bzh = new Vector3f();
   private static final Vector3f bzi = new Vector3f();
   private static final Vector3f bzj = new Vector3f();
   private static final Vector3f bzk = new Vector3f();
   public static final Vector3f bzl = new Vector3f();
   private final transient net.badlion.clientcommon.util.p bzm = new net.badlion.clientcommon.util.p(1.0, net.badlion.clientcommon.util.p.a.SIN_OUT);
   private final transient Vector3f bzn = new Vector3f();
   private final transient Vector3f bzo = new Vector3f();
   private transient int bzp = 0;
   private transient long bzq = 0L;
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(false);
   @aBP
   @aiM
   private MutableDouble animationTime = new MutableDouble(100.0);
   @aBP
   @aiM
   private MutableBoolean smoothAote = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean smoothHyperion = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean smoothEtherwarp = new MutableBoolean(true);

   public amV() {
      super(aiO.ITEMS_INVENTORY);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Smooth AOTE/AOTV"), this.enabled, var1x -> var1.run()), this.aDV(), var1)
         .b(
            this.enabled.isTrue(),
            new Zh(LC.b("Smooth Aspect Of The End Teleportation"), this.smoothAote),
            new Zh(LC.b("Smooth Necron Blade Teleportation"), this.smoothHyperion),
            new Zh(LC.b("Smooth Etherwarp Teleportation"), this.smoothEtherwarp),
            new Zl(LC.b("Animation Time"), this.animationTime, 0.0F, 500.0F, 50.0F)
         );
   }

   public void aOC() {
      if (this.isEnabled()) {
         UP var1 = db.minecraft.UP();
         if (var1 != null && !var1.YD().isEmpty()) {
            boolean var2 = Q(var1.YD());
            boolean var3 = R(var1.YD());
            boolean var4 = S(var1.YD());
            if (!var1.lL() || !var4 || !this.smoothEtherwarp.isFalse()) {
               if (var1.lL() && var4 || !var2 || !this.smoothAote.isFalse()) {
                  if (!var3 || !this.smoothHyperion.isFalse()) {
                     if (var2 || var3 || var4 && var1.lL()) {
                        this.bzp++;
                        this.bzq = System.currentTimeMillis();
                     }
                  }
               }
            }
         }
      }
   }

   @aiG
   private void a(fy var1) {
      if (var1.kw().lb() && this.bzp > 0) {
         if (System.currentTimeMillis() - this.bzq > 1000L) {
            this.bzp = 0;
         } else {
            this.bzp--;
            this.bzm.a(0.0, 1.0, (long)this.animationTime.getValue().doubleValue());
            this.bzo.set(this.bzn);
         }
      }
   }

   @aiK(
      aDR = true,
      aDT = 10
   )
   private void NL() {
      if (!this.isEnabled()) {
         bzh.set(0.0F, 0.0F, 0.0F);
      }
   }

   @aiG
   private void a(ga var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         this.bzn.set((float)var2.Xu(), (float)var2.Xv(), (float)var2.Xw()).sub(aOD());
         float var3 = db.minecraft.UR().ake();
         Vector3f var4 = bzi.set((float)var2.bV(var3), (float)var2.bW(var3), (float)var2.bX(var3));
         float var5 = (float)this.bzm.getValue();
         Vector3f var6 = this.bzo.mul(1.0F - var5, bzj);
         Vector3f var7 = var4.mul(var5, bzk);
         var4.sub(var7.add(var6), bzh);
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.isTrue();
   }

   public static Vector3fc aOD() {
      return bzh;
   }

   private static boolean Q(Vg var0) {
      String var1 = asA.ad(var0);
      return "ASPECT_OF_THE_END".equals(var1) || "ASPECT_OF_THE_VOID".equals(var1);
   }

   private static boolean R(Vg var0) {
      Optional var1 = var0.aaO();
      if (!var1.isPresent()) {
         return false;
      } else {
         VN var2 = (VN)var1.get();
         VO var3 = var2.em("ability_scroll");
         return var3 != null && !var3.cZ(2).isEmpty();
      }
   }

   private static boolean S(Vg var0) {
      Optional var1 = var0.aaO();
      if (!var1.isPresent()) {
         return false;
      } else {
         VN var2 = (VN)var1.get();
         return var2.ek("ethermerge") == 1;
      }
   }
}
