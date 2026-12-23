package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.Vt;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Xy;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.aCX;
import net.badlion.a.aEI;
import net.badlion.a.afa;
import net.badlion.a.ais;
import net.badlion.a.ayT;
import net.badlion.a.fY;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class bc extends bF {
   @aBP
   private final MutableBoolean showSelf = new MutableBoolean(true);
   @aBP
   private String displayValue = "Level";
   @aBP
   private final List<String> displayValues = new ArrayList<>();
   @aBP
   private final aCN prefixModColor = new aCN(-11141121);
   @aBP
   private final aCN suffixModColor = new aCN(-171);
   @aBP
   @Deprecated
   private final I.e prefixColor = I.e.AQUA;
   @aBP
   @Deprecated
   private final I.e suffixColor = I.e.YELLOW;
   private final transient aCN backgroundColor = new aCN(1073741824);

   public bc() {
      super(LC.cW("LevelHead"), LC.cW("Display Hypixel player levels above their heads"), false, Yv.HYPIXEL);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991279-LevelHead-Mod");
      this.names.add("Hypixel");
      this.addModCredits(
         new Yu(LC.cW("Created by Sk1er"))
            .a(Yu.a.TWITTER, "https://twitter.com/Sk1er_")
            .a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCupmKYprhkHcb5DJyRgA3zw")
      );
      this.iconDimension = new net.badlion.clientcommon.util.aU(66, 80);
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      if (!this.displayValues.contains("Level")) {
         this.displayValues.add("Level");
      }

      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      super.init();
   }

   @Override
   public void reset() {
      this.showSelf.setValue(true);
      this.displayValue = "Level";
      this.prefixModColor.setColor(-11141121);
      this.prefixModColor.d(aCN.a.STATIC);
      this.suffixModColor.setColor(-171);
      this.suffixModColor.d(aCN.a.STATIC);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Show in F5"), this.showSelf),
            net.badlion.a.db.eX() ? null : new Zh(LC.b("Badlion Font"), this.graphicModeSettings.iG()),
            new Ze<>(
               LC.b("Value"),
               this.displayValue,
               new String[]{
                  "Level", "Bedwars Level", "Karma", "Achievement Points", "Friends", "Quests", "Wins", "Total Coins", "Total Kills", "Guild", "Guild Level"
               },
               new bd(this)
            )
         );
      var3.a(YJ.COLOR).a(new Zj(LC.b("Prefix Color"), this.prefixModColor).aoK(), new Zj(LC.b("Suffix Color"), this.suffixModColor).aoK());
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fY) {
         this.suffixModColor.awq();
         this.prefixModColor.awq();
      }

      super.onEvent(var1);
   }

   public boolean beX() {
      return net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA();
   }

   private Pair<String, String> C(UUID var1) {
      aCX var2 = net.badlion.a.db.getInstance().eY();
      JsonObject var3 = var2.bsb().get(var1);
      if (var3 == null) {
         net.badlion.a.db.getInstance().fH().LQ().addPlayer(var1);
         return null;
      } else {
         String var4 = this.displayValue;
         JsonElement var5 = var3.get(var4);
         if (var5 == null) {
            var4 = "Level";
            var5 = var3.get(var4);
         }

         if (var5 == null) {
            return null;
         } else {
            Object var6;
            if (var5.isJsonPrimitive()) {
               JsonPrimitive var7 = var5.getAsJsonPrimitive();
               if (var7.isString()) {
                  var6 = var7.getAsString();
               } else if (var7.isBoolean()) {
                  var6 = var7.getAsBoolean() ? "True" : "False";
               } else if (var7.isNumber()) {
                  var6 = var7.getAsNumber();
                  if (var4.equals("Guild Level")) {
                     double var8 = var7.getAsDouble();
                     if (var8 != (long)var8) {
                        return Pair.of(var4, net.badlion.clientcommon.util.cm.format(var8));
                     }
                  }
               } else {
                  var6 = "ERROR";
               }
            } else if (var5.isJsonNull()) {
               var6 = "NONE";
            } else {
               var6 = "ERROR";
            }

            return Pair.of(var4, String.valueOf(var6));
         }
      }
   }

   public void a(UP var1, float var2) {
      this.a(var1, var2, net.badlion.clientcommon.util.aF.cGd.y << 16 | net.badlion.clientcommon.util.aF.cGd.x);
   }

   public void a(UP var1, float var2, int var3) {
      if (!net.badlion.a.db.minecraft.getGameSettings().isHideGUI()) {
         Pair var4 = this.s(var1);
         Pair var5 = afa.awV().i(var1);
         if (var4 != null || var5 != null) {
            if (var1.dA(true) && var1.YT() && !var1.lL()) {
               for (Xy var7 : var1.YJ()) {
                  if (var7.ajY() == 14) {
                     return;
                  }
               }

               double var22 = var1.Xu() + (var1.lO() - var1.Xu()) * var2 - net.badlion.a.db.minecraft.getRenderManager().acs();
               double var8 = var1.Xv() + (var1.lP() - var1.Xv()) * var2 - net.badlion.a.db.minecraft.getRenderManager().act();
               double var10 = var1.Xw() + (var1.lQ() - var1.Xw()) * var2 - net.badlion.a.db.minecraft.getRenderManager().acu();
               double var12 = var1.f(net.badlion.a.db.minecraft.Vj());
               if (var12 < 4096.0) {
                  float var14 = 1.0F;
                  if (ais.s(var1)) {
                     var14 = ais.t(var1);
                  }

                  double var15 = var1.getHeight() * var14 + 0.5 + 0.3;
                  Wy var17 = var1.YV();
                  Wx var18 = var17.dr(2);
                  boolean var19 = var18 != null && var12 < 100.0;
                  if (var19) {
                     var15 += 0.25;
                  }

                  var15 += net.badlion.a.db.getInstance().eY().ai(var1);
                  afa var20 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getNameTags();
                  boolean var21 = var1.WI().equals(net.badlion.a.db.minecraft.lT().getPlayerUUID());
                  if (var21 && !var20.awE()) {
                     var15 -= 0.29;
                     if (var19) {
                        var15 -= 0.25;
                     }

                     var15 -= aEI.a(var1, 0.0);
                  }

                  if (var4 != null) {
                     a(
                        (String)var4.getA() + ": ",
                        (String)var4.getB(),
                        var22,
                        var8 + var15,
                        var10,
                        this.prefixModColor,
                        this.suffixModColor,
                        var20.isEnabled() ? var20.Ic() : this.backgroundColor,
                        this.graphicModeSettings.iG().getValue(),
                        var20.awH(),
                        var3
                     );
                     var15 += 0.25;
                  }

                  if (var5 != null) {
                     a(
                        (String)var5.getA(),
                        (String)var5.getB(),
                        var22,
                        var8 + var15,
                        var10,
                        var20.awS(),
                        aCN.afV,
                        var20.Ic(),
                        var20.isBadlionFont(),
                        var20.awH(),
                        var3
                     );
                  }
               }
            }
         }
      }
   }

   private Pair<String, String> s(UP var1) {
      if (this.isEnabled() && this.beX()) {
         return var1.WI().equals(net.badlion.a.db.minecraft.lT().getPlayerUUID()) && !this.showSelf.isTrue() ? null : this.C(var1.WI());
      } else {
         return null;
      }
   }

   private static void a(
      String var0, String var1, double var2, double var4, double var6, aCN var8, aCN var9, aCN var10, boolean var11, boolean var12, int var13
   ) {
      Vt var14 = net.badlion.a.db.minecraft.UO();
      net.badlion.a.db.iW.aes();
      aBS var15 = net.badlion.a.db.getInstance().fr();
      aEI.a(var2, var4, var6, var15);
      net.badlion.a.db.iW.adW();
      net.badlion.a.db.iW.dM(false);
      net.badlion.a.db.iW.adX();
      net.badlion.a.db.iW.adZ();
      net.badlion.a.db.iW.n(770, 771, 1, 0);
      var1 = var0 + var1;
      int var17 = var14.cq(var1) / 2;
      if (var11) {
         a(var10, var8, var9, var0, var1, var12, var13);
      } else {
         net.badlion.a.db.iY.a(-var17 - 1, -1, var17 + 1, 8, var10);
         a(var14, var0, -var17, var8, var12, var13);
         a(var14, var1, -(var17 - var14.cq(var0)), var9, var12, var13);
      }

      if (!net.badlion.a.db.getInstance().fr().is1_16()) {
         net.badlion.a.db.iW.adV();
      }

      net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      net.badlion.a.db.iW.aet();
   }

   private static void a(aCN var0, aCN var1, aCN var2, String var3, String var4, boolean var5, int var6) {
      float var7 = 10.0F;
      float var8 = 8.0F * var7;
      float var9 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var8, var3) / var7;
      float var10 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var8, var4) / var7;
      float var11 = var9 + var10;
      int var12 = (int)var11 / 2;
      net.badlion.a.db.iY.a(-var12 - 2, -1, var12 + 1, 8, var0);
      float var13 = var11 + 2.0F;
      float var14 = var11 / 2.0F;
      float var15 = var13 / 2.0F;
      float var16 = (var13 - (int)var13) / 2.0F;
      net.badlion.a.db.iW.s(var16 - var15 - 1.0F, -1.0F, 0.0F);
      float var17 = var15 - var14;
      net.badlion.a.db.iW.s(var17 - var16, 0.0F, 0.0F);
      net.badlion.a.db.iW.r(1.0F / var7, 1.0F / var7, 1.0F);
      Vt var18 = net.badlion.a.db.minecraft.UO();
      var18.dD(true);
      net.badlion.a.db.iW.adY();
      net.badlion.a.db.iW.dM(true);
      net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, var8, var3, var1, var5);
      net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)((int)var9 * (int)var7), 0.0F, var8, var4, var2, var5);
      var18.dD(false);
   }

   private static void a(Vt var0, String var1, int var2, aCN var3, boolean var4, int var5) {
      net.badlion.a.db.iW.adY();
      net.badlion.a.db.iW.dM(true);
      var0.dD(true);
      var0.a(var1, (float)var2, 0.0F, var3.brc(), var4, var5);
      var0.dD(false);
   }

   public boolean beY() {
      return this.isEnabled() && this.showSelf.booleanValue();
   }
}
