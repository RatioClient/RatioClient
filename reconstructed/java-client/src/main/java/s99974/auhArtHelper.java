package net.badlion.a;

// Static-method bridge for the mc.auh$a (EnumArt) constant c: aQ imports the
// nested-class type name 'a', but aQ extends mc.bew, whose public final field
// 'a' (mc.bcy) is inherited — and inherited fields beat imports in expression
// position, so the bare qualifier 'a' never reaches the enum class here.
import mc.auh.a;

final class auhArtHelper {
   private auhArtHelper() {
   }

   static a c() {
      return a.c;
   }
}
