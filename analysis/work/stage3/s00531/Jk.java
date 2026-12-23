package net.badlion.a;
import mc.*;

@aBN
public class Jk implements Cloneable {
   private boolean shadow;
   private float shadowOffsetX;
   private float shadowOffsetY;
   private aCN shadowColor;
   private float blurAmount;
   private float extraSizeX;
   private float extraSizeY;

   public Jk() {
      this(false, 15.0F, 15.0F, new aCN(-16777216), 10.0F);
   }

   public Jk(aCN var1) {
      this(true, 15.0F, 15.0F, var1, 10.0F);
   }

   public Jk(float var1, float var2) {
      this(true, var1, var2, new aCN(-16777216), 10.0F);
   }

   public Jk(boolean var1, float var2, float var3, aCN var4, float var5) {
      this.shadow = var1;
      this.shadowOffsetX = var2;
      this.shadowOffsetY = var3;
      this.shadowColor = var4;
      this.blurAmount = var5;
   }

   public Jk(boolean var1, float var2, float var3, aCN var4, float var5, float var6, float var7) {
      this.shadow = var1;
      this.shadowOffsetX = var2;
      this.shadowOffsetY = var3;
      this.shadowColor = var4;
      this.blurAmount = var5;
      this.extraSizeX = var6;
      this.extraSizeY = var7;
   }

   public boolean IT() {
      return this.shadow;
   }

   public float IU() {
      return this.shadowOffsetX;
   }

   public void ba(float var1) {
      this.shadowOffsetX = var1;
   }

   public float IV() {
      return this.shadowOffsetY;
   }

   public void bb(float var1) {
      this.shadowOffsetY = var1;
   }

   public aCN IW() {
      return this.shadowColor;
   }

   public void y(aCN var1) {
      this.shadowColor = var1;
   }

   public float IX() {
      return this.blurAmount;
   }

   public void bc(float var1) {
      this.blurAmount = var1;
   }

   public void cQ(boolean var1) {
      this.shadow = var1;
   }

   public float IY() {
      return this.extraSizeX;
   }

   public float IZ() {
      return this.extraSizeY;
   }

   public void bd(float var1) {
      this.extraSizeX = var1;
   }

   public void be(float var1) {
      this.extraSizeY = var1;
   }

   public Jk Ja() {
      return new Jk(
         this.shadow,
         this.shadowOffsetX,
         this.shadowOffsetY,
         this.shadowColor == null ? null : this.shadowColor.brk(),
         this.blurAmount,
         this.extraSizeX,
         this.extraSizeY
      );
   }

   @Override
   public String toString() {
      return this.shadow
         + " Offset X: "
         + this.shadowOffsetX
         + " Y: "
         + this.shadowOffsetY
         + " Color: "
         + this.shadowColor
         + " Blur: "
         + this.blurAmount
         + " Extra X: "
         + this.extraSizeX
         + " Y: "
         + this.extraSizeY;
   }
}
