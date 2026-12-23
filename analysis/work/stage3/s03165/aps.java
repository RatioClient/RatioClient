package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import javax.imageio.ImageIO;

public enum aps {
   THE_END(LC.cW("The End"), 0.15F, 0.0F, 0.27F, 0.88F),
   CRIMSON_ISLE(LC.cW("Crimson Isle"), 0.45F, 0.0F, 0.3F, 0.64F),
   THE_PARK(LC.cW("The Park"), 0.04F, 0.25F, 0.2F, 1.08F),
   SPIDERS_DEN(LC.cW("Spider's Den"), 0.25F, 0.35F, 0.3F, 0.57F),
   DEEP_CAVERNS(LC.cW("Deep Caverns"), 0.72F, 0.23F, 0.15F, 1.29F),
   GOLD_MINE(LC.cW("Gold Mine"), 0.57F, 0.4F, 0.12F, 1.32F),
   THE_BARN(LC.cW("The Barn"), 0.55F, 0.65F, 0.25F, 0.5625F),
   HUB(LC.cW("Hub"), 0.19F, 0.6F, 0.4F, 0.65F),
   MUSHROOM_DESERT(LC.cW("Mushroom Desert"), 0.75F, 0.43F, 0.25F, 0.725F),
   PRIVATE_ISLAND(LC.cW("Private Island"), 0.15F, 0.85F, 0.05F, 1.19F),
   THE_GARDEN(LC.cW("The Garden"), 0.05F, 0.75F, 0.08F, 0.565F),
   DUNGEON_HUB(LC.cW("Dungeon Hub"), 0.7F, 0.85F, 0.03F, 2.17F);

   public static final float IMAGE_SCALED_DOWN_FACTOR = 0.75F;
   private final String label;
   private final float x;
   private final float y;
   private final float w;
   private final float h;
   private String textureKey;
   private final WJ resourceLocation;
   private BufferedImage bufferedImage;

   private aps(String var3, float var4, float var5, float var6, float var7) {
      this.label = var3;
      this.x = var4;
      this.y = var5;
      this.w = var6;
      this.h = var7;
      this.resourceLocation = db.jd.n("skyblockaddons", "islands/" + this.name().toLowerCase(Locale.US).replace("_", "") + ".png");
      WI var8 = db.minecraft.UN().o(this.resourceLocation);
      if (var8 != null) {
         try (InputStream var9 = var8.getInputStream()) {
            this.bufferedImage = ImageIO.read(var9);
         } catch (IOException var22) {
            var22.printStackTrace();
         }
      }
   }

   public String getLabel() {
      return LC.translate(this.label);
   }

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.y;
   }

   public float getW() {
      return this.w;
   }

   public float getH() {
      return this.h;
   }

   public String getTextureKey() {
      if (this.textureKey == null) {
         this.textureKey = db.jl
            .a(
               "sba-warp-island-" + this.name(),
               "skyblockaddons",
               "islands/" + this.name().toLowerCase(Locale.US).replace("_", "") + ".png",
               true,
               true,
               true,
               false
            );
      }

      return this.textureKey;
   }

   public WJ getResourceLocation() {
      return this.resourceLocation;
   }

   public BufferedImage getBufferedImage() {
      return this.bufferedImage;
   }
}
