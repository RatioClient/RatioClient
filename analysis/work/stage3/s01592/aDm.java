package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import org.apache.commons.lang3.EnumUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

@aBN
public class aDm {
   private static final Logger LOGGER = LogManager.getLogger(aDm.class);
   private boolean animationEnabled;
   private long animationDelay;
   private aDm.b side;
   private aDm.a pose;
   private String petName;
   private aDn petSkin = null;
   private float nameTagScale;
   private float offsetX;
   private float offsetY;
   private float offsetZ;
   private transient long animationWaitTime;
   private transient Xl componentName;
   private transient boolean skinLoading = false;
   private transient Map<String, aDL.b> emoteNameToAnimation;

   public aDm() {
      this(true, 0L, aDm.b.RIGHT, aDm.a.SHOULDER, "", 1.0F, 0.0F, 0.0F, 0.0F);
   }

   public aDm(boolean var1, long var2, aDm.b var4, aDm.a var5, String var6, float var7, float var8, float var9, float var10) {
      this.animationEnabled = var1;
      this.animationDelay = var2;
      this.side = var4;
      this.pose = var5;
      this.petName = var6;
      this.nameTagScale = var7;
      this.offsetX = var8;
      this.offsetY = var9;
      this.offsetZ = var10;
   }

   public void a(UUID var1, String var2, Runnable var3, net.badlion.clientcommon.util.ac<String> var4) {
      if (!this.skinLoading) {
         this.skinLoading = true;
         db.jp
            .l(
               () -> {
                  try {
                     aAo var5 = db.getInstance().fb();
                     String var6 = var1 != null ? var1.toString() : var5.ls(var2);
                     aAn var7 = var5.lr(var6);
                     db.minecraft
                        .q(
                           () -> {
                              this.skinLoading = false;
                              if (var7 != null) {
                                 UUID var6x = var1 == null
                                    ? new UUID(new BigInteger(var6.substring(0, 16), 16).longValue(), new BigInteger(var6.substring(16), 16).longValue())
                                    : var1;
                                 this.a(new aDn(var6x, var7.getName(), var7.bpa(), var7.bpc(), var7.blv()));
                                 Ly.n(var3);
                              } else {
                                 Ly.a(var4, "Unable to fetch skin data, check logs for more info");
                              }
                           }
                        );
                  } catch (Exception var8) {
                     LOGGER.error(var8);
                     db.minecraft.q(() -> {
                        this.skinLoading = false;
                        Ly.a(var4, var8.getMessage());
                     });
                  }
               }
            );
      }
   }

   public boolean but() {
      return this.skinLoading;
   }

   public void a(aNP var1) {
      if (this.emoteNameToAnimation == null) {
         List var2 = var1.bId();
         if (var2 != null && !var2.isEmpty()) {
            this.emoteNameToAnimation = var2.stream().collect(Collectors.toMap(aNS::getDisplayName, var0 -> new aDL.b(var0.bHI() + ".md5anim")));
         } else {
            this.emoteNameToAnimation = Collections.emptyMap();
         }
      }
   }

   public boolean buu() {
      return this.animationEnabled;
   }

   public void hk(boolean var1) {
      this.animationEnabled = var1;
   }

   public long buv() {
      return this.animationDelay;
   }

   public void aw(long var1) {
      this.animationDelay = var1;
   }

   public aDm.b buw() {
      return this.side;
   }

   public void a(aDm.b var1) {
      this.side = var1;
   }

   public aDm.a bux() {
      return this.pose;
   }

   public void a(aDm.a var1) {
      this.pose = var1;
   }

   public String buy() {
      return this.petName;
   }

   public void lA(String var1) {
      this.petName = var1;
      this.componentName = null;
   }

   @Nullable
   public aDn buz() {
      return this.petSkin;
   }

   public void a(@Nullable aDn var1) {
      if (this.petSkin != null) {
         this.petSkin.cleanup();
      }

      this.petSkin = var1;
   }

   public float buA() {
      return this.nameTagScale;
   }

   public void dM(float var1) {
      this.nameTagScale = var1;
   }

   public float bpo() {
      return this.offsetX;
   }

   public void dN(float var1) {
      this.offsetX = var1;
   }

   public float bpp() {
      return this.offsetY;
   }

   public void dO(float var1) {
      this.offsetY = var1;
   }

   public float bpq() {
      return this.offsetZ;
   }

   public void dP(float var1) {
      this.offsetZ = var1;
   }

   public void ax(long var1) {
      this.animationWaitTime = var1;
   }

   public long buB() {
      return this.animationWaitTime;
   }

   public Xl buC() {
      Xl var1 = this.componentName;
      return var1 == null ? (this.componentName = WY.getComponentWithFormattingCodesFromAmpersand(this.petName)) : var1;
   }

   public aDL.b lB(String var1) {
      return this.emoteNameToAnimation.get(var1);
   }

   public static enum a {
      SHOULDER(true, LC.cW("Shoulder")),
      AIR(true, LC.cW("Floating")),
      HEAD(false, LC.cW("Head"));

      private final boolean sideChangeable;
      private final String translationKey;

      private a(boolean var3, String var4) {
         this.sideChangeable = var3;
         this.translationKey = var4;
      }

      public boolean isSideChangeable() {
         return this.sideChangeable;
      }

      public String displayName() {
         return LC.translate(this.translationKey);
      }

      public static aDm.a fromDisplayName(String var0, aDm.a var1) {
         return Arrays.stream(values()).filter(var1x -> var1x.displayName().equals(var0)).findFirst().orElse(var1);
      }

      public static aDm.a fromGlobalData(JsonObject var0) {
         if (var0 == null) {
            return SHOULDER;
         } else {
            JsonElement var1 = var0.get("pose");
            if (var1 == null) {
               return SHOULDER;
            } else {
               String var2 = var1.getAsString();
               return safeValueOf(var2);
            }
         }
      }

      public static aDm.a safeValueOf(String var0) {
         aDm.a var1 = (aDm.a)EnumUtils.getEnum(aDm.a.class, var0);
         return var1 == null ? SHOULDER : var1;
      }
   }

   public static enum b {
      LEFT(LC.cW("Left")),
      RIGHT(LC.cW("Right"));

      private final String translationKey;

      private b(String var3) {
         this.translationKey = var3;
      }

      public String displayName() {
         return LC.translate(this.translationKey);
      }

      public static aDm.b fromDisplayName(String var0, aDm.b var1) {
         return Arrays.stream(values()).filter(var1x -> var1x.displayName().equals(var0)).findFirst().orElse(var1);
      }

      public static aDm.b fromGlobalData(JsonObject var0) {
         if (var0 == null) {
            return RIGHT;
         } else {
            JsonElement var1 = var0.get("side");
            if (var1 == null) {
               return RIGHT;
            } else {
               String var2 = var1.getAsString();
               return safeValueOf(var2);
            }
         }
      }

      public static aDm.b safeValueOf(String var0) {
         aDm.b var1 = (aDm.b)EnumUtils.getEnum(aDm.b.class, var0);
         return var1 == null ? RIGHT : var1;
      }
   }
}
