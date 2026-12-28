package mc;
import com.mojang.authlib.GameProfile;
import java.io.File;
import net.badlion.a.R;
import net.badlion.a.aCZ;
import net.badlion.a.aaV;

public abstract class bet extends wn {
   private bdc a;
   public aCZ cosmeticRenderData;
   private jy locationOfCape;
   private long reloadCapeTimeMs;
   private boolean elytraOfCape;
   private String nameClear;
   private int lastSpectatorTick;
   private boolean isSpectator;

   public bet(adm var1, GameProfile var2) {
      super(var1, var2);
      this.locationOfCape = null;
      this.reloadCapeTimeMs = 0L;
      this.elytraOfCape = false;
      this.nameClear = null;
      this.lastSpectatorTick = -1;
      this.nameClear = var2.getName();
      if (this.nameClear != null && !this.nameClear.isEmpty()) {
         this.nameClear = nx.a(this.nameClear);
      }

      net.optifine.player.CapeUtils.downloadCape(this);
      net.optifine.player.PlayerConfigurations.getPlayerConfiguration(this);
   }

   @Override
   public boolean v() {
      bdc var1 = ave.A().u().a(this.cd().getId());
      return var1 != null && var1.b() == adp.a.e;
   }

   public boolean a() {
      return this.b() != null;
   }

   public bdc b() {
      if (this.a == null) {
         this.a = ave.A().u().a(this.aK());
      }

      return this.a;
   }

   public boolean g() {
      bdc var1 = this.b();
      return var1 != null && var1.e();
   }

   public jy i() {
      return net.badlion.a.R.getPlayerSkin(this.b(), this.aK());
   }

   public jy k() {
      return net.badlion.a.R.getPlayerLocationCape(this.b(), this.aK());
   }

   public static bma a(jy var0, String var1) {
      bmj var2 = ave.A().P();
      Object var3 = var2.b(var0);
      if (var3 == null) {
         var3 = new bma((File)null, String.format("http://skins.minecraft.net/MinecraftSkins/%s.png", nx.a(var1)), bmz.a(b(var1)), new bfs());
         var2.a(var0, (bmk)var3);
      }

      return (bma)var3;
   }

   public static jy c(String var0) {
      return new jy("skins/" + nx.a(var0));
   }

   public String l() {
      return net.badlion.a.R.getPlayerSkinType(this.b(), this.aK());
   }

   public float o() {
      float var1 = 1.0F;
      if (this.bA.b) {
         var1 *= 1.1F;
      }

      qc var2 = this.a(vy.d);
      var1 = (float)(var1 * ((var2.e() / this.bA.b() + 1.0) / 2.0));
      if (this.bA.b() == 0.0F || Float.isNaN(var1) || Float.isInfinite(var1)) {
         var1 = 1.0F;
      }

      boolean var3 = false;
      if (this.bS() && this.bQ().b() == zy.f) {
         int var4 = this.bT();
         float var5 = var4 / 20.0F;
         if (var5 > 1.0F) {
            var5 = 1.0F;
         } else {
            var5 *= var5;
         }

         var1 *= 1.0F - var5 * 0.15F;
         var3 = true;
      }

      return aaV.getFOVModifier(var1, var3);
   }

   public String getNameClear() {
      return this.nameClear;
   }

   public jy getLocationOfCape() {
      return null;
   }

   public void setLocationOfCape(jy var1) {
   }

   public void setElytraOfCape(boolean var1) {
   }
}
