package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.clientcommon.event.Event;

public class atY extends net.badlion.clientcommon.mods.render.bF {
   private transient WJ cgG = db.jd.dY("textures/entity/skeleton/skeleton.png");
   private transient WJ cgH = db.jd.dY("blc/textures/slideout/mods/showusers/mhf_question.png");
   private transient aCN labelColor = new aCN(-1);
   private transient aCN backgroundColor = new aCN(Integer.MIN_VALUE);
   private transient String cfT = "";
   private transient String cfU = "";
   private transient List<atT.a> aGm = new ArrayList<>();
   private static int width = 140;
   private static int height = getHeight(7);
   private transient boolean aJn;

   private static int getHeight(int var0) {
      return 28 + 32 * var0 + 10;
   }

   public atY(boolean var1) {
      super(LC.cW("ShowUsers"), "", false);
      this.aJn = var1;
      if (var1) {
         this.h(new net.badlion.a.b(l.MIDDLE_LEFT, 0.0F, 0.5F, width, height, 1920, 1080));
      } else {
         this.h(new net.badlion.a.b(l.MIDDLE_RIGHT, 1.0F, 0.5F, width, height, 1920, 1080));
      }

      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
   }

   @Override
   public void reset() {
      this.labelColor = new aCN(-1);
      this.backgroundColor = new aCN(Integer.MIN_VALUE);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      this.labelColor.init();
      this.backgroundColor.init();
      return super.getSettings(var1, var2);
   }

   @Override
   public String getName() {
      return this.aJn ? super.getName() + "-left" : super.getName() + "-right";
   }

   @Override
   public void onEvent(Event var1) {
      if (db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
         if (var1 instanceof fC && this.isEnabled() && this.aGm != null) {
            int var2 = getHeight(this.aGm.size());
            this.aDY();
            int var3 = net.badlion.clientcommon.util.W.c(
               this.aJn ? new net.badlion.clientcommon.util.U(49, 82, 246, 178) : new net.badlion.clientcommon.util.U(189, 43, 43, 178)
            );
            db.iY.f(0, 0, width, var2 / 2, var3);
            db.iY.h(0, var2 / 2, width, var2, var3, net.badlion.clientcommon.util.W.c(new net.badlion.clientcommon.util.U(40, 43, 51, 178)));
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iY.f(0, 0, width, 25, net.badlion.clientcommon.util.W.c(new net.badlion.clientcommon.util.U(40, 43, 51, 255)));
            if (!this.cfT.isEmpty()) {
               db.badlionFontRenderer.a(20.0F, 5.0F, this.cfT, 14.0F, net.badlion.clientcommon.util.h.a.HEADER, this.labelColor, true);
               db.badlionFontRenderer.a(20 + this.kN(this.cfT) + 5, 4.0F, "[", 14.0F, net.badlion.clientcommon.util.h.a.HEADER, this.labelColor, true);
               net.badlion.clientcommon.util.W.a(new net.badlion.clientcommon.util.U(249, 100, 2, 255));
               db.badlionFontRenderer.a(20 + this.kN(this.cfT) + 4 + 6, 5.0F, this.cfU, 14.0F, net.badlion.clientcommon.util.h.a.HEADER, true, false);
               db.badlionFontRenderer
                  .a(20 + this.kN(this.cfT) + 4 + 2 + this.kN(this.cfU) + 4, 4.0F, "]", 14.0F, net.badlion.clientcommon.util.h.a.HEADER, this.labelColor, true);
            }

            boolean var4 = this.getX() + this.getWidth() / 2 <= db.minecraft.UH() / 2;
            byte var5 = 33;

            for (atT.a var7 : this.aGm) {
               if (var7.isAlive()) {
                  WJ var8 = db.getInstance().fo().Q(var7.aLx());
                  if (var8 == null) {
                     var8 = db.jl.eN();
                  }

                  db.minecraft.UM().q(var8);
               } else {
                  db.minecraft.UM().q(this.cgG);
               }

               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               double var14 = 3.0;
               db.iW.aes();
               db.iW.y(var14, var14, var14);
               if (var7.isAlive()) {
                  if (var4) {
                     db.iY.b((int)(10.0 / var14), (int)(var5 / var14), 8.0F, 8.0F, 8, 8, 8, 8, 64.0F, 64.0F);
                  } else {
                     db.iY.b((int)((width - 10 - 24) / var14), (int)(var5 / var14), 8.0F, 8.0F, 8, 8, 8, 8, 64.0F, 64.0F);
                  }
               } else if (var4) {
                  db.iY.b((int)(10.0 / var14), (int)(var5 / var14), 8.0F, 8.0F, 8, 8, 8, 8, 64.0F, 32.0F);
               } else {
                  db.iY.b((int)((width - 10 - 24) / var14), (int)(var5 / var14), 8.0F, 8.0F, 8, 8, 8, 8, 64.0F, 32.0F);
               }

               db.iW.aet();
               int var10 = var7.bhf() == null ? -1 : var7.bhf().acY();
               String var11 = "§" + (var10 < 60 ? "a" : (var10 < 200 ? "e" : "4")) + var10 + "ms";
               if (var4) {
                  if (var10 > 0) {
                     db.badlionFontRenderer.a(40.0F, var5 + 11, var11, 14.0F, net.badlion.clientcommon.util.h.a.TITLE, true, false);
                  }

                  db.badlionFontRenderer.a(40.0F, var5, "§f§l" + var7.getName(), 16.0F, net.badlion.clientcommon.util.h.a.TITLE, true, false);
               } else {
                  if (var10 > 0) {
                     double var12 = db.badlionFontRenderer.a(var11, 14.0F, net.badlion.clientcommon.util.h.a.TITLE, true);
                     db.badlionFontRenderer.a((int)(width - 40 - var12), var5 + 11, var11, 14.0F, net.badlion.clientcommon.util.h.a.TITLE, true, false);
                  }

                  double var15 = db.badlionFontRenderer.a("§f§l" + var7.getName(), 16.0F, net.badlion.clientcommon.util.h.a.TITLE, true);
                  db.badlionFontRenderer
                     .a((int)(width - 40 - var15), var5, "§f§l" + var7.getName(), 16.0F, net.badlion.clientcommon.util.h.a.TITLE, true, false);
               }

               var5 += 30;
            }

            this.aDZ();
         }

         super.onEvent(var1);
      }
   }

   private int kN(String var1) {
      return db.badlionFontRenderer.a(var1, 14.0F, net.badlion.clientcommon.util.h.a.HEADER);
   }

   public aCN bhB() {
      return this.labelColor;
   }

   @Override
   public aCN Ic() {
      return this.backgroundColor;
   }

   public List<atT.a> bhE() {
      return this.aGm;
   }

   public void kO(String var1) {
      this.cfT = var1;
   }

   public void kJ(String var1) {
      this.cfU = var1;
   }
}
