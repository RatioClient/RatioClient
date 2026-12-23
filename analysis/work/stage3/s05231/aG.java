package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XH;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Ys;
import net.badlion.a.ais;
import net.badlion.a.ass;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3dc;

public class aG extends Ys {
   private final transient Map<String, UI> bLU = new HashMap<>();
   private transient Map<Integer, List<Pair<String, Boolean>>> bLV;
   private transient Xk qB;

   public aG() {
      super("Weirdos Riddle Solver", "", true);
      this.setShowInModslist(false);
      this.bLV = new HashMap<>();
      this.bLV
         .put(
            1,
            Arrays.asList(
               Pair.of("One of us is telling the truth!", false),
               Pair.of("They are both telling the truth. The reward isn't in {x}'s chest.", false),
               Pair.of("The reward is not in my chest!", true)
            )
         );
      this.bLV
         .put(
            2,
            Arrays.asList(
               Pair.of("The reward is not in my chest. They are both lying.", false),
               Pair.of("The reward is in my chest!", false),
               Pair.of("The reward isn't in any of our chests.", true)
            )
         );
      this.bLV
         .put(
            3,
            Arrays.asList(
               Pair.of("My chest doesn't have the reward. At least one of the others is telling the truth!", false),
               Pair.of("My chest doesn't have the reward. We are all telling the truth.", true),
               Pair.of("The reward isn't in any of our chests.", false)
            )
         );
      this.bLV
         .put(
            4,
            Arrays.asList(
               Pair.of("They are both lying, the reward is in my chest!", false),
               Pair.of("They are both telling the truth, the reward is in {x}'s chest!", false),
               Pair.of("My chest has the reward and I'm telling the truth!", true)
            )
         );
      this.bLV
         .put(
            5,
            Arrays.asList(
               Pair.of("We are all telling the truth!", false),
               Pair.of("At least one of them is lying, and the reward is not in {x}'s chest!", true),
               Pair.of("{x} is telling the truth and the reward is in his chest.", false)
            )
         );
      this.bLV
         .put(
            6,
            Arrays.asList(
               Pair.of("Both of them are telling the truth. Also, {x} has the reward in their chest!", true),
               Pair.of("{x} is telling the truth.", false),
               Pair.of("My chest has the reward.", false)
            )
         );
   }

   @Override
   public void init() {
      super.init();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enableWeirdosRiddleSolver.isTrue() && asw.isInDungeon();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableWeirdosRiddleSolver.setValue(false);
      super.setDisabled();
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons();
   }

   public void aVd() {
      if (this.qB != null) {
         XX var1 = db.minecraft.UP().kA().k(this.qB);
         if (var1.alW() != null && var1.alW().afN()) {
            this.D(this.qB);
         } else {
            this.qB = null;
            this.bLU.clear();
         }
      }
   }

   public void A(Xl var1) {
      String var2 = WY.getTextWithoutFormattingCodes(var1.ajo());
      if (this.bLV != null) {
         boolean var3 = false;

         label89:
         for (Entry var5 : this.bLV.entrySet()) {
            Iterator var6 = ((List)var5.getValue()).iterator();

            while (true) {
               if (var6.hasNext()) {
                  Pair var7 = (Pair)var6.next();
                  String var8 = (String)var7.getA();
                  if (!this.Q(var2, var8)) {
                     continue;
                  }

                  var3 = (Boolean)var7.getB();
               }

               if (var3) {
                  break label89;
               }
               break;
            }
         }

         if (var3) {
            String var16 = null;
            String[] var17 = var2.split(" ");
            if (var17.length > 1 && var17[1].endsWith(":")) {
               var16 = var17[1].replace(":", "");
               if (!this.bLU.containsKey(var16)) {
                  UI var18 = this.iX(var16);
                  if (var18 != null) {
                     this.bLU.put(var16, var18);
                  }
               }
            }

            UI var19 = this.bLU.get(var16);
            if (var16 != null && var19 != null && this.qB == null) {
               UI var20 = this.bLU.get(var16);
               if (var20 == null) {
                  return;
               }

               boolean var21 = false;
               XH var9 = null;
               int var10 = (int)(var19.lO() - 0.5);
               int var11 = (int)(var19.lQ() - 0.5);

               for (int var12 = var10 - 2; var12 < var10 + 2; var12++) {
                  XH var13 = var9 = new XH(var12, (int)var19.lP(), var11);
                  XX var14 = db.minecraft.UP().kA().k(var13);
                  XW var15 = var14.alW();
                  if (var15.afN()) {
                     var21 = true;
                     break;
                  }
               }

               if (!var21) {
                  for (int var22 = var11 - 2; var22 < var11 + 2; var22++) {
                     XH var23 = var9 = new XH(var10, (int)var19.lP(), var22);
                     XX var24 = db.minecraft.UP().kA().k(var23);
                     XW var25 = var24.alW();
                     if (var25.afN()) {
                        var21 = true;
                        break;
                     }
                  }
               }

               if (var21) {
                  this.qB = db.minecraft.Vr().T(var9.getX(), (int)var19.lP(), var9.getZ());
               }
            }
         }
      }
   }

   public UI iX(String var1) {
      UP var2 = db.minecraft.UP();

      for (UI var5 : var2.kA().e(var2.lO() - 10.0, var2.lP() - 1.0, var2.lQ() - 10.0, var2.lO() + 10.0, var2.lP() + 5.0, var2.lQ() + 10.0)) {
         if (var5.WL() && var5.WM()) {
            String var6 = WY.getTextWithoutFormattingCodes(var5.WN());
            if (var6.equalsIgnoreCase(var1) || var6.contains(var1)) {
               return var5;
            }
         }
      }

      return null;
   }

   public boolean Q(String var1, String var2) {
      String[] var3 = var1.split(":")[1].substring(1).split(" ");
      String[] var4 = var2.split(" ");
      if (var3.length != var4.length) {
         return false;
      } else {
         for (int var5 = 0; var5 < var4.length; var5++) {
            if (var4[var5].startsWith("{x}")) {
               var4[var5] = "";
               var3[var5] = "";
            }
         }

         StringBuilder var11 = new StringBuilder();

         for (String var9 : var3) {
            var11.append(var9).append(" ");
         }

         StringBuilder var12 = new StringBuilder();

         for (String var10 : var4) {
            var12.append(var10).append(" ");
         }

         return var11.toString().equals(var12.toString()) || var11.toString().startsWith(var12.toString());
      }
   }

   public void D(Xk var1) {
      net.badlion.clientcommon.util.U var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().weirdosChestBorderColor.Ay();
      db.iW.aes();
      db.iW.aen();
      db.iW.adZ();
      Wf var3 = db.ja;
      Vector3dc var4 = db.ja.afe();
      ass var5 = new ass(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1, var1.getY() + 1, var1.getZ() + 1)
         .W(0.002F, 0.002F, 0.002F)
         .X(-var4.x(), -var4.y(), -var4.z());
      var3.a(7, Wf.a.POSITION_COLOR);
      var3.A(var5.maxX, var5.minY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.maxY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.maxY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.minY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.minY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.maxY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.maxY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.minY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.maxY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.maxY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.maxY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.maxY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.minY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.minY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.minY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.minY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.minY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.minY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.maxY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.maxX, var5.maxY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.minY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.minY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.maxY, var5.maxZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.A(var5.minX, var5.maxY, var5.minZ).p(var2.getRed(), var2.getGreen(), var2.getBlue(), var2.getAlpha()).endVertex();
      var3.RH();
      db.iW.aem();
      db.iW.aea();
      db.iW.aet();
   }
}
