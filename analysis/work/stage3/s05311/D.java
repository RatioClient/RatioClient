package net.badlion.clientcommon.mods.render;
import mc.*;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.Us;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.XV;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xw;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class D extends bF {
   @aBP
   private final MutableBoolean alwaysShow = new MutableBoolean(false);
   @aBP
   private aCN blockNameColor = new aCN();
   @aBP
   private final MutableBoolean showCoords = new MutableBoolean(true);
   @aBP
   private aCN coordsColor = new aCN();
   @aBP
   private final MutableBoolean showCorrectTool = new MutableBoolean(true);
   @aBP
   private aCN toolColor = new aCN();
   @aBP
   private final MutableBoolean showBreakTime = new MutableBoolean(true);
   @aBP
   private aCN breakTimeColor = new aCN();
   @aBP
   private final MutableBoolean showLightLevel = new MutableBoolean(false);
   @aBP
   private aCN lightLevelColor = new aCN();
   private final transient DecimalFormat cab = new DecimalFormat("#.##");
   private transient float cac = -1.0F;
   private transient String cad;
   private final transient Map<String, MutableInt> cae = new HashMap<>();
   private transient Xk bHk;
   private transient boolean caf = false;
   private final transient auh aUF = new auh(this);
   private transient int cag;
   private transient int cah;
   private final transient net.badlion.clientcommon.util.cx bLI = new E(this);
   private final transient D.a cai = new D.a();

   public D() {
      super(LC.cW("Block Info"), LC.cW("Show info about the block you are looking at"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(143, 133);
      DecimalFormatSymbols var1 = new DecimalFormatSymbols();
      var1.setDecimalSeparator('.');
      this.cab.setDecimalFormatSymbols(var1);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.30625F, 0.0055555557F, 360.0F, 106.0F, 1920, 1080));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Always Show HUD"), this.alwaysShow),
            net.badlion.a.db.eX() ? null : new Zh(LC.b("Text Shadow"), this.graphicModeSettings.jp(), new G(this)),
            new Zh(LC.b("Block Coords"), this.showCoords),
            new Zh(LC.b("Correct Tool"), this.showCorrectTool),
            new Zh(LC.b("Break Time"), this.showBreakTime),
            new Zl(LC.b("Border Width"), new F(this), this.graphicModeSettings.jt(), 1.0F, 10.0F, 1.0F)
         );
      var3.a(YJ.COLOR)
         .a(
            new Zs(LC.b("Background"), this.graphicModeSettings.jg()).aoL(),
            new Zs(LC.b("Border"), this.graphicModeSettings.jh()).aoL(),
            new Zj(LC.b("Block Name"), this.blockNameColor),
            new Zj(LC.b("Text"), this.coordsColor),
            new Zj(LC.b("Tool"), this.toolColor),
            new Zj(LC.b("Break Time"), this.breakTimeColor)
         );
      var3.a(YJ.ADVANCED)
         .a(
            new Zj(LC.b("Light Level Color"), this.lightLevelColor),
            new Zh(LC.b("Light Level"), this.showLightLevel),
            net.badlion.a.db.eX() ? null : new Zh(LC.b("Badlion Font"), this.graphicModeSettings.iG()),
            net.badlion.a.db.eX() ? null : new Zh(LC.b("Vanilla Font"), this.graphicModeSettings.jq(), new H(this))
         );
      return var3.r(this);
   }

   @Override
   public void bdq() {
      super.bdq();
      this.box.setSize(360.0F, 106.0F);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && var1 instanceof fC) {
         this.blockNameColor.awq();
         this.coordsColor.awq();
         this.toolColor.awq();
         this.breakTimeColor.awq();
         this.lightLevelColor.awq();
         Us var2 = net.badlion.a.db.minecraft;
         UP var3 = var2.UP();
         Vector3dc var4 = var3.bU(0.0F);
         Vector3dc var5 = var3.WJ();
         Xw var6 = var2.kA().a(var3, var4, var5, 6, false);
         if (var6 != null && var6.ajU() == Xw.a.BLOCK && var6.kx() != null) {
            this.bHk = var6.kx();
         } else {
            this.bHk = null;
         }

         this.bdr();
      }

      super.onEvent(var1);
   }

   private void bdr() {
      XW var2 = null;
      this.caf = false;
      if (this.bHk == null) {
         this.caf = this.alwaysShow.booleanValue();
         if (!this.caf) {
            return;
         }
      } else {
         XX var1 = net.badlion.a.db.minecraft.kA().k(this.bHk);
         var2 = var1.alW();
      }

      this.h(var2);
      if (!this.cai.isEmpty()) {
         boolean var3 = this.graphicModeSettings.iG().booleanValue();
         byte var4 = 0;
         byte var5 = 0;
         int var6 = var4 + 5;
         var6 += this.caf ? (var3 ? 45 : 52) : 40;
         float var7 = this.bds() * 2.0F;
         int var8 = (int)(var6 * 2 + var7 + (var3 ? 12.0F : 5.0F));
         byte var9 = 116;
         boolean var10 = !net.badlion.a.db.getInstance().fr().is1_17AndUp() || !net.badlion.a.db.minecraft.getGameSettings().ahT();
         this.fd(var10);
         if (var2 != null && !this.caf) {
            net.badlion.a.db.iW.aes();
            net.badlion.a.db.iW.y(4.0, 4.0, 1.0);
            net.badlion.a.db.iW.s(2.0F, 4.0F, 0.0F);
            if (net.badlion.a.db.getInstance().fr().is1_14AndUp() && !var2.aaz()) {
               Us var15 = net.badlion.a.db.minecraft;
               net.badlion.clientcommon.util.cc.V(this.getX(), this.getY(), this.getWidth(), this.getHeight());
               var15.Vc().a(this.bHk, var15.kA(), 2, 4);
               net.badlion.clientcommon.util.cc.bCY();
            } else {
               Vg var11 = var2.f(this.bHk);
               if (!var11.isEmpty()) {
                  this.a(var11, 2, 4);
               }
            }

            net.badlion.a.db.iW.aet();
         }

         this.aUF.c(var4, var5, var8, var9, this.graphicModeSettings.jg());
         int var16 = var5 + 3;

         for (int var12 = 0; var12 < this.cai.getLineCount(); var12++) {
            Pair var13 = this.cai.gR(var12);
            this.a((String)var13.getA(), var6, var16, (aCN)var13.getB(), "blockInfo_" + var12);
            var16 += 11;
         }

         this.fe(var10);
         if (this.cag == 0 && this.cah == 0) {
            this.cag = var8;
            this.cah = var9;
            this.bLI.update("init");
         } else if (var9 != this.cag) {
            this.cag = var8;
            this.cah = var9;
            this.bLI.update(null);
         }

         net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @Override
   public void reset() {
      this.alwaysShow.setValue(false);
      this.blockNameColor = new aCN();
      this.showCoords.setValue(true);
      this.coordsColor = new aCN();
      this.showCorrectTool.setValue(true);
      this.toolColor = new aCN();
      this.showBreakTime.setValue(true);
      this.breakTimeColor = new aCN();
      this.showLightLevel.setValue(false);
      this.lightLevelColor = new aCN();
      super.reset();
   }

   private void a(String var1, int var2, int var3, aCN var4, String var5) {
      MutableInt var6 = this.cae.get(var5);
      if (var6 == null) {
         var6 = new MutableInt(-1);
         this.cae.put(var5, var6);
      }

      this.a(var6, var2, var3, var1, var4);
   }

   private String g(XW var1) {
      if (var1.akB() < 0.0F) {
         return "Patience";
      } else if (var1.akH()) {
         return "Hoe";
      } else if (var1.akI()) {
         return "Shears";
      } else if (var1.akF()) {
         return "Axe";
      } else if (var1.akG()) {
         return "Shovel";
      } else if (var1.akE()) {
         return "Pickaxe";
      } else {
         return var1.akJ() ? "Sword" : "Hand";
      }
   }

   private float bds() {
      float var1 = 0.0F;

      for (int var2 = 0; var2 < this.cai.getLineCount(); var2++) {
         String var3 = this.cai.gR(var2).getA();
         float var4;
         if (this.graphicModeSettings.iG().booleanValue()) {
            float var5 = this.getGraphicModeSettings().js().getValue() * 11.0F;
            var4 = net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var5, var3);
         } else {
            var4 = net.badlion.a.db.minecraft.UO().cq(var3);
         }

         if (var4 > var1) {
            var1 = var4;
         }
      }

      return var1;
   }

   private void h(XW var1) {
      boolean var2 = var1 != null && (net.badlion.a.db.getInstance().fr().is1_14AndUp() || !var1.f(this.bHk).isEmpty());
      this.cai.clear();
      if (var2) {
         Object var3 = WY.getTextWithoutFormattingCodes(var1.e(this.bHk));
         this.cai.b(WY.BOLD + var3, this.blockNameColor);
         if (this.showCoords.booleanValue()) {
            this.cai.b("(" + this.bHk.getX() + ", " + this.bHk.getY() + ", " + this.bHk.getZ() + ")", this.coordsColor);
         }

         if (this.showCorrectTool.booleanValue()) {
            this.cai.b(LC.b("Correct Tool: ") + this.g(var1), this.toolColor);
         }

         if (this.showBreakTime.booleanValue()) {
            float var4 = var1.akB();
            boolean var5 = net.badlion.a.db.minecraft.UP().Zs() == XV.CREATIVE;
            this.cai
               .b(
                  LC.b("Break Time: ") + (var5 || var4 == 0.0F ? LC.b("Instant") : (var4 < 0.0F ? LC.b("Unbreakable") : LC.b("{0} seconds", this.dm(var4)))),
                  this.breakTimeColor
               );
         }

         if (this.showLightLevel.booleanValue()) {
            int var6 = Math.max(var1.a(this.bHk, false), var1.a(this.bHk, true));
            this.cai.b(LC.b("Light Level: ") + var6, this.lightLevelColor);
         }
      }

      if (this.cai.isEmpty() && this.caf) {
         this.cai.b(LC.b("No block targeted."), this.blockNameColor);
      }
   }

   private String dm(float var1) {
      float var2 = 0.05F;
      var1 = (int)Math.ceil(var1 / var2) * var2;
      if (this.cad == null || this.cac != var1) {
         this.cad = this.cab.format(var1);
         this.cac = var1;
      }

      return this.cad;
   }

   protected static class a {
      private int length;
      private final List<Pair<String, aCN>> dH = new ArrayList<>();

      public void b(String var1, aCN var2) {
         if (this.length >= this.dH.size()) {
            Pair var4 = new Pair<>(var1, var2);
            this.dH.add(var4);
            this.length++;
         } else {
            Pair var3 = this.dH.get(this.length++);
            var3.setA(var1);
            var3.setB(var2);
         }
      }

      public Pair<String, aCN> gR(int var1) {
         return this.dH.get(var1);
      }

      public void clear() {
         this.length = 0;
      }

      public boolean isEmpty() {
         return this.length == 0;
      }

      public int getLineCount() {
         return this.length;
      }
   }
}
