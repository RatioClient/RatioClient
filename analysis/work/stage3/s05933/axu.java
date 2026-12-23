package mc;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.badlion.a.A;
import net.badlion.a.aPS;
import net.badlion.a.aaW;
import net.badlion.a.ais;
import net.badlion.a.aqk;
import net.badlion.a.awy;
import net.badlion.a.db;
import net.badlion.a.eP;
import net.badlion.a.fc;
import net.badlion.a.fr;
import net.badlion.a.im;
import net.badlion.a.nW;
import net.badlion.a.yM;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.P;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import mc.tv.twitch.chat.ChatUserInfo;

public abstract class axu extends avp implements awx {
   private static final Logger a = LogManager.getLogger();
   private static final Set<String> f = Sets.newHashSet(new String[]{"http", "https"});
   private static final Splitter g = Splitter.on('\n');
   protected ave j;
   protected bjh k;
   public int l;
   public int m;
   protected List<avs> n = Lists.newArrayList();
   protected List<avy> o = Lists.newArrayList();
   public boolean p;
   public avn q;
   private avs h;
   private int i;
   private long r;
   private int s;
   public URI t;
   private avw textField;

   public void a(int var1, int var2, float var3) {
      for (int var4 = 0; var4 < this.n.size(); var4++) {
         this.n.get(var4).a(this.j, var1, var2);
      }

      for (int var5 = 0; var5 < this.o.size(); var5++) {
         this.o.get(var5).a(this.j, var1, var2);
      }
   }

   protected void a(char var1, int var2) {
      if (!(this instanceof ayo) && !(this instanceof aze)) {
         fc var3 = new fc(var1, var2);
         Wrapper.getInstance().getActiveModProfile().passEvent(var3);
      }

      if (var2 == 1) {
         this.j.a((axu)null);
         if (this.j.m == null) {
            this.j.n();
         }
      }
   }

   public static String o() {
      try {
         Transferable var0 = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
         if (var0 != null && var0.isDataFlavorSupported(DataFlavor.stringFlavor)) {
            return (String)var0.getTransferData(DataFlavor.stringFlavor);
         }
      } catch (Exception var1) {
      }

      return "";
   }

   public static void e(String var0) {
      if (!StringUtils.isEmpty(var0)) {
         try {
            StringSelection var1 = new StringSelection(var0);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(var1, (ClipboardOwner)null);
         } catch (Exception var2) {
         }
      }
   }

   protected void a(zx var1, int var2, int var3) {
      if (!ais.bhc.b(var1.getBadlionItemStack(), var2, var3)) {
         List var4 = var1.a(this.j.h, this.j.t.y);
         ais.bhm.a(var1.getBadlionItemStack(), var4);

         for (int var5 = 0; var5 < var4.size(); var5++) {
            if (var5 == 0) {
               var4.set(var5, var1.u().e + (String)var4.get(var5));
            } else {
               var4.set(var5, a.h + (String)var4.get(var5));
            }
         }

         this.a(var4, var2, var3);
         ais.bhm.aHf();
      }
   }

   protected void a(String var1, int var2, int var3) {
      this.a(Arrays.asList(var1), var2, var3);
   }

   public void a(List<String> var1, int var2, int var3) {
      if (!db.getInstance().getActiveModProfile().getChat().b(var1, var2, var3)) {
         var1 = db.jK.t(var1);
         if (!var1.isEmpty()) {
            bfl.C();
            avc.a();
            bfl.f();
            boolean var4 = db.getInstance().fI().q(nW.class) || db.getInstance().fI().q(P.class);
            if (var4) {
               bfl.j();
               bfl.E();
               bfl.b(0.0F, 0.0F, 420.0F);
            } else {
               bfl.i();
            }

            int var5 = 0;
            ais.bhm.Z(var1);

            for (String var7 : var1) {
               int var8 = this.q.a(var7);
               if (var8 > var5) {
                  var5 = var8;
               }
            }

            int var18 = var2 + 12;
            int var19 = var3 - 12;
            int var22 = 8;
            if (var1.size() > 1) {
               var22 += 2 + (var1.size() - 1) * 10;
            }

            if (var18 + var5 > this.l) {
               var18 -= 28 + var5;
            }

            if (var19 + var22 + 6 > this.m) {
               var19 = this.m - var22 - 6;
            }

            if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getScrollableTooltip().isTrue()) {
               var19 = Math.max(var19, 4);
               if (db.jK.Mg() && var1.size() != 1) {
                  var22 -= 2;
               }

               db.getInstance();
               var19 += db.jK.bB(var1.size());
            }

            int var9 = -1;
            float var10 = -1.0F;
            if (this instanceof ayl && awy.bkJ().bkK()) {
               ayl var11 = (ayl)this;
               if (var11.u != null && var11.u.e()) {
                  zx var12 = var11.u.d();
                  if (var12 != null) {
                     zw var13 = var12.b();
                     if (var13 instanceof zs) {
                        zs var14 = (zs)var12.b();
                        var9 = var14.h(var12);
                        var10 = var14.i(var12) * var9 * 2.0F;
                        var22 += 11;
                        int var15 = awy.bkJ().dD(var10);
                        if (var15 > 0) {
                           var22 += 11;
                        }

                        int var16 = Math.max(var9, var15);
                        var5 = Math.max(var5, 1 + var16 * 8);
                     }
                  }
               }
            }

            this.e = 300.0F;
            this.k.a = 300.0F;
            int var23 = -267386864;
            this.a(var18 - 3, var19 - 4, var18 + var5 + 3, var19 - 3, var23, var23);
            this.a(var18 - 3, var19 + var22 + 3, var18 + var5 + 3, var19 + var22 + 4, var23, var23);
            this.a(var18 - 3, var19 - 3, var18 + var5 + 3, var19 + var22 + 3, var23, var23);
            this.a(var18 - 4, var19 - 3, var18 - 3, var19 + var22 + 3, var23, var23);
            this.a(var18 + var5 + 3, var19 - 3, var18 + var5 + 4, var19 + var22 + 3, var23, var23);
            int var24 = 1347420415;
            int var25 = (var24 & 16711422) >> 1 | var24 & 0xFF000000;
            this.a(var18 - 3, var19 - 3 + 1, var18 - 3 + 1, var19 + var22 + 3 - 1, var24, var25);
            this.a(var18 + var5 + 2, var19 - 3 + 1, var18 + var5 + 3, var19 + var22 + 3 - 1, var24, var25);
            this.a(var18 - 3, var19 - 3, var18 + var5 + 3, var19 - 3 + 1, var24, var24);
            this.a(var18 - 3, var19 + var22 + 2, var18 + var5 + 3, var19 + var22 + 3, var25, var25);
            if (var4) {
               bfl.b(0.0F, 0.0F, 421.0F);
            }

            for (int var26 = 0; var26 < var1.size(); var26++) {
               String var27 = (String)var1.get(var26);
               this.q.a(var27, (float)var18, (float)var19, -1);
               if (var26 == 0 && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getScrollableTooltip().isTrue() && !db.jK.Mg()) {
                  var19 += 2;
               }

               var19 += 10;
            }

            if (var9 != -1) {
               awy.bkJ().a(var18, ++var19, var9, var10);
            }

            this.e = 0.0F;
            this.k.a = 0.0F;
            if (var4) {
               bfl.F();
            }

            bfl.e();
            bfl.j();
            avc.b();
            bfl.B();
         }
      }
   }

   protected void a(eu var1, int var2, int var3) {
      if (var1 != null && var1.b().i() != null) {
         ew var4 = var1.b().i();
         if (var4.a() == ew.a.c) {
            zx var5 = null;

            try {
               dn var6 = ed.a(var4.b().c());
               if (var6 instanceof dn) {
                  var5 = zx.a(var6);
               }
            } catch (ec var11) {
            }

            if (var5 != null) {
               this.a(var5, var2, var3);
            } else {
               this.a(a.m + "Invalid Item!", var2, var3);
            }
         } else if (var4.a() == ew.a.d) {
            if (this.j.t.y) {
               try {
                  dn var12 = ed.a(var4.b().c());
                  if (var12 instanceof dn) {
                     ArrayList var15 = Lists.newArrayList();
                     dn var7 = var12;
                     var15.add(var7.j("name"));
                     if (var7.b("type", 8)) {
                        String var8 = var7.j("type");
                        var15.add("Type: " + var8 + " (" + pm.a(var8) + ")");
                     }

                     var15.add(var7.j("id"));
                     this.a(var15, var2, var3);
                  } else {
                     this.a(a.m + "Invalid Entity!", var2, var3);
                  }
               } catch (ec var10) {
                  this.a(a.m + "Invalid Entity!", var2, var3);
               }
            }
         } else if (var4.a() == ew.a.a) {
            ArrayList var13 = new ArrayList(g.splitToList(var4.b().d()));
            this.a(var13, var2, var3);
            ais.bhm.aHf();
         } else if (var4.a() == ew.a.b) {
            mw var14 = na.a(var4.b().c());
            if (var14 != null) {
               eu var16 = var14.e();
               fb var17 = new fb("stats.tooltip.type." + (var14.d() ? "achievement" : "statistic"));
               var17.b().b(true);
               String var18 = var14 instanceof mq ? ((mq)var14).f() : null;
               ArrayList var9 = Lists.newArrayList(new String[]{var16.d(), var17.d()});
               if (var18 != null) {
                  var9.addAll(this.q.c(var18, 150));
               }

               this.a(var9, var2, var3);
            } else {
               this.a(a.m + "Invalid statistic/achievement!", var2, var3);
            }
         }

         bfl.f();
      }
   }

   protected void a(String var1, boolean var2) {
   }

   protected boolean a(eu var1) {
      if (var1 == null) {
         return false;
      } else {
         et var2 = var1.b().h();
         if (r()) {
            if (var1.b().j() != null) {
               this.a(var1.b().j(), false);
            }
         } else if (var2 != null) {
            if (var2.a() == et.a.a) {
               if (!this.j.t.o) {
                  return false;
               }

               try {
                  URI var3 = new URI(var2.b());
                  String var4 = var3.getScheme();
                  if (var4 == null) {
                     throw new URISyntaxException(var2.b(), "Missing protocol");
                  }

                  if (!f.contains(var4.toLowerCase())) {
                     throw new URISyntaxException(var2.b(), "Unsupported protocol: " + var4.toLowerCase());
                  }

                  if (this.j.t.p) {
                     this.t = var3;
                     this.j.a(new aww(this, var2.b(), 31102009, false));
                  } else {
                     this.a(var3);
                  }
               } catch (URISyntaxException var5) {
                  a.error("Can't open url for " + var2, var5);
               }
            } else if (var2.a() == et.a.b) {
               URI var6 = new File(var2.b()).toURI();
               this.a(var6);
            } else if (var2.a() == et.a.e) {
               this.a(var2.b(), true);
            } else if (var2.a() == et.a.c) {
               this.b(var2.b(), false);
            } else if (var2.a() == et.a.d) {
               ChatUserInfo var7 = this.j.Y().e(var2.b());
               if (var7 != null) {
                  this.j.a(new bab(this.j.Y(), var7));
               } else {
                  a.error("Tried to handle twitch user but couldn't find them!");
               }
            } else {
               a.error("Don't know how to handle " + var2);
            }

            return true;
         }

         return false;
      }
   }

   public void f(String var1) {
      this.b(var1, true);
   }

   public void b(String var1, boolean var2) {
      eP var3 = new eP(var1);
      Wrapper.getInstance().getActiveModProfile().passEvent(var3);
      if (!var3.ku()) {
         var1 = var3.kH();
         if (var2) {
            this.j.q.d().a(var1);
         }

         this.j.h.e(var1);
      }
   }

   protected void a(int var1, int var2, int var3) {
      net.badlion.a.fa var4 = new net.badlion.a.fa(var3);
      Wrapper.getInstance().getActiveModProfile().passEvent(var4);
      if (var3 == 0) {
         for (int var5 = 0; var5 < this.n.size(); var5++) {
            avs var6 = this.n.get(var5);
            if (var6.c(this.j, var1, var2)) {
               this.h = var6;
               this.a(var6);
               var6.a(this.j.W());
            }
         }
      }
   }

   protected void b(int var1, int var2, int var3) {
      if (this.h != null && var3 == 0) {
         this.h.a(var1, var2);
         this.h = null;
      }
   }

   protected void a(int var1, int var2, int var3, long var4) {
   }

   protected void a(avs var1) {
   }

   public void a(ave var1, int var2, int var3) {
      this.j = var1;
      this.k = var1.ag();
      this.q = var1.k;
      this.l = var2;
      this.m = var3;
      aaW var4 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
      if (var4.isEnabled()) {
         aaW.c var5 = null;
         if (this instanceof azc || this instanceof ayu) {
            var5 = aaW.c.INVENTORY;
         } else if (this instanceof ayr) {
            var5 = aaW.c.CHEST;
         } else if ((!(this instanceof ayl) || this instanceof ays) && !(this instanceof aze) && !(this instanceof ayo)) {
            if (this instanceof ays) {
               var5 = aaW.c.CRAFTING_TABLE;
            }
         } else {
            var5 = aaW.c.MISC_INVENTORY;
         }

         if (var5 != null) {
            aaW.b var6 = aaW.d(var5);
            double var7 = var6.aUC;
            int var9 = var6.scale;
            A var10 = new A(var7, var9);
            this.m = var10.b();
            this.l = var10.a();
         }
      }

      this.n.clear();
      this.b();
   }

   public void a(int var1, int var2) {
      this.l = var1;
      this.m = var2;
   }

   public void b() {
   }

   public void p() {
      if (Mouse.isCreated()) {
         while (Mouse.next()) {
            this.k();
            if (Mouse.getEventButtonState() && this.h == null) {
               db.getInstance().fI().p(Mouse.getX(), this.j.e - Mouse.getY(), Mouse.getEventButton());
            }

            db.getInstance().fI().G(Mouse.getX(), this.j.e - Mouse.getY());
            int var1 = db.minecraft.Vo();
            if (var1 != 0) {
               db.getInstance().fI().aC(var1);
               if (ais.bia.aVU()) {
                  ais.bia.aVV().a(new aPS(this.j.m), var1);
               }
            }
         }
      }

      if (Keyboard.isCreated()) {
         while (Keyboard.next()) {
            if (!(this instanceof ayo) && !(this instanceof aze)) {
               if (!db.jI.e(Keyboard.getEventKey(), Keyboard.getEventKeyState())) {
                  this.l();
               }
            } else {
               this.l();
            }
         }
      }
   }

   public void k() {
      int var1 = Mouse.getEventX() * this.l / this.j.d;
      int var2 = this.m - Mouse.getEventY() * this.m / this.j.e - 1;
      int var3 = Mouse.getEventButton();
      if (Mouse.getEventButtonState()) {
         if (this.j.t.A && this.s++ > 0) {
            return;
         }

         this.i = var3;
         this.r = ave.J();
         if (ais.bia.aVU()) {
            ais.bia.aVV().a(new aPS(this.j.m), var1, var2, var3);
         } else {
            this.a(var1, var2, this.i);
         }
      } else if (var3 != -1) {
         if (this.j.t.A && --this.s > 0) {
            return;
         }

         this.i = -1;
         if (ais.bia.aVU()) {
            ais.bia.aVV().b(new aPS(this.j.m), var1, var2, var3);
         } else {
            this.b(var1, var2, var3);
         }
      } else if (this.i != -1 && this.r > 0L) {
         long var4 = ave.J() - this.r;
         if (ais.bia.aVU()) {
            ais.bia.aVV().a(new aPS(this.j.m), var1, var2, this.i, var4);
         } else {
            this.a(var1, var2, this.i, var4);
         }
      }

      db.getInstance().getWrapper().getActiveModProfile().passEvent(new fr());
   }

   public void l() {
      boolean var1 = false;
      if (!db.getInstance().fC().ayv()) {
         for (yM var3 : db.getInstance().fI().zZ()) {
            if (var3.zu() || var3 instanceof im) {
               var1 = true;
               break;
            }
         }
      }

      char var4 = Keyboard.getEventCharacter();
      if (!ais.bia.aVU() || !ais.bia.aVV().a(new aPS(this.j.m), Keyboard.getEventKey(), Keyboard.getEventCharacter(), Keyboard.getEventKeyState())) {
         if ((Keyboard.getEventKey() != 0 || var4 < ' ') && !Keyboard.getEventKeyState()) {
            boolean var6 = db.getInstance().fI().a(Keyboard.getEventKey(), Keyboard.getEventCharacter(), false);
            if (var6 && var1) {
               return;
            }
         } else if (!(this instanceof ayo) && !(this instanceof aze)) {
            boolean var5 = db.getInstance().fI().a(Keyboard.getEventKey(), Keyboard.getEventCharacter(), true);
            if (var5 && var1) {
               return;
            }

            this.a(Keyboard.getEventCharacter(), Keyboard.getEventKey());
         } else {
            this.a(Keyboard.getEventCharacter(), Keyboard.getEventKey());
         }

         this.j.Z();
      }
   }

   public void e() {
   }

   public void m() {
      db.getInstance().fI().zV();
   }

   public void c() {
      this.b_(0);
   }

   public void handleKeyPressOnState(aqk var1, char var2, int var3) {
      if (this.textField == null) {
         this.textField = new avw(0, this.q, 0, 0, 0, 0);
      }

      this.textField.j = 10;
      this.textField.i = var1.width * 10 / var1.height;
      this.textField.k = var1.text;
      this.textField.l = var1.bOe;
      this.textField.r = var1.bOf;
      this.textField.s = var1.bOg;
      this.textField.t = var1.bOh;
      this.textField.b(true);
      this.textField.a(var2, var3);
      var1.text = this.textField.k;
      var1.bOf = this.textField.r;
      var1.bOg = this.textField.s;
      var1.bOh = this.textField.t;
   }

   public void handleMousePressOnState(aqk var1, int var2, int var3, int var4) {
      if (this.textField == null) {
         this.textField = new avw(0, this.q, 0, 0, 0, 0);
      }

      this.textField.j = 10;
      this.textField.i = var1.width * 10 / var1.height;
      this.textField.k = var1.text;
      this.textField.l = var1.bOe;
      this.textField.r = var1.bOf;
      this.textField.s = var1.bOg;
      this.textField.t = var1.bOh;
      this.textField.b(true);
      this.textField.a(var3 * 10 / var1.height, var4, var2);
      var1.text = this.textField.k;
      var1.bOf = this.textField.r;
      var1.bOg = this.textField.s;
      var1.bOh = this.textField.t;
   }

   public void setHoveredSlot(int var1) {
   }

   public void b_(int var1) {
      if (this.j.f != null) {
         if (!db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled()
            || db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().beW()) {
            this.a(0, 0, this.l, this.m, -1072689136, -804253680);
         }
      } else {
         this.c(var1);
      }
   }

   public void c(int var1) {
      bfl.f();
      bfl.n();
      bfx var2 = bfx.a();
      bfd var3 = var2.c();
      this.j.P().a(b);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float var4 = 32.0F;
      var3.a(7, bms.i);
      var3.b(0.0, (double)this.m, 0.0).a(0.0, (double)(this.m / 32.0F + var1)).b(64, 64, 64, 255).d();
      var3.b((double)this.l, (double)this.m, 0.0).a((double)(this.l / 32.0F), (double)(this.m / 32.0F + var1)).b(64, 64, 64, 255).d();
      var3.b((double)this.l, 0.0, 0.0).a((double)(this.l / 32.0F), (double)var1).b(64, 64, 64, 255).d();
      var3.b(0.0, 0.0, 0.0).a(0.0, (double)var1).b(64, 64, 64, 255).d();
      var2.b();
   }

   public boolean d() {
      return true;
   }

   public void a(boolean var1, int var2) {
      if (var2 == 31102009) {
         if (var1) {
            this.a(this.t);
         }

         this.t = null;
         this.j.a(this);
      }
   }

   public void a(URI var1) {
      try {
         Class var2 = Class.forName("java.awt.Desktop");
         Object var3 = var2.getMethod("getDesktop").invoke(null);
         var2.getMethod("browse", URI.class).invoke(var3, var1);
      } catch (Throwable var4) {
         a.error("Couldn't open link", var4);
      }
   }

   public static boolean q() {
      return ave.a && (Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220)) || Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
   }

   public static boolean r() {
      return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
   }

   public static boolean s() {
      return Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184);
   }

   public static boolean d(int var0) {
      return var0 == 45 && q() && !r() && !s();
   }

   public static boolean e(int var0) {
      return var0 == 47 && q() && !r() && !s();
   }

   public static boolean f(int var0) {
      return var0 == 46 && q() && !r() && !s();
   }

   public static boolean g(int var0) {
      return var0 == 30 && q() && !r() && !s();
   }

   public void b(ave var1, int var2, int var3) {
      this.a(var1, var2, var3);
   }
}
