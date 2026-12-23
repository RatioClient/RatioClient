package net.badlion.a;
import mc.*;

import java.util.Locale;

@m
public class i implements f {
   private transient h parent;
   protected String identifier;
   private final float xPos;
   private final float yPos;
   private final float widthPercent;
   private final float heightPercent;
   private transient float x;
   private transient float y;
   private transient float width;
   private transient float height;

   public i(float var1, float var2, float var3, float var4) {
      this.xPos = var1;
      this.yPos = var2;
      this.widthPercent = var3;
      this.heightPercent = var4;
   }

   void setParent(h var1) {
      this.parent = var1;
   }

   public h getParent() {
      return this.parent;
   }

   @Override
   public f matchesIdentifier(String var1) {
      return this.identifier != null && this.identifier.equalsIgnoreCase(var1.toLowerCase(Locale.ROOT)) ? this : null;
   }

   @Override
   public void setIdentifier(String var1) {
      this.identifier = var1.toLowerCase(Locale.ROOT);
   }

   @Override
   public String getIdentifier() {
      return this.identifier;
   }

   @Override
   public void handleResize(int var1, int var2) {
      this.x = this.parent.getX() + this.parent.getWidth() * this.xPos;
      this.y = this.parent.getY() + this.parent.getHeight() * this.yPos;
      this.width = this.parent.getWidth() * this.widthPercent;
      this.height = this.parent.getHeight() * this.heightPercent;
   }

   @Override
   public l getQuadrant() {
      return this.parent.getQuadrant();
   }

   @Override
   public float getXPercentage() {
      return this.xPos;
   }

   @Override
   public float getYPercentage() {
      return this.yPos;
   }

   @Override
   public float getX() {
      return this.x;
   }

   @Override
   public float getY() {
      return this.y;
   }

   @Override
   public float getWidth() {
      return this.width;
   }

   @Override
   public float getHeight() {
      return this.height;
   }

   @Override
   public void setPosition(l var1, float var2, float var3) {
      throw new UnsupportedOperationException("Sub box position is determined by the parent grouped box");
   }

   @Override
   public void setSize(float var1, float var2) {
      throw new UnsupportedOperationException("Sub box size is determined by the parent grouped box");
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public float getActualXPos(float var1) {
      float var2 = var1 - this.width;
      if (this.parent != null) {
         switch (this.parent.getQuadrant()) {
            case TOP_LEFT:
            case MIDDLE_LEFT:
            case BOTTOM_LEFT:
               return this.x;
            case TOP_CENTER:
            case MIDDLE_CENTER:
            case BOTTOM_CENTER:
               return this.x - var2 / 2.0F;
            case TOP_RIGHT:
            case MIDDLE_RIGHT:
            case BOTTOM_RIGHT:
               return this.x - var2;
         }
      }

      return this.x;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public float getActualYPos(float var1) {
      float var2 = var1 - this.height;
      if (this.parent != null) {
         switch (this.parent.getQuadrant()) {
            case TOP_LEFT:
            case TOP_CENTER:
            case TOP_RIGHT:
               return this.y;
            case MIDDLE_LEFT:
            case MIDDLE_CENTER:
            case MIDDLE_RIGHT:
               return this.y - var2 / 2.0F;
            case BOTTOM_LEFT:
            case BOTTOM_CENTER:
            case BOTTOM_RIGHT:
               return this.y - var2;
         }
      }

      return this.y;
   }

   @Override
   public f clone() {
      return new i(this.xPos, this.yPos, this.widthPercent, this.heightPercent);
   }
}
