package net.badlion.a;
import mc.*;


import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class XK {
   static org.apache.logging.log4j.Logger LC() {
      return LOGGER;
   }

   static java.util.concurrent.atomic.AtomicBoolean aki() {
      return aPK;
   }


   private static final Logger LOGGER = LogManager.getLogger(XK.class);
   private static final Executor aqO = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Screenshot Thread").build());
   private static final AtomicBoolean aPK = new AtomicBoolean(false);

   public abstract void a(File var1, String var2, int var3, int var4, VV var5, boolean var6);

   public void s(String var1, String var2) {
      db.jp.b(new XL(this, var1, var2), 0L);
   }

   public boolean eJ(String var1) {
      String[] var2 = var1.split(" ");
      String var3 = var2[0].replace("/", "");
      switch (var3) {
         case "deletescreenshot":
            if (var2.length == 2) {
               this.eK(var2[1]);
            }

            return true;
         case "uploadscreenshot":
            if (var2.length == 2) {
               this.eL(var2[1]);
            }

            return true;
         case "tweetscreenshot":
            if (var2.length == 2) {
               this.eM(var2[1]);
            }

            return true;
         case "copyscreenshot":
            if (var2.length == 2) {
               this.eN(var2[1]);
            }

            return true;
         default:
            return false;
      }
   }

   public void eK(String var1) {
      try {
         File var2 = this.eO(var1);
         if (var2 != null) {
            if (var2.delete()) {
               db.getInstance().fJ().a(new aHI().lM(LC.b("Success")).lN(LC.b("Deleted screenshot: {0}", var1)).a(aHH.a.SUCCESS).aC(3000L).byS());
            } else {
               db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Couldn't delete screenshot: {0}", var1)).a(aHH.a.ERROR).aC(3000L).byS());
            }
         }
      } catch (Exception var3) {
      }
   }

   public void eL(String var1) {
      try {
         if (!aPK.compareAndSet(false, true)) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Warning")).lN(LC.b("You are already uploading an image.")).a(aHH.a.WARNING).aC(3000L).byS());
            return;
         }

         File var2 = this.eO(var1);
         if (var2 != null) {
            aqO.execute(new XM(this, var2));
         } else {
            aPK.set(false);
         }
      } catch (Exception var3) {
         aPK.set(false);
      }
   }

   public void eM(String var1) {
      try {
         if (!aPK.compareAndSet(false, true)) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Warning")).lN(LC.b("You are already uploading an image.")).a(aHH.a.WARNING).aC(3000L).byS());
            return;
         }

         File var2 = this.eO(var1);
         if (var2 != null) {
            aqO.execute(new XN(this, var2, var1));
         } else {
            aPK.set(false);
         }
      } catch (Exception var3) {
         aPK.set(false);
      }
   }

   public void eN(String var1) {
      try {
         File var2 = this.eO(var1);
         if (var2 != null) {
            aqO.execute(new XO(this, var2, var1));
         }
      } catch (Exception var3) {
         LOGGER.info("Unable to copy image: " + var1);
         db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Could not copy screenshot {0}", var1)).a(aHH.a.ERROR).aC(3000L).byS());
      }
   }

   static JsonElement a(XK var0, File var1) {
      return var0.m(var1);
   }

   private JsonElement m(File var1) {
      db.getInstance().fJ().a(new aHI().lM(LC.b("Uploading image...")).lN(LC.b("Your image is uploading.")).a(aHH.a.INFO).aC(3000L).byS());
      JsonObject var2 = new JsonObject();
      var2.addProperty("name", var1.getName());
      var2.addProperty("path", var1.toString());
      var2.addProperty("type", "screenshot");
      String var3 = db.getInstance().getWrapper().uploadImage(var2.toString());
      return new JsonParser().parse(var3);
   }

   private File eO(String var1) {
      File var2 = new File(db.minecraft.UE(), "screenshots");
      var2.mkdir();
      if (!var2.isFile() && var2.isDirectory()) {
         File[] var3 = var2.listFiles();
         if (var3 != null) {
            for (File var7 : var3) {
               if (var7.getName().equalsIgnoreCase(var1)) {
                  return var7;
               }
            }
         }
      }

      db.getInstance().fJ().a(new aHI().lM(LC.b("Error")).lN(LC.b("Could not find screenshot: {0}", var1)).a(aHH.a.ERROR).aC(3000L).byS());
      return null;
   }
}
