package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

@aBN
public class afl {
   private final MutableBoolean enabled = new MutableBoolean(true);
   private final MutableBoolean customDefaultColor = new MutableBoolean(false);
   private final MutableBoolean customMaxColor = new MutableBoolean(false);
   private final MutableBoolean customHypermaxColor = new MutableBoolean(false);
   private final aCN defaultColor;
   private final aCN maxColor;
   private final aCN hyperMaxColor;
   private final MutableInt maxLevel;
   private final MutableInt hypermaxlevel;
   private final MutableBoolean makeHypermaxBold = new MutableBoolean(true);
   private asu enchant;
   private String customEnchantName = "";

   public afl(asu var1) {
      this.enchant = var1;
      this.maxLevel = new MutableInt(var1.getMaxLevel());
      this.hypermaxlevel = new MutableInt(var1.getHypermaxLevel());
      ais var2 = aiP.getSkyblockAddons();
      this.defaultColor = var2.globalColor.brk();
      this.maxColor = var2.globalMaxColor.brk();
      this.hyperMaxColor = var2.globalHyperMaxColor.brk();
   }

   public String getName() {
      return this.enchant != asu.CUSTOM ? this.enchant.getDisplayName() : this.customEnchantName;
   }

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   public aCN axa() {
      return this.defaultColor;
   }

   public aCN axb() {
      return this.maxColor;
   }

   public aCN axc() {
      return this.hyperMaxColor;
   }

   public MutableBoolean axd() {
      return this.customDefaultColor;
   }

   public MutableBoolean axe() {
      return this.customMaxColor;
   }

   public MutableBoolean axf() {
      return this.customHypermaxColor;
   }

   public MutableInt axg() {
      return this.maxLevel;
   }

   public MutableInt axh() {
      return this.hypermaxlevel;
   }

   public MutableBoolean axi() {
      return this.makeHypermaxBold;
   }

   public asu awZ() {
      return this.enchant;
   }

   public void a(asu var1) {
      this.enchant = var1;
   }

   public String axj() {
      return this.customEnchantName;
   }

   public void fN(String var1) {
      this.customEnchantName = var1;
   }
}
