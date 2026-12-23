package net.badlion.a;
import mc.*;

import java.util.Optional;
import java.util.function.Function;

public enum amx {
   PICKAXE(XW::akE, Ve::aah),
   AXE(XW::akF, Ve::aai),
   SHOVEL(XW::akG, Ve::aam);

   private final Function<XW, Boolean> isCorrectTool;
   private final Function<Ve, Boolean> isToolType;

   private amx(Function<XW, Boolean> var3, Function<Ve, Boolean> var4) {
      this.isCorrectTool = var3;
      this.isToolType = var4;
   }

   public static Optional<amx> of(Ve var0) {
      for (amx var4 : values()) {
         if (var4.isToolType.apply(var0)) {
            return Optional.of(var4);
         }
      }

      return Optional.empty();
   }

   public boolean isCorrectFor(XX var1) {
      return this.isCorrectTool.apply(var1.alW());
   }
}
