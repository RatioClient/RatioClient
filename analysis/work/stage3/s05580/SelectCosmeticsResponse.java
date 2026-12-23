package net.badlion.clientcommon.type.cosmetics.response;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aNH;

@aBP
@aBN
public class SelectCosmeticsResponse {
   private final boolean success;
   private final String errorMessage;
   private final aNH cosmeticType;
   private final int cosmeticId;

   public SelectCosmeticsResponse(boolean var1, String var2, aNH var3, int var4) {
      this.success = var1;
      this.errorMessage = var2;
      this.cosmeticType = var3;
      this.cosmeticId = var4;
   }

   public boolean success() {
      return this.success;
   }

   public String errorMessage() {
      return this.errorMessage;
   }

   public String userFacingError() {
      String var1 = this.errorMessage;
      switch (var1) {
         case "NO_USER_COSMETICS":
            return LC.b("Failed to retrieve your Cosmetics");
         case "ALREADY_SELECTED":
            return LC.b("A cloak has already been selected for this month");
         case "INVALID_COSMETIC_TYPE":
            return LC.b("Tried to select anything other than a cloak (type CAPE)");
         case "NOT_ROTATION_COSMETIC":
            return LC.b("Tried to select a cosmetic which is not a part of the rotation cosmetics");
         case "LOCKED_CLOAK_MISSING":
            return LC.b("The cosmetic selected does not exist in their cached cosmetics");
         case "FAILED_SELECT_CLOAK":
            return LC.b("Failed to select the cloak, database error");
         case "FAILED_INVALIDATE_CACHE":
            return LC.b("Failed to invalidate the user's cosmetic cache");
         default:
            return LC.b("Unknown error");
      }
   }

   public aNH cosmeticType() {
      return this.cosmeticType;
   }

   public int cosmeticId() {
      return this.cosmeticId;
   }
}
