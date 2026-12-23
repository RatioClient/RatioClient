package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;

public class aEh {
   private HashMap<UUID, aEh.a> cxo = new HashMap<>();
   private HashSet<UUID> cxp = new HashSet<>();
   public static aEh cxq = new aEh();

   public double a(aCU var1, String var2, aCZ var3) {
      double var4 = 0.0;
      int var6 = var1.bru();
      if (var1.brv() == aNH.BACK) {
         db.iW.z(0.0, -0.33, var3.bsZ() ? -0.22 : -0.16);
         return 0.0625;
      } else {
         if (var1.brv() == aNH.EYES || var1.brv() == aNH.MASK || var1.brv() == aNH.NOSE) {
            JsonObject var7 = var1.bry();
            if (var7 != null && var7.has("location")) {
               db.iW.z(0.0, var7.get("location").getAsDouble() * 0.08, 0.0);
            }
         }

         if (var1.brv() == aNH.BANDANA) {
            JsonObject var13 = var1.bry();
            if (var13 != null && var13.has("location")) {
               db.iW.z(0.0, var13.get("location").getAsDouble() * 0.06, 0.0);
            }
         }

         if (var3.bsZ() && var1.brv() == aNH.NECK) {
            db.iW.s(0.0F, 0.065F, 0.065F);
         }

         boolean var14 = var2.equals("facemask");
         if (var3.bta() && !var14) {
            if (var1.brv() == aNH.HAT) {
               switch (var6) {
                  case 1:
                  case 14:
                     db.iW.s(0.0F, 0.16F, 0.03F);
                     break;
                  case 2:
                  case 13:
                     db.iW.s(0.0F, 0.15F, 0.0F);
                     break;
                  case 3:
                     db.iW.s(0.0F, 0.15F, 0.0F);
                     break;
                  case 9:
                  case 12:
                  case 25:
                  case 85:
                  case 86:
                     db.iW.s(0.0F, 0.09F, 0.0F);
                     break;
                  case 24:
                     db.iW.s(0.0F, 0.05F, 0.0F);
                     break;
                  case 51:
                     var4 = 0.012;
                     break;
                  case 115:
                     var4 = 0.018;
                     db.iW.s(0.0F, -0.5F, 0.0F);
                     break;
                  case 116:
                     var4 = 0.014;
                     db.iW.s(0.0F, -0.4F, 0.0F);
                     break;
                  case 119:
                  case 121:
                  case 122:
                  case 144:
                     db.iW.s(0.0F, 0.065F, 0.0F);
               }
            }

            switch (var2) {
               case "cowboy":
                  db.iW.s(0.0F, 0.18F, 0.0F);
                  break;
               case "dogears":
               case "catears":
               case "spring_hat":
                  db.iW.s(0.0F, 0.065F, 0.0F);
                  break;
               case "santa_hat_v3":
                  db.iW.s(0.0F, 0.1F, 0.0F);
                  break;
               case "mistletoe_hat":
                  db.iW.s(0.0F, 0.13F, 0.0F);
                  break;
               case "panda":
               case "bee":
               case "fox":
               case "turkey":
               case "firefighter":
               case "koala":
               case "dragon":
               case "piglin":
               case "ghast":
               case "zombiepiglin":
               case "beaver":
               case "ocelothat":
               case "wolfhat":
               case "starcrown":
               case "frankenstein_bolt":
               case "chicken_hat":
               case "oktoberfest":
               case "leaf_crown":
               case "penguin_hat":
               case "polar_hat":
               case "ice_crown_v2":
               case "frosted_crown":
               case "nutcracker_hat":
               case "christmas_tree_hat":
               case "elf_v2_hat":
               case "heart_crown":
               case "walli_hat":
               case "spring_flower_crown":
               case "frog_hat":
               case "dino_hat":
               case "deer_hat":
               case "bear_hat":
               case "redpanda_hat":
               case "unicorn_hat":
               case "turtle_hat":
               case "samurai_hat":
               case "birthday_hat":
               case "square_mask":
               case "pumpkin_hat":
               case "clown_mask":
                  var4 = 0.018;
                  db.iW.s(0.0F, -0.1F, 0.0F);
                  break;
               case "maleficient_hat":
                  var4 = 0.018;
                  break;
               case "flowers":
                  var4 = 0.0025;
                  db.iW.s(0.0F, -0.2F, 0.0F);
                  break;
               case "flowersnew":
                  var4 = 0.015;
            }

            switch (var1.brv()) {
               case BANDANA:
                  var4 = 0.012;
                  break;
               case EYES:
                  var4 = 0.0015;
                  db.iW.s(0.0F, 0.0F, 0.02F);
            }
         } else {
            aEh.a var8 = this.cxo.get(var3.bsV());
            if (var8 == null) {
               this.k(var3.bsV(), var3.bsW());
               return var4;
            }

            if (!var8.bvz()) {
               return var4;
            }

            int var9 = var8.cxu;
            int var10 = var8.cxv;
            if (var1.brv() == aNH.HAT) {
               switch (var6) {
                  case 1:
                  case 14:
                     if (var9 > 6) {
                        db.iW.s(0.0F, 0.03F, 0.04F);
                     }
                     break;
                  case 2:
                  case 13:
                     if (var9 > 6) {
                        db.iW.s(0.0F, 0.1F, 0.0F);
                     }
                     break;
                  case 3:
                     db.iW.s(0.0F, 0.01F * var9, 0.0F);
                     break;
                  case 5:
                     db.iW.s(0.0F, 0.0F, 0.03F);
                     break;
                  case 64:
                     if (var9 > 0) {
                        var4 = 0.0015;
                        db.iW.s(0.0F, 0.0F, 0.02F);
                     }
                     break;
                  case 68:
                     if (var9 > 6) {
                        db.iW.s(0.0F, 0.08F, 0.0F);
                     }
                     break;
                  case 115:
                     if (var9 > 5) {
                        var4 = 0.008;
                        db.iW.s(0.0F, -0.15F, 0.0F);
                     }
                     break;
                  case 116:
                     var4 = 0.008;
                     db.iW.s(0.0F, -0.24F, 0.0F);
                     break;
                  case 119:
                  case 121:
                  case 122:
                     db.iW.s(0.0F, 0.04F, 0.0F);
               }
            }

            switch (var2) {
               case "facemask":
                  if (var10 < 5) {
                     db.iW.s(0.0F, 0.0F, 0.03F);
                  }
                  break;
               case "dognose":
                  if (var10 < 5) {
                     var4 = 0.002;
                  }
                  break;
               case "dogears":
               case "spring_hat":
                  if (var9 > 7) {
                     db.iW.s(0.0F, 0.04F, 0.0F);
                  }
                  break;
               case "catears":
                  if (var9 > 7) {
                     var4 = 0.004;
                  }
                  break;
               case "santa_hat_v3":
               case "mistletoe_hat":
                  db.iW.s(0.0F, 0.07F, 0.0F);
                  break;
               case "panda":
               case "bee":
               case "fox":
               case "turkey":
               case "firefighter":
               case "koala":
               case "dragon":
               case "piglin":
               case "ghast":
               case "zombiepiglin":
               case "beaver":
               case "ocelothat":
               case "wolfhat":
               case "starcrown":
               case "maleficient_hat":
               case "chicken_hat":
               case "penguin_hat":
               case "polar_hat":
               case "ice_crown_v2":
               case "frosted_crown":
               case "christmas_tree_hat":
               case "elf_v2_hat":
               case "heart_crown":
               case "walli_hat":
               case "spring_flower_crown":
               case "cow_hat":
               case "frog_hat":
               case "dino_hat":
               case "deer_hat":
               case "redpanda_hat":
               case "unicorn_hat":
               case "turtle_hat":
               case "samurai_hat":
               case "birthday_hat":
               case "square_mask":
               case "pumpkin_hat":
               case "clown_mask":
                  if (var9 > 5) {
                     var4 = 0.008;
                     db.iW.s(0.0F, -0.05F, 0.0F);
                  }
                  break;
               case "frankenstein_bolt":
                  if (var9 > 5) {
                     var4 = 0.012;
                     db.iW.s(0.0F, -0.05F, 0.0F);
                  }
                  break;
               case "flowers":
                  if (var9 > 4) {
                     var4 = 8.0E-4;
                     db.iW.s(0.0F, -0.05F, 0.0F);
                  }
                  break;
               case "flowersnew":
                  if (var9 > 4) {
                     var4 = 0.006;
                     db.iW.s(0.0F, -0.05F, 0.0F);
                  }
                  break;
               case "bear_hat":
                  if (var9 > 5) {
                     var4 = 0.015;
                     db.iW.s(0.0F, -0.05F, 0.0F);
                  }
            }

            switch (var1.brv()) {
               case BANDANA:
                  if (var9 > 4) {
                     var4 = 0.001;
                  }
                  break;
               case EYES:
                  if (var9 > 4 && var1.bru() != 64 && !var14) {
                     var4 = 8.0E-4;
                  }
            }
         }

         return var4;
      }
   }

   private void k(UUID var1, String var2) {
      if (!this.cxp.contains(var1)) {
         this.cxp.add(var1);
         db.jp.l(new aEi(this, var2, var1));
      }
   }

   private int q(BufferedImage var1) {
      int var2 = 8;

      for (int var3 = 8; var2 < 16; var3--) {
         for (int var4 = 32; var4 < 64; var4++) {
            int var5 = var1.getRGB(var4, var2);
            if (var5 >> 24 != 0) {
               return var3;
            }
         }

         var2++;
      }

      return 0;
   }

   private int r(BufferedImage var1) {
      int var2 = 15;

      for (int var3 = 0; var2 >= 8; var3++) {
         for (int var4 = 32; var4 < 64; var4++) {
            int var5 = var1.getRGB(var4, var2);
            if (var5 >> 24 != 0) {
               return var3;
            }
         }

         var2--;
      }

      return 0;
   }

   public static class a {
      int cxu = 0;
      int cxv = 0;

      boolean bvz() {
         return this.cxu != 0 || this.cxv != 0;
      }
   }
}
