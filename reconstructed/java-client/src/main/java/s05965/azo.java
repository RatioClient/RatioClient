package mc;
import com.google.common.collect.Lists;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.client.Wrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.Sys;

public class azo extends axu {
   private static final Logger a = LogManager.getLogger();
   private final axu f;
   private List<azp> g;
   private List<azp> h;
   private azt i;
   private azv r;
   private boolean s = false;

   public azo(axu var1) {
      this.f = var1;
   }

   @Override
   public void b() {
      this.n.add(new awe(2, this.l / 2 - 154, this.m - 48, bnq.a("resourcePack.openFolder", new Object[0])));
      this.n.add(new awe(1, this.l / 2 + 4, this.m - 48, bnq.a("gui.done", new Object[0])));
      if (!this.s) {
         this.g = Lists.newArrayList();
         this.h = Lists.newArrayList();
         bnm var1 = this.j.R();
         var1.a();
         ArrayList var2 = Lists.newArrayList(var1.b());
         var2.removeAll(var1.c());

         for (bnm.a var4 : (Iterable<bnm.a>)(var2)) {
            this.g.add(new azr(this, var4));
         }

         for (bnm.a var6 : Lists.reverse(var1.c())) {
            this.h.add(new azr(this, var6));
         }

         this.h.add(new azq(this));
      }

      this.i = new azt(this.j, 200, this.m, this.g);
      this.i.i(this.l / 2 - 4 - 200);
      this.i.d(7, 8);
      this.r = new azv(this.j, 200, this.m, this.h);
      this.r.i(this.l / 2 + 4);
      this.r.d(7, 8);
   }

   @Override
   public void k() {
      super.k();
      this.r.p();
      this.i.p();
   }

   public boolean a(azp var1) {
      return this.h.contains(var1);
   }

   public List<azp> b(azp var1) {
      return this.a(var1) ? this.h : this.g;
   }

   public List<azp> a() {
      return this.g;
   }

   public List<azp> f() {
      return this.h;
   }

   @Override
   protected void a(avs var1) {
      if (var1.l) {
         if (var1.k == 2) {
            File var2 = this.j.R().d();
            String var3 = var2.getAbsolutePath();
            if (net.badlion.clientcommon.mods.misc.OSRef.isD()) {
               try {
                  a.info(var3);
                  Runtime.getRuntime().exec(new String[]{"/usr/bin/open", var3});
                  return;
               } catch (IOException var9) {
                  a.error("Couldn't open file", var9);
               }
            } else if (net.badlion.clientcommon.mods.misc.OSRef.isC()) {
               String var4 = String.format("cmd.exe /C start \"Open file\" \"%s\"", var3);

               try {
                  Runtime.getRuntime().exec(var4);
                  return;
               } catch (IOException var8) {
                  a.error("Couldn't open file", var8);
               }
            }

            boolean var13 = false;

            try {
               Class var5 = Class.forName("java.awt.Desktop");
               Object var6 = var5.getMethod("getDesktop").invoke(null);
               var5.getMethod("browse", URI.class).invoke(var6, var2.toURI());
            } catch (Throwable var7) {
               a.error("Couldn't open link", var7);
               var13 = true;
            }

            if (var13) {
               a.info("Opening via system class!");
               Sys.openURL("file://" + var3);
            }
         } else if (var1.k == 1) {
            if (this.s) {
               ArrayList var10 = Lists.newArrayList();

               for (azp var14 : this.h) {
                  if (var14 instanceof azr) {
                     var10.add(((azr)var14).j());
                  }
               }

               Collections.reverse(var10);
               this.j.R().a(var10);
               this.j.t.k.clear();
               this.j.t.l.clear();

               for (bnm.a var15 : (Iterable<bnm.a>)(var10)) {
                  this.j.t.k.add(var15.d());
                  if (var15.f() != 1) {
                     this.j.t.l.add(var15.d());
                  }
               }

               Wrapper.getInstance().checkResourcePacks();
               this.j.t.b();
               this.j.e();
            }

            this.j.a(this.f);
         }
      }
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(var1, var2, var3);
      if (Wrapper.getInstance().hasDisplayedResourcePackWarning()) {
         Wrapper.getInstance().hideResourcePackWarning();
      }

      this.i.b(var1, var2, var3);
      this.r.b(var1, var2, var3);
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      super.b(var1, var2, var3);
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c(0);
      this.i.a(var1, var2, var3);
      this.r.a(var1, var2, var3);
      this.a(this.q, bnq.a("resourcePack.title", new Object[0]), this.l / 2, 16, 16777215);
      this.a(this.q, bnq.a("resourcePack.folderInfo", new Object[0]), this.l / 2 - 77, this.m - 26, 8421504);
      if (Wrapper.getInstance().shouldDisplayResourcePackWarning()) {
         avr var4 = new avr(this.j);
         int var5 = var4.a() / 2 - 70;
         int var6 = var4.b() / 2 - 45;
         avp.a(0, 0, var4.a(), var4.b(), -2013265920);
         avp.a(var5, var6, var5 + 140, var6 + 85, -13092808);
         double var7 = 1.25;
         bfl.a(var7, var7, 1.0);
         this.q.a("Notice", (int)((var5 + 52) / var7), (int)((var6 + 5) / var7), -1);
         bfl.a(1.0 / var7, 1.0 / var7, 1.0);
         avp.a(var5 + 1, var6 + 18, var5 + 139, var6 + 19, -14540254);
         double var9 = 0.73;
         bfl.a(var9, var9, 1.0);
         this.q.a("Some of your packs have been", (int)((var5 + 12) / var9), (int)((var6 + 24) / var9), -1);
         this.q.a("disabled due to an unfair advantage", (int)((var5 + 4) / var9), (int)((var6 + 33) / var9), -1);
         double var11 = 0.85;
         bfl.a(var11, var11, 1.0);
         this.q.a("Please report this", (int)((var5 + 14) / var9 / var11), (int)((var6 + 53) / var9 / var11), -1);
         this.q.a("if you believe this is ", (int)((var5 + 74) / var9 / var11), (int)((var6 + 61) / var9 / var11), -1);
         this.q.a("in error!", (int)((var5 + 55) / var9 / var11), (int)((var6 + 69) / var9 / var11), -1);
         this.q.a(" (along with the", (int)((var5 + 73) / var9 / var11), (int)((var6 + 53) / var9 / var11), -11755587);
         this.q.a("resource pack name)", (int)((var5 + 4) / var9 / var11), (int)((var6 + 61) / var9 / var11), -11755587);
         bfl.a(1.0 / var11, 1.0 / var11, 1.0);
         bfl.a(1.0 / var9, 1.0 / var9, 1.0);
         avp.a(var5, var6 + 83, var5 + 100, var6 + 85, -11755587);
         avp.a(var5 + 100, var6 + 83, var5 + 110, var6 + 85, -1);
         avp.a(var5 + 110, var6 + 83, var5 + 140, var6 + 85, -80570);
         Wrapper.getInstance().setDisplayedResourcePackWarning(true);
      }

      super.a(var1, var2, var3);
   }

   public void g() {
      this.s = true;
   }
}
