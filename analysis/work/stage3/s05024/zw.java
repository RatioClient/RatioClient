package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class zw extends zu<net.badlion.a.zw> {
   private JV tU;
   private final gL Wm;
   private final gL Wn;
   private float Wo;
   private float Wp;
   private final List<zu<?>> Wq;
   private boolean Wr = false;

   public zw(net.badlion.a.zw.b var1, net.badlion.a.zw.c var2, net.badlion.a.zw.d var3, net.badlion.a.zw.d var4) {
      this(new JV(var1, var2, var3, var4));
   }

   public zw(JV var1) {
      this.tU = var1;
      this.Wm = new gL(this, var1.Kc() ? gL.b.HORIZONTAL_BAR : gL.b.HORIZONTAL);
      this.Wn = new gL(this, gL.b.VERTICAL);
      this.Wq = new ArrayList<>();
      if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL || this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
         this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_ACTION, Kc.MOUSE_SCROLL, Kc.MOUSE_MOVE, Kc.KEY_PRESS});
      } else if (this.tU.Bw() == net.badlion.a.zw.d.HIDDEN || this.tU.Bx() == net.badlion.a.zw.d.HIDDEN) {
         this.c(Kc.RENDER);
      }
   }

   @Override
   public void AR() {
      super.AR();
      if (this.Wr && this.VV.ns() != JZ.DONE) {
         this.Wr = false;
      }
   }

   private void updateSize() {
      if (this.Bg() instanceof Kn) {
         Kn var1 = (Kn)this.Bg();
         if (var1.KH() instanceof Km) {
            Km var2 = (Km)var1.KH();
            float var3 = db.minecraft.UH() - this.x - 20.0F;
            float var4 = var1.KG().Ky() * var2.KE();
            var2.bo(Math.max(var3, var4));
         }
      }

      if (this.Bh() instanceof Kn) {
         Kn var5 = (Kn)this.Bh();
         if (var5.KH() instanceof Km) {
            Km var7 = (Km)var5.KH();
            float var9 = db.minecraft.UI() - this.y - 20.0F;
            float var10 = var5.KG().Ky() * var7.KE();
            var7.bo(Math.max(var9, var10));
         }
      }

      Kj var6 = this.nk();
      Kj var8 = this.nl();
      if (!var6.isInitialized()) {
         var6.a(null, new Ki(this.VV.nk().Ky()), this, Kj.a.WIDTH);
      }

      if (!var8.isInitialized()) {
         var8.a(null, new Ki(this.VV.nl().Ky()), this, Kj.a.HEIGHT);
      }
   }

   @Override
   public void no() {
   }

   @Override
   public boolean AO() {
      this.Br();
      if (this.sW != JZ.DONE) {
         this.updateSize();
         Kj var1 = this.Bg();
         Kj var2 = this.Bh();

         for (zu var4 : this.children) {
            Kj var5 = var4.nk();
            Kj var6 = var4.nl();
            if (!var5.isInitialized()) {
               if (var5.Kz() != Kl.FLEX && (var5.Kz() != Kl.PARENT || var1.Kz() != Kl.CHILDREN)) {
                  return false;
               }
            } else if (!var6.isInitialized() && var6.Kz() != Kl.FLEX && (var6.Kz() != Kl.PARENT || var2.Kz() != Kl.CHILDREN)) {
               return false;
            }
         }

         float var15;
         float var17;
         if (var1 instanceof Kn) {
            Kn var7 = (Kn)var1;
            var15 = var7.KG().Ky();
            var17 = var7.KH().Ky();
         } else {
            if (!var1.isInitialized()) {
               return false;
            }

            var15 = var17 = var1.Ky();
         }

         float var16;
         float var18;
         if (var2 instanceof Kn) {
            Kn var19 = (Kn)var2;
            var16 = var19.KG().Ky();
            var18 = var19.KH().Ky();
         } else {
            if (!var2.isInitialized()) {
               return false;
            }

            var16 = var18 = var2.Ky();
         }

         JY var20 = this.nn();
         if (var20 != null) {
            var15 -= var20.Kp() + var20.Kq();
            var17 -= var20.Kp() + var20.Kq();
            var16 -= var20.Ko() + var20.Kn();
            var18 -= var20.Ko() + var20.Kn();
         }

         if (this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
            gM var8 = this.Bd().nv();
            JX var9 = var8.nV().nm();
            if (var9 != null) {
               var15 -= var9.Kh() + var9.Kg() + 9.0F;
               var17 -= var9.Kh() + var9.Kg() + 9.0F;
            }
         }

         if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL && this.Wm.nN() == gL.b.HORIZONTAL_BAR) {
            gM var21 = this.Bd().nv();
            JX var23 = var21.nV().nm();
            if (var23 != null) {
               var16 -= var23.Kh() + var23.Kg() + 9.0F;
               var18 -= var23.Kh() + var23.Kg() + 9.0F;
            }
         }

         if (this.tU.Ka().equals(net.badlion.a.zw.b.ROW)) {
            this.m(var15, var16, var17, var18);
         } else if (this.tU.Ka().equals(net.badlion.a.zw.b.COLUMN)) {
            this.n(var15, var16, var17, var18);
         }

         boolean var22 = false;

         for (zu var10 : this.children) {
            boolean var11 = false;
            Kj var12 = var10.nk();
            float var13 = var12.Ky();
            if (var12 instanceof Ko) {
               var12.a(this.Bd(), this.Bg(), var10, Kj.a.WIDTH);
            }

            if (var13 != var12.Ky()) {
               var11 = true;
            }

            Kj var14 = var10.nl();
            var13 = var14.Ky();
            if (var14 instanceof Ko) {
               var14.a(this.Bd(), this.Bh(), var10, Kj.a.HEIGHT);
            }

            if (var13 != var14.Ky()) {
               var11 = true;
            }

            if (var11) {
               var10.nr();
               var22 = true;
            }
         }

         if (!var22) {
            this.a(JZ.DONE);
            this.Wr = this.sW == JZ.DONE;
            if (this.VV.ns() == JZ.CHILD) {
               this.VV.a(JZ.READY);
            }
         }
      }

      return true;
   }

   @Override
   public void e(yM var1, boolean var2) {
      if (!this.VW) {
         super.e(var1, var2);
         if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL) {
            this.Hv.a(this.Wf + 2, Kc.RENDER, this.Wm);
         }

         if (this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
            this.Hv.a(this.Wf + 2, Kc.RENDER, this.Wn);
         }
      }
   }

   @Override
   public void an(boolean var1) {
      if (this.VW) {
         if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL) {
            this.Hv.b(this.Wf + 2, Kc.RENDER, this.Wm);
         }

         if (this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
            this.Hv.b(this.Wf + 2, Kc.RENDER, this.Wn);
         }

         super.an(var1);
      }
   }

   private void m(float var1, float var2, float var3, float var4) {
      ArrayList var5 = new ArrayList();
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      float var9 = 0.0F;
      JY var10 = this.nn();
      if (var10 != null) {
         var6 += var10.Kn();
         var7 = var10.Kn() + var10.Ko();
         var8 = var10.Ko();
         var9 = var10.Kq() + var10.Kp();
      }

      float var11 = 0.0F;
      float var12 = 0.0F;
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = var2;
      ArrayList var16 = new ArrayList();

      for (zu var18 : this.children) {
         Kj var25 = var18.nk();
         Kj var26 = var18.nl();
         if (var25 instanceof Kg && !var25.isInitialized()) {
            var25.a(var18.Bd(), null, var18, Kj.a.WIDTH);
         }

         if (var26 instanceof Kg && !var26.isInitialized()) {
            var26.a(var18.Bd(), null, var18, Kj.a.HEIGHT);
         }

         var18.setWidth(var25.Ky());
         var18.x(var26.Ky());
         if (!(var18 instanceof IJ) && !(var18 instanceof AS)) {
            float var27 = var18.width;
            float var28 = var18.height;
            if (var25 instanceof Kg) {
               var27 = 0.0F;
            }

            if (var26 instanceof Kg) {
               var28 = 0.0F;
            }

            JX var29 = var18.nm();
            float var23;
            float var24;
            if (var29 != null) {
               float var19 = var29.Kh();
               float var20 = var29.Kg();
               float var21 = var29.Ke();
               float var22 = var29.Kf();
               var23 = var19 + var20;
               var24 = var21 + var22;
            } else {
               var24 = 0.0F;
               var23 = 0.0F;
            }

            gM var30 = var18.nv();
            net.badlion.a.zw.a var31 = var30.nU() != null ? var30.nU() : net.badlion.a.zw.a.INLINE;
            if (var31.equals(net.badlion.a.zw.a.INLINE)) {
               net.badlion.a.zw.d var32 = this.tU.Bw();
               if (var32 != net.badlion.a.zw.d.SCROLL
                  && var32 != net.badlion.a.zw.d.FORCE
                  && Math.round(var12 + var27 + var23) > Math.round(var3)
                  && var16.size() != 0) {
                  var5.add(new Kf(var16, var12, var13, var6));
                  var16.clear();
                  if (var12 > var14) {
                     var14 = var12;
                  }

                  var15 -= var13;
                  var12 = 0.0F;
                  var13 = 0.0F;
                  var6 += var11;
                  var11 = var28 + var24;
               } else {
                  var11 = Math.max(var11, var28 + var24);
               }

               var16.add(var18);
               var12 += var27 + var23;
               var13 = Math.max(var13, var11);
            } else if (var31.equals(net.badlion.a.zw.a.BLOCK)) {
               if (var16.size() > 0) {
                  var5.add(new Kf(var16, var12, var13, var6));
                  var16.clear();
                  if (var12 > var14) {
                     var14 = var12;
                  }

                  var6 += var11;
                  var15 -= var13;
               }

               var16.add(var18);
               var12 = var27 + var23;
               var13 = var28 + var24;
               var5.add(new Kf(var16, var12, var13, var6));
               var16.clear();
               if (var12 > var14) {
                  var14 = var12;
               }

               var6 += var13;
               var15 -= var13;
               var12 = 0.0F;
               var13 = 0.0F;
               var11 = 0.0F;
            }
         } else {
            var16.add(var18);
         }
      }

      if (!var16.isEmpty()) {
         if (var12 > var14) {
            var14 = var12;
         }

         var11 = Math.max(var11, var15);
         var5.add(new Kf(var16, var12, var11, var6));
      }

      float var41 = var1;
      if (var1 < var12) {
         var41 = var12;
      }

      if (var41 < var14) {
         var41 = var14;
      }

      if (var41 > var3) {
         var41 = var3;
      }

      for (Kf var46 : var5) {
         this.a(var46.getItems(), var41, var46.Kv(), var46.Kw(), var46.Kx());
      }

      var6 += var11 + var8;
      var6 = Math.max(var6, var2);
      var4 += var7;
      var41 += var9;
      var3 += var9;
      var14 += var9;
      if (this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
         gM var44 = this.Bd().nv();
         JX var47 = var44.nV().nm();
         var3 += 9.0F;
         var41 += 9.0F;
         if (var47 != null) {
            var3 += var47.Kh() + var47.Kg();
            var41 += var47.Kh() + var47.Kg();
         }
      }

      if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL) {
         gM var45 = this.Bd().nv();
         Jj var48 = var45.nV();
         if (var48.IQ() || var14 > var3) {
            JX var49 = var48.nm();
            var2 += 9.0F;
            var4 += 9.0F;
            var6 += 9.0F;
            if (var49 != null) {
               var2 += var49.Kh() + var49.Kg();
               var4 += var49.Kh() + var49.Kg();
               var6 += var49.Kh() + var49.Kg();
            }
         }
      }

      this.Wo = var14;
      this.Wp = var6;
      var6 = Math.min(Math.max(var6, var2), var4);
      this.o(var41, var3, var6, var4);
   }

   private void a(List<zu<?>> var1, float var2, float var3, float var4, float var5) {
      float var6 = 0.0F;
      JY var7 = this.nn();
      if (var7 != null) {
         var6 += var7.Kq();
      }

      int var8 = var1.size();
      float var9 = var2 - var3;
      float var10 = 0.0F;
      switch (this.tU.Kb()) {
         case FLEX_START:
         default:
            break;
         case FLEX_END:
            var6 += var9;
            break;
         case CENTER:
            var6 += var9 / 2.0F;
            break;
         case SPACE_BETWEEN:
            if (var8 > 1) {
               var10 = var9 / (var8 - 1);
            }
            break;
         case SPACE_AROUND:
            var10 = var9 / var8;
            break;
         case SPACE_EVENLY:
            var10 = var9 / (var8 + 1);
      }

      int var11 = 0;
      int var12 = 0;

      for (zu var14 : var1) {
         JX var15 = var14.nm();
         Kj var16 = var14.nl();
         if (var16 instanceof Kg) {
            float var17 = var4;
            if (var15 != null) {
               var17 = var4 - var15.Ke() - var15.Kf();
            }

            if (var16.Ky() != var17) {
               ((Kg)var16).bo(var17);
               var14.x(var16.Ky());
               if (var14.VZ != null) {
                  var14.VZ.nl().a(var14, var16, var14.VZ, Kj.a.HEIGHT);
                  var14.VZ.x(var14.VZ.nl().Ky());
               }
            }
         }

         if (var14.nk() instanceof Kg) {
            var11++;
         }

         if (var15 != null) {
            var12 += !(var15.Kl() instanceof Kg) && !(var15.Kk() instanceof Kg) ? 0 : 1;
         }
      }

      float var25 = 0.0F;
      float var26 = 0.0F;
      if (var11 > 0) {
         var25 = var9 / var11;
      } else if (var12 > 0) {
         var26 = var9 / var12;
      }

      int var27 = 0;

      for (zu var29 : var1) {
         float var18 = 0.0F;
         float var20 = 0.0F;
         Kj var21 = var29.nk();
         if (var21 instanceof Kg && var21.Ky() != var25) {
            ((Kg)var21).bo(var25);
            var29.setWidth(var21.Ky());
            if (var29.VZ != null) {
               var29.VZ.nk().a(var29, var21, var29.VZ, Kj.a.WIDTH);
               var29.VZ.setWidth(var29.VZ.nk().Ky());

               for (zu var23 : var29.VZ.getChildren()) {
                  if (var23.nk() instanceof Ko) {
                     var23.nk().a(var29.VZ, var29.VZ.nk(), var23, Kj.a.WIDTH);
                     var23.setWidth(var23.nk().Ky());
                  }
               }
            }
         }

         if (var21 instanceof Kg || var29.nl() instanceof Kg) {
            var29.a(JZ.READY);
         }

         float var30 = var29.getWidth();
         JX var31 = var29.nm();
         if (var31 != null) {
            var18 = var31.Kh();
            float var19 = var31.Kg();
            var20 = var31.Ke();
            if (var31.Ki() instanceof Kg) {
               float var24 = var4 - var29.height;
               if (var31.Kj() instanceof Kg) {
                  var20 = var24 / 2.0F;
               } else {
                  var20 = var24 - var31.Kf();
               }
            }

            if (var31.Kl() instanceof Kg) {
               if (var31.Kk() instanceof Kg) {
                  var18 = var19 = var26 / 2.0F;
               } else {
                  var18 = var26;
               }
            } else if (var31.Kk() instanceof Kg) {
               var19 = var26;
            }

            var30 = var18 + var29.width + var19;
         }

         var29.a(this);
         float var32 = 0.0F;
         if (var27 == 0) {
            if (this.tU.Kb() == net.badlion.a.zw.c.SPACE_AROUND) {
               var32 = var10 / 2.0F;
            }
         } else if (this.tU.Kb() == net.badlion.a.zw.c.SPACE_AROUND || this.tU.Kb() == net.badlion.a.zw.c.SPACE_BETWEEN) {
            var32 = var10;
         }

         if (this.tU.Kb() == net.badlion.a.zw.c.SPACE_EVENLY) {
            var32 = var10;
         }

         var29.m(var6 + var18 + var32, var5 + var20);
         var29.nx();
         if (var29.ns() == JZ.PARENT) {
            var29.a(JZ.READY);
         }

         var6 += var30 + var32;
         var27++;
      }

      var1.clear();
   }

   private void n(float var1, float var2, float var3, float var4) {
      ArrayList var5 = new ArrayList();
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      float var9 = 0.0F;
      JY var10 = this.nn();
      if (var10 != null) {
         var6 += var10.Kq();
         var7 = var10.Kq() + var10.Kp();
         var8 = var10.Kp();
         var9 = var10.Kn() + var10.Ko();
      }

      float var11 = 0.0F;
      float var12 = 0.0F;
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = var1;
      ArrayList var16 = new ArrayList();

      for (zu var18 : this.children) {
         Kj var25 = var18.nk();
         Kj var26 = var18.nl();
         if (var25 instanceof Kg && !var25.isInitialized()) {
            var25.a(var18.Bd(), null, var18, Kj.a.WIDTH);
         }

         if (var26 instanceof Kg && !var26.isInitialized()) {
            var26.a(var18.Bd(), null, var18, Kj.a.HEIGHT);
         }

         var18.setWidth(var25.Ky());
         var18.x(var26.Ky());
         if (!(var18 instanceof IJ) && !(var18 instanceof AS)) {
            float var27 = var18.width;
            float var28 = var18.height;
            if (var25 instanceof Kg) {
               var27 = 0.0F;
            }

            if (var26 instanceof Kg) {
               var28 = 0.0F;
            }

            JX var29 = var18.nm();
            float var23;
            float var24;
            if (var29 != null) {
               float var19 = var29.Kh();
               float var20 = var29.Kg();
               float var21 = var29.Ke();
               float var22 = var29.Kf();
               var23 = var19 + var20;
               var24 = var21 + var22;
            } else {
               var24 = 0.0F;
               var23 = 0.0F;
            }

            gM var30 = var18.nv();
            net.badlion.a.zw.a var31 = var30.nU() != null ? var30.nU() : net.badlion.a.zw.a.INLINE;
            if (var31.equals(net.badlion.a.zw.a.INLINE)) {
               net.badlion.a.zw.d var32 = this.tU.Bx();
               if (var32 != net.badlion.a.zw.d.SCROLL
                  && var32 != net.badlion.a.zw.d.FORCE
                  && Math.round(var13 + var28 + var24) > Math.round(var4)
                  && var16.size() != 0) {
                  var5.add(new Ke(var16, var12, var13, var6));
                  var16.clear();
                  if (var13 > var14) {
                     var14 = var13;
                  }

                  var15 -= var12;
                  var13 = 0.0F;
                  var12 = 0.0F;
                  var6 += var11;
                  var11 = var27 + var23;
               } else {
                  var11 = Math.max(var11, var27 + var23);
               }

               var16.add(var18);
               var13 += var28 + var24;
               var12 = Math.max(var12, var11);
            } else if (var31.equals(net.badlion.a.zw.a.BLOCK)) {
               if (var16.size() > 0) {
                  var5.add(new Ke(var16, var12, var13, var6));
                  var16.clear();
                  if (var13 > var14) {
                     var14 = var13;
                  }

                  var6 += var11;
                  var15 -= var12;
               }

               var16.add(var18);
               var13 = var28 + var24;
               var12 = var27 + var23;
               var5.add(new Ke(var16, var12, var13, var6));
               var16.clear();
               if (var13 > var14) {
                  var14 = var13;
               }

               var6 += var12;
               var15 -= var12;
               var12 = 0.0F;
               var13 = 0.0F;
               var11 = 0.0F;
            }
         } else {
            var16.add(var18);
         }
      }

      if (!var16.isEmpty()) {
         if (var13 > var14) {
            var14 = var13;
         }

         var11 = Math.max(var11, var15);
         var5.add(new Ke(var16, var11, var13, var6));
      }

      float var41 = var2;
      if (var2 < var13) {
         var41 = var13;
      }

      if (var41 < var14) {
         var41 = var14;
      }

      if (var41 > var4) {
         var41 = var4;
      }

      for (Ke var46 : var5) {
         this.b(var46.getItems(), var41, var46.Ks(), var46.Kt(), var46.Ku());
      }

      var6 += var11 + var8;
      var6 = Math.max(var6, var1);
      var3 += var7;
      var41 += var9;
      var4 += var9;
      var14 += var9;
      if (this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
         gM var44 = this.Bd().nv();
         Jj var47 = var44.nV();
         if (var47.IQ() || var14 > var4) {
            JX var49 = var47.nm();
            var1 += 9.0F;
            var3 += 9.0F;
            var6 += 9.0F;
            if (var49 != null) {
               var1 += var49.Kh() + var49.Kg();
               var3 += var49.Kh() + var49.Kg();
               var6 += var49.Kh() + var49.Kg();
            }
         }
      }

      if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL) {
         gM var45 = this.Bd().nv();
         JX var48 = var45.nV().nm();
         var41 += 9.0F;
         var4 += 9.0F;
         if (var48 != null) {
            var41 += var48.Kh() + var48.Kg();
            var4 += var48.Kh() + var48.Kg();
         }
      }

      this.Wo = var6;
      this.Wp = var14;
      var6 = Math.min(Math.max(var6, var1), var3);
      this.o(var6, var3, var41, var4);
   }

   private void b(List<zu<?>> var1, float var2, float var3, float var4, float var5) {
      float var6 = 0.0F;
      JY var7 = this.nn();
      if (var7 != null) {
         var6 += var7.Kn();
      }

      int var8 = var1.size();
      float var9 = var2 - var4;
      float var10 = 0.0F;
      switch (this.tU.Kb()) {
         case FLEX_START:
         default:
            break;
         case FLEX_END:
            var6 += var9;
            break;
         case CENTER:
            var6 += var9 / 2.0F;
            break;
         case SPACE_BETWEEN:
            if (var8 > 1) {
               var10 = var9 / (var8 - 1);
            }
            break;
         case SPACE_AROUND:
            var10 = var9 / var8;
            break;
         case SPACE_EVENLY:
            var10 = var9 / (var8 + 1);
      }

      int var11 = 0;
      int var12 = 0;

      for (zu var14 : var1) {
         JX var15 = var14.nm();
         if (var14.nk() instanceof Kg) {
            float var16 = var3;
            if (var15 != null) {
               var16 = var3 - var15.Kh() - var15.Kg();
            }

            ((Kg)var14.nk()).bo(var16);
            var14.setWidth(var14.nk().Ky());
            if (var14.VZ != null) {
               var14.VZ.nk().a(var14, var14.nk(), var14.VZ, Kj.a.WIDTH);
               var14.VZ.setWidth(var14.VZ.nk().Ky());
            }
         }

         if (var14.nl() instanceof Kg) {
            var11++;
         }

         if (var15 != null) {
            var12 += !(var15.Ki() instanceof Kg) && !(var15.Kj() instanceof Kg) ? 0 : 1;
         }
      }

      float var25 = 0.0F;
      float var26 = 0.0F;
      if (var11 > 0) {
         var25 = var9 / var11;
      } else if (var12 > 0) {
         var26 = var9 / var12;
      }

      int var27 = 0;

      for (zu var17 : var1) {
         float var18 = 0.0F;
         float var20 = 0.0F;
         Kj var21 = var17.nl();
         if (var21 instanceof Kg) {
            ((Kg)var21).bo(var25);
            var17.x(var21.Ky());
            if (var17.VZ != null) {
               var17.VZ.nl().a(var17, var17.nl(), var17.VZ, Kj.a.HEIGHT);
               var17.VZ.x(var17.VZ.nl().Ky());

               for (zu var23 : var17.VZ.getChildren()) {
                  if (var23.nl() instanceof Ko) {
                     var23.nl().a(var17.VZ, var17.VZ.nl(), var23, Kj.a.HEIGHT);
                     var23.x(var23.nl().Ky());
                  }
               }
            }
         }

         if (var17.nk() instanceof Kg || var17.nl() instanceof Kg) {
            var17.a(JZ.READY);
         }

         float var29 = var17.getHeight();
         JX var30 = var17.nm();
         if (var30 != null) {
            var18 = var30.Ke();
            float var19 = var30.Kf();
            var20 = var30.Kh();
            if (var30.Kl() instanceof Kg) {
               float var24 = var3 - var17.width;
               if (var30.Kk() instanceof Kg) {
                  var20 = var24 / 2.0F;
               } else {
                  var20 = var24 - var30.Kg();
               }
            }

            if (var30.Ki() instanceof Kg) {
               if (var30.Kj() instanceof Kg) {
                  var18 = var19 = var26 / 2.0F;
               } else {
                  var18 = var26;
               }
            } else if (var30.Kj() instanceof Kg) {
               var19 = var26;
            }

            var29 = var18 + var17.height + var19;
         }

         var17.a(this);
         float var31 = 0.0F;
         if (var27 == 0) {
            if (this.tU.Kb() == net.badlion.a.zw.c.SPACE_AROUND) {
               var31 = var10 / 2.0F;
            }
         } else if (this.tU.Kb() == net.badlion.a.zw.c.SPACE_AROUND || this.tU.Kb() == net.badlion.a.zw.c.SPACE_BETWEEN) {
            var31 = var10;
         }

         if (this.tU.Kb() == net.badlion.a.zw.c.SPACE_EVENLY) {
            var31 = var10;
         }

         var17.m(var5 + var20, var6 + var18 + var31);
         var17.nx();
         if (var17.ns() == JZ.PARENT) {
            var17.a(JZ.READY);
         }

         var6 += var29 + var31;
         var27++;
      }

      var1.clear();
   }

   private void o(float var1, float var2, float var3, float var4) {
      Kj var5 = this.Bg();
      Kj var6 = this.Bh();
      float var7 = var5.Ky();
      float var8 = var6.Ky();
      if (!(var5 instanceof Kg)) {
         this.setWidth(Math.min(var1, var2));
         if (this.nk() instanceof Ko) {
            this.nk().a(null, new Ki(this.getWidth()), this, Kj.a.WIDTH);
         }

         this.VV.setWidth(this.getWidth());
         if (var5 instanceof Kn) {
            ((Kn)var5).bp(this.width);
         }
      }

      if (!(var6 instanceof Kg)) {
         this.x(Math.min(var3, var4));
         if (this.nl() instanceof Ko) {
            this.nl().a(null, new Ki(this.getHeight()), this, Kj.a.HEIGHT);
         }

         this.VV.x(this.getHeight());
         if (var6 instanceof Kn) {
            ((Kn)var6).bp(this.height);
         }
      }

      if (this.VV.ns() == JZ.CHILD) {
         this.VV.a(JZ.READY);
      } else if (this.VV.ns() == JZ.PARENT) {
         for (zu var10 : this.children) {
            var10.AR();
         }
      }

      if (var7 != var5.Ky() || var8 != var6.Ky()) {
         zu var11 = this.VV.Bd();
         if (var11 != null) {
            if (var11 instanceof net.badlion.a.zw) {
               var11 = var11.Bd();
            }

            gM var12 = var11.nv();
            if (var11.ns() == JZ.DONE
               && (
                  var11.nk().Kz() == Kl.CHILDREN
                     || var11.nl().Kz() == Kl.CHILDREN
                     || var12.nT() != null && (var12.nT().Bw() == net.badlion.a.zw.d.SCROLL || var12.nT().Bx() == net.badlion.a.zw.d.SCROLL)
               )) {
               var11.a(JZ.READY);
               if (var11.Bj() != null) {
                  var11.Bj().a(JZ.READY);
               }
            }
         }
      }
   }

   @Override
   public void setPositions() {
      this.Br();
      this.x = this.VV.x;
      this.y = this.VV.y;
      this.sU = this.x;
      this.sV = this.y;
      if (this.Wr) {
         this.a(JZ.DONE);

         for (zu var2 : this.children) {
            var2.setPositions();
         }
      }
   }

   @Override
   public void a(IR var1) {
      this.Bu();
      this.Wq.clear();
      if (this.children != null) {
         for (zu var3 : this.children) {
            if (this.tU.Bx() == net.badlion.a.zw.d.HIDDEN && (var3.getY() >= this.y + this.height || var3.getY() + var3.getHeight() <= this.y)
               || this.tU.Bw() == net.badlion.a.zw.d.HIDDEN && (var3.getX() >= this.x + this.width || var3.getX() + var3.getWidth() <= this.x)) {
               this.Wq.add(var3);
            }

            if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL || this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
               int var4 = (int)this.Wm.nC();
               int var5 = (int)this.Wn.nC();
               this.a(var3, var4, var5);
            }
         }
      }

      this.Bt();
      super.a(var1);
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (var4 == Kd.a.PRESS) {
         if (this.Wn.l(var1, var2, var3)) {
            return true;
         }

         if (this.Wm.l(var1, var2, var3)) {
            return true;
         }
      }

      return super.a(var1, var2, var3, var4);
   }

   @Override
   public boolean aj(int var1) {
      if (super.aj(var1)) {
         return true;
      } else {
         int var2 = this.Bm();
         int var3 = this.Bn();
         if (this.H(var2, var3)) {
            if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL
               && (this.tU.Bx() != net.badlion.a.zw.d.SCROLL || db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_LSHIFT))
               && this.Wm != null) {
               float var5 = this.Wm.nB();
               this.Wm.a(false, true, var1);
               return var5 != this.Wm.nB();
            }

            if (this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
               float var4 = this.Wn.nB();
               this.Wn.a(false, true, var1);
               return var4 != this.Wn.nB();
            }
         }

         return false;
      }
   }

   @Override
   public boolean d(char var1, int var2) {
      boolean var3 = false;
      if ((this.tU.Bx() != net.badlion.a.zw.d.SCROLL || db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_LSHIFT)) && this.Wm != null) {
         this.Wm.af(var2);
         var3 = true;
      }

      if (!var3 && this.Wn != null) {
         this.Wn.af(var2);
      }

      return super.d(var1, var2);
   }

   @Override
   public void G(int var1, int var2) {
      this.Wm.a(true, false, db.getInstance().fI().Ae().getDX());
      this.Wn.a(true, false, db.getInstance().fI().Ae().getDY());
   }

   public net.badlion.a.zw g(boolean var1, boolean var2) {
      this.Wm.setHidden(var1);
      this.Wn.setHidden(var1);
      return (net.badlion.a.zw)super.f(var1, var2);
   }

   public void Bt() {
      this.Br();
      if ((
            this.tU.Bw() == net.badlion.a.zw.d.SCROLL
               || this.tU.Bx() == net.badlion.a.zw.d.SCROLL
               || this.tU.Bw() == net.badlion.a.zw.d.HIDDEN
               || this.tU.Bx() == net.badlion.a.zw.d.HIDDEN
         )
         && this.children != null) {
         for (zu var2 : this.children) {
            if ((this.Hv == null || this.Hv.zG().Dl() == null || this.Hv.zG().Dl().BP() != var2) && var2.Bo()) {
               this.A(var2);
            }
         }
      }
   }

   private void A(zu<?> var1) {
      gM var2 = this.VV.nv();
      Jj var3 = var2.nV();
      float var4 = 0.0F;
      float var5 = 0.0F;
      if (var2.nT().Bx() == net.badlion.a.zw.d.SCROLL && (this.Wn.nM() || var3.IP())) {
         var4 = 9.0F + var3.nm().Kg() + var3.nm().Kh();
      }

      if (var2.nT().Bw() == net.badlion.a.zw.d.SCROLL && this.Wm.nN() == gL.b.HORIZONTAL_BAR && (this.Wm.nM() || var3.IP())) {
         var5 = 9.0F + var3.nm().Kg() + var3.nm().Kh();
      }

      float var6 = Math.round(this.x);
      float var7 = Math.round(this.y);
      float var8 = Math.round(this.x + this.width - var4);
      float var9 = Math.round(this.y + this.height - var5);
      if (this.Wd != null) {
         var6 = Math.max(var6, this.Wd.x1);
         var8 = Math.min(var8, this.Wd.x2);
         var7 = Math.max(var7, this.Wd.y1);
         var9 = Math.min(var9, this.Wd.y2);
      }

      var1.f(var6, var7, var8, var9);
      if (!var1.AW().contains(Kc.RENDER)) {
         var1.Wd = null;
      }

      if (this.Hv != null && !var1.isRegistered()) {
         var1.k(this.Hv);
      }
   }

   public void a(zu<?> var1, float var2, float var3) {
      float var4 = var2 + (this.sU - this.x);
      float var5 = var3 + (this.sV - this.y);
      var1.w(-var4, -var5);
   }

   public void Bu() {
      Jj var1 = this.nv().nV();
      JX var2 = null;
      if (var1 != null) {
         var2 = var1.nm();
      }

      if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL) {
         float var3 = 0.0F;
         if (this.Wm.nN() == gL.b.HORIZONTAL_BAR && this.width < this.Wo) {
            var3 += 9.0F;
            if (var2 != null) {
               var3 += var2.Kh() + var2.Kg();
            }
         }

         this.Wm.ag((int)this.width);
         this.Wm.ah((int)(this.Wo + var3));
         this.Wm.k(0.0F, this.width);
         this.Wm.tu = this.y + this.height;
      }

      if (this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
         float var4 = 0.0F;
         if (this.height < this.Wp) {
            var4 += 9.0F;
            if (var2 != null) {
               var4 += var2.Kh() + var2.Kg();
            }
         }

         this.Wn.ag((int)this.height);
         this.Wn.ah((int)(this.Wp + var4));
         this.Wn.k(this.y, this.y + this.height);
         this.Wn.tu = this.x + this.width;
      }
   }

   @Override
   public JY nn() {
      return this.VV != null ? this.VV.nn() : super.nn();
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
      this.Wm.f(var1, var2, var3, var4);
      this.Wn.f(var1, var2, var3, var4);
      super.f(var1, var2, var3, var4);
   }

   @Override
   public void nL() {
      this.Wm.nL();
      this.Wn.nL();
      super.nL();
   }

   @Override
   protected void nR() {
      this.Wm.nR();
      this.Wn.nR();
      super.nR();
   }

   public void b(JV var1) {
      this.tU = var1;
      if (this.tU.Bw() == net.badlion.a.zw.d.SCROLL || this.tU.Bx() == net.badlion.a.zw.d.SCROLL) {
         this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_ACTION, Kc.MOUSE_SCROLL, Kc.MOUSE_MOVE, Kc.KEY_PRESS});
      } else if (this.tU.Bw() == net.badlion.a.zw.d.HIDDEN || this.tU.Bx() == net.badlion.a.zw.d.HIDDEN) {
         this.c(Kc.RENDER);
      }
   }

   public boolean Bv() {
      return this.Wr;
   }

   public net.badlion.a.zw.d Bw() {
      return this.tU.Bw();
   }

   public net.badlion.a.zw.d Bx() {
      return this.tU.Bx();
   }

   public gL By() {
      return this.Wm;
   }

   public gL Bz() {
      return this.Wn;
   }

   public Collection<zu<?>> BA() {
      return this.Wq;
   }

   public static enum a {
      INLINE,
      BLOCK;
   }

   public static enum b {
      ROW,
      COLUMN;
   }

   public static enum c {
      FLEX_START,
      FLEX_END,
      CENTER,
      SPACE_BETWEEN,
      SPACE_AROUND,
      SPACE_EVENLY;
   }

   public static enum d {
      VISIBLE,
      HIDDEN,
      SCROLL,
      FORCE;
   }
}
