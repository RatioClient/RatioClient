package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Deque;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executor;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.VJ;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBu;
import net.badlion.a.aCN;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.gy;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class cJ extends bF {
   public static final WJ cep = net.badlion.a.db.jd.dY("blc/textures/slideout/mods/white_ping.png");
   private static Executor Qz;
   @aBP
   private aCN foregroundColor = new aCN(-16711903);
   @aBP
   private cJ.a mode = cJ.a.TEXT;
   @aBP
   private MutableBoolean pingSpikeDetector = new MutableBoolean(false);
   @aBP
   private aCN mediumColor = new aCN(-28416);
   @aBP
   private aCN largeColor = new aCN(-65536);
   @aBP
   private MutableDouble mediumThreshold = new MutableDouble(20.0);
   @aBP
   private MutableDouble largeThreshold = new MutableDouble(50.0);
   @aBP
   private MutableDouble rollingAvgSize = new MutableDouble(20.0);
   @aBP
   private final MutableBoolean showPrefix = new MutableBoolean(false);
   @aBP
   private final MutableBoolean useServerPing = new MutableBoolean(true);
   @aBP
   private boolean useNewSize = false;
   private transient auh aUF = new auh(this);
   private final transient gp bYX = new gp("Ping");
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private transient double ceq;
   private transient Deque<Integer> cer = new ConcurrentLinkedDeque<>();
   private transient net.badlion.clientcommon.util.bI ces;
   private transient int cbo;
   private transient VJ cet;
   private transient long ceu = 0L;

   public cJ() {
      super(LC.cW("Ping"), LC.cW("Display your ping to a server"), false, Yv.POPULAR, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931040-Ping-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(83, 74);
      this.names.add("Lag");
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_RIGHT, 0.9953125F, 0.76944447F, cJ.a.ICON.x, cJ.a.ICON.y, 1920, 1080));
      this.bC(110, 1);
      this.ccY = true;
      this.ccZ = true;
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.ces = new net.badlion.clientcommon.util.bI(this.useServerPing.getValue());
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.customModText.b(this);
      auf.registerCallback(this, auf.PING, new cK(this));
      this.a(this.mode, false);
      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
      if (var1) {
         this.useNewSize = true;
      }

      if (this.useNewSize) {
         cJ.a.TEXT.defaultBox.setSize(130.0F, 30.0F);
         cJ.a.TEXT.x = 130;
         cJ.a.TEXT.y = 30;
         this.defaultBox.setSize(130.0F, 30.0F);
      } else {
         cJ.a.TEXT.defaultBox.setSize(128.0F, 24.0F);
         cJ.a.TEXT.x = 128;
         cJ.a.TEXT.y = 24;
         this.defaultBox.setSize(128.0F, 24.0F);
      }

      super.init();
   }

   @Override
   public void reset() {
      this.foregroundColor = new aCN(-16711903);
      this.a(cJ.a.ICON, true);
      this.pingSpikeDetector = new MutableBoolean(false);
      this.mediumColor = new aCN(-28416);
      this.largeColor = new aCN(-65536);
      this.mediumThreshold = new MutableDouble(20.0);
      this.largeThreshold = new MutableDouble(50.0);
      this.rollingAvgSize = new MutableDouble(20.0);
      this.customModText.bhU();
      this.showPrefix.setValue(false);
      this.useServerPing.setValue(true);
      this.defaultBox.setSize(cJ.a.ICON.x, cJ.a.ICON.y);
      this.useNewSize = true;
      cJ.a.TEXT.defaultBox.setSize(130.0F, 30.0F);
      cJ.a.TEXT.x = 130;
      cJ.a.TEXT.y = 30;
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      YQ var4 = var3.a(YJ.GENERAL);
      YQ var5 = var3.a(YJ.COLOR);
      this.ccX = true;
      if (this.ccT == gb.GRAPHICS) {
         var4.a(new Ze<>(LC.b("Mode"), this.mode, cJ.a.values(), var1x -> {
            if (!var1x.equals(this.mode)) {
               this.a(var1x, true);
               this.refreshSettingsPage();
            }
         }));
      }

      YQ var6 = var3.a(YJ.ADVANCED);
      if (!net.badlion.a.db.eX()) {
         var6.a(
            new Zh(
               LC.b("Badlion Font"),
               this.ccT == gb.GRAPHICS ? this.graphicModeSettings.iG() : this.textModeSettings.iG(),
               var0 -> net.badlion.a.db.jn.clearCache()
            )
         );
         var6.a(
            new Zh(
               LC.b("Vanilla Font"),
               this.ccT == gb.GRAPHICS ? this.graphicModeSettings.jq() : this.textModeSettings.jq(),
               var0 -> net.badlion.a.db.jn.clearCache()
            )
         );
      }

      if (net.badlion.a.db.getInstance().fr() != aBS.v1_7) {
         var6.a(
            new Zh(
               LC.b("Use Server Ping"),
               LC.b(
                  "Display the ping as the server reports it, as opposed to calculating the ping. {0}This option is recommended for most servers, however, if you find the ping to be inaccurate, turn it off.",
                  "\n"
               ),
               this.useServerPing,
               var1x -> {
                  this.useServerPing.setValue(var1x.getValue());
                  this.ces.hC(var1x.getValue());
                  this.ces.reset();
                  this.cer.clear();
               }
            )
         );
      }

      if (this.ccT == gb.GRAPHICS) {
         if (this.mode == cJ.a.TEXT) {
            var4.a(new Zh(LC.b("Prefix"), this.showPrefix));
         }

         var5.a(new Zj(LC.b("Icon"), this.foregroundColor).aoK());
         var6.a(
            new Zh(LC.b("Ping Spike Detection"), this.pingSpikeDetector),
            new Zj(LC.b("Medium Spike Color"), this.mediumColor).aoK(),
            new Zj(LC.b("Large Spike Color"), this.largeColor).aoK(),
            new Zl(LC.b("Medium Threshold (Percent)"), this.mediumThreshold, 0.0F, 200.0F, 5.0F),
            new Zl(LC.b("Large Threshold (Percent)"), this.largeThreshold, 0.0F, 200.0F, 5.0F)
         );
      }

      var6.a(new Zl(LC.b("Average This Many Seconds"), this.rollingAvgSize, 10.0F, 120.0F, 5.0F));
      super.a(var3, var2);
      return var3.r(this);
   }

   @Override
   public void aSx() {
      this.a(this.mode, true);
   }

   private void a(cJ.a var1, boolean var2) {
      this.mode = var1;
      if (var2) {
         net.badlion.a.f var3 = this.ccT != gb.TEXT && this.mode != cJ.a.TEXT ? this.defaultBox : this.ccV;
         float var4 = var3.getHeight();
         float var5 = var3.getWidth();
         this.aDS().setSize(var5, var4);
         net.badlion.a.f var6 = this.mz();
         if (var6 == null) {
            return;
         }

         if (var6 instanceof net.badlion.a.i) {
            gy.a((net.badlion.a.i)var6);
            var6 = this.mz();
         }

         var6.setSize(var5, var4);
      }

      if (var1 == cJ.a.ICON) {
         if (this.customModText.bic() != null) {
            this.customModText.bic().clear();
         }

         this.customModText.bhM().a(auf.PING, this.graphicModeSettings.ji().bBe()).d(" ms", this.graphicModeSettings.ji().bBe());
         this.customModText.hf(16);
      } else {
         if (this.customModText.bic() != null) {
            this.customModText.bic().clear();
         }

         this.customModText
            .bhM()
            .d("Ping: ", this.graphicModeSettings.ji().bBe())
            .a(auf.PING, this.graphicModeSettings.ji().bBe())
            .d(" ms", this.graphicModeSettings.ji().bBe());
         this.customModText.hf(0);
      }

      if (var2) {
         this.customModText.aE(null);
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.foregroundColor.awq();
         this.mediumColor.awq();
         this.largeColor.awq();
         this.customModText.bhQ();
      }

      if (var1 instanceof fI) {
         this.ces.a(null);
         this.ces.setCurrentConnection(null);
         this.ces.reset();
         this.cer.clear();
         this.cet = null;
      }

      if (var1 instanceof fq && !net.badlion.a.db.minecraft.kA().isClient()) {
         if (this.cet == null && !net.badlion.a.db.minecraft.Vt() && net.badlion.a.db.minecraft.Vy() != null) {
            VJ var2 = null;

            for (VJ var4 : net.badlion.a.db.jf.adq()) {
               if (var4.Vy().equals(net.badlion.a.db.minecraft.Vy())) {
                  var2 = var4;
                  break;
               }
            }

            if (var2 == null) {
               var2 = net.badlion.a.db.jf.o("Server", net.badlion.a.db.minecraft.Vy());
            }

            this.cet = var2;
         }

         if (net.badlion.a.db.getInstance().getWrapper().getCurrentConnection() == null) {
            this.ces.a(null);
            this.ces.setCurrentConnection(null);
         }

         if (this.ces != null
            && this.ces.getCurrentConnection() == null
            && (
               this.ces.bCE() == null && net.badlion.a.db.getInstance().getWrapper().getCurrentConnection() != null
                  || this.ces.bCE() != null
                     && net.badlion.a.db.getInstance().getWrapper().getCurrentConnection() != null
                     && !this.ces.bCE().bCG().toString().contains(net.badlion.a.db.getInstance().getWrapper().getCurrentConnection())
            )) {
            this.ces.setCurrentConnection(net.badlion.a.db.getInstance().getWrapper().getCurrentConnection());
         }

         if (this.cbo % 100 == 0) {
            getExecutor().execute(this.ces);
         }

         if (this.ces != null) {
            this.cer = this.ces.bCF();
            this.ceq = 0.0;
            Iterator var6 = this.cer.iterator();
            int var7 = this.rollingAvgSize.intValue() / 5;
            int var8 = 0;

            while (var6.hasNext() && var7 > 0) {
               int var5 = (Integer)var6.next();
               this.ceq += var5;
               var7--;
               var8 += var5 == 0 ? 1 : 0;
            }

            int var9 = this.rollingAvgSize.intValue() / 5 - var8;
            this.ceq /= var9 == 0 ? 1 : var9;
         }

         this.cbo++;
      }

      super.onEvent(var1);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         switch (this.ccT) {
            case TEXT:
               String var14 = String.valueOf(this.bgi());
               this.bYX.setValue(var14);
               this.a(var1, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.bn(this.customModText.bhT(), this.customModText.bhS());
                  this.customModText.a(this.aUF, var1);
                  this.aDZ();
                  if (this.mode == cJ.a.ICON) {
                     byte var2 = 20;
                     this.aDY();
                     this.am(-var2, 3, 4);
                     this.aDZ();
                  }
               } else {
                  this.aDY();
                  switch (this.mode) {
                     case ICON:
                        byte var13 = 0;
                        byte var3 = 0;
                        int var4 = this.ayg();
                        int var5 = this.ayf();
                        this.aUF.c(var13, var3, var4, var5, this.graphicModeSettings.jg());
                        this.am(14, 3, 3);
                        int var6 = this.bgi();
                        if (var6 < 0) {
                           this.a(12, LC.b("Unknown"), this.graphicModeSettings.ji(), 0.5F);
                        } else {
                           this.a(12, var6 + " ms", this.graphicModeSettings.ji(), 0.6F);
                        }
                        break;
                     case TEXT:
                        int var7 = this.bgi();
                        String var8;
                        if (var7 < 0) {
                           var8 = LC.b("Unknown");
                        } else if (this.showPrefix.isTrue()) {
                           if (this.graphicModeSettings.jk().isTrue()) {
                              var8 = LC.b("Ping") + ": " + var7 + " ms";
                           } else {
                              var8 = LC.b("Ping") + " " + var7 + " ms";
                           }
                        } else {
                           var8 = var7 + " ms";
                        }

                        byte var9 = 0;
                        byte var10 = 0;
                        int var11 = this.ayg();
                        int var12 = this.ayf();
                        this.aUF.c(var9, var10, var11, var12, this.graphicModeSettings.jg());
                        this.c(var8, this.graphicModeSettings.ji());
                  }

                  this.aDZ();
               }
         }
      }
   }

   private void c(String var1, aCN var2) {
      this.a(0, var1, var2, 1.0F);
   }

   private void a(int var1, String var2, aCN var3, float var4) {
      this.a(0, var1, new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.renderStringId, var2, var4, var3)});
   }

   private int bgi() {
      return this.gt(false);
   }

   private int gt(boolean var1) {
      if (!var1 && net.badlion.a.db.getInstance().fD().isOpen()) {
         return this.bfE() ? 99 : 999;
      } else if (net.badlion.a.db.minecraft.Vt()) {
         return 0;
      } else {
         return this.useServerPing.isTrue() && this.cet != null ? (int)this.cet.adj() : this.bgm();
      }
   }

   public void bgj() {
      this.ceu = System.currentTimeMillis() + 10000L;
   }

   private void am(int var1, int var2, int var3) {
      net.badlion.a.db.iW.aeq();
      net.badlion.a.db.iW.adT();
      net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      net.badlion.a.db.minecraft.UM().q(cep);
      int var5 = this.bgi();
      byte var4;
      if (var5 < 0) {
         var4 = 5;
      } else if (var5 < 150) {
         var4 = 0;
      } else if (var5 < 300) {
         var4 = 1;
      } else if (var5 < 600) {
         var4 = 2;
      } else if (var5 < 1000) {
         var4 = 3;
      } else {
         var4 = 4;
      }

      if (this.bgl().brj()) {
         float var6 = this.bgl().brd();
         float var7 = 10 * var3;
         float var8 = 40 * var3;
         int var9 = 10 * var3;
         int var10 = 8 * var3;
         int var11 = var4 * 8 * var3;
         float var12 = 1.0F / var7;
         float var13 = 1.0F / var8;
         int var14 = net.badlion.clientcommon.util.W.getChromaColor(var6, var1, var2);
         int var15 = net.badlion.clientcommon.util.W.getChromaColor(var6, var1 + var9, var2);
         int var16 = net.badlion.clientcommon.util.W.getChromaColor(var6, var1 + var9, var2 + var10);
         int var17 = net.badlion.clientcommon.util.W.getChromaColor(var6, var1, var2 + var10);
         float var18 = (var14 >> 24 & 0xFF) / 255.0F;
         float var19 = (var14 >> 16 & 0xFF) / 255.0F;
         float var20 = (var14 >> 8 & 0xFF) / 255.0F;
         float var21 = (var14 & 0xFF) / 255.0F;
         float var22 = (var15 >> 24 & 0xFF) / 255.0F;
         float var23 = (var15 >> 16 & 0xFF) / 255.0F;
         float var24 = (var15 >> 8 & 0xFF) / 255.0F;
         float var25 = (var15 & 0xFF) / 255.0F;
         float var26 = (var16 >> 24 & 0xFF) / 255.0F;
         float var27 = (var16 >> 16 & 0xFF) / 255.0F;
         float var28 = (var16 >> 8 & 0xFF) / 255.0F;
         float var29 = (var16 & 0xFF) / 255.0F;
         float var30 = (var17 >> 24 & 0xFF) / 255.0F;
         float var31 = (var17 >> 16 & 0xFF) / 255.0F;
         float var32 = (var17 >> 8 & 0xFF) / 255.0F;
         float var33 = (var17 & 0xFF) / 255.0F;
         net.badlion.a.db.iW.dg(7425);
         net.badlion.a.db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
         net.badlion.a.db.ja.A(var1, var2 + var10, 0.0).b(0.0, (var11 + var10) * var13).B(var23, var24, var25, var22).endVertex();
         net.badlion.a.db.ja.A(var1 + var9, var2 + var10, 0.0).b(var9 * var12, (var11 + var10) * var13).B(var19, var20, var21, var18).endVertex();
         net.badlion.a.db.ja.A(var1 + var9, var2, 0.0).b(var9 * var12, var11 * var13).B(var31, var32, var33, var30).endVertex();
         net.badlion.a.db.ja.A(var1, var2, 0.0).b(0.0, var11 * var13).B(var27, var28, var29, var26).endVertex();
         net.badlion.a.db.ja.RH();
         net.badlion.a.db.iW.dg(7424);
      } else {
         net.badlion.clientcommon.util.W.a(this.bgk());
         net.badlion.a.db.iY.b(var1, var2, 0.0F, var4 * 8 * var3, 10 * var3, 8 * var3, 10 * var3, 40 * var3);
         net.badlion.clientcommon.util.W.aeq();
      }
   }

   @Override
   public net.badlion.a.f aDS() {
      return this.ccT == gb.TEXT ? super.aDS() : this.mode.defaultBox;
   }

   public void e(Event var1) {
      if (System.currentTimeMillis() < this.ceu) {
         this.onEvent(var1);
      } else if (!this.isEnabled()) {
         this.ces.a(null);
         this.ces.setCurrentConnection(null);
         this.ces.reset();
         this.cer.clear();
         this.cet = null;
      }
   }

   private net.badlion.clientcommon.util.U bgk() {
      return this.bgl().Ay();
   }

   private aCN bgl() {
      int var1 = this.bgi();
      if (var1 <= 0 || this.ceq == 0.0) {
         return this.foregroundColor;
      } else if (this.pingSpikeDetector.isFalse()) {
         return this.foregroundColor;
      } else if (var1 > this.ceq * (1.0 + this.largeThreshold.getValue() / 100.0)) {
         return this.largeColor;
      } else {
         return var1 > this.ceq * (1.0 + this.mediumThreshold.getValue() / 100.0) ? this.mediumColor : this.foregroundColor;
      }
   }

   private int bgm() {
      try {
         return this.cer.getFirst();
      } catch (Exception var2) {
         return -1;
      }
   }

   public VJ bgn() {
      return this.cet;
   }

   public void d(VJ var1) {
      this.cet = var1;
   }

   public static Executor getExecutor() {
      if (Qz == null) {
         Qz = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Ping Thread").build());
      }

      return Qz;
   }

   public static int bgo() {
      cJ var0 = net.badlion.a.db.getInstance().getActiveModProfile().getShowPing();
      var0.bgj();
      return var0.gt(true);
   }

   private static enum a {
      ICON(130, 30),
      TEXT(128, 24);

      final transient net.badlion.a.f defaultBox;
      transient int x;
      transient int y;

      private a(int var3, int var4) {
         this.defaultBox = new net.badlion.a.b(net.badlion.a.l.MIDDLE_CENTER, 0.0F, 0.0F, var3, var4, 1920, 1080);
         this.x = var3;
         this.y = var4;
      }
   }
}
