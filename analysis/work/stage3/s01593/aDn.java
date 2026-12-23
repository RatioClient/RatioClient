package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aDn {
   private static final Logger LOGGER = LogManager.getLogger(aDn.class);
   private static final WJ cuM = new net.badlion.clientcommon.util.bu();
   private static final String cuN = "https://textures.minecraft.net/texture/";
   @aBP
   private final UUID uuid;
   @aBP
   private final String name;
   @aBP
   private final aAn.a variant;
   @aBP
   private final String imageUrlHash;
   private transient WJ WC;
   private transient boolean cuO;

   public aDn(UUID var1, String var2, aAn.a var3, String var4) {
      this.uuid = var1;
      this.name = var2;
      this.variant = var3;
      this.imageUrlHash = var4;
   }

   public aDn(UUID var1, String var2, aAn.a var3, String var4, WJ var5) {
      this.uuid = var1;
      this.name = var2;
      this.variant = var3;
      this.imageUrlHash = var4;
      this.WC = var5;
   }

   public UUID aLx() {
      return this.uuid;
   }

   public String getName() {
      return this.name;
   }

   public aAn.a bpa() {
      return this.variant;
   }

   public WJ blv() {
      if (!this.cuO && this.WC == null) {
         this.cuO = true;
         db.jp.l(() -> {
            String var1 = "https://textures.minecraft.net/texture/" + this.imageUrlHash;

            try {
               BufferedImage var2 = net.badlion.clientcommon.util.x.b(new URL(var1));
               if (var2 == null) {
                  throw new NullPointerException("ImageIO#read returned null");
               }

               db.minecraft.q(() -> {
                  try {
                     this.WC = aAn.d(this.name, var2);
                  } catch (Exception var6) {
                     this.WC = cuM;
                     LOGGER.error("Error while creating player pet skin texture {}", this.uuid, var6);
                  } finally {
                     this.cuO = false;
                  }
               });
            } catch (Exception var3) {
               db.minecraft.q(() -> {
                  this.cuO = false;
                  this.WC = cuM;
               });
               LOGGER.error("Error while fetching player pet skin {} {}", this.uuid, var1, var3);
            }
         });
      }

      return this.WC == cuM ? null : this.WC;
   }

   public void cleanup() {
      if (this.WC != null && this.WC != cuM) {
         db.minecraft.UM().r(this.WC);
      }
   }
}
