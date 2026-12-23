package net.badlion.a;
import mc.*;

import java.io.InputStream;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBi {
   private static final aCN cro = aCN.afV;
   private static final aCN crp = new aCN(-7303024);
   private static final Logger LOGGER = LogManager.getLogger(aBi.class);
   private static final int crq = 6;
   private aBi.c crr;
   private int width = 1920;
   private int height = 1080;
   private int time;

   public void init() {
      aBS var2 = db.getInstance().fr();
      boolean var3 = true;

      for (WK var5 : db.minecraft.UZ().acC()) {
         if (!var5.aiA()) {
            String var6 = "textures/gui/title/background/panorama_0.png";

            try (InputStream var7 = var5.s(db.jd.dY(var6))) {
               if (var7 != null) {
                  var3 = false;
                  break;
               }
            } catch (Exception var21) {
            }
         }
      }

      String var1;
      if (var3) {
         var1 = "blc/textures/gui/title/background/";
      } else if (var2.is1_18AndUp()) {
         var1 = "blc/textures/gui/title/background/1.18/";
      } else if (var2.is1_17AndUp()) {
         var1 = "blc/textures/gui/title/background/1.17/";
      } else if (var2.is1_16AndUp()) {
         var1 = "blc/textures/gui/title/background/1.16/";
      } else if (var2.is1_15AndUp()) {
         var1 = "blc/textures/gui/title/background/1.15/";
      } else {
         var1 = "textures/gui/title/background/";
      }

      WJ[] var22 = new WJ[6];

      for (int var23 = 0; var23 < 6; var23++) {
         var22[var23] = db.jd.dY(var1 + "panorama_" + var23 + ".png");
      }

      this.crr = new aBi.b(var22);
      if (yk.future != null) {
         yk.future.a(new aBj(this));
      }
   }

   public void bM(int var1, int var2) {
      this.width = var1;
      this.height = var2;
   }

   public void bpN() {
      this.time++;
   }

   public void h(int var1, int var2, float var3) {
      int var4 = this.width;
      int var5 = this.height;
      Wf var6 = db.ja;
      VY var7 = db.iW;
      net.badlion.clientcommon.util.aF.matrixMode(5889);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.identity();
      net.badlion.clientcommon.util.aF.glPerspective(80.0F, (float)var4 / var5, 0.05F, 10.0F);
      net.badlion.clientcommon.util.aF.updateProjectionMatrix();
      net.badlion.clientcommon.util.aF.matrixMode(5888);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.identity();
      net.badlion.clientcommon.util.aF.glRotatef(180.0F, 1.0F, 0.0F, 0.0F);
      var7.adZ();
      var7.adS();
      var7.aej();
      var7.dM(false);
      var7.n(770, 771, 1, 0);
      var7.b(true, true, true, false);
      aBi.c var8 = this.crr;
      float var9 = this.time;
      net.badlion.clientcommon.util.aF.glRotatef((float)Math.sin((var9 + var3) / 400.0F) * 25.0F, 1.0F, 0.0F, 0.0F);
      net.badlion.clientcommon.util.aF.glRotatef(-(var9 + var3) * 0.1F, 0.0F, 1.0F, 0.0F);
      aCN var10 = db.eX() ? crp : cro;
      net.badlion.clientcommon.util.U var11 = var10.Ay();

      for (int var12 = 0; var12 < 6; var12++) {
         if (var12 != 0) {
            net.badlion.clientcommon.util.aF.glPushMatrix();
         }

         var8.hF(var12);
         var8.hG(var12);
         var6.a(7, Wf.a.POSITION_TEX_COLOR);
         var6.A(-1.0, -1.0, 1.0).b(0.0, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
         var6.A(1.0, -1.0, 1.0).b(1.0, 0.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
         var6.A(1.0, 1.0, 1.0).b(1.0, 1.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
         var6.A(-1.0, 1.0, 1.0).b(0.0, 1.0).p(var11.getRed(), var11.getGreen(), var11.getBlue(), var11.getAlpha()).endVertex();
         var6.RH();
         if (var12 != 0) {
            net.badlion.clientcommon.util.aF.glPopMatrix();
         }
      }

      float var13 = var8.hH(0);
      if (var13 > 0.0F) {
         if (WF.aie()) {
            db.js.a(var13, 0, 0, var4, var5);
         } else {
            db.js.an(var13);
         }
      }

      net.badlion.clientcommon.util.aF.glPopMatrix();
      net.badlion.clientcommon.util.aF.matrixMode(5889);
      net.badlion.clientcommon.util.aF.glPopMatrix();
      db.iW.aeQ();
      net.badlion.clientcommon.util.aF.matrixMode(5888);
      var7.dM(true);
      var7.aei();
      var7.adY();
      var7.b(true, true, true, true);
   }

   private static final class a implements aBi.c {
      private final List<ye> cru;

      a(List<ye> var1) {
         this.cru = var1;
      }

      @Override
      public void hF(int var1) {
         switch (this.cru.get(var1).kJ()) {
            case WEST:
               net.badlion.clientcommon.util.aF.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
               break;
            case NORTH:
               net.badlion.clientcommon.util.aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
               break;
            case EAST:
               net.badlion.clientcommon.util.aF.glRotatef(270.0F, 0.0F, 1.0F, 0.0F);
               break;
            case UP:
               net.badlion.clientcommon.util.aF.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
               break;
            case DOWN:
               net.badlion.clientcommon.util.aF.glRotatef(270.0F, 1.0F, 0.0F, 0.0F);
         }
      }

      @Override
      public void hG(int var1) {
         ye var2 = this.cru.get(var1);
         if (!var2.yO()) {
            var2.aC(true);
            var2.init();
         }

         db.jl.c(var2.getTextureKey());
      }

      @Override
      public float hH(int var1) {
         return this.cru.get(0).yS();
      }
   }

   private static final class b implements aBi.c {
      private final WJ[] crv;

      b(WJ[] var1) {
         this.crv = var1;
      }

      @Override
      public void hF(int var1) {
         switch (var1) {
            case 1:
               net.badlion.clientcommon.util.aF.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 2:
               net.badlion.clientcommon.util.aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 3:
               net.badlion.clientcommon.util.aF.glRotatef(-90.0F, 0.0F, 1.0F, 0.0F);
               break;
            case 4:
               net.badlion.clientcommon.util.aF.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
               break;
            case 5:
               net.badlion.clientcommon.util.aF.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
         }
      }

      @Override
      public void hG(int var1) {
         db.minecraft.UM().q(this.crv[var1]);
      }

      @Override
      public float hH(int var1) {
         return 3.0F;
      }
   }

   private interface c {
      void hF(int var1);

      void hG(int var1);

      float hH(int var1);
   }
}
