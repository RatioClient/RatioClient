package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wo;
import net.badlion.a.Xl;
import net.badlion.a.aCN;
import net.badlion.a.aIR;
import net.badlion.a.aKy;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.amQ;
import net.badlion.a.anK;
import net.badlion.a.anO;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eS;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fd;
import net.badlion.a.oG;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class M extends ait {
   private static final List<String> bHX = Arrays.asList("Tiger", "Bal", "Lion", "Ghoul", "Hound", "Megalodon", "Pigman", "Ocelot", "Blaze", "Ender Dragon");
   private static final Pattern bHY = Pattern.compile("§7Ferocity:( )?§a(\\+)?(?<ferocityNum>[0-9.]+)(:? §8\\([+-][0-9.]+\\))?");
   private static final Pattern bHZ = Pattern.compile("(§3⁍ )?(§7Gain )?§c\\+(?<ferocityNum>[0-9.]+%?)(( \\?)|⫽) Ferocity( §7against)?( Endermen)?(§7.)?");
   private static final Pattern bIa = Pattern.compile("(§3⁍ )?((§7)?Gain )?(§(c|a))?(?<ferocityNum>[0-9.]+%?) (§7)?on ALL stats([a-zA-Z ])*");
   private static final Pattern bIb = Pattern.compile("[a-zA-Z ]*(?<ferocityNum>[0-9]*)%[a-zA-Z. ]*");
   private static final Pattern bIc = Pattern.compile("(§7)?Increases most stats by (§a)?(?<ferocityNum>[0-9]*)%");
   private static final Logger LOGGER = LogManager.getLogger(oG.class);
   private static boolean bId = false;
   private static boolean bIe = false;
   private static boolean bIf = false;
   private static aIR.l bIg;
   private static aIR.l bIh;
   private final transient MutableInt[] bFY = new MutableInt[4];
   private final transient Map<M.b, Float> bIi = new HashMap<>();
   private final transient Map<M.b, Float> bIj = new HashMap<>();
   private transient float bIk = 0.0F;
   private transient float bIl = 0.0F;
   private transient boolean bIm = false;
   private transient boolean bIn = false;
   private transient float bIo = 0.0F;
   private transient int adj = 0;
   private transient Vg bIp;

   public M() {
      super("Ferocity Indicator", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 175.0F, 18.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bFY.length; var1++) {
         this.bFY[var1] = new MutableInt(-1);
      }
   }

   public void uX() {
      ais.bhb.a(var1 -> {
         if (var1 != null && var1.containsKey(amQ.PETS)) {
            this.aUc();
         }
      }, amQ.PETS, amQ.THAUMATURGY);
      ais.bgW.a("ferocity-inidcator-load", var1 -> var1.allProfiles.forEach(var1x -> {
         if (var1x.selected) {
            aKy var2 = new aKy(var1x.thePlayer).mN("inventory");
            aKy var3 = var2.mN("equipment_contents").mN("data");
            aKy var4 = var2.mN("talisman_bag").mN("data");
            Optional var5 = var4.bEv();
            boolean var6 = var5.isPresent();
            if (var6) {
               aIR.l var7 = new aIR.l();
               var7.data = (String)var5.get();
               bIg = var7;
            }

            Optional var10 = var3.bEv();
            boolean var8 = var10.isPresent();
            if (var8) {
               aIR.l var9 = new aIR.l();
               var9.data = (String)var10.get();
               bIh = var9;
            }

            this.aUd();
            this.bIi.put(M.b.ACCESSORY, this.aTX());
            this.bIi.put(M.b.EQUIPMENT, this.W(null));
            this.bIn = true;
            bIf = true;
         }
      }));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLOSE_CONTAINER);
   }

   @Override
   public void onEvent(Event var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (var1 instanceof eS) {
         UP var3 = db.minecraft.UP();
         if (((eS)var1).kI() == 1 && db.minecraft.US() == null && var3 != null && !var3.YD().isEmpty()) {
            this.bIn = true;
         }
      }

      if (var1 instanceof net.badlion.a.fb) {
         this.bIn = true;
         bId = false;
      }

      if (var1 instanceof fd) {
         if (db.minecraft.US().afJ().isInventoryType()) {
            this.bIn = true;
         } else if (db.minecraft.US().afN()) {
            Va var16 = db.minecraft.UP().Zb();
            if (var16 instanceof UZ) {
               UZ var4 = (UZ)var16;
               String var5 = WY.getTextWithoutFormattingCodes(var4.ZQ());
               if (var5 == null) {
                  return;
               }

               if (var5.equals("Your Equipment and Stats") || var5.contains("Wardrobe")) {
                  this.bIn = true;
                  bId = true;
               }
            }
         }
      }

      if (var1 instanceof fC) {
         boolean var17 = false;
         boolean var19 = db.getInstance().fD().isOpen();
         boolean var20 = var2.enableFerocityDecimal.isTrue();
         boolean var6 = var2.fancyFont.isTrue();
         float var7 = var20 ? 235.5F : 230.0F;
         float var8 = 0.0F;
         this.aDY();
         net.badlion.clientcommon.util.aF.glScaled(0.8, 0.8, 1.0);
         int var9 = 0;
         if (!var19) {
            var7 = this.aTZ() + (this.bIm ? this.bIk : 0.0F);
            var8 = this.bIo + (this.bIm ? this.bIl : 0.0F);
            var7 += var7 * (this.aTY() / 100.0F);
            var8 += var8 * (this.aTY() / 100.0F);
            if (var2.enableFerocityEnderman.isTrue() && var8 > 0.0F) {
               var17 = true;
               var9 += 10;
               var7 -= var8;
               Object var10 = var20 ? String.format("%.2f", var8) : String.valueOf((int)var8);
               this.a(this.bFY[0], 0.0F, var9, var10 + WY.RED + LC.b(" ⫽ Endermen"), var6, true, aCN.afV);
            }

            if (var2.enableFerocityDamageBoost.isTrue()) {
               var9 += 10;
               int var27 = (int)(var7 / 100.0F);
               float var11 = var7 % 100.0F;
               if (var11 == 0.0F) {
                  var27--;
                  var11 = 100.0F;
               }

               String var12 = var20 ? String.format("%.2f", var11) : String.valueOf((int)var11);
               this.a(this.bFY[1], 0.0F, var9, var12 + LC.b("% to do ") + WY.RED + (var27 + 2) + LC.b(" hits"), var6, true, aCN.afV);
               if (var17) {
                  int var13 = (int)(var8 / 100.0F) + var27;
                  float var14 = var8 % 100.0F;
                  if (var13 == 0) {
                     var13--;
                     var14 = 100.0F;
                  }

                  var9 += 10;
                  String var15 = var20 ? String.format("%.2f", var14) : String.valueOf((int)var14);
                  this.a(this.bFY[2], 0.0F, var9, var15 + LC.b("% to do ") + WY.RED + (var13 + 2) + LC.b(" hits on Endermen"), var6, true, aCN.afV);
               }
            }
         }

         Object var28 = var20 ? String.format("%.2f", var7) : String.valueOf((int)var7);
         this.a(this.bFY[3], 0.0F, 0.0F, var28 + WY.RED + " ⫽ Ferocity", var6, true, aCN.afV);
         this.aDZ();
      }

      if (var1 instanceof fT) {
         long var18 = ais.bho.gF("SOUL_CRY");
         this.bIm = var18 > 0L;
         if (bId) {
            Va var21 = db.minecraft.UP().Zb();
            this.bIi.put(M.b.EQUIPMENT, this.W(var21.cJ(10)) + this.W(var21.cJ(19)) + this.W(var21.cJ(27)) + this.W(var21.cJ(36)));
         }

         if (!bIe) {
            bIe = true;
            this.uX();
         }

         if (++this.adj > 50) {
            this.adj = 0;
            this.aTV();
            this.aUd();
            if (this.bIn) {
               this.bIo = 0.0F;
               this.bIn = false;
               this.aTU();
            }

            this.bIi.put(M.b.POTION, this.aUa());
         }
      }
   }

   private VO V(Vg var1) {
      if (var1.aaM()) {
         VN var2 = var1.aaN();
         if (var2 != null && var2.ej("display") && var2.en("display").ej("Lore")) {
            return var2.en("display").n("Lore", 8);
         }
      }

      return null;
   }

   private VO q(VN var1) {
      if (var1.ej("tag") && var1.en("tag").ej("display")) {
         VN var2 = var1.en("tag").en("display");
         if (var2.ej("Lore")) {
            return var2.n("Lore", 8);
         }
      }

      return null;
   }

   private VO a(VO var1) {
      int var2 = 0;

      for (int var3 = var1.adA(); var2 < var3; var2++) {
         VN var4 = var1.cY(var2);
         if (var4.ej("tag") && var4.en("tag").ej("display")) {
            VN var5 = var4.en("tag").en("display");
            if (var5.ej("Lore")) {
               return var5.n("Lore", 8);
            }
         }
      }

      return null;
   }

   private float a(VO var1, M.b var2) {
      if (var1 == null) {
         return 0.0F;
      } else {
         boolean var4 = false;

         for (int var5 = 0; var5 < var1.adA(); var5++) {
            String var6 = var1.cZ(var5);
            if (bIf && db.getInstance().fr().is1_14AndUp()) {
               var6 = db.jd.dW(var6).ajq().replace("§r", "");
            }

            if (var6.contains("Requires")) {
               return 0.0F;
            }

            Matcher var3;
            if ((var3 = bHY.matcher(var6)).matches() || (var3 = bHZ.matcher(var6)).matches()) {
               String var7 = var3.group("ferocityNum");
               if (var7.contains("%")) {
                  this.bIj.put(var2, Float.parseFloat(var7.replace("%", "")));
               } else {
                  float var8 = Float.parseFloat(var3.group("ferocityNum"));
                  if (!var4) {
                     if (var6.contains("against")) {
                        this.bIo = var8;
                     }

                     return Float.parseFloat(var3.group("ferocityNum"));
                  }

                  var4 = false;
                  if (var6.contains("against")) {
                     this.bIl = var8;
                  }

                  this.bIk = var8;
               }
            }

            if (var6.contains("Ability:")) {
               var4 = true;
            }
         }

         return 0.0F;
      }
   }

   private void aTT() {
      anO var1 = ais.bhJ.aQf().orElse(null);
      if (var1 == null) {
         this.bIi.put(M.b.PET, 0.0F);
      } else {
         for (aIR.u var3 : anK.bBQ.pets) {
            if (var3.name.contains(var1.getDisplayName()) && var1.aQx().getLevel() >= var3.level && var3.rarity == var1.aQy().ordinal()) {
               this.bIi.put(M.b.PET, this.b(var3));
               break;
            }
         }
      }
   }

   private void aTU() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         this.bIi.put(M.b.ARMOR, 0.0F);
         float var2 = 0.0F;
         int var3 = 0;
         int var4 = 0;

         for (Vg var7 : var1.YF().abk()) {
            if (var7.aaG()) {
               String var8 = var7.getDisplayName();
               if (var8.contains("Werewolf")) {
                  var2 += this.a(this.V(var7), M.b.ARMOR);
               } else if (var8.contains("Final Destination")) {
                  var4++;
               } else if (var8.contains("Superior Dragon")) {
                  var3++;
               }
            }
         }

         if (var3 == 4) {
            this.bIj.put(M.b.ARMOR, 5.0F);
         } else {
            if (var4 == 4) {
               this.bIo += 200.0F;
               var2 += 200.0F;
            }

            this.bIi.put(M.b.ARMOR, var2);
         }
      }
   }

   private void aTV() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         Vg var2 = var1.YE();
         if (!var2.isEmpty()) {
            if (var2.equals(this.bIp)) {
               return;
            }

            if (var2.aaG() && var2.getDisplayName().contains("Daedalus Axe")) {
               Float var3 = this.bIi.get(M.b.PET);
               if (var3 != null) {
                  this.bIi.put(M.b.WEAPON, var3);
               }
            } else {
               this.bIk = 0.0F;
               this.bIl = 0.0F;
               this.bIi.put(M.b.WEAPON, this.a(this.V(var2), M.b.WEAPON));
            }
         } else {
            this.bIi.put(M.b.WEAPON, 0.0F);
         }

         this.bIp = var2;
      }
   }

   private float b(aIR.u var1) {
      float var2 = 0.0F;
      boolean var3 = false;
      if (bHX.contains(WY.getTextWithoutFormattingCodes(var1.name.replace(" ?", "")))) {
         asw var4 = asw.getCurrentLocation();
         String[] var5 = var1.lore.split("\n");
         boolean var6 = false;

         for (String var10 : var5) {
            if (var10.contains("Held Item")) {
               if (var10.contains("Minos Relic")) {
                  var3 = true;
               } else if (var10.contains("Reaper Gem")) {
                  var2 += 8.0F;
               }
            } else if (var6) {
               var6 = false;
               Matcher var11;
               if ((var11 = bIb.matcher(var10)).matches()) {
                  String var12 = var11.group("ferocityNum");
                  this.bIj.put(M.b.PET, Float.parseFloat(var12));
               }
            } else if (var10.contains("Increases most stats by")) {
               Matcher var13;
               if ((var13 = bIc.matcher(var10)).matches()) {
                  if (!var1.name.contains("Blaze") || var4 == asw.CRIMSON_ISLE) {
                     String var17 = var13.group("ferocityNum");
                     this.bIj.put(M.b.PET, Float.parseFloat(var17));
                  }
               } else {
                  var6 = true;
               }
            } else {
               Matcher var14;
               if ((var14 = bIa.matcher(var10)).matches()) {
                  if (!var1.name.contains("Bal") || var4 == asw.MAGMA_FIELDS) {
                     String var18 = var14.group("ferocityNum");
                     this.bIj.put(M.b.PET, Float.parseFloat(var18.replace("%", "")));
                  }
               } else if ((var14 = bHY.matcher(var10)).matches()) {
                  String var19 = var14.group("ferocityNum");
                  var2 += Float.parseFloat(var19);
               } else if ((var14 = bHZ.matcher(var10)).matches()) {
                  String var20 = var14.group("ferocityNum");
                  if (var20.contains("%")) {
                     this.bIj.put(M.b.PET, Float.parseFloat(var20.replace("%", "")));
                  } else {
                     if (var10.contains("against")) {
                        this.bIo = var2;
                     }

                     var2 += Float.parseFloat(var20);
                  }
               }
            }
         }
      }

      if (var3) {
         var2 = (float)(var2 * 1.33);
      }

      return var2;
   }

   private float aTW() {
      float var1 = 0.0F;
      if (anK.bBQ.pets.isEmpty()) {
         return var1;
      } else {
         for (aIR.u var3 : anK.bBQ.pets) {
            if (var3.active) {
               var1 = this.b(var3);
               break;
            }
         }

         return var1;
      }
   }

   private float aTX() {
      float var1 = 0.0F;
      if (bIg == null) {
         return var1;
      } else {
         aIR.l var2 = bIg;
         if (var2.bzC() == null) {
            return var1;
         } else {
            VO var3 = var2.bzC().n("i", 10);
            int var4 = 0;

            for (int var5 = var3.adA(); var4 < var5; var4++) {
               float var6 = 0.0F;
               VO var7 = this.a(var3);
               if (var7 != null) {
                  for (int var8 = 0; var8 < var7.adA(); var8++) {
                     String var10 = var7.cZ(var8);
                     if (bIf && db.getInstance().fr().is1_14AndUp()) {
                        var10 = db.jd.dW(var10).ajq().replace("§r", "");
                     }

                     if (var10.contains("Requires")) {
                        var6 = 0.0F;
                     } else {
                        Matcher var9;
                        if ((var9 = bHZ.matcher(var10)).matches()) {
                           String var11 = var9.group("ferocityNum");
                           if (var11.contains("%")) {
                              this.bIj.put(M.b.ACCESSORY, Float.parseFloat(var11.replace("%", "")));
                           } else {
                              if (var10.contains("against")) {
                                 this.bIo = var1;
                              }

                              var6 += Float.parseFloat(var9.group("ferocityNum"));
                           }
                        }
                     }
                  }

                  var1 += var6;
               }
            }

            return var1;
         }
      }
   }

   private float W(Vg var1) {
      float var2 = 0.0F;
      if (var1 != null) {
         return var1.aaG() && var1.getDisplayName().contains("Empty") ? var2 : this.a(this.V(var1), M.b.EQUIPMENT);
      } else if (bIh == null) {
         return var2;
      } else {
         aIR.l var3 = bIh;
         if (var3.bzC() == null) {
            return var2;
         } else {
            VO var4 = var3.bzC().n("i", 10);
            int var5 = 0;

            for (int var6 = var4.adA(); var5 < var6; var5++) {
               VO var7 = this.q(var4.cY(var5));
               if (var7 != null) {
                  for (int var8 = 0; var8 < var7.adA(); var8++) {
                     String var9 = var7.cZ(var8);
                     if (bIf && db.getInstance().fr().is1_14AndUp()) {
                        var9 = db.jd.dW(var9).ajq().replace("§r", "");
                     }

                     if (var9.contains("Requires")) {
                        return 0.0F;
                     }

                     Matcher var10;
                     if ((var10 = bHY.matcher(var7.cZ(var8))).matches()) {
                        var2 += Float.parseFloat(var10.group("ferocityNum"));
                     }
                  }
               }
            }

            return var2;
         }
      }
   }

   private float aTY() {
      float var1 = 0.0F;

      for (Float var3 : this.bIj.values()) {
         var1 += var3;
      }

      return var1;
   }

   private float aTZ() {
      float var1 = 0.0F;

      for (Float var3 : this.bIi.values()) {
         var1 += var3;
      }

      return var1;
   }

   private float aUa() {
      Wo var1 = db.minecraft.UT().afv();
      Xl var2 = var1.afB();
      String var3 = var2 == null ? "" : WY.getTextWithFormattingCodesFromAmpersand(var2.ajo()).toLowerCase(Locale.ROOT);
      if (var3.contains("jerry") || var3.contains("century cake") || var3.contains("god")) {
         return 2.0F;
      } else {
         return var3.contains("zombie brain") ? 10.0F : 0.0F;
      }
   }

   private float aUb() {
      for (int var1 = 0; var1 < M.a.values().length; var1++) {
         M.a var2 = M.a.values()[var1];
         String var3 = ais.bhj.aEL();
         if (var3 != null && var3.toLowerCase().equals(var2.name)) {
            return var2.ferocity;
         }
      }

      return 0.0F;
   }

   public void aUc() {
      this.bIj.put(M.b.PET, 0.0F);
      this.bIi.put(M.b.PET, 0.0F);
      this.aTT();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableFerocityIndicator.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableFerocityIndicator.setValue(false);
      super.setDisabled();
   }

   public void aUd() {
      this.bIi.put(M.b.POWER, this.aUb());
   }

   @Override
   public String aDP() {
      return LC.b("Ferocity Indicator");
   }

   public static enum a {
      SHADED("shaded", 7),
      FORCEFUL("forceful", 4),
      SCORCHING("scorching", 3);

      public final String name;
      public final int ferocity;

      private a(String var3, int var4) {
         this.name = var3;
         this.ferocity = var4;
      }
   }

   private static enum b {
      PET,
      WEAPON,
      ARMOR,
      EQUIPMENT,
      ACCESSORY,
      POWER,
      POTION;
   }
}
