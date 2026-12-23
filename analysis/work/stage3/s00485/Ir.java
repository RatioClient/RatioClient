package net.badlion.a;
import mc.*;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.stream.IntStream;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class Ir extends Iq<Ir> {
   private final aND akW = new aND(0.0F, 40.0F);
   private final MutableInt akX = new MutableInt(-1);
   private DecimalFormat akY = new DecimalFormat("0.##");
   private boolean akZ = true;
   private boolean ala = false;

   public Ir(Iq.a var1) {
      super(var1);
      this.bT("lite-transparent-slider");
      this.a(new Kc[]{Kc.TICK, Kc.MOUSE_HOVER});
      this.aH(2);
   }

   public Ir(MutableDouble var1) {
      this(new Is(var1));
      this.aQ(var1.getValue().floatValue());
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.akW.update();
      gM var2 = this.nv();
      Jl var3 = var2.os();
      Jg var4 = var2.op();
      Ji var5 = var2.oe();
      float var6 = this.height * 2.0F;
      float var7 = this.Gs() + this.akW.bHo() * this.Gt() - var6 / 2.0F;
      float var8 = this.y - (var6 - this.height) / 2.0F;
      gI.a(this.x, this.y, this.width, this.height, var5, var3.Ic());
      gI.a(this.x, this.y, var7 + var6 / 2.0F - this.x, this.height, var5, var3.Je());
      gI.b(var7, var8, var6, var6, var6 / 2.0F, var3.HT());
      if (this.akZ && (this.ala || this.sliding)) {
         this.a(var3, var4, var5, var2.om());
      }

      this.a(var2.op(), var5);
   }

   private void a(Jl var1, Jg var2, Ji var3, Jm var4) {
      MT var5 = var4.Jj();
      net.badlion.clientcommon.util.U var6 = var4.getTextColor().Ay();
      float var7 = var4.Ji();
      String var8 = this.akY.format(this.value);
      float var9 = db.customFontManager.a(var5, (float)((int)var7), var8);
      float var10 = var9 / 2.0F;
      float var11 = 4.0F;
      float var12 = this.height * 2.0F;
      float var13 = this.Gs() + this.akW.bHo() * this.Gt() - var10;
      float var14 = this.y - var12 - var11;
      float var15 = var13 - var11;
      float var16 = var14 - var7 / 2.0F - var11;
      float var17 = var9 + var11 * 2.0F;
      float var18 = var7 + var11 * 2.0F;
      gI.a(var15, var16, var17, var18, var3, var1.Ic());
      gI.a(var15, var16, var17, var18, var2);
      db.customFontManager
         .a(this.Hv, this.Wf, this.akX, var5, var13, var14, var7, var8, MO.DESCENT, MO.ASCENT, var6.getRed(), var6.getGreen(), var6.getBlue(), var6.getAlpha());
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      this.ala = this.ai(var1, var2);
      return super.d(var1, var2, var3);
   }

   @Override
   protected float Gs() {
      return this.x + this.height;
   }

   @Override
   protected float Gt() {
      return this.width - this.height * 2.0F;
   }

   @Override
   protected boolean ag(int var1, int var2) {
      return this.ai(var1, var2) ? true : super.ag(var1, var2);
   }

   private boolean ai(int var1, int var2) {
      float var3 = this.height * 2.0F;
      float var4 = this.x + this.akW.bHo() * this.width - var3 / 2.0F;
      float var5 = this.y - (var3 - this.height) / 2.0F;
      return net.badlion.clientcommon.util.ap.b(var1, var2, var4, var5, var3, var3);
   }

   @Override
   public void tick() {
      this.akW.g(this.Ar());
   }

   public Ir aQ(float var1) {
      super.aN(var1);
      if (!this.Gr()) {
         this.akW.h(this.Ar());
      }

      this.akW.g(this.Ar());
      return this;
   }

   public Ir aR(float var1) {
      String var2 = Float.toString(var1);
      int var3 = new BigDecimal(var2).scale();
      StringBuilder var4 = new StringBuilder("0.");
      IntStream.range(0, var3).forEach(var1x -> var4.append('#'));
      this.akY = new DecimalFormat(var4.toString());
      return (Ir)super.aM(var1);
   }

   public Ir cz(boolean var1) {
      this.akZ = var1;
      return this;
   }

   private float Ar() {
      return (this.value - this.aeQ) / (this.aeR - this.aeQ);
   }
}
