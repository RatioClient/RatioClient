package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.badlion.clientcommon.event.Event;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

@aBX(
   bpW = "4.3.2"
)
public class atS extends net.badlion.clientcommon.mods.render.bF {
   private static List<atR> cfB;
   @aBP
   private atS.a alignment = atS.a.RIGHT;
   @aBP
   private atS.b mode = atS.b.NORMAL;
   private final transient auh aUF = new auh(this);
   private final transient List<atR> cfC = new ArrayList<>();
   private transient String map = null;
   private final transient net.badlion.clientcommon.util.bU cfD = new net.badlion.clientcommon.util.bU(4);
   private final transient Vector3f cfE = new Vector3f();
   private final transient aCN color = new aCN();
   private transient float cfF;
   private transient int cfG = 20;

   public atS() {
      super(LC.cW("Teams Display"), LC.cW("Show your Bedwars team members' health on screen"), "Bedwars Teams", false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(128, 128);
      this.setSection(ayT.cos);
      this.a(new gb[]{gb.GRAPHICS});
      this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.5F, 0.5F, 234.0F, 40.0F, 1920, 1080));
      this.ccY = false;
      this.ccW = false;
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Ze<>(LC.b("Mode"), this.mode, atS.b.values(), var1x -> {
         this.mode = var1x;
         this.refreshSettingsPage();
      }), this.mode == atS.b.MINIMALISTIC ? null : new Ze<>(LC.b("Alignment"), this.alignment, atS.a.values(), var1x -> this.alignment = var1x));
      return var3.r(this);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
      if (cfB == null) {
         cfB = Collections.singletonList(new atQ(db.minecraft.lT().getUsername(), db.minecraft.lT().getPlayerUUID()));
      }
   }

   @Override
   public void reset() {
      this.clear();
      this.alignment = atS.a.RIGHT;
      this.mode = atS.b.NORMAL;
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fo && ((fo)var1).lb()) {
         this.cfG = 20;
      }

      if (this.apH()) {
         super.onEvent(var1);
         if (var1 instanceof fT) {
            if (!db.iS.atA()) {
               this.clear();
            } else {
               UP var2 = db.minecraft.UP();
               if (var2 != null) {
                  this.cfG = Math.max((int)var2.YB(), this.cfG);
               }

               aKv.b var3 = db.iS.bEb();
               if (var3 != null && "bedwars".equalsIgnoreCase(var3.bEk()) && var3.beL() != null && var3.getMode() != null && !var3.getMode().contains("_ONE")) {
                  if (!Objects.equals(this.map, var3.beL())) {
                     this.clear();
                     this.map = var3.beL();
                  }

                  Wy var4 = db.minecraft.UP().YV();
                  List var5 = db.minecraft.UY().acT();
                  if (var4 != null && var5 != null) {
                     Wx var6 = var4.dr(0);
                     if (var6 != null) {
                        for (String var8 : var4.agj()) {
                           if (var8.endsWith("YOU")) {
                              char var9 = var8.charAt(0);
                              this.cfC.clear();

                              for (VH var11 : var5) {
                                 UUID var12 = var11.getId();
                                 if (!var12.equals(db.minecraft.UP().WI())) {
                                    String var13 = var11.getName();
                                    Ww var14 = var4.a(var13, var6);
                                    String var15 = WY.getTextWithoutFormattingCodes(var11.ada());
                                    if (var11.ada() != null && var14 != null && var15.charAt(0) == var9) {
                                       this.cfC.add(new atR(var13, var12));
                                    }
                                 }
                              }
                              break;
                           }
                        }
                     }
                  }
               } else {
                  this.clear();
               }
            }
         }
      }
   }

   @Override
   protected void eF(boolean var1) {
      if (!var1) {
         aKv.b var2 = db.iS.bEb();
         if (var2 == null || !"BEDWARS".equals(var2.bEk())) {
            return;
         }
      }

      boolean var11 = this.graphicModeSettings.iG().getValue();
      boolean var3 = var11 || !db.jn.Mm();
      List var4 = this.gv(var1);
      this.verticalAlignment = net.badlion.clientcommon.mods.render.dq.TOP;
      this.fd(var3);
      float var5 = 0.0F;
      if (var4.isEmpty()) {
         var5 = this.ayf();
      } else if (this.mode == atS.b.NORMAL) {
         var5 = this.cfF;
      }

      if (!var4.isEmpty()) {
         this.aUF.c(0.0F, 0.0F, this.ayg(), var5, this.graphicModeSettings.jg());
      }

      this.fe(var3);
      int var6 = 0;
      int var7 = 0;

      for (atR var9 : var4) {
         Optional var10 = var9.bgY();
         if (var9.ls() != null && var10.isPresent()) {
            if (this.mode == atS.b.MINIMALISTIC) {
               if (this.mz().getQuadrant().isRightSide()) {
                  net.badlion.clientcommon.util.aF.glPushMatrix();
                  net.badlion.clientcommon.util.aF.glTranslated(this.mz().getWidth() / 4.0F, 0.0, 0.0);
               }

               var7 += this.b(var9, var7, var3, var6++);
               if (this.mz().getQuadrant().isRightSide()) {
                  net.badlion.clientcommon.util.aF.glPopMatrix();
               }
            } else {
               var7 += this.a(var9, var7, var3, var6++);
            }
         }
      }

      this.cfF = var7 - 7;
   }

   private int a(atR var1, int var2, boolean var3, int var4) {
      int var5 = var1.bgY().get();
      double var6 = Math.max(0.0, (double)(var5 - this.cfG)) / 2.0;
      this.fd(true);
      db.minecraft.UM().q(var1.bgZ());
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      boolean var8 = this.alignment == atS.a.LEFT;
      float var9 = var8 ? this.ayg() - 40 : 0.0F;
      float var10 = var6 > 0.0 ? var2 + 10 : var2;
      db.iY.drawScaledCustomSizeModalRect(var9, var10, 8.0F, 8.0F, 8.0, 8.0, 40.0, 40.0, 64.0F, 64.0F);
      if (var1.ls().a(UU.HAT)) {
         db.iY.drawScaledCustomSizeModalRect(var9, var10, 40.0F, 8.0F, 8.0, 8.0, 40.0, 40.0, 64.0F, 64.0F);
      }

      int var11 = var8 ? 1 : 43;
      int var12 = var6 > 0.0 ? var2 + 38 : var2 + 20;
      int var13 = 190 / (Math.max(this.cfG, 20) / 2);
      db.jl.c(gP.zW);

      for (int var14 = 0; var14 < this.cfG / 2; var14++) {
         db.iY.c(var11 + var14 * var13, var12, 0.0F, 0.0F, 18, 18, 18.0F, 18.0F);
      }

      double var22 = Math.min(var5, this.cfG) / 2.0;
      double var16 = Math.floor(var22);
      db.jl.c(gP.zY);

      for (int var18 = 0; var18 < var16; var18++) {
         db.iY.c(var11 + var18 * var13, var12, 0.0F, 0.0F, 18, 18, 18.0F, 18.0F);
      }

      if (var16 != var22) {
         db.jl.c(gP.zX);
         db.iY.a(var11 + var16 * var13, (double)var12, 0.0F, 0.0F, 18.0F, 18.0F, 18.0F, 18.0F);
      }

      if (var6 > 0.0) {
         var13 = 190 / (Math.max((int)var6, 20) / 2);
         db.jl.c(gP.zW);

         for (int var23 = 0; var23 < var6; var23++) {
            db.iY.c(var11 + var23 * var13, var12 - 18, 0.0F, 0.0F, 18, 18, 18.0F, 18.0F);
         }

         double var24 = Math.floor(var6);
         db.jl.c(gP.Aa);

         for (int var20 = 0; var20 < var24; var20++) {
            db.iY.c(var11 + var20 * var13, var12 - 18, 0.0F, 0.0F, 18, 18, 18.0F, 18.0F);
         }

         if (var24 != var6) {
            db.jl.c(gP.zZ);
            db.iY.a(var11 + var24 * var13, (double)(var12 - 18), 0.0F, 0.0F, 18.0F, 18.0F, 18.0F, 18.0F);
         }
      }

      this.fe(true);
      this.fd(var3);
      boolean var25 = this.getGraphicModeSettings().iG().isTrue();
      if (var25) {
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, -4.0F, 0.0F);
      }

      this.a(this.cfD.iC(var4), var8 ? 1.0F : 22.5F, 1 + var2 / 2, var1.getName(), var25, true, aCN.afV);
      if (var25) {
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }

      this.fe(var3);
      byte var19 = 48;
      int var26 = var6 > 0.0 ? 15 : 0;
      return var19 + var26;
   }

   private int b(atR var1, int var2, boolean var3, int var4) {
      this.fd(true);
      float var5 = 22.0F;
      db.iW.aen();
      db.iW.dM(true);
      db.iW.adY();
      db.ja.a(6, Wf.a.POSITION);

      for (byte var6 = 0; var6 <= 360; var6 += 10) {
         float var7 = 22.0F + (float)XG.dU(var6) * 22.0F;
         float var8 = var2 + 22.0F + (float)XG.dV(var6) * 22.0F;
         db.ja.A(var7, var8, 0.0).endVertex();
      }

      db.ja.RH();
      db.iW.dd(514);
      db.iW.adY();
      db.iW.dM(false);
      db.iW.aem();
      db.minecraft.UM().q(var1.bgZ());
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iY.b(0, var2, 8.0F, 8.0F, 8, 8, 46, 46, 64.0F, 64.0F);
      if (var1.ls().a(UU.HAT)) {
         db.iY.b(0, var2, 40.0F, 8.0F, 8, 8, 46, 46, 64.0F, 64.0F);
      }

      db.iW.aen();
      db.iW.dM(true);
      int var12 = var1.bgY().get();
      int var13 = Math.max(this.cfG, var12);
      this.cfE.x = (1.0F - Math.max(0.0F, ((float)this.cfG - var12) / this.cfG)) / 3.0F;
      this.cfE.y = 1.0F;
      this.cfE.z = 1.0F;
      net.badlion.clientcommon.util.W.g(this.cfE);
      this.color.set(this.cfE.x, this.cfE.y, this.cfE.z, 1.0F);
      this.a(0.1, 22.0F, var2, 0.5F, 0.5F, 0.5F);
      double var14 = 0.1 + (1.0 - (double)var12 / var13) * 360.0;
      this.a(var14, 22.0F, var2, this.cfE.x, this.cfE.y, this.cfE.z);
      this.fe(true);
      this.fd(var3);
      String var10 = var12 + "/" + this.cfG;
      boolean var11 = this.getGraphicModeSettings().iG().isTrue();
      this.a(this.cfD.iC(var4), 11.0F - db.minecraft.UO().cq(var10) / 2.0F, var2 / 2 + 22.0F - (var11 ? 1 : 0), var10, var11, true, this.color);
      this.fe(var3);
      db.iW.dM(true);
      return var11 ? 70 : 66;
   }

   private void a(double var1, float var3, float var4, float var5, float var6, float var7) {
      db.iW.dd(515);
      GL11.glEnable(2848);
      if (db.getInstance().fr().is1_15AndUp() && !db.getInstance().fr().is1_17AndUp()) {
         net.badlion.clientcommon.util.aF.glPushMatrix(false);
         net.badlion.clientcommon.util.aF.identity(false);
      }

      float var8 = 360.0 >= var1 ? 1.0F : -1.0F;
      double var9 = Math.abs(360.0 - var1);
      var9 %= 360.0;
      var1 -= XG.w(var1 / 360.0);
      var1 = Math.toRadians(var1);
      var9 = Math.toRadians(var9);
      VZ var11 = db.jb;
      var11.p(4.0);
      var11.m(3, false);
      double var12 = 0.0;
      boolean var14 = false;

      while (var12 <= Math.PI * 2 && !var14) {
         double var15 = Math.min(var12, var9);
         float var17 = var3 + (float)(var3 * XG.sin(var1 + var8 * var15));
         float var18 = var4 + var3 + (float)(-var3 * XG.cos(var1 + var8 * var15));
         var14 = var12 >= var9;
         var12 += Math.toRadians(10.0);
         var15 = Math.min(var12, var9);
         float var19 = var3 + (float)(var3 * XG.sin(var1 + var8 * var15));
         float var20 = var4 + var3 + (float)(-var3 * XG.cos(var1 + var8 * var15));
         var11.a(var17, var18, 0.0F, var19, var20, 0.0F, var5, var6, var7, 1.0F);
      }

      var11.RH();
      var11.p(1.0);
      if (db.getInstance().fr().is1_15AndUp() && !db.getInstance().fr().is1_17AndUp()) {
         net.badlion.clientcommon.util.aF.glPopMatrix(false);
      }

      GL11.glDisable(2848);
   }

   private void clear() {
      this.cfC.clear();
      this.map = null;
   }

   private List<atR> gv(boolean var1) {
      return this.cfC.isEmpty() && var1 ? cfB : this.cfC;
   }

   private static enum a {
      LEFT(LC.cW("Left")),
      RIGHT(LC.cW("Right"));

      private final String name;

      private a(String var3) {
         this.name = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.name);
      }
   }

   private static enum b {
      NORMAL(LC.cW("Normal")),
      MINIMALISTIC(LC.cW("Minimalistic"));

      private final String name;

      private b(String var3) {
         this.name = var3;
      }

      @Override
      public String toString() {
         return LC.translate(this.name);
      }
   }
}
