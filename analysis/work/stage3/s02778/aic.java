package net.badlion.a;
import mc.*;

import com.google.common.collect.ObjectArrays;

public class aic {
   public final aic.a bgt;
   public final int width;
   public final int height;
   public final int bdS;
   public final int bgu;
   public final String bgv;
   public final String customCommand;

   public aic(aic.a var1, int var2, int var3, int var4, int var5, String var6, String var7) {
      this.bgt = var1;
      this.width = var2;
      this.height = var3;
      this.bdS = var4;
      this.bgu = var5;
      this.bgv = var6;
      this.customCommand = var7;
   }

   public String[] getArgs() {
      String[] var1 = this.bgt.getArgs();

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var1[var2]
            .replace("{width}", String.valueOf(this.width))
            .replace("{height}", String.valueOf(this.height))
            .replace("{fps}", String.valueOf(this.bdS))
            .replace("{bitrate}", String.valueOf(this.bgu))
            .replace("{movieName}", this.bgv);
      }

      return var1;
   }

   public static enum a {
      MP4_CUSTOM_BITRATE("-c:v libx264 -b:v {bitrate} -pix_fmt yuv420p {movieName}.mp4"),
      MP4_HIGH("-c:v libx264 -preset ultrafast -qp 18 -pix_fmt yuv420p {movieName}.mp4"),
      MP4_MEDIUM("-c:v libx264 -preset ultrafast -qp 20 -pix_fmt yuv420p {movieName}.mp4"),
      MP4_LOW("-c:v libx264 -preset ultrafast -qp 25 -pix_fmt yuv420p {movieName}.mp4"),
      MP4_LOSSLESS("-c:v libx264 -preset ultrafast -crf 0 -pix_fmt yuv420p {movieName}.mp4"),
      MOV_CUSTOM_BITRATE("-c:v libx264 -b:v {bitrate} {movieName}.mov"),
      MOV_LOSSLESS("-c:v libx264 -preset ultrafast -crf 0 {movieName}.mov"),
      MKV_CUSTOM_BITRATE("-c:v libx264 -b:v {bitrate} {movieName}.mkv"),
      MKV_LOSSLESS("-c:v libx264 -preset ultrafast -crf 0 {movieName}.mkv");

      public static final String[] COMMON_ARGS = "-f rawvideo -pix_fmt bgr24 -s {width}x{height} -r {fps} -i - -vf vflip".split(" ");
      private final String[] args;

      private a(String var3) {
         this.args = var3.split(" ");
      }

      public String[] getArgs() {
         return (String[])ObjectArrays.concat(COMMON_ARGS, this.args, String.class);
      }
   }
}
