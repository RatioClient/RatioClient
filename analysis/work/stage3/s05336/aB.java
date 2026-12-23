package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.AO;
import net.badlion.a.IR;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.LC;
import net.badlion.a.PO;
import net.badlion.a.PP;
import net.badlion.a.Qa;
import net.badlion.a.Up;
import net.badlion.a.Vq;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.ZU;
import net.badlion.a.ZV;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.NotNull;

public class aB extends bF {
   private transient auh aUF = new auh(this);
   @aBP
   private MutableBoolean tallerMod = new MutableBoolean(false);
   @aBP
   @Deprecated
   private int color = -65536;
   @aBP
   @ZU(
      apb = 4,
      apc = ZV.COLOR_MODCOLOR,
      apd = {"color"}
   )
   private aCN modColor = new aCN(-1);
   private transient long cbw = 0L;
   private transient int cbx = 50;

   public aB() {
      super("Example", "Example mod for testing gui editing", false);
      this.a(new gb[]{gb.GRAPHICS});
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.5F, 0.5F, 100.0F, 100.0F, 1920, 1080));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      super.a(var3, var2);
      String var4 = LC.b("Show Test Menu");
      var3.a(YJ.GENERAL).b(var4, ((AO)((AO)((AO)new AO(var4).bT("mod-option-button")).bV("shouldStop")).a(new Jc().a(Jd.NEW_USER))).f(new aC(this)));
      String var5 = LC.b("Show McGuiBuilder example");
      var3.a(YJ.GENERAL).b(var5, ((AO)((AO)((AO)new AO(var5).bT("mod-option-button")).bV("shouldNeverStop")).a(new Jc())).f(new aD(this)));
      return var3.r(this);
   }

   @Override
   public void init() {
      this.getGraphicModeSettings().jg().d(aCN.a.CHROMA);
      net.badlion.a.db.minecraft.Vl().a(new aB.a(null));
      super.init();
   }

   @Override
   public void reset() {
      this.tallerMod.setValue(false);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fq && this.isEnabled()) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.cbw > 2000L) {
            this.cbw = var2;
            this.cbx = ThreadLocalRandom.current().nextInt(35, 100);
         }
      } else if (var1 instanceof fC) {
         this.eF(((fC)var1).lw());
      }
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         boolean var2 = !net.badlion.a.db.jn.Mm() || var1;
         this.c(this.cbx, this.ayf(), var2);
         this.aUF.c(0.0F, 0.0F, this.cbx, this.ayf(), this.getGraphicModeSettings().jg());
         this.fe(var2);
      }
   }

   public void bes() {
      AtomicReference var1 = new AtomicReference();
      PP var2 = net.badlion.a.db.jd.abS();
      PO var3 = var2.dw("This is a title")
         .Tn()
         .a("This is a label", new Qa(10, 10))
         .a("ඞ", 13369344, new Qa(0, -10).TE().TB())
         .a(true, "Sus!")
         .a("This is a colored label", 16711680, new Qa(10, 20))
         .a(Up.dF("Some long text here"))
         .cx(3)
         .a("Hover me!", new Qa(0, 25).TE().TB(), PP.a.aGL, null)
         .a(false, "This is a tooltip.", "Line two", "Line three")
         .b("Value: ", new Qa(0, 45).TE().TB(), PP.a.aGJ, new String[]{"One", "Two", "Three"}, null)
         .b(new Qa(0, 65).TE().TB(), PP.a.aGH, new Integer[]{16711680, 65280, 255}, new aJ(this, var1), null)
         .a("Value: ", new Qa(10, 50), PP.a.aGJ, 0.0F, 50.0F, false, null)
         .a(false, "If truncateDecimals is false, the decimals get cut off to ", "two places")
         .a("Truncated Value: ", new Qa(10, 75), PP.a.aGH, 0.0F, 50.0F, true, null)
         .a("Selected value: ", new Qa(10, 100), PP.a.aGH, new String[]{"One", "Two", "Three", "Four", "Five"}, null)
         .a("X", new Qa(-25, 5).TF(), PP.a.aGN, new aI(this, var2))
         .a("~~~~~~", new Qa(new aH(this)))
         .a(new aG(this, true))
         .b(new aF(this))
         .b(new aE(this))
         .Tq();
      var1.set(var3);
      net.badlion.a.db.minecraft.k(var3.dd());
   }

   private static class a implements Vq.a {
      private a() {
      }

      @Override
      public String getCommandName() {
         return "pet_emote";
      }

      @Override
      public int abK() {
         return 0;
      }

      @Override
      public String abL() {
         return "/" + this.getCommandName() + "katana,drone";
      }

      @Override
      public List<String> abM() {
         return new ArrayList<>();
      }

      @Override
      public void i(String[] var1) {
         String var2 = var1[0];
         net.badlion.a.db.minecraft.UP().Zr().lx(var2);
      }

      @NotNull
      @Override
      public List<String> j(String[] var1) {
         return new ArrayList<>();
      }

      @Override
      public boolean isEnabled() {
         return true;
      }
   }
}
