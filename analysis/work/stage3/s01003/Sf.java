package net.badlion.a;
import mc.*;

import java.util.concurrent.atomic.AtomicReference;

public class Sf {
   private static final Um<Integer> aIP = new Sg();
   private static final Ui<Integer> aIQ = new Sr();
   private static final Up aIR = new SD(true);
   private static final Um<Float> aIS = new SM();
   private static final Ui<Float> aIT = new SN();
   private static final Um<Float> aIU = new SO();
   private static final Ui<Float> aIV = new SP();
   private static final Um<Float> aIW = new SQ();
   private static final Ui<Float> aIX = new SR();
   private static final Um<Integer> aIY = new Sh();
   private static final Ui<Integer> aIZ = new Si();
   private static final Um<Float> aJa = new Sj();
   private static final Ui<Float> aJb = new Sk();
   private static final Um<Integer> aJc = new Sl();
   private static final Um<Integer> aJd = new Sm();
   private static final Ui<Integer> aJe = new Sn();
   private static final Um<Float> aJf = new So();
   private static final Ui<Float> aJg = new Sp();
   private static final Um<Boolean> aJh = new Sq();
   private static final Ui<Boolean> aJi = new Ss();
   private static final Um<Integer> aJj = new St();
   private static final Ui<Integer> aJk = new Su();
   private static final Um<Boolean> aJl = new Sw();
   private static final Ui<Boolean> aJm = new Sx();
   private int y;
   private boolean aJn;
   public final AtomicReference<Wr> aJo = new AtomicReference<>();
   public final Wr aJp;

   public Sf(Wr var1) {
      this.aJp = var1;
      PP var2 = db.jd.abS();
      var2.Tn();
      var2.b(new Sz(this)).b(new Sy(this));
      this.y = 54;
      this.aJn = true;
      var2.b("Betterframes 1.5 - Badlion Client", 8421504, new Qa(3, -11).TG());
      var2.cx(30).a(PP.aGA.translate("options.videoTitle"), -1, new Qa(0, 19).TC().TB());
      PY var3 = var2.b(this.k(false, false), PP.a.aGH, new Integer[]{0, 1, 2}, aIP, aIQ).a(aIR).Tp();
      PY var4 = var2.a(this.k(false, false), PP.a.aGH, 2.0F, Ue() ? 32.0F : 16.0F, true, aIS, aIT).Tp();
      PY var5 = var2.b(this.k(false, false), PP.a.aGH, db.getInstance().fr().is1_19_3AndUp() ? new Integer[]{0, 1} : new Integer[]{0, 1, 2}, aIY, aIZ).Tp();
      PY var6 = var2.a(this.k(false, false), PP.a.aGH, 5.0F, Ue() ? 32.0F : 16.0F, true, aIU, aIV).Tp();
      PY var7 = var2.a(this.k(false, false), PP.a.aGH, 0.0F, 100.0F, true, aIW, aIX).a(false, PP.h("of.options.AO_LEVEL", 4)).Tp();
      ((Qg)var7).e(new SA(this));
      PY var8 = var2.a(this.k(false, false), PP.a.aGH, 0.0F, 260.0F, true, aJa, aJb).Tp();
      AtomicReference var9 = new AtomicReference();
      SB var10 = new SB(this, var9);
      SC var11 = new SC(this, var10);
      PY var12 = var2.b(this.k(false, false), PP.a.aGH, Ud(), aJc, var11).Tp();
      var9.set(var12);
      ((Qd)var12).c(new SE(this, var12, var11));
      PY var13 = var2.b(this.k(false, false), PP.a.aGH, new Boolean[]{false, true}, aJh, aJi).Tp();
      PY var14 = var2.a(this.k(false, false), PP.a.aGH, 0.0F, 100.0F, true, aJf, aJg).Tp();
      PY var15 = var2.b(this.k(false, false), PP.a.aGH, new Integer[]{0, 1, 2}, aJd, aJe).Tp();
      PY var16 = var2.b(this.k(false, false), PP.a.aGH, new Integer[]{0, 1, 2}, aJj, aJk).a(false, PP.h("of.options.DYNAMIC_LIGHTS", 7)).Tp();
      PY var17 = var2.b(this.k(false, false), PP.a.aGH, new Boolean[]{false, true}, aJl, aJm).Tp();
      var17.b(false, PP.h("of.options.DYNAMIC_FOV", 5));
      var2.a(PP.aGA.translate("of.options.shaders"), this.k(false, true), PP.a.aGH, new SF(this));
      var2.a(PP.aGA.translate("of.options.quality"), this.k(false, true), PP.a.aGH, new SG(this));
      var2.a(PP.aGA.translate("of.options.details"), this.k(false, true), PP.a.aGH, new SH(this));
      var2.a(PP.aGA.translate("of.options.performance"), this.k(false, true), PP.a.aGH, new SI(this));
      var2.a(PP.aGA.translate("of.options.animations"), this.k(false, true), PP.a.aGH, new SJ(this));
      var2.a(PP.aGA.translate("of.options.other"), this.k(false, true), PP.a.aGH, new SK(this));
      this.y += 2;
      var2.a(PP.aGA.translate("gui.done"), this.k(true, true), PP.a.aGI, new SL(this, var2, var1));
      ((Qd)var3).cB(db.minecraft.getGameSettings().ahG());
      ((Qi)var4).c((float)db.minecraft.getGameSettings().agq());
      ((Qd)var5).cB(db.minecraft.getGameSettings().ahI());
      ((Qi)var6).c((float)db.minecraft.getGameSettings().agr());
      ((Qi)var7).c(db.getInstance().fK().f("ofAoLevel", 1.0F) * 100.0F);
      ((Qi)var8).c(db.minecraft.getGameSettings().ahJ() ? 0.0F : db.minecraft.getGameSettings().agp());
      ((Qd)var12).cB(db.minecraft.getGameSettings().aho());
      ((Qd)var13).cB(db.minecraft.getGameSettings().ahO() ? 1 : 0);
      ((Qi)var14).c(db.minecraft.getGameSettings().ahn() * 100.0F);
      ((Qd)var15).cB(db.minecraft.getGameSettings().ahL());
      ((Qd)var16).s(db.getInstance().fK().C("ofDynamicLights", 3));
      ((Qd)var17).s(db.getInstance().fK().q("ofDynamicFov", true));
      PO var18 = var2.Tq();
      this.aJo.set(var18.dd());
      db.minecraft.k(this.aJo.get());
   }

   private Qa k(boolean var1, boolean var2) {
      Qa var3 = new Qa(var1 ? 0 : (this.aJn ? -80 : 80), this.y);
      var3.TB();
      var3.TC();
      if (!var1) {
         this.aJn = !this.aJn;
      }

      if (var1 || this.aJn) {
         this.y += 21;
      }

      return var3;
   }

   private static Integer[] Ud() {
      int var0 = db.minecraft.UH();
      int var1 = db.minecraft.UI();
      int var2 = 1;

      while (var2 != 0 && var2 < var0 && var2 < var1 && var0 / (var2 + 1) >= 320 && var1 / (var2 + 1) >= 240) {
         var2++;
      }

      if (db.minecraft.isUnicode() && var2 % 2 != 0) {
         var2++;
      }

      Integer[] var3 = new Integer[var2 + 1];

      for (int var4 = 0; var4 <= var2; var4++) {
         var3[var4] = var4;
      }

      return var3;
   }

   private static boolean Ue() {
      for (String var3 : new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"}) {
         String var4 = System.getProperty(var3);
         if (var4 != null && var4.contains("64")) {
            return Runtime.getRuntime().maxMemory() >= 1000000000L;
         }
      }

      return false;
   }
}
