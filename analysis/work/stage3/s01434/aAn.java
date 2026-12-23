package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.Random;
import javax.imageio.ImageIO;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aAn {
   private static final Random aqc = new Random();
   @aBP
   private final String name;
   @aBP
   private final aAn.a variant;
   @aBP
   private final MutableBoolean favorite = new MutableBoolean(false);
   @aBP
   private final String imageData;
   @aBP
   private final int pixelDataHashcode;
   @aBP
   private final String skinURLHash;
   private transient BufferedImage cqj;
   private transient WJ WC;

   public aAn(String var1, aAn.a var2, BufferedImage var3, int var4, String var5) {
      this.name = var1;
      this.variant = var2;
      this.cqj = var3;
      this.imageData = this.bpe();
      this.pixelDataHashcode = var4;
      this.skinURLHash = var5;
   }

   public String getName() {
      return this.name;
   }

   public aAn.a bpa() {
      return this.variant;
   }

   public MutableBoolean bpb() {
      return this.favorite;
   }

   public boolean isFavorite() {
      return this.favorite.booleanValue();
   }

   public BufferedImage getImage() {
      if (this.cqj == null) {
         this.cqj = this.bpd();
      }

      return this.cqj;
   }

   public WJ blv() {
      if (this.WC == null) {
         this.WC = d(this.name, this.getImage());
      }

      return this.WC;
   }

   public static WJ d(String var0, BufferedImage var1) {
      return db.minecraft.UM().c("blc_skin_" + var0.toLowerCase(Locale.ROOT) + aqc.nextLong(), var1);
   }

   public String bpc() {
      return this.skinURLHash;
   }

   private BufferedImage bpd() {
      try {
         byte[] var1 = Base64.decodeBase64(this.imageData);
         return ImageIO.read(new ByteArrayInputStream(var1));
      } catch (IOException var2) {
         return null;
      }
   }

   private String bpe() {
      try {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         ImageIO.write(this.cqj, "png", var1);
         return Base64.encodeBase64String(var1.toByteArray());
      } catch (IOException var2) {
         return null;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aAn var2 = (aAn)var1;
         return this.pixelDataHashcode != var2.pixelDataHashcode ? false : this.variant == var2.variant;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.variant.hashCode();
      return 31 * var1 + this.pixelDataHashcode;
   }

   public static enum a {
      classic,
      slim;
   }
}
