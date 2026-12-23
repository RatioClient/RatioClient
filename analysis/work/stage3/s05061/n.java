package net.badlion.clientcommon.cef;
import mc.*;

import java.lang.reflect.Field;
import java.util.Locale;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.Yl;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.aHI;
import net.badlion.a.aHj;
import net.badlion.a.dB;
import net.badlion.a.dC;
import net.badlion.a.dD;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.lB;
import net.badlion.a.nf;
import net.badlion.a.np;
import net.badlion.a.qk;
import net.badlion.a.wF;
import net.badlion.a.wx;
import net.badlion.a.yM;
import net.badlion.a.yf;
import org.apache.commons.lang3.mutable.Mutable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.CefBrowser;

public class n {
   private static final Logger LOGGER = LogManager.getLogger(n.class);
   private final CefBrowser nh;

   public n(CefBrowser var1) {
      this.nh = var1;
   }

   @JSCallback(m.READY)
   public void gJ() {
      db var1 = db.getInstance();
      Yl var2 = var1.getWrapper().getActiveModProfile();
      dE var3 = var1.fu();
      aBS var4 = var1.fr();
      net.badlion.a.dy var5 = new net.badlion.a.dy(var2, var3, var4, db.getInstance().fm().SN());
      a.gz().a(this.nh, (dB)var5);
   }

   @JSCallback(m.MUTATE)
   public dD c(@Param("path") String var1, @Param("value") Object var2) {
      String var3 = var1.substring(0, var1.indexOf(":"));
      String var4 = var1.substring(var1.indexOf(":") + 1);
      switch (var3) {
         case "ModProfile":
            try {
               a(db.getInstance().getWrapper().getActiveModProfile(), var4, var2);
            } catch (Throwable var9) {
               LOGGER.error("Failed to mutate mod profile", var9);
            }
            break;
         case "BadlionSettings":
            try {
               a(db.getInstance().fu(), var4, var2);
            } catch (Throwable var8) {
               LOGGER.error("Failed to mutate mod profile", var8);
            }
      }

      return new dD(true);
   }

   private static void a(Object var0, String var1, Object var2) {
      String[] var3 = var1.split("\\.");
      Class<Yl> var4 = Yl.class;
      Object var5 = var0;
      int var6 = 0;

      for (int var7 = var3.length; var6 < var7; var6++) {
         String var8 = var3[var6];
         if (var6 == var7 - 1) {
            if (var5 instanceof Mutable) {
               ((Mutable)var5).setValue(var2);
            } else {
               Field var15 = var4.getDeclaredField(var8);
               var15.setAccessible(true);
               if (var15.getType().isEnum()) {
                  Enum[] var10 = (Enum[])var15.getType().getEnumConstants();

                  for (Enum var14 : var10) {
                     if (var14.name().toUpperCase(Locale.US).equals(var2)) {
                        var15.set(var5, var14);
                        break;
                     }
                  }
               } else {
                  var15.set(var5, var2);
               }
            }
         } else {
            Field var9 = var4.getDeclaredField(var8);
            var9.setAccessible(true);
            var5 = var9.get(var5);
            var4 = (Class<Yl>)var5.getClass();
         }
      }
   }

   @JSCallback(m.MOD_MENU_INTEROP)
   public void A(@Param("type") String var1) {
      aHj var2 = null;
      wF var3 = null;
      switch (var1) {
         case "emotes":
            var3 = wF.EMOTES;
            break;
         case "menus":
            var3 = wF.MENUS;
            break;
         case "controls":
            var3 = wF.CONTROLS;
            break;
         case "cosmetics":
            var3 = wF.COSMETICS;
            break;
         case "social":
            var3 = wF.FRIENDS;
            break;
         case "mods":
            var2 = aHj.MODS;
            break;
         case "profiles":
            var2 = aHj.PROFILES;
            break;
         case "premium":
            var2 = aHj.PREMIUM;
            break;
         case "editGui":
            db.getInstance().fI().l(lB.qS());
            return;
         default:
            LOGGER.error("Unknown modMenuInterop " + var1);
            return;
      }

      if (var2 == null) {
         var2 = aHj.SETTINGS;
      }

      db.getInstance().fI().o(nf.class);
      Class var4 = var2.getMenuSupplier().get();
      yM var9 = db.getInstance().fI().k(var4).aY(true);
      boolean var6 = db.minecraft.kA() != null;
      Object var7 = !var6 ? new yf() : new np();
      var9.b((yM)var7);
      if (var9 instanceof wx) {
         wx var8 = (wx)var9;
         var8.b(var3);
      }
   }

   @JSCallback(m.CLOSE_MENU)
   public void gK() {
      db.getInstance().fI().o(nf.class);
   }

   @JSCallback(m.INVOKE_PROFILER)
   public dC gL() {
      db.getInstance()
         .fI()
         .d(
            new qk(
               LC.b("Badlion Profiler"),
               LC.b("This will run a 1 minute performance test during gameplay.{0}Please play the game as normal if experiencing issues.", "\n"),
               LC.b("Ok"),
               LC.b("Cancel"),
               var0 -> {
                  if (var0) {
                     wx.xA();
                  }
               }
            )
         );
      return new dC(true);
   }

   @JSCallback(m.REPORT_WEB_CLIENT_EXCEPTION)
   public void b(@Param("name") String var1, @Param("message") String var2, @Param("stack") String var3) {
      LOGGER.error("Got error name {} message {} stack {}", var1, var2, var3);
   }

   @JSCallback(m.SEND_NOTIFICATION)
   public void a(
      @Param("title") String var1,
      @Param("description") String var2,
      @Param(value = "texture",nullable = true) String var3,
      @Param(value = "textureColor",nullable = true) aCN var4,
      @Param(value = "uuid",nullable = true) UUID var5,
      @Param(value = "duration",nullable = true) long var6,
      @Param(value = "closeOnClick",nullable = true) boolean var8
   ) {
      aHI var9 = new aHI().lM(var1).lN(var2).aC(var6).hw(var8);
      if (var3 != null) {
         var9.lO(var3);
      }

      if (var4 != null) {
         var9.N(var4);
      }

      if (var5 != null) {
         var9.N(var5);
      }

      db.getInstance().fJ().a(var9.byS());
   }
}
