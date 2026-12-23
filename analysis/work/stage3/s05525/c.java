package net.badlion.clientcommon.mods.render.keystrokes.animations;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.avA;
import net.badlion.a.avB;
import net.badlion.a.avC;
import net.badlion.a.avD;
import net.badlion.a.avE;
import net.badlion.a.avF;
import net.badlion.a.avG;
import net.badlion.a.avH;
import net.badlion.a.avx;
import net.badlion.a.avy;
import net.badlion.clientcommon.util.co;

public enum c {
   FILL(LC.cW("Fill"), net.badlion.a.avv::new),
   SMOOTH_FILL(LC.cW("Smooth Fill"), avC::new),
   RIPPLE(LC.cW("Ripple"), avA::new),
   COLLAPSE(LC.cW("Collapse"), net.badlion.a.avq::new),
   ZIPPER(LC.cW("Zipper"), avH::new),
   TRIANGULATE(LC.cW("Triangulate"), avE::new),
   SPIRAL(LC.cW("Spiral"), avD::new),
   SAND(LC.cW("Sand"), avB::new),
   CIRCULAR_FILL(LC.cW("Circular Fill"), net.badlion.a.avp::new),
   MULTI_SQUARE_FILL(LC.cW("Multi Square Fill"), net.badlion.a.avz::new),
   HEAD_FILL(LC.cW("Head Fill"), net.badlion.a.avw::new),
   CROSS_COLLAPSE(LC.cW("Cross Collapse"), net.badlion.a.avr::new),
   CROSS_GROW(LC.cW("Cross Grow"), net.badlion.a.avs::new),
   HORIZONTAL_COLLAPSE(LC.cW("Horizontal Collapse"), avx::new),
   HORIZONTAL_GROW(LC.cW("Horizontal Grow"), avy::new),
   VERTICAL_COLLAPSE(LC.cW("Vertical Collapse"), avF::new),
   VERTICAL_GROW(LC.cW("Vertical Grow"), avG::new),
   DIAGONAL_COLLAPSE(LC.cW("Diagonal Collapse"), net.badlion.a.avt::new),
   DIAGONAL_GROW(LC.cW("Diagonal Grow"), net.badlion.a.avu::new);

   private final String name;
   private final co<e> factory;

   private c(String var3, co<e> var4) {
      this.name = var3;
      this.factory = var4;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public e create() {
      return this.factory.get();
   }
}
