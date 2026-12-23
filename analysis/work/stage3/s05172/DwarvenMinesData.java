package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;
import mc.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.ast;

@aBN
public class DwarvenMinesData {
   public static final List<ast> CRYSTAL_HOLLOW_GEMSTONES = Arrays.asList(
      ast.ROUGH_AMBER_GEM,
      ast.ROUGH_AMETHYST_GEM,
      ast.ROUGH_JADE_GEM,
      ast.ROUGH_JASPER_GEM,
      ast.ROUGH_AMETHYST_GEM,
      ast.ROUGH_RUBY_GEM,
      ast.ROUGH_SAPPHIRE_GEM,
      ast.ROUGH_TOPAZ_GEM
   );
   private int voltaDrops;
   private int sorrowDrops;
   private int plasmaDrops;
   private int ghostlyBoots;
   private int bagsOfCash;
   private final Map<ast, Integer> dropCount = new HashMap<>();
   private int glacitePowder;
   private int gemstonePowder;
   private int mithrilPowder;
   private boolean isTutorialCommisions = false;
   private Map<ast, DwarvenMinesData.State> automatonDrops = aOW();

   public int aOK() {
      return this.voltaDrops;
   }

   public void fK(int var1) {
      this.voltaDrops = var1;
   }

   public int aOL() {
      return this.sorrowDrops;
   }

   public void fL(int var1) {
      this.sorrowDrops = var1;
   }

   public int aOM() {
      return this.plasmaDrops;
   }

   public void fM(int var1) {
      this.plasmaDrops = var1;
   }

   public int aON() {
      return this.ghostlyBoots;
   }

   public void fN(int var1) {
      this.ghostlyBoots = var1;
   }

   public int aOO() {
      return this.bagsOfCash;
   }

   public void fO(int var1) {
      this.bagsOfCash = var1;
   }

   public void aOP() {
      this.voltaDrops = 0;
      this.sorrowDrops = 0;
      this.plasmaDrops = 0;
      this.ghostlyBoots = 0;
      this.bagsOfCash = 0;
   }

   public int a(ast var1) {
      Integer var2 = this.dropCount.get(var1);
      if (var2 == null) {
         this.dropCount.put(var1, var2 = 0);
      }

      return var2;
   }

   public void c(ast var1) {
      Integer var2 = this.dropCount.get(var1);
      if (var2 == null) {
         this.dropCount.put(var1, 1);
      } else {
         this.dropCount.put(var1, var2 + 1);
      }
   }

   public Map<ast, Integer> aOQ() {
      return this.dropCount;
   }

   public int aOR() {
      return this.glacitePowder;
   }

   public void fP(int var1) {
      this.glacitePowder = var1;
   }

   public int aOS() {
      return this.gemstonePowder;
   }

   public void fQ(int var1) {
      this.gemstonePowder = var1;
   }

   public int aOT() {
      return this.mithrilPowder;
   }

   public void fR(int var1) {
      this.mithrilPowder = var1;
   }

   public void aOU() {
      this.dropCount.clear();
      this.gemstonePowder = 0;
      this.mithrilPowder = 0;
   }

   public Map<ast, DwarvenMinesData.State> aOV() {
      return this.automatonDrops;
   }

   public void w(Map<ast, DwarvenMinesData.State> var1) {
      this.automatonDrops = var1;
   }

   public static Map<ast, DwarvenMinesData.State> aOW() {
      HashMap var0 = new HashMap();

      for (ast var4 : net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.a.bQW) {
         var0.put(var4, DwarvenMinesData.State.MISSING);
      }

      return var0;
   }

   public boolean aOX() {
      return this.isTutorialCommisions;
   }

   public void fE(boolean var1) {
      this.isTutorialCommisions = var1;
   }

   @aBP
   public static enum State {
      MISSING,
      COLLECTED,
      GIVEN;
   }
}
