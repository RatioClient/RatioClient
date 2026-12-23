package net.badlion.clientcommon.util;
import mc.*;

import com.google.gson.JsonObject;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.badlion.a.LC;
import net.badlion.a.VL;
import net.badlion.a.WJ;
import net.badlion.a.aBN;
import net.badlion.a.db;
import net.badlion.a.fS;
import net.badlion.a.pY;
import net.badlion.a.xU;
import net.badlion.a.zp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public abstract class b {
   private static final net.badlion.clientcommon.util.b.a cCd = new net.badlion.clientcommon.util.b.a(null, null);
   protected static final Logger LOGGER = LogManager.getLogger(net.badlion.clientcommon.util.b.class);
   public static final WJ cCe = db.jd.dY(db.getInstance().fr().is1_19_3AndUp() ? "textures/entity/wide/steve.png" : "textures/entity/steve.png");
   public static final WJ cCf = db.jd.dY(db.getInstance().fr().is1_19_3AndUp() ? "textures/entity/wide/alex.png" : "textures/entity/alex.png");
   protected Map<String, VL> cCg = new HashMap<>();
   protected List<String> cCh = new ArrayList<>();
   protected Map<String, Boolean> cCi = new HashMap<>();
   protected final Map<UUID, net.badlion.clientcommon.util.b.a> cCj = new ConcurrentHashMap<>();

   public void f(VL var1) {
      LOGGER.info("Adding session: " + var1.getUsername());
      this.cCg.put(var1.getUsername(), var1);
      this.cCh.add(var1.getUsername());
      this.l(var1.getPlayerUUID(), var1.getUsername());
   }

   public final void l(UUID var1, String var2) {
      if (var1 == null) {
         LOGGER.error("UUID is null for player {}", var2);
      } else {
         Map var3 = this.cCj;
         if (!var3.containsKey(var1)) {
            var3.put(var1, cCd);
            this.a(var1, var2);
         }
      }
   }

   public final void a(UUID var1, WJ var2, String var3) {
      this.cCj.put(var1, new net.badlion.clientcommon.util.b.a(var2, var3));
   }

   protected abstract void a(UUID var1, String var2);

   public abstract VL a(net.badlion.clientcommon.util.b.bR var1);

   public VL lV(String var1) {
      return this.cCg.get(var1);
   }

   public void bzT() {
      String var1 = db.getInstance().getWrapper().getAvailableProfiles(db.minecraft.UE().getAbsolutePath());
      if (var1.equalsIgnoreCase("Fail")) {
         LOGGER.warn("Failed to reload sessions");
      } else {
         net.badlion.clientcommon.util.b.c var2 = (net.badlion.clientcommon.util.b.c)db.iQ.fromJson(var1, net.badlion.clientcommon.util.b.c.class);
         LOGGER.info("Updating sessions mappings...");
         this.cCg.clear();
         this.cCh.clear();

         for (net.badlion.clientcommon.util.b.bR var4 : var2.wa()) {
            if (var4.getUserID() != null && !var4.getUserID().isEmpty() && var4.getUuid() != null && !var4.getUuid().isEmpty()) {
               this.f(this.a(var4));
            } else {
               LOGGER.error("Skipping session because it's missing a field!!!!!");
               LOGGER.error(db.iQ.toJson(var4));
               LOGGER.error("!!!!!!!!!!!!!!!");
            }
         }

         for (String var6 : this.cCh) {
            this.cCi.put(var6, false);
         }

         Collections.sort(this.cCh, new net.badlion.clientcommon.util.c(this));
         LOGGER.info("Reload sessions done!");
      }
   }

   public void a(String var1, String var2, cx<String> var3) {
      if (db.minecraft.isMainThread()) {
         db.jp.l(new d(this, var1, var2, var3));
      } else {
         net.badlion.clientcommon.util.b.bR var4 = (net.badlion.clientcommon.util.b.bR)db.iQ
            .fromJson(db.getInstance().getWrapper().loginProfile(db.minecraft.UE().getAbsolutePath(), var1, var2), net.badlion.clientcommon.util.b.bR.class);
         if (var4.code != 0 || var4.error != null && !var4.error.isEmpty()) {
            LOGGER.info("Error logging into account... ERROR: " + var4.error + " CODE: " + var4.code);
            switch (var4.code) {
               case -9:
                  var3.update(LC.b("This account doesn't own Minecraft!"));
                  break;
               case -7:
                  var3.update(LC.b("Mojang servers are currently down!"));
                  break;
               default:
                  var3.update(LC.b("Something went wrong."));
            }
         } else {
            VL var5 = this.a(var4);
            this.f(var5);
            this.lW(var5.getUsername());
            var3.update(null);
         }
      }
   }

   public void S(cx<Pair<String, String>> var1) {
      if (db.minecraft.isMainThread()) {
         db.jp.l(new e(this, var1));
      } else {
         net.badlion.clientcommon.util.b.bR var2 = (net.badlion.clientcommon.util.b.bR)db.iQ
            .fromJson(db.getInstance().getWrapper().loginMicrosoftProfile(), net.badlion.clientcommon.util.b.bR.class);
         if (var2.success != null && var2.success && var2.err == 0) {
            VL var6 = this.a(var2);
            this.f(var6);
            this.lW(var6.getUsername());
            var1.update(null);
         } else if (var2.cancelled == null || !var2.cancelled) {
            LOGGER.info("Error logging into account... ERROR: " + var2.error + " CODE: " + var2.err);
            switch (var2.err) {
               case -100:
                  var1.update(Pair.of(LC.b("Invalid login credentials."), (String)null));
                  return;
               case -50:
                  JsonObject var3 = (JsonObject)db.iQ.fromJson(var2.xstsPayload, JsonObject.class);
                  long var4 = var3.get("XErr").getAsLong();
                  if (var4 == 2148916233L) {
                     var1.update(
                        Pair.of(
                           LC.b(
                              "You have not yet purchased Minecraft under this Microsoft account. Click here to go to www.minecraft.net and purchase the game."
                           ),
                           "https://www.minecraft.net/"
                        )
                     );
                     return;
                  }

                  if (var4 == 2148916238L) {
                     var1.update(
                        Pair.of(
                           LC.b(
                              "Your Microsoft is under the age of 18 and requires parental permission to use the Badlion Client. Please click here for more information."
                           ),
                           "https://support.badlion.net/hc/articles/360018435560"
                        )
                     );
                     return;
                  }

                  var1.update(Pair.of(LC.b("Something went wrong."), (String)null));
                  return;
               case -24:
                  var1.update(
                     Pair.of(
                        LC.b(
                           "We could not upgrade you to the newest launcher profile format. Please open and update your regular Minecraft launcher and then try again."
                        ),
                        (String)null
                     )
                  );
                  return;
               case -23:
                  var1.update(
                     Pair.of(
                        LC.b("Something went wrong with the Microsoft login flow. Please contact a Badlion staff member for support if this issue persists."),
                        (String)null
                     )
                  );
                  return;
               case -22:
                  var1.update(Pair.of(LC.b("The server is busy right now, try again in a few moments."), (String)null));
                  return;
               case -20:
                  var1.update(
                     Pair.of(LC.b("Failed to reach the Microsoft authentication servers. Check your internet connection for any issues."), (String)null)
                  );
                  return;
               case 5000:
                  var1.update(
                     Pair.of(
                        LC.b("You have not yet purchased Minecraft under this Microsoft account. Click here to go to www.minecraft.net and purchase the game."),
                        "https://www.minecraft.net/"
                     )
                  );
                  return;
               default:
                  var1.update(Pair.of(LC.b("Something went wrong."), (String)null));
            }
         }

         var1.update(null);
      }
   }

   public void cancelLoginMicrosoftProfile() {
      if (db.minecraft.isMainThread()) {
         db.jp.l(new f(this));
      } else {
         db.getInstance().getWrapper().cancelLoginMicrosoftProfile();
      }
   }

   public boolean lW(String var1) {
      if (db.minecraft.lT().getUsername().equals(var1)) {
         return false;
      } else {
         LOGGER.info("Switching to account: " + var1);
         VL var2 = this.cCg.get(var1);
         if (var2 != null) {
            db.getInstance().getWrapper().getActiveModProfile().passEvent(new fS(var2));
            db.minecraft.e(var2);
            db.getInstance()
               .getWrapper()
               .saveProfile(db.minecraft.UE().getAbsolutePath(), var2.getUserId(), var2.getPlayerUUID().toString(), var2.getUsername(), var2.getToken());
            db.getInstance().fe().clear();
            db.getInstance().eY().brV();
            LOGGER.info("Switched to account: " + var1);
            xU.Sp = false;
            return true;
         } else {
            return false;
         }
      }
   }

   public void bzU() {
      if (!db.minecraft.isMainThread()) {
         db.minecraft.q(new g(this));
      } else {
         pY var1 = new pY(null);
         var1.aq(true);
         db.getInstance().fI().a(var1, true);
         var1.a(zp.a.ERROR, LC.b("Session is too old. Please re-login to your account."), null);
      }
   }

   public Map<String, VL> bzV() {
      return this.cCg;
   }

   public List<String> bzW() {
      return this.cCh;
   }

   public WJ Q(UUID var1) {
      net.badlion.clientcommon.util.b.a var2 = this.cCj.get(var1);
      return var2 != null && var2 != cCd ? var2.WC : null;
   }

   public String R(UUID var1) {
      net.badlion.clientcommon.util.b.a var2 = this.cCj.get(var1);
      return var2 != null && var2 != cCd ? var2.type : null;
   }

   public Map<String, Boolean> bzX() {
      return this.cCi;
   }

   public String bzY() {
      WJ var1 = this.Q(db.minecraft.lT().getPlayerUUID());
      if (var1 == null) {
         return "";
      } else {
         ByteBuffer var2 = BufferUtils.createByteBuffer(16384);
         Runnable var3 = () -> {
            db.minecraft.UM().q(var1);
            GL11.glGetTexImage(3553, 0, 6408, 5121, var2);
         };
         if (db.minecraft.isMainThread()) {
            var3.run();
         } else {
            db.jp.b(var3, 0L).get();
         }

         ((Buffer)var2).rewind();
         BufferedImage var4 = new BufferedImage(64, 64, 2);

         for (int var5 = 0; var5 < 64; var5++) {
            for (int var6 = 0; var6 < 64; var6++) {
               int var7 = (var5 + var6 * 64) * 4;
               byte var8 = var2.get(var7);
               byte var9 = var2.get(var7 + 1);
               byte var10 = var2.get(var7 + 2);
               byte var11 = var2.get(var7 + 3);
               int var12 = (var11 << 8) + var8;
               var12 = (var12 << 8) + var9;
               var12 = (var12 << 8) + var10;
               var4.setRGB(var5, var6, var12);
            }
         }

         BufferedImage var13 = new BufferedImage(64, 64, 2);
         Graphics2D var14 = var13.createGraphics();
         var14.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
         var14.drawImage(var4.getSubimage(8, 8, 8, 8), 0, 0, 64, 64, null);
         var14.drawImage(var4.getSubimage(40, 8, 8, 8), 0, 0, 64, 64, null);
         var14.dispose();
         ByteArrayOutputStream var15 = new ByteArrayOutputStream();
         ImageIO.write(var13, "PNG", var15);
         return Base64.getEncoder().encodeToString(var15.toByteArray());
      }
   }

   protected static final class a {
      final WJ WC;
      final String type;

      protected a(WJ var1, String var2) {
         this.WC = var1;
         this.type = var2;
      }
   }

   @aBN
   protected static class bR {
      private Boolean success;
      private String error;
      private int code;
      private int err;
      private String xstsPayload;
      private Boolean cancelled;
      private String userID;
      private String uuid;
      private String displayName;
      private String email;
      private String accessToken;

      public boolean bzZ() {
         return this.email != null && this.email.contains("@");
      }

      public String getDisplayName() {
         return this.displayName;
      }

      public String getAccessToken() {
         return this.accessToken;
      }

      public void lX(String var1) {
         this.accessToken = var1;
      }

      public String getUuid() {
         return this.uuid;
      }

      public String getUserID() {
         return this.userID;
      }
   }

   @aBN
   private static class c {
      private List<net.badlion.clientcommon.util.b.bR> profiles;
      private String clientToken;

      public List<net.badlion.clientcommon.util.b.bR> wa() {
         return this.profiles;
      }
   }
}
