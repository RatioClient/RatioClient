package net.badlion.a;
import mc.*;

public class JC {
   public static void b(zu<?> var0, float var1) {
      var0.Bc();
      if (var0 instanceof AY) {
         var0.bT("mod-option-colorpicker");
      } else if (var0 instanceof Dz) {
         var0.bT("mod-option-dropdown");
      } else if (var0 instanceof Dg) {
         var0.bT("mod-option-lite-dropdown");
      } else if (var0 instanceof Iw) {
         var0.bT("mod-option-slider");
      } else if (var0 instanceof Ir) {
         var0.bT("mod-option-lite-slider");
      } else if (var0 instanceof Aw) {
         var0.bT("mod-option-switch");
      } else if (var0 instanceof Au) {
         var0.bT("mod-option-lite-toggle");
      } else if (!(var0 instanceof Fe) && !(var0 instanceof Fh)) {
         if (var0 instanceof Ar) {
            var0.bT("mod-option-checkbox");
         } else if (var0 instanceof Ay) {
            var0.bT("mod-option-button");
         } else if (var0 instanceof Ab && var0.getChildren().get(0) instanceof EC) {
            var0.bT("input-container mod-option-input-container");
            var0.Bj().getChildren().get(0).bT("input-field");
         }
      } else if (db.eX()) {
         var0.bT("mod-option-lite-keybind");
      } else {
         var0.bT("mod-option-keybind");
      }
   }

   public static float a(float var0, zu<?> var1) {
      if (var1 instanceof AY || var1 instanceof Aw) {
         return var0 - 70.0F;
      } else if (var1 instanceof Dz) {
         return var0 - 170.0F;
      } else if (var1 instanceof Dg) {
         return var0 - 200.0F;
      } else if (var1 instanceof IB) {
         return var0 - 250.0F;
      } else if (var1 instanceof Iw) {
         return var0 - 20.0F;
      } else if (var1 instanceof Ir) {
         return var0 - 20.0F;
      } else if (var1 instanceof Au) {
         return var0 - 40.0F;
      } else if (var1 instanceof Fe || var1 instanceof Fh) {
         return var0 - 140.0F;
      } else if (var1 instanceof Ar) {
         return var0 - 40.0F;
      } else if (var1 instanceof Ay) {
         return var0 - 60.0F;
      } else {
         return var1 instanceof Ab ? var0 - 190.0F : var0 - 100.0F;
      }
   }
}
