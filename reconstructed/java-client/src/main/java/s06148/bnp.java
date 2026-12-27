package mc;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import net.badlion.a.aBu;

public class bnp {
   private static final ExecutorService a = aBu.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("MC Skin Thread %d").build());
   private static final ExecutorService BLC_POOL = aBu.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("BLC Skin Thread %d").build());
   private final bmj b;
   private final File c;
   private final MinecraftSessionService d;

   static MinecraftSessionService a(bnp var0) {
      return var0.d;
   }
   private final LoadingCache<GameProfile, Map<Type, MinecraftProfileTexture>> e;

   public bnp(bmj var1, File var2, MinecraftSessionService var3) {
      this.b = var1;
      this.c = var2;
      this.d = var3;
      this.e = CacheBuilder.newBuilder().expireAfterAccess(15L, TimeUnit.SECONDS).build(new bnp$1(this));
   }

   public jy a(MinecraftProfileTexture var1, Type var2) {
      return this.a(var1, var2, (bnp.a)null);
   }

   public jy a(MinecraftProfileTexture var1, Type var2, bnp.a var3) {
      jy var4 = new jy("skins/" + var1.getHash());
      bmk var5 = this.b.b(var4);
      if (var5 != null) {
         if (var3 != null) {
            var3.a(var2, var4, var1);
         }
      } else {
         File var6 = new File(this.c, var1.getHash().length() > 2 ? var1.getHash().substring(0, 2) : "xx");
         File var7 = new File(var6, var1.getHash());
         bfs var8 = var2 == Type.SKIN ? new bfs() : null;
         bma var9 = new bma(var7, var1.getUrl(), bmz.a(), new bnp$2(this, var8, var3, var2, var4, var1));
         this.b.a(var4, var9);
      }

      return var4;
   }

   public void a(GameProfile var1, bnp.a var2, boolean var3) {
      this.loadProfileTextures(var1, var2, var3, false);
   }

   public void loadProfileTextures(GameProfile var1, bnp.a var2, boolean var3, boolean var4) {
      ExecutorService var5 = var4 ? BLC_POOL : a;
      var5.submit(new bnp$3(this, var1, var3, var4, var2));
   }

   public Map<Type, MinecraftProfileTexture> a(GameProfile var1) {
      return (Map<Type, MinecraftProfileTexture>)this.e.getUnchecked(var1);
   }

   public interface a {
      void a(Type var1, jy var2, MinecraftProfileTexture var3);
   }
}
