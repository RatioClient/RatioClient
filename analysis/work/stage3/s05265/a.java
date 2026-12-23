package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WY;
import net.badlion.a.Wn;
import net.badlion.a.Xl;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.aoE;
import net.badlion.a.asA;
import net.badlion.a.asp;
import net.badlion.a.ast;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class a extends ait {
   public static final ast[] bQW = new ast[]{
      ast.CONTROL_SWITCH, ast.FTX_3070, ast.ELECTRON_TRANSMITTER, ast.ROBOTRON_REFLECTOR, ast.SYNTHETIC_HEART, ast.SUPERLITE_MOTOR
   };
   private static final Map<ast, DwarvenMinesData.State> bQX = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.b();
   private final transient MutableInt[] bHL = new MutableInt[6];
   private final transient List<ast> bQY = new ArrayList<>();
   private final transient List<ast> bQZ = new ArrayList<>();
   private transient ais bGf;
   private transient int adj;

   public a() {
      super("Automaton Parts Display", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_LEFT, 0.6594F, 0.375F, 265.0F, 165.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
   }

   @Override
   public boolean isEnabled() {
      if (this.bGf == null) {
         this.bGf = this.getActiveModProfile().getSkyblockAddons();
      }

      if (db.getInstance().fD().isOpen() && asw.isOnSkyblock()) {
         return this.bGf.isEnabled() && this.bGf.showAutomatonParts.isTrue();
      } else {
         asw var1 = asw.getCurrentLocation();
         return this.bGf.isEnabled() && var1 != null && var1.isCrystalHollows() && this.bGf.showAutomatonParts.isTrue();
      }
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showAutomatonParts.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Show Automaton Parts");
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            boolean var2 = db.getInstance().fD().isOpen();
            this.aDY();
            byte var3 = 3;
            int var4 = 0;
            Map var5;
            if (var2) {
               var5 = bQX;
            } else {
               var5 = aoE.aRT().aRR().aOV();
            }

            boolean var6 = false;

            for (Entry var8 : var5.entrySet()) {
               ast var9 = (ast)var8.getKey();
               DwarvenMinesData.State var10 = (DwarvenMinesData.State)var8.getValue();
               if (var10 == DwarvenMinesData.State.COLLECTED) {
                  aoE.aRT().aRR().aOV().put(var9, DwarvenMinesData.State.MISSING);
                  var6 = true;
               }

               if (var10 != DwarvenMinesData.State.GIVEN && this.bQZ.contains(var9)) {
                  var10 = DwarvenMinesData.State.COLLECTED;
               }

               aCN var11 = var10 == DwarvenMinesData.State.COLLECTED
                  ? WY.GREEN.getModColor()
                  : (var10 == DwarvenMinesData.State.MISSING ? WY.RED.getModColor() : WY.GOLD.getModColor());
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               byte var12 = var3;
               ast.toItem(var9).ifPresent(var2x -> {
                  aF.glPushMatrix();
                  aF.glScaled(2.0, 2.0, 1.0);
                  aF.glTranslated(0.0, -4.5, 0.0);
                  this.a(var2x, 0, var12);
                  aF.glPopMatrix();
               });
               String var13 = var10 == DwarvenMinesData.State.COLLECTED ? "⚠ " : (var10 == DwarvenMinesData.State.MISSING ? WY.RED + "✕ " : "✔ ");
               this.a(this.bHL[var4], 15.0F, var3, var13 + var9.getDisplayName(), var11);
               var4++;
               var3 += 13;
            }

            this.aDZ();
            if (var6) {
               ais.bhq.save();
            }
         } else if (var1 instanceof fT) {
            if (this.adj == 20) {
               for (ast var15 : this.aXM()) {
                  if (this.d(var15)) {
                     if (!this.bQZ.contains(var15)) {
                        this.bQZ.add(var15);
                        if (this.bGf.showAutomatonPartsMessage.isTrue()) {
                           Xl var16 = ab.a(ab.b("[Skyblock] ", WY.AQUA, 2), ab.mr("§e" + LC.b("{0} is now in your inventory!", var15.getDisplayName())));
                           db.minecraft.UP().f(var16);
                        }
                     }
                  } else {
                     this.bQZ.remove(var15);
                  }
               }

               this.adj = 0;
            }

            this.adj++;
         }
      }
   }

   public void jF(String var1) {
      asw var2 = asw.getCurrentLocation();
      if (var2 == asw.LOST_PRECURSOR_CITY && var1.startsWith("[NPC] Professor Robot: That's not one of the components I need")) {
         db.jp.a(new c(this), 100L);
      } else {
         if (var2 != null && var2.isCrystalHollows() && var1.contains("You've earned a Crystal Loot Bundle!")) {
            aoE.aRT().aRR().w(DwarvenMinesData.aOW());
            ais.bhq.save();
         }
      }
   }

   private void aXL() {
      if (!this.bQY.isEmpty()) {
         this.bQY.clear();
      }

      Wn var1 = db.minecraft.UT().aft();

      for (Xl var4 : var1.dn(9)) {
         if (var4 != null) {
            String var5 = WY.getTextWithoutFormattingCodes(var4.ajo());
            if (this.jG(var5)) {
               var5 = var5.trim();

               try {
                  ast var6 = ast.valueOf(var5.toUpperCase(Locale.ROOT).replace(" ", "_"));
                  this.bQY.add(var6);
               } catch (IllegalArgumentException var7) {
               }
            }
         }
      }

      if (!this.bQY.isEmpty()) {
         ArrayList var8 = Lists.newArrayList((Object[])bQW.clone());
         var8.removeAll(this.bQY);

         for (ast var11 : var8) {
            DwarvenMinesData.State var12 = aoE.aRT().aRR().aOV().get(var11);
            if (var12 != DwarvenMinesData.State.GIVEN) {
               aoE.aRT().aRR().aOV().put(var11, DwarvenMinesData.State.GIVEN);
               ais.bhq.save();
            }
         }

         this.bQY.clear();
      }
   }

   public void i(Vector3dc var1) {
      List var2 = db.minecraft.kA().e(var1.x() - 3.0, var1.y() - 3.0, var1.z() - 3.0, var1.x() + 3.0, var1.y() + 3.0, var1.z() + 3.0);
      UI var3 = null;

      for (UI var5 : var2) {
         if (var5.WL()) {
            String var6 = WY.getTextWithoutFormattingCodes(var5.WN());
            if (var6 != null && var6.contains("Professor Robot")) {
               var3 = var5;
               break;
            }
         }
      }

      if (var3 != null) {
         Vg var8 = db.minecraft.UP().YD();
         if (!var8.isEmpty()) {
            for (ast var10 : this.aXN()) {
               String var7 = asA.ad(var8);
               if (var10.getSkyblockID().equals(var7)) {
                  aoE.aRT().aRR().aOV().put(var10, DwarvenMinesData.State.GIVEN);
                  ais.bhq.save();
                  break;
               }
            }
         }
      }
   }

   private boolean jG(String var1) {
      for (ast var5 : bQW) {
         if (var1.toLowerCase(Locale.ROOT).contains(var5.getDisplayName().toLowerCase(Locale.ROOT))) {
            return true;
         }
      }

      return false;
   }

   private List<ast> aXM() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : aoE.aRT().aRR().aOV().entrySet()) {
         if (var3.getValue() == DwarvenMinesData.State.MISSING) {
            var1.add(var3.getKey());
         }
      }

      return var1;
   }

   private List<ast> aXN() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : aoE.aRT().aRR().aOV().entrySet()) {
         if (var3.getValue() == DwarvenMinesData.State.COLLECTED) {
            var1.add(var3.getKey());
         }
      }

      return var1;
   }

   private boolean d(ast var1) {
      UP var2 = db.minecraft.UP();
      if (var2 == null) {
         return false;
      } else {
         Vi var3 = var2.YF();
         if (var3 == null) {
            return false;
         } else {
            for (Vg var5 : var3.getContents()) {
               if (!var5.isEmpty() && var5.kC().aad() && var1.getSkyblockID().equals(asp.ad(var5))) {
                  return true;
               }
            }

            return false;
         }
      }
   }
}
