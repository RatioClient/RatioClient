package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum aJr {
   NORMAL(LC.cW("Normal"), gP.wZ, Arrays.asList(aJs.SURVIVAL, aJs.CREATIVE)),
   HARD(LC.cW("Hard"), gP.xa, Arrays.asList(aJs.SURVIVAL, aJs.CREATIVE, aJs.HARDCORE)),
   PEACEFUL(LC.cW("Peaceful"), gP.wX, Arrays.asList(aJs.SURVIVAL, aJs.CREATIVE)),
   EASY(LC.cW("Easy"), gP.wY, Arrays.asList(aJs.SURVIVAL, aJs.CREATIVE));

   private final String name;
   private final List<aJs> allowedFormats;
   private final gN iconLocation;

   private aJr(String var3, gN var4, List<aJs> var5) {
      this.name = var3;
      this.iconLocation = var4;
      this.allowedFormats = var5;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public static List<aJr> getAllowedDifficulties(aJs var0) {
      ArrayList var1 = new ArrayList();

      for (aJr var5 : values()) {
         if (var5.allowedFormats.contains(var0)) {
            var1.add(var5);
         }
      }

      return var1;
   }

   public gN getIconLocation() {
      return this.iconLocation;
   }
}
