package mc;

import mc.auh.a;
import com.google.common.collect.Lists;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import net.badlion.a.aaU;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.bB;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import net.minecraft.client.ClientBrandRetriever;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class avv extends avp {
   private final ave a;
   private final avn f;

   public avv(ave var1) {
      this.a = var1;
      this.f = var1.k;
   }

   public void a(avr var1) {
      boolean var2 = h.cCx;
      h.cCx = db.jn.Mm();

      try {
         this.a.A.a("debug");
         bfl.E();
         this.a();
         this.b(var1);
         db.jn.b(bk.b.F3_MENU);
         bfl.F();
         if (this.a.t.aE) {
            this.e();
         }

         this.a.A.b();
      } finally {
         h.cCx = var2;
      }
   }

   private boolean d() {
      return this.a.h.cq() || this.a.t.w;
   }

   protected void a() {
      List var1 = this.b();
      aaU var2 = Wrapper.getInstance().getActiveModProfile().getDebugOverlayMod();
      if (var2.isEnabled()) {
         var2.a(var1, aaU.b.LEFT, false);
      } else {
         bB.renderDebugListLeft(var1);
      }
   }

   protected void b(avr var1) {
      List var2 = this.c();
      aaU var3 = Wrapper.getInstance().getActiveModProfile().getDebugOverlayMod();
      if (var3.isEnabled()) {
         var3.a(var2, aaU.b.RIGHT, false);
      } else {
         bB.renderDebugListRight(var2, var1.a());
      }
   }

   protected List<String> b() {
      cj var1 = new cj(this.a.ac().s, this.a.ac().aR().b, this.a.ac().u);
      if (this.d()) {
         return Lists.newArrayList(
            new String[]{
               "Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")",
               this.a.C,
               this.a.g.f(),
               this.a.g.g(),
               "P: " + this.a.j.b() + ". T: " + this.a.f.z(),
               this.a.f.A(),
               "",
               String.format("Chunk-relative: %d %d %d", var1.n() & 15, var1.o() & 15, var1.p() & 15)
            }
         );
      } else {
         pk var2 = this.a.ac();
         cq var3 = var2.aP();
         String var4 = "Invalid";
         switch (var3) {
            case c:
               var4 = "Towards negative Z";
               break;
            case d:
               var4 = "Towards positive Z";
               break;
            case e:
               var4 = "Towards negative X";
               break;
            case f:
               var4 = "Towards positive X";
         }

         ArrayList var5 = Lists.newArrayList(
            new String[]{
               "Minecraft 1.8.9 (" + this.a.c() + "/" + ClientBrandRetriever.getClientModName() + ")",
               this.a.C,
               this.a.g.f(),
               this.a.g.g(),
               "P: " + this.a.j.b() + ". T: " + this.a.f.z(),
               this.a.f.A(),
               "",
               String.format("XYZ: %.3f / %.5f / %.3f", this.a.ac().s, this.a.ac().aR().b, this.a.ac().u),
               String.format("Block: %d %d %d", var1.n(), var1.o(), var1.p()),
               String.format("Chunk: %d %d %d in %d %d %d", var1.n() & 15, var1.o() & 15, var1.p() & 15, var1.n() >> 4, var1.o() >> 4, var1.p() >> 4),
               String.format("Facing: %s (%s) (%.1f / %.1f)", var3, var4, ns.g(var2.y), ns.g(var2.z))
            }
         );
         if (this.a.f != null && this.a.f.e(var1)) {
            amy var6 = this.a.f.f(var1);
            var5.add("Biome: " + var6.a(var1, this.a.f.v()).ah);
            var5.add("Light: " + var6.a(var1, 0) + " (" + var6.a(ads.a, var1) + " sky, " + var6.a(ads.b, var1) + " block)");
            ok var7 = this.a.f.E(var1);
            if (this.a.E() && this.a.G() != null) {
               lf var8 = this.a.G().ap().a(this.a.h.aK());
               if (var8 != null) {
                  var7 = var8.o.E(new cj(var8));
               }
            }

            var5.add(String.format("Local Difficulty: %.2f (Day %d)", var7.b(), this.a.f.L() / 24000L));
         }

         if (this.a.o != null && this.a.o.a()) {
            var5.add("Shader: " + this.a.o.f().b());
         }

         if (this.a.s != null && AuhNames.isB(this.a.s.a) && this.a.s.a() != null) {
            cj var9 = this.a.s.a();
            var5.add(String.format("Looking at: %d %d %d", var9.n(), var9.o(), var9.p()));
         }

         return var5;
      }
   }

   protected List<String> c() {
      long var1 = Runtime.getRuntime().maxMemory();
      long var3 = Runtime.getRuntime().totalMemory();
      long var5 = Runtime.getRuntime().freeMemory();
      long var7 = var3 - var5;
      ArrayList var9 = Lists.newArrayList(
         new String[]{
            String.format("Java: %s %dbit", System.getProperty("java.version"), this.a.U() ? 64 : 32),
            String.format("Mem: % 2d%% %03d/%03dMB", var7 * 100L / var1, a(var7), a(var1)),
            String.format("Allocated: % 2d%% %03dMB", var3 * 100L / var1, a(var3)),
            "",
            String.format("CPU: %s", bqs.j()),
            "",
            String.format("Display: %dx%d (%s)", Display.getWidth(), Display.getHeight(), GL11.glGetString(7936)),
            GL11.glGetString(7937),
            GL11.glGetString(7938)
         }
      );
      if (this.d()) {
         return var9;
      } else {
         if (this.a.s != null && this.a.s.a == AuhNames.rb() && this.a.s.a() != null) {
            cj var10 = this.a.s.a();
            alz var11 = this.a.f.p(var10);
            if (this.a.f.G() != adr.g) {
               var11 = var11.c().a(var11, this.a.f, var10);
            }

            var9.add("");
            var9.add(String.valueOf(afh.c.c(var11.c())));
            UnmodifiableIterator var12 = var11.b().entrySet().iterator();

            while (var12.hasNext()) {
               Entry var13 = (Entry)var12.next();
               String var14 = ((Comparable)var13.getValue()).toString();
               if (var13.getValue() == Boolean.TRUE) {
                  var14 = "" + ANames.kEnum() + var14;
               } else if (var13.getValue() == Boolean.FALSE) {
                  var14 = ANames.mEnum() + var14;
               }

               var9.add(((amo)var13.getKey()).a() + ": " + var14);
            }
         }

         return var9;
      }
   }

   private void e() {
      bfl.i();
      nh var1 = this.a.aj();
      int var2 = var1.a();
      int var3 = var1.b();
      long[] var4 = var1.c();
      avr var5 = new avr(this.a);
      int var6 = var2;
      int var7 = 0;
      a(0, var5.b() - 60, 240, var5.b(), -1873784752);

      while (var6 != var3) {
         int var8 = var1.a(var4[var6], 30);
         int var9 = this.c(ns.a(var8, 0, 60), 0, 30, 60);
         this.b(var7, var5.b(), var5.b() - var8, var9);
         var7++;
         var6 = var1.b(var6 + 1);
      }

      a(1, var5.b() - 30 + 1, 14, var5.b() - 30 + 10, -1873784752);
      this.f.a("60", 2, var5.b() - 30 + 2, 14737632);
      this.a(0, 239, var5.b() - 30, -1);
      a(1, var5.b() - 60 + 1, 14, var5.b() - 60 + 10, -1873784752);
      this.f.a("30", 2, var5.b() - 60 + 2, 14737632);
      this.a(0, 239, var5.b() - 60, -1);
      this.a(0, 239, var5.b() - 1, -1);
      this.b(0, var5.b() - 60, var5.b(), -1);
      this.b(239, var5.b() - 60, var5.b(), -1);
      if (this.a.t.g <= 120) {
         this.a(0, 239, var5.b() - 60 + this.a.t.g / 2, -16711681);
      }

      bfl.j();
   }

   private int c(int var1, int var2, int var3, int var4) {
      return var1 < var3 ? this.a(-16711936, -256, (float)var1 / var3) : this.a(-256, -65536, (float)(var1 - var3) / (var4 - var3));
   }

   private int a(int var1, int var2, float var3) {
      int var4 = var1 >> 24 & 0xFF;
      int var5 = var1 >> 16 & 0xFF;
      int var6 = var1 >> 8 & 0xFF;
      int var7 = var1 & 0xFF;
      int var8 = var2 >> 24 & 0xFF;
      int var9 = var2 >> 16 & 0xFF;
      int var10 = var2 >> 8 & 0xFF;
      int var11 = var2 & 0xFF;
      int var12 = ns.a((int)(var4 + (var8 - var4) * var3), 0, 255);
      int var13 = ns.a((int)(var5 + (var9 - var5) * var3), 0, 255);
      int var14 = ns.a((int)(var6 + (var10 - var6) * var3), 0, 255);
      int var15 = ns.a((int)(var7 + (var11 - var7) * var3), 0, 255);
      return var12 << 24 | var13 << 16 | var14 << 8 | var15;
   }

   private static long a(long var0) {
      return var0 / 1024L / 1024L;
   }
}
