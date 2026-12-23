package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.apache.logging.log4j.LogManager;

@m
public class d implements f {
   protected String identifier;
   protected l quadrant;
   protected float xPosition;
   protected float yPosition;
   protected float scale;
   protected transient float width;
   protected transient float height;
   protected transient float xPos;
   protected transient float yPos;

   public d(l var1, float var2, float var3, float var4) {
      if (var2 < 0.0F) {
         LogManager.getLogger().warn("xPosition cannot be < 0 (percent based): " + var2);
         var2 = 0.0F;
      }

      if (var3 < 0.0F) {
         LogManager.getLogger().warn("yPosition cannot be < 0 (percent based): " + var3);
         var3 = 0.0F;
      }

      if (var2 > 1.0F) {
         LogManager.getLogger().warn("xPosition cannot be > 1 (percent based): " + var2);
         var2 = 1.0F;
      }

      if (var3 > 1.0F) {
         LogManager.getLogger().warn("yPosition cannot be > 1 (percent based): " + var3);
         var3 = 1.0F;
      }

      this.quadrant = var1;
      this.xPosition = var2;
      this.yPosition = var3;
      this.width = 0.0F;
      this.height = 0.0F;
      this.scale = var4;
      this.xPos = this.quadrant.getQuadrantX() + Math.round(var1.getWidth() * this.xPosition);
      this.yPos = this.quadrant.getQuadrantY() + Math.round(var1.getHeight() * this.yPosition);
   }

   @Override
   public f matchesIdentifier(String var1) {
      return this.identifier != null && this.identifier.equals(var1.toLowerCase(Locale.ROOT)) ? this : null;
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
      this.xPos = this.quadrant.getQuadrantX() + Math.round(var1 * this.xPosition);
      this.yPos = this.quadrant.getQuadrantY() + Math.round(var2 * this.yPosition);
   }

   @Override
   public l getQuadrant() {
      return this.quadrant;
   }

   @Override
   public float getXPercentage() {
      return this.xPosition;
   }

   @Override
   public float getYPercentage() {
      return this.yPosition;
   }

   @Override
   public float getX() {
      return this.getActualXPos(this.getWidth());
   }

   @Override
   public float getY() {
      return this.getActualYPos(this.getHeight());
   }

   @Override
   public float getWidth() {
      return this.width * this.scale;
   }

   @Override
   public float getHeight() {
      return this.height * this.scale;
   }

   @Override
   public void setPosition(l var1, float var2, float var3) {
      if (var2 < 0.0F) {
         LogManager.getLogger().warn("xPosition cannot be < 0 (percent based): " + var2);
         var2 = 0.0F;
      }

      if (var3 < 0.0F) {
         LogManager.getLogger().warn("yPosition cannot be < 0 (percent based): " + var3);
         var3 = 0.0F;
      }

      if (var2 > 1.0F) {
         LogManager.getLogger().warn("xPosition cannot be > 1 (percent based): " + var2);
         var2 = 1.0F;
      }

      if (var3 > 1.0F) {
         LogManager.getLogger().warn("yPosition cannot be > 1 (percent based): " + var3);
         var3 = 1.0F;
      }

      this.quadrant = var1;
      this.xPosition = var2;
      this.yPosition = var3;
      this.xPos = this.quadrant.getQuadrantX() + Math.round(var1.getWidth() * this.xPosition);
      this.yPos = this.quadrant.getQuadrantY() + Math.round(var1.getHeight() * this.yPosition);
   }

   @Override
   public void setSize(float var1, float var2) {
      if (this.scale <= 0.0F) {
         this.scale = 1.0F;
      }

      this.width = var1 / this.scale;
      this.height = var2 / this.scale;
   }

   public float getScale() {
      return this.scale;
   }

   public void setScale(float var1) {
      this.scale = var1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public float getActualXPos(float var1) {
      switch (this.quadrant) {
         case TOP_LEFT:
         case MIDDLE_LEFT:
         case BOTTOM_LEFT:
            return this.xPos;
         case TOP_CENTER:
         case MIDDLE_CENTER:
         case BOTTOM_CENTER:
            return (int)Math.round(this.xPos - var1 / 2.0);
         case TOP_RIGHT:
         case MIDDLE_RIGHT:
         case BOTTOM_RIGHT:
            return this.xPos - var1;
         default:
            return this.xPos;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public float getActualYPos(float var1) {
      switch (this.quadrant) {
         case TOP_LEFT:
         case TOP_CENTER:
         case TOP_RIGHT:
            return this.yPos;
         case MIDDLE_LEFT:
         case MIDDLE_CENTER:
         case MIDDLE_RIGHT:
            return (int)Math.round(this.yPos - var1 / 2.0);
         case BOTTOM_LEFT:
         case BOTTOM_CENTER:
         case BOTTOM_RIGHT:
            return this.yPos - var1;
         default:
            return this.yPos;
      }
   }

   @Override
   public f clone() {
      return new d(this.quadrant, this.xPosition, this.yPosition, this.scale);
   }
}
