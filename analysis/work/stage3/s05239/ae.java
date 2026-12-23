package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.Optional;
import net.badlion.a.KD;
import net.badlion.a.KF;
import net.badlion.a.KG;
import net.badlion.a.KI;
import net.badlion.a.KJ;
import net.badlion.a.KK;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiQ;
import net.badlion.a.ais;
import net.badlion.a.alo;
import net.badlion.a.aoH;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.util.bv;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ae extends aiQ {
   private static final Vg bJn = db.minecraft.UW().b(Vl.FEATHER);
   @aBP
   @aiM
   private MutableBoolean enableQuiverDisplay = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean iconOnly = new MutableBoolean(false);
   @aBP
   @aiM
   private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
   private final transient KF bJo;
   private final transient KJ bJp;
   private final transient Ky bHD;
   private transient String bmf;

   public ae() {
      super("QuiverDisplay", aiO.HUD_START);
      this.bHD = new KD(
            new KI(
                  new KG(KG.a.CENTER)
                     .b(this.bJo = new KF(bJn).j(() -> this.iconOnly.isTrue() ? 3.0 : 1.25).k(0.4).k(() -> this.iconOnly.isTrue()))
                     .b(new KK(this.bJp = new KJ().r(() -> LC.b("No Arrows Found"))).v(() -> this.iconOnly.isTrue()))
               )
               .bz(1.0F)
         )
         .g(() -> this.backgroundColor);
      this.bmf = "";
   }

   @Override
   protected net.badlion.a.f aDX() {
      return new net.badlion.a.d(net.badlion.a.l.TOP_RIGHT, 0.9953125F, 0.56666666F, 2.0F);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Quiver Display"), this.enableQuiverDisplay, var1x -> var1.run()), this.aDV(), var1)
         .b(this.enableQuiverDisplay.isTrue(), new Zh(LC.b("Compact Mode"), this.iconOnly), new Zs(LC.b("Background Color"), this.backgroundColor));
   }

   @aiG
   private void a(fC var1) {
      this.e(this.bHD);
   }

   @aiG
   private void k(fT var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         Vg var3 = var2.YF().cJ(8);
         if (!var3.isEmpty()) {
            Ve var4 = var3.kC();
            if (var4 != null && var4.aaB().orElse(null) == Vl.FEATHER) {
               String var5 = "Active Arrow:";
               String var6 = var3.dB(false).stream().filter(var1x -> WY.getTextWithoutFormattingCodes(var1x).contains(var5)).findFirst().orElse(null);
               if (var6 != null) {
                  String var7 = var6.replace(var5, "").trim();
                  this.bJp.cL(var7.replace(" Arrow", ""));
                  String[] var8 = WY.getTextWithoutFormattingCodes(var7).split("\\(");
                  String var9 = var8[0].trim();
                  if (var8.length == 2) {
                     try {
                        int var10 = Integer.parseInt(var8[1].replace(")", "").replace(",", ""));
                        this.bJo.cK(bv.aJ(var10));
                     } catch (NumberFormatException var11) {
                     }
                  } else {
                     this.bJo.cK("");
                  }

                  if (ais.bhx.aGh() && !var9.equals(this.bmf)) {
                     Optional var12 = ais.bhx.aFK().values().stream().filter(var1x -> var1x.aSf().equals(var9)).map(aoH::BB).findFirst();
                     if (var12.isPresent()) {
                        this.bJo.d((Vg)var12.get());
                        this.bmf = var9;
                     } else {
                        this.bJo.d(bJn);
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public String aDP() {
      return LC.b("Quiver Display");
   }

   @Override
   public void disable() {
      this.enableQuiverDisplay.setFalse();
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && !asw.isInTheRift() && this.enableQuiverDisplay.isTrue();
   }
}
