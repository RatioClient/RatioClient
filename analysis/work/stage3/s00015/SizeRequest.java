package com.mlomb.freetypejni;
import mc.*;

public class SizeRequest {
   private int type;
   private long width;
   private long height;
   private int horiResolution;
   private int vertResolution;

   public SizeRequest(FreeTypeConstants.FT_Size_Request_Type var1, long var2, long var4, int var6, int var7) {
      this.type = var1.ordinal();
      this.width = var2;
      this.height = var4;
      this.horiResolution = var6;
      this.vertResolution = var7;
   }

   public FreeTypeConstants.FT_Size_Request_Type getType() {
      return FreeTypeConstants.FT_Size_Request_Type.values()[this.type];
   }

   public long getWidth() {
      return this.width;
   }

   public long getHeight() {
      return this.height;
   }

   public int getVertResolution() {
      return this.vertResolution;
   }

   public int getHoriResolution() {
      return this.horiResolution;
   }

   public void setType(FreeTypeConstants.FT_Size_Request_Type var1) {
      this.type = var1.ordinal();
   }

   public void setWidth(long var1) {
      this.width = var1;
   }

   public void setHeight(long var1) {
      this.height = var1;
   }

   public void setHoriResolution(int var1) {
      this.horiResolution = var1;
   }

   public void setVertResolution(int var1) {
      this.vertResolution = var1;
   }
}
