package net.badlion.a;
import mc.*;

@aBN
public class Jh {
   private aCN quadColor;
   private WJ quadTexture;
   private float quadTextureWidth;
   private float quadTextureHeight;

   public Jh() {
      this(new aCN(-1), null, 0.0F, 0.0F);
   }

   public Jh(aCN var1) {
      this(var1, null, 0.0F, 0.0F);
   }

   public Jh(WJ var1, float var2, float var3) {
      this(new aCN(-1), var1, var2, var3);
   }

   public Jh(aCN var1, WJ var2, float var3, float var4) {
      this.quadColor = var1;
      this.quadTexture = var2;
      this.quadTextureWidth = var3;
      this.quadTextureHeight = var4;
   }

   public WJ Iw() {
      return this.quadTexture;
   }

   public void i(WJ var1) {
      this.quadTexture = var1;
   }

   public float Ix() {
      return this.quadTextureHeight;
   }

   public void aX(float var1) {
      this.quadTextureHeight = var1;
   }

   public float Iy() {
      return this.quadTextureWidth;
   }

   public void aY(float var1) {
      this.quadTextureWidth = var1;
   }

   public aCN Iz() {
      return this.quadColor;
   }

   public void x(aCN var1) {
      this.quadColor = var1;
   }
}
