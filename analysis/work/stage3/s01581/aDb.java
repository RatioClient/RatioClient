package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@aBN
public class aDb {
   private final int cosmeticId;
   private final aNH cosmeticType;
   private final int frames;
   private int msFrameDelay;
   private boolean customFrameDelay = false;
   private Map<Integer, Boolean> framesLoaded = new HashMap<>();
   private Map<Integer, WJ> frameResources = new HashMap<>();
   private boolean fullyLoaded = false;
   private boolean active = false;

   public aDb(int var1, aNH var2, int var3, int var4, boolean var5) {
      this.cosmeticId = var1;
      this.cosmeticType = var2;
      this.frames = var3;
      this.msFrameDelay = var4;
      this.customFrameDelay = var5;
      this.btL();
   }

   private void btL() {
      this.active = true;

      for (int var1 = 0; var1 < this.frames; var1++) {
         this.framesLoaded.put(var1, false);
         String var2 = this.cosmeticType.name().toLowerCase(Locale.ROOT);
         if (this.cosmeticType.equals(aNH.CAPE)) {
            var2 = "cloak";
         }

         if (this.cosmeticType.equals(aNH.EARS)
            || this.cosmeticType.equals(aNH.NOSE)
            || this.cosmeticType.equals(aNH.MOUTH)
            || this.cosmeticType.equals(aNH.EYES)
            || this.cosmeticType.equals(aNH.NECK)
            || this.cosmeticType.equals(aNH.BANDANA)) {
            var2 = "hat";
         }

         if (this.cosmeticType.equals(aNH.WINGS)) {
            var2 = "wing";
         }

         this.frameResources
            .put(var1, db.jd.dY("blc/textures/cosmetics/" + var2 + "/" + this.cosmeticId + "/" + var2 + "_" + this.cosmeticId + "-" + var1 + ".png"));
      }
   }

   public void boY() {
      this.active = false;

      for (int var1 = 0; var1 < this.frames; var1++) {
         this.framesLoaded.remove(var1);
         WJ var2 = this.frameResources.remove(var1);
         if (var2 != null) {
            db.minecraft.UM().r(var2);
            db.jl.d(var2);
         }
      }
   }

   public boolean btM() {
      if (!this.active) {
         this.btL();
      }

      boolean var1 = true;
      if (this.fullyLoaded) {
         return true;
      } else {
         for (int var2 = 0; var2 < this.frames; var2++) {
            boolean var3 = this.framesLoaded.get(var2);
            if (!var3) {
               if (db.jl.b(this.frameResources.get(var2))) {
                  this.framesLoaded.put(var2, true);
               } else {
                  var1 = false;
               }
            }
         }

         if (var1) {
            this.fullyLoaded = true;
            this.frameResources.clear();
            this.framesLoaded.clear();
         }

         return this.fullyLoaded;
      }
   }

   public boolean btN() {
      return this.customFrameDelay;
   }

   public int btO() {
      return this.frames;
   }

   public int btP() {
      return this.msFrameDelay;
   }
}
