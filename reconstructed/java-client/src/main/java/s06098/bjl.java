package mc;
import com.google.common.collect.Lists;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.List;
import net.badlion.a.LH;
import net.badlion.a.MC;
import net.badlion.a.R;
import net.badlion.a.aQu;
import net.badlion.a.afa;
import net.badlion.a.afn;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.mods.render.bC;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.h;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class bjl<T extends pr> extends biv {  // raw biv required: jar has both float b(T) and inherited biv.b(T):boolean - obfuscator erasure-overload pair javac cannot express generically
   private static final Logger a = LogManager.getLogger();
   private static final blz e = new blz(16, 16);
   protected bbo f;
   protected FloatBuffer g = avd.h(4);
   protected List<blb<T>> h = Lists.newArrayList();
   protected boolean i = false;

   public bjl(biu var1, bbo var2, float var3) {
      super(var1);
      this.f = var2;
      this.c = var3;
   }

   // Public per the external call surface: PlayerItemsLayer.register invokes the
   // erased a(blb):boolean cross-package (truth bin bytecode invokevirtual
   // bln.a:(Lblb;)Z). The obfuscator shrank the flag to ACC_PROTECTED; javac
   // rejects the cross-package call on the protected source form.
   public <V extends pr, U extends blb<V>> boolean a(U var1) {
      return this.h.add((blb<T>)var1);
   }

   protected <V extends pr, U extends blb<V>> boolean b(U var1) {
      return this.h.remove(var1);
   }

   public bbo b() {
      return this.f;
   }

   protected float a(float var1, float var2, float var3) {
      float var4 = var2 - var1;

      while (var4 < -180.0F) {
         var4 += 360.0F;
      }

      while (var4 >= 180.0F) {
         var4 -= 360.0F;
      }

      return var1 + var3 * var4;
   }

   public void C_() {
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      boolean var10 = !var1.ax();
      boolean var11 = !var10 && !var1.f(ave.A().h);
      if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isFalse() && !var10 && !var11) {
         boolean var29 = false;
      } else {
         boolean var10000 = true;
      }

      boolean var12 = true;
      if (var12) {
         MC var13 = var1.renderInstance;
         if (var13 != null) {
            var13.de(var11);
         }

         bfl.E();
         if (ais.s(var1.getBadlionEntity())) {
            float var14 = ais.t(var1.getBadlionEntity());
            bfl.b(var2, var4, var6);
            bfl.a(var14, var14, var14);
            bfl.b(-var2, -var4, -var6);
         }

         bfl.p();
         this.f.p = this.d((T)var1, var9);
         this.f.q = var1.au();
         this.f.r = var1.j_();

         try {
            float var24 = this.a(var1.aJ, var1.aI, var9);
            float var15 = this.a(var1.aL, var1.aK, var9);
            float var16 = var15 - var24;
            if (var1.au() && var1.m instanceof pr) {
               pr var17 = (pr)var1.m;
               var24 = this.a(var17.aJ, var17.aI, var9);
               var16 = var15 - var24;
               float var18 = ns.g(var16);
               if (var18 < -85.0F) {
                  var18 = -85.0F;
               }

               if (var18 >= 85.0F) {
                  var18 = 85.0F;
               }

               var24 = var15 - var18;
               if (var18 * var18 > 2500.0F) {
                  var24 += var18 * 0.2F;
               }
            }

            float var26 = var1.B + (var1.z - var1.B) * var9;
            this.a((T)var1, var2, var4, var6);
            float var27 = this.b((T)var1, var9);
            this.a((T)var1, var27, var24, var9);
            bfl.B();
            bfl.a(-1.0F, -1.0F, 1.0F);
            this.a((T)var1, var9);
            float var19 = 0.0625F;
            bfl.b(0.0F, -1.5078125F, 0.0F);
            float var20 = var1.aA + (var1.aB - var1.aA) * var9;
            float var21 = var1.aC - var1.aB * (1.0F - var9);
            if (var1.j_()) {
               var21 *= 3.0F;
            }

            if (var20 > 1.0F) {
               var20 = 1.0F;
            }

            bfl.d();
            this.f.a(var1, var21, var20, var9);
            this.f.a(var21, var20, var27, var16, var26, 0.0625F, var1);
            if (this.i) {
               boolean var28 = this.c((T)var1);
               this.a((T)var1, var21, var20, var27, var16, var26, 0.0625F);
               if (var28) {
                  this.e();
               }
            } else {
               boolean var22 = this.c((T)var1, var9);
               this.a((T)var1, var21, var20, var27, var16, var26, 0.0625F);
               if (var22) {
                  this.f();
               }

               bfl.a(true);
               if (!(var1 instanceof wn) || !((wn)var1).v()) {
                  this.a((T)var1, var21, var20, var9, var27, var16, var26, 0.0625F);
               }
            }

            bfl.C();
         } catch (Exception var23) {
            a.error("Couldn't render entity", var23);
         }

         bfl.g(bqs.r);
         bfl.w();
         bfl.g(bqs.q);
         bfl.o();
         bfl.F();
      }

      if (!this.i) {
         super.a((T)var1, var2, var4, var6, var8, var9);
      }
   }

   protected boolean c(T var1) {
      int var2 = 16777215;
      if (var1 instanceof wn) {
         aul var3 = (aul)var1.bO();
         if (var3 != null) {
            String var4 = avn.b(var3.e());
            if (var4.length() >= 2) {
               var2 = this.c().b(var4.charAt(1));
            }
         }

         var2 = ais.bhn.a(((wn)var1).getBadlionEntity(), var2);
      }

      float var6 = (var2 >> 16 & 0xFF) / 255.0F;
      float var7 = (var2 >> 8 & 0xFF) / 255.0F;
      float var5 = (var2 & 0xFF) / 255.0F;
      bfl.f();
      bfl.g(bqs.q);
      bfl.c(var6, var7, var5, 1.0F);
      bfl.x();
      bfl.g(bqs.r);
      bfl.x();
      bfl.g(bqs.q);
      return true;
   }

   protected void e() {
      bfl.e();
      bfl.g(bqs.q);
      bfl.w();
      bfl.g(bqs.r);
      bfl.w();
      bfl.g(bqs.q);
   }

   protected void a(T var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      boolean var8 = !var1.ax();
      boolean var9 = !var8 && !var1.f(ave.A().h);
      if (var8 || var9) {
         if (!this.c((T)var1)) {
            return;
         }

         if (var9) {
            bfl.E();
            bfl.c(1.0F, 1.0F, 1.0F, 0.15F);
            bfl.a(false);
            bfl.l();
            bfl.b(770, 771);
            bfl.a(516, 0.003921569F);
         }

         this.f.a(var1, var2, var3, var4, var5, var6, var7);
         if (var9) {
            bfl.k();
            bfl.a(516, 0.1F);
            bfl.F();
            bfl.a(true);
         }
      }
   }

   protected boolean c(T var1, float var2) {
      return this.a((T)var1, var2, true);
   }

   protected boolean a(T var1, float var2, boolean var3) {
      float var4 = var1.c(var2);
      int var5 = this.a((T)var1, var4, var2);
      boolean var6 = (var5 >> 24 & 0xFF) > 0;
      boolean var7 = var1.au > 0 || var1.ax > 0;
      if (!var6 && !var7 && !R.shouldRecolorEntity(var1)) {
         return false;
      } else if (!var6 && !var3 && !R.shouldRecolorEntity(var1)) {
         return false;
      } else {
         bfl.g(bqs.q);
         bfl.w();
         GL11.glTexEnvi(8960, 8704, bqs.t);
         GL11.glTexEnvi(8960, bqs.y, 8448);
         GL11.glTexEnvi(8960, bqs.z, bqs.q);
         GL11.glTexEnvi(8960, bqs.A, bqs.v);
         GL11.glTexEnvi(8960, bqs.C, 768);
         GL11.glTexEnvi(8960, bqs.D, 768);
         GL11.glTexEnvi(8960, bqs.F, 7681);
         GL11.glTexEnvi(8960, bqs.G, bqs.q);
         GL11.glTexEnvi(8960, bqs.J, 770);
         bfl.g(bqs.r);
         bfl.w();
         GL11.glTexEnvi(8960, 8704, bqs.t);
         GL11.glTexEnvi(8960, bqs.y, bqs.u);
         GL11.glTexEnvi(8960, bqs.z, bqs.w);
         GL11.glTexEnvi(8960, bqs.A, bqs.x);
         GL11.glTexEnvi(8960, bqs.B, bqs.w);
         GL11.glTexEnvi(8960, bqs.C, 768);
         GL11.glTexEnvi(8960, bqs.D, 768);
         GL11.glTexEnvi(8960, bqs.E, 770);
         GL11.glTexEnvi(8960, bqs.F, 7681);
         GL11.glTexEnvi(8960, bqs.G, bqs.x);
         GL11.glTexEnvi(8960, bqs.J, 770);
         ((Buffer)this.g).position(0);
         if (var7) {
            U var8 = db.getInstance().getWrapper().getActiveModProfile().getHitColor().beS();
            float var9 = var8.getRed();
            float var10 = var8.getGreen();
            float var11 = var8.getBlue();
            float var12 = var8.getAlpha();
            if (R.shouldRecolorEntity(var1) && (var1.getBadlionEntity().WQ() || var1.getBadlionEntity().WR() || var1.getBadlionEntity().WT())) {
               U var13 = ais.bhF.aGT().get(var1.F()).Ay();
               var9 = (float)(var9 * 0.1 + var13.getRed() * 0.9);
               var10 = (float)(var10 * 0.1 + var13.getGreen() * 0.9);
               var11 = (float)(var11 * 0.1 + var13.getBlue() * 0.9);
               var12 = (float)(var12 * 0.1 + var13.getAlpha() * 0.9);
            }

            this.g.put(var9 / 255.0F);
            this.g.put(var10 / 255.0F);
            this.g.put(var11 / 255.0F);
            this.g.put(var12 / 255.0F);
         } else if (R.shouldRecolorEntity(var1)) {
            bC var14 = db.getInstance().getActiveModProfile().getReachDisplay();
            ais var16 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (var1.getBadlionEntity().WQ() || var1.getBadlionEntity().WR() || var1.getBadlionEntity().WT()) {
               R.setBufferColor(this.g, ais.bhF.aGT().get(var1.F()).Ay());
            } else if (var1.getBadlionEntity().WU() && var16.aDe()) {
               R.setBufferColor(this.g, var16.batColor.Ay());
            } else if (var14.c(var1.getBadlionEntity())) {
               R.setBufferColor(this.g, var14.Ie().Ay());
            }
         } else {
            float var15 = (var5 >> 24 & 0xFF) / 255.0F;
            float var17 = (var5 >> 16 & 0xFF) / 255.0F;
            float var18 = (var5 >> 8 & 0xFF) / 255.0F;
            float var19 = (var5 & 0xFF) / 255.0F;
            this.g.put(var17);
            this.g.put(var18);
            this.g.put(var19);
            this.g.put(1.0F - var15);
         }

         ((Buffer)this.g).flip();
         GL11.glTexEnv(8960, 8705, this.g);
         bfl.g(bqs.s);
         bfl.w();
         bfl.i(e.b());
         GL11.glTexEnvi(8960, 8704, bqs.t);
         GL11.glTexEnvi(8960, bqs.y, 8448);
         GL11.glTexEnvi(8960, bqs.z, bqs.x);
         GL11.glTexEnvi(8960, bqs.A, bqs.r);
         GL11.glTexEnvi(8960, bqs.C, 768);
         GL11.glTexEnvi(8960, bqs.D, 768);
         GL11.glTexEnvi(8960, bqs.F, 7681);
         GL11.glTexEnvi(8960, bqs.G, bqs.x);
         GL11.glTexEnvi(8960, bqs.J, 770);
         bfl.g(bqs.q);
         return true;
      }
   }

   protected void f() {
      bfl.g(bqs.q);
      bfl.w();
      GL11.glTexEnvi(8960, 8704, bqs.t);
      GL11.glTexEnvi(8960, bqs.y, 8448);
      GL11.glTexEnvi(8960, bqs.z, bqs.q);
      GL11.glTexEnvi(8960, bqs.A, bqs.v);
      GL11.glTexEnvi(8960, bqs.C, 768);
      GL11.glTexEnvi(8960, bqs.D, 768);
      GL11.glTexEnvi(8960, bqs.F, 8448);
      GL11.glTexEnvi(8960, bqs.G, bqs.q);
      GL11.glTexEnvi(8960, bqs.H, bqs.v);
      GL11.glTexEnvi(8960, bqs.J, 770);
      GL11.glTexEnvi(8960, bqs.K, 770);
      bfl.g(bqs.r);
      GL11.glTexEnvi(8960, 8704, bqs.t);
      GL11.glTexEnvi(8960, bqs.y, 8448);
      GL11.glTexEnvi(8960, bqs.C, 768);
      GL11.glTexEnvi(8960, bqs.D, 768);
      GL11.glTexEnvi(8960, bqs.z, 5890);
      GL11.glTexEnvi(8960, bqs.A, bqs.x);
      GL11.glTexEnvi(8960, bqs.F, 8448);
      GL11.glTexEnvi(8960, bqs.J, 770);
      GL11.glTexEnvi(8960, bqs.G, 5890);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.g(bqs.s);
      bfl.x();
      bfl.i(0);
      GL11.glTexEnvi(8960, 8704, bqs.t);
      GL11.glTexEnvi(8960, bqs.y, 8448);
      GL11.glTexEnvi(8960, bqs.C, 768);
      GL11.glTexEnvi(8960, bqs.D, 768);
      GL11.glTexEnvi(8960, bqs.z, 5890);
      GL11.glTexEnvi(8960, bqs.A, bqs.x);
      GL11.glTexEnvi(8960, bqs.F, 8448);
      GL11.glTexEnvi(8960, bqs.J, 770);
      GL11.glTexEnvi(8960, bqs.G, 5890);
      bfl.g(bqs.q);
   }

   protected void a(T var1, double var2, double var4, double var6) {
      bfl.b((float)var2, (float)var4, (float)var6);
   }

   protected void a(T var1, float var2, float var3, float var4) {
      bfl.b(180.0F - var3, 0.0F, 1.0F, 0.0F);
      if (var1.ax > 0) {
         float var5 = (var1.ax + var4 - 1.0F) / 20.0F * 1.6F;
         var5 = ns.c(var5);
         if (var5 > 1.0F) {
            var5 = 1.0F;
         }

         bfl.b(var5 * this.b((pr)var1), 0.0F, 0.0F, 1.0F);
      } else {
         String var7 = ANames.sa(var1.e_());
         if (var7 != null && (var7.equals("Dinnerbone") || var7.equals("Grumm")) && (!(var1 instanceof wn) || ((wn)var1).a(wo.a))) {
            bfl.b(0.0F, var1.K + 0.1F, 0.0F);
            bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
         }
      }
   }

   protected float d(T var1, float var2) {
      return var1.l(var2);
   }

   protected float b(T var1, float var2) {
      return var1.W + var2;
   }

   public void a(T var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      List var9 = this.h;
      int var10 = 0;

      for (int var11 = var9.size(); var10 < var11; var10++) {
         blb var12 = (blb)var9.get(var10);
         boolean var13 = this.a((T)var1, var4, var12.b());
         var12.a(var1, var2, var3, var4, var5, var6, var7, var8);
         if (var13) {
            this.f();
         }
      }
   }

   protected float b(pr var1) {
      return 90.0F;
   }

   protected int a(T var1, float var2, float var3) {
      return 0;
   }

   protected void a(T var1, float var2) {
   }

   public void b(T var1, double var2, double var4, double var6) {
      afa var8 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      if (!var8.o(var1.getBadlionEntity())) {
         if (!(var1 instanceof wn)
            || !((wn)var1).controller.cB()
            || !Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().getValue()) {
            float var9 = 1.0F;
            boolean var10 = ais.s(var1.getBadlionEntity());
            if (var10) {
               var9 = ais.t(var1.getBadlionEntity());
            }

            if (this.d((T)var1)) {
               double var11 = var1.h(this.b.c);
               float var13 = var1.av() ? 32.0F : 64.0F;
               if (var11 < var13 * var13) {
                  eu var14 = var1.f_();
                  String var15 = afn.nickManager.apply(var1.getCachedFormattedName());
                  float var16 = 0.02666667F;
                  bfl.a(516, 0.0F);
                  if (var1.av()) {
                     avn var17 = this.c();
                     bfl.E();
                     bfl.b((float)var2, (float)var4 + var1.K * var9 + 0.5F - (var1.j_() ? var1.K * var9 / 2.0F : 0.0F), (float)var6);
                     GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                     bfl.b(-db.minecraft.getRenderManager().getPlayerViewY(), 0.0F, 1.0F, 0.0F);
                     bfl.b(db.minecraft.getRenderManager().getPlayerViewX(), 1.0F, 0.0F, 0.0F);
                     bfl.a(-0.02666667F, -0.02666667F, 0.02666667F);
                     bfl.b(0.0F, 9.374999F, 0.0F);
                     bfl.f();
                     bfl.a(false);
                     bfl.l();
                     bfl.x();
                     bfl.a(770, 771, 1, 0);
                     if (m.a(new aQu(var14), null, false)) {
                        bfl.F();
                        return;
                     }

                     int var18 = var17.a(var15) / 2;
                     boolean var19 = db.kG.a(var1.nameTagHolder.aBu);
                     if (var19) {
                        boolean var20 = net.badlion.clientcommon.util.h.cCx;

                        try {
                           net.badlion.clientcommon.util.h.cCx = true;
                           var18 = var17.a(var15) / 2;
                        } finally {
                           net.badlion.clientcommon.util.h.cCx = var20;
                        }
                     }

                     int var35 = -var18 - 1;
                     byte var21 = -1;
                     int var22 = var18 + 1;
                     byte var23 = 8;
                     if (var1 instanceof wn) {
                        LH.bC(0.125F);
                        LH.a(null, var35, var22, var21, var23);
                        LH.Mo();
                     }

                     if (var8.isEnabled()) {
                        if (var8.awQ()) {
                           gI.b(var35, var21, var22 - var35, var23 - var21, 1.0F, var8.Ic());
                        } else {
                           db.iY.a(var35, var21, var22, var23, var8.Ic());
                        }
                     } else {
                        bfx var24 = bfx.a();
                        bfd var25 = var24.c();
                        var25.a(7, bms.f);
                        var25.b((double)var35, (double)var21, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
                        var25.b((double)var35, (double)var23, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
                        var25.b((double)var22, (double)var23, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
                        var25.b((double)var22, (double)var21, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
                        var24.b();
                     }

                     boolean var36 = var8.awH();
                     var17.rendering3D = true;
                     bfl.w();
                     boolean var37 = var1.aK().equals(afa.awU()) && var8.awJ().isEnabled();
                     if (!var37 || !m.a(var15, -var18, 0, var36, var8.awJ().brc(), 553648127, true)) {
                        int var26 = 553648127;
                        if (var37) {
                           var26 = var8.awJ().brc() & 16777215 | 536870912;
                        }

                        if (var19) {
                           boolean var27 = net.badlion.clientcommon.util.h.cCx;

                           try {
                              net.badlion.clientcommon.util.h.cCx = true;
                              var17.a(var15, -var18, 0.0F, var26, var36);
                           } finally {
                              net.badlion.clientcommon.util.h.cCx = var27;
                           }
                        } else {
                           var17.a(var15, -var18, 0.0F, var26, var36);
                        }
                     }

                     var17.rendering3D = false;
                     bfl.e();
                     bfl.k();
                     bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
                     bfl.F();
                  } else {
                     this.a((T)var1, var2, var4 - (var1.j_() ? var1.K * var9 / 2.0F : 0.0), var6, var15, 0.02666667F, var11);
                  }

                  bfl.a(516, 0.1F);
               }
            }
         }
      }
   }

   protected boolean d(T var1) {
      bew var2 = ave.A().h;
      if (var1 instanceof wn && var1 != var2) {
         auq var3 = var1.bO();
         auq var4 = var2.bO();
         if (var3 != null) {
            auq.a var5 = var3.i();
            switch (var5) {
               case a:
                  return true;
               case b:
                  return false;
               case c:
                  return var4 == null || var3.a(var4);
               case d:
                  return var4 == null || !var3.a(var4);
               default:
                  return true;
            }
         }
      }

      return !db.getInstance().getWrapper().getActiveModProfile().getNameTags().o(var1.getBadlionEntity())
         && var1 != this.b.c
         && !var1.f(var2)
         && var1.l == null;
   }

   public void a(boolean var1) {
      this.i = var1;
   }

   public List<blb<T>> getLayerRenderers() {
      return this.h;
   }

   public void superSuperRender(T var1, double var2, double var4, double var6, float var8, float var9) {
      if (!this.i) {
         super.a((T)var1, var2, var4, var6, var8, var9);
      }
   }

   static {
      int[] var0 = e.e();

      for (int var1 = 0; var1 < 256; var1++) {
         var0[var1] = -1;
      }

      e.d();
   }
}
