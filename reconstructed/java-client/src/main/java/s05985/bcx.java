package mc;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.exceptions.InvalidCredentialsException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import java.math.BigInteger;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.badlion.a.ci;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bcx implements jf {
   private static final Logger a = LogManager.getLogger();
   private final ave b;
   private final axu c;
   private final ek d;
   private GameProfile e;
   private static int retries = 0;

   public bcx(ek var1, ave var2, axu var3) {
      this.d = var1;
      this.b = var2;
      this.c = var3;
   }

   public void a(jh var1) {
      SecretKey var2 = ng.a();
      String var3 = var1.a();
      PublicKey var4 = var1.b();
      String var5 = new BigInteger(ng.a(var3, var4, var2)).toString(16);
      if (this.b.D() != null && this.b.D().d()) {
         try {
            this.b().joinServer(this.b.L().e(), this.b.L().d(), var5);
         } catch (AuthenticationException var13) {
            a.warn("Couldn't connect to auth servers but will continue to join LAN");
         }
      } else {
         int var6 = 0;

         while (++var6 <= 2) {
            try {
               this.b().joinServer(this.b.L().e(), this.b.L().d(), var5);
               break;
            } catch (AuthenticationUnavailableException var14) {
               this.d.a(new fb("disconnect.loginFailedInfo", new fb("disconnect.loginFailedInfo.serversUnavailable")));
               return;
            } catch (InvalidCredentialsException var15) {
               if (var6 == 2) {
                  db.getInstance().fo().bzU();
                  return;
               }

               if (this.b.m instanceof awz) {
                  awz var8 = (awz)this.b.m;
                  var8.setMessage("Refreshing Session");
               }

               LogManager.getLogger().info("Login Failed, Invalid session, reloading session...");
               String var17 = Wrapper.getInstance().refreshProfile(ave.A().v.getAbsolutePath(), this.b.L().b());

               try {
                  JsonObject var9 = (JsonObject)db.iR.fromJson(var17, JsonObject.class);
                  var17 = var9.get("accessToken").getAsString();
                  String var10 = var9.get("displayName").getAsString();
                  String var11 = this.b.L().c();
                  this.b.L().setUsername(var10);
                  if (!var10.equals(var11)) {
                     this.d.a(new fa("~~MAGIC~~RETRY~~"));
                     return;
                  }
               } catch (Exception var12) {
               }

               this.b.L().setToken(var17);
            } catch (AuthenticationException var16) {
               this.d.a(new fb("disconnect.loginFailedInfo", var16.getMessage()));
               return;
            }
         }
      }

      this.d.a(new jm(var2, var4, var1.c()), new bcx$1(this, var2));
   }

   private MinecraftSessionService b() {
      return this.b.aa();
   }

   public void a(jg var1) {
      if (this.b.m != null && this.b.m instanceof awz) {
         awz var2 = (awz)this.b.m;
         if (var2.h) {
            var2.cancel();
            return;
         }
      }

      retries = 0;
      this.e = var1.a();
      if (var1.getPayload() != null && !var1.getPayload().isEmpty()) {
         Wrapper.getInstance().verifyLogin(var1.getPayload());
      }

      this.d.a(el.b);
      this.d.a(new bcy(this.b, this.c, this.d, this.e));
      ci.b(this.d);
   }

   public void a(eu var1) {
      if (var1 instanceof fa && "~~MAGIC~~RETRY~~".equals(((fa)var1).g()) && awz.lastServer != null) {
         this.b.a(new awz(this.c, this.b, awz.lastServer));
      } else {
         this.b.a(new axh(this.c, "connect.failed", var1));
      }
   }

   public void a(jj var1) {
      if (var1.a().c().toLowerCase().contains("authenticate") && retries == 0) {
         retries++;
         LogManager.getLogger().info("Login Failed, Invalid session, reloading session...");
         String var2 = Wrapper.getInstance().refreshProfile(ave.A().v.getAbsolutePath(), this.b.L().b());

         try {
            JsonObject var3 = (JsonObject)db.iR.fromJson(var2, JsonObject.class);
            var2 = var3.get("accessToken").getAsString();
            String var4 = var3.get("displayName").getAsString();
            this.b.L().setUsername(var4);
         } catch (Exception var5) {
         }

         this.b.L().setToken(var2);
         this.d.a(new fa("~~MAGIC~~RETRY~~"));
      } else {
         this.d.a(var1.a());
      }
   }

   public void a(ji var1) {
      if (!this.d.c()) {
         this.d.a(var1.a());
      }
   }

   static ek a(bcx var0) {
      return var0.d;
   }
}
