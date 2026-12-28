package net.badlion.a;
import mc.*;


import java.util.concurrent.atomic.AtomicReference;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class Tr {
   static org.apache.logging.log4j.Logger LC() {
      return LOGGER;
   }


   static PP a(Tr var0) {
      return var0.aJI;
   }

   static void a(Tr var0, Qd var1) {
      var0.b(var1);
   }

   private static final Logger LOGGER = LogManager.getLogger(Tr.class);
   private static final Um<Integer> aJZ = new Ts();
   private static final Um<Boolean> aKa = new TD();
   private static final Um<Boolean> aKb = new TG();
   private static final Um<Float> aKc = new TH();
   private static final Um<Float> aKd = new TI();
   private static final Um<Float> aKe = new TJ();
   private static final Um<Tr.a> aKf = new TK();
   private static final Ui<Tr.a> aKg = new TL();
   private static final Um<Tr.a> aKh = new TM();
   private static final Ui<Tr.a> aKi = new Tt();
   private int y = 15;
   private final PP aJI;

   public Tr(Wr var1) {
      Uh var2 = PP.aGA;
      this.aJI = db.jd.abS().Tn().dw(var2.translate("of.options.shadersTitle"));
      AtomicReference var3 = new AtomicReference();
      PP.a var4 = PP.a.aGK;
      Qk var5 = this.aJI.a(new Tu(this, var4), 35, 45);
      Qd var6 = (Qd)this.aJI
         .a(var2.translate("of.options.shaders.shaderOptions"), new Qa(-var4.width / 2 - 10, -13).TG().TF().TB(), var4, new Tv(this, var3))
         .Tp();
      this.b(var6);
      Ql var7 = null;
      Ql var8 = null;

      for (aMQ var10 : db.jV.bGA()) {
         Ql var11 = new Ql(var10.cRw);
         var5.a(var11);
         if (db.jV.bGz() == var10) {
            var7 = var11;
         }

         if (var10 == aMJ.cRl) {
            var8 = var11;
         }
      }

      var5.f(new Tw(this, var6));
      if (!aKC.bEz()) {
         var5.dy(LC.b("Support for shaders is work in progress"));
      }

      var5.c(var7 == null ? var8 : var7);
      this.aJI.a(var2.translate("of.options.shaders.shadersFolder"), new Qa(10, -13).TG().TA(), var4, new Tx(this));
      this.aJI.a("", new Qa(10 + var4.width, -13).TG().TA(), PP.a.aGN, new Ty(this));
      this.aJI.a(gP.yV, new Qa(20 + var4.width, -12).TG().TB(), new PP.a(PP.a.aGN.width - 8, PP.a.aGN.height - 8));
      this.aJI.a(var2.translate("gui.done"), new Qa(0, -13).TG().TB().TC(), var4, new Tz(this, var1));
      String var23 = "OpenGL: " + GL11.glGetString(7938) + ", " + GL11.glGetString(7936) + ", " + GL11.glGetString(7937);
      if (db.minecraft.UO().cq(var23) + 3 >= db.minecraft.UJ()) {
         this.aJI.b(var23, 8421504, new Qa(3, -35).TA().TG());
      } else {
         this.aJI.b(var23, 8421504, new Qa(0, -35).TC().TB().TG());
      }

      Boolean[] var24 = new Boolean[]{Boolean.TRUE, Boolean.FALSE};
      Float[] var25 = new Float[]{0.5F, 0.6F, 0.66F, 0.75F, 0.83F, 0.9F, 1.0F, 1.16F, 1.33F, 1.5F, 1.66F, 1.8F, 2.0F};
      Qd var12 = this.a(new Integer[]{0, 2, 4}, 0, aJZ, this.dB("antialiasingLevel"), "ANTIALIASING", 7);
      Qd var13 = this.a(var24, true, aKa, this.dB("normalMapEnabled"), "NORMAL_MAP", 7);
      Qd var14 = this.a(var24, true, aKb, this.dB("specularMapEnabled"), "SPECULAR_MAP", 7);
      Qd var15 = this.a(var25, 1.0F, aKc, this.dB("renderResMul"), "RENDER_RES_MUL", 8);
      Qd var16 = this.a(var25, 1.0F, aKd, this.dB("shadowResMul"), "SHADOW_RES_MUL", 8);
      Qd var17 = this.a(new Float[]{0.5F, 1.0F, 2.0F}, 1.0F, aKe, this.dB("handDepthMul"), "HAND_DEPTH_MUL", 8);
      Qd var18 = this.a(Tr.a.values(), Tr.a.DEFAULT, aKf, aKg, "OLD_HAND_LIGHT", 7);
      Qd var19 = this.a(Tr.a.values(), Tr.a.DEFAULT, aKh, aKi, "OLD_LIGHTING", 8);
      if (var5.TV() != null) {
         var12.setDisabled(true);
         var13.setDisabled(true);
         var14.setDisabled(true);
         var15.setDisabled(true);
         var16.setDisabled(true);
         var17.setDisabled(true);
         var18.setDisabled(true);
         var19.setDisabled(true);
         var6.setDisabled(true);
      }

      var12.s(db.getInstance().fM().C("antialiasingLevel", 0));
      var13.s(db.getInstance().fM().q("normalMapEnabled", true));
      var14.s(db.getInstance().fM().q("specularMapEnabled", true));
      var15.s(db.getInstance().fM().f("renderResMul", 1.0F));
      var16.s(db.getInstance().fM().f("shadowResMul", 1.0F));
      var17.s(db.getInstance().fM().f("handDepthMul", 0.125F));
      String var20 = db.getInstance().fM().ac("oldHandLight", "default");
      String var21 = db.getInstance().fM().ac("oldLighting", "default");
      var18.s("default".equals(var20) ? Tr.a.DEFAULT : ("true".equals(var20) ? Tr.a.ON : Tr.a.OFF));
      var19.s("default".equals(var21) ? Tr.a.DEFAULT : ("true".equals(var21) ? Tr.a.ON : Tr.a.OFF));
      this.aJI.b(new TA(this, var1));
      this.aJI.b(new TB(this));
      PO var22 = this.aJI.Tq();
      var22.setId("shaders");
      var3.set(var22);
      db.minecraft.k(((PO)var3.get()).dd());
   }

   private void b(Qd var1) {
      aMQ var2 = db.jV.bGz();
      var1.setDisabled(var2 == aMJ.cRl || var2 == aMJ.cRm);
   }

   private Qa a(PP.a var1) {
      return new Qa(-var1.width - 10, this.y = this.y + var1.height).TF();
   }

   private <V> Qd<V> a(V[] var1, V var2, Um<V> var3, Ui<V> var4, String var5, int var6) {
      PP.a var7 = PP.a.aGK;
      AtomicReference var8 = new AtomicReference();
      TC<V> var9 = new TC<>(this, var2, var8, var4);
      Qd var10 = (Qd)this.aJI.b(this.a(var7), var7, var1, var3, var9).a(false, PP.h("of.options.shaders." + var5, var6)).Tp();
      var8.set(var10);
      var10.c(new TE(this, var10, var9));
      return var10;
   }

   private <V> Ui<V> dB(String var1) {
      return new TF(this, var1);
   }

   static enum a  {
      ON("options.on"),
      OFF("options.off"),
      DEFAULT("Default");

      private final String display;

      private a(String var3) {
         this.display = var3;
      }

      @Override
      public String toString() {
         return PP.aGA.translate(this.display);
      }
   }
}
