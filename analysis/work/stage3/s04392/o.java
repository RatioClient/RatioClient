package net.badlion.a;
import mc.*;

import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class o {
   public static final FloatBuffer cg = BufferUtils.createFloatBuffer(16);
   private static final Map<String, WJ> ch = Maps.newHashMap();
   private static final jy ci = new jy("textures/misc/enchanted_item_glint.png");
   private static final jy cj = new jy("blc/textures/enchanted_item_glint_colored.png");
   public static final float[] ck = new float[16];
   public static pr cl = null;
   public el cm;
   public ew cn;
   public Emote co;
   public int cp;
   public List<Runnable> cq = new ArrayList<>();
   public net.badlion.a.ex cr;
   public boolean cs = false;
   private final ave mc;
   private double ct;
   private double cu;
   private double cv;
   private int counter = 0;
   private boolean cw;
   private boolean cx = false;
   private long cy = -1L;
   private long cz = -1L;
   private final Vector4f cA = new Vector4f();
   private final Matrix4f cB = new Matrix4f();
   private final r cC;
   private final p cD;
   public zx cE = null;
   public float cF = 0.0F;
   public boolean cG = true;
   private float cH;
   private float cI;
   private float cJ;

   public o(el var1, net.badlion.a.ex var2) {
      this.cm = var1;
      this.cr = new net.badlion.a.ex();
      this.cr.a(var2);
      this.mc = ave.A();
      this.cC = new r(this);
      this.cD = new p(this);
   }

   public Vector4f a(pr var1, eB var2, float var3, float var4, float var5, float var6) {
      float var7 = (float) Math.PI;
      this.cA.set(var3, var4, var5, 1.0F);
      var2.pM.transform(this.cA);
      this.cB.identity();
      this.cB.rotateY((180.0F - var1.aI + 180.0F) / 180.0F * (float) Math.PI);
      this.cB.transform(this.cA);
      this.cA.mul(this.cr.scale);
      float var8 = (float)(var1.P + (var1.s - var1.P) * var6);
      float var9 = (float)(var1.Q + (var1.t - var1.Q) * var6);
      float var10 = (float)(var1.R + (var1.u - var1.R) * var6);
      this.cA.x += var8;
      this.cA.y += var9;
      this.cA.z += var10;
      return this.cA;
   }

   public boolean a(bet var1, bln var2, double var3, double var5, double var7, float var9, boolean var10) {
      if (var1.equals(cl)) {
         return false;
      } else if (db.getInstance().fC().ayv() && var1 instanceof ahX) {
         return true;
      } else if (!db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
         return false;
      } else {
         if (this.cB()) {
            Wrapper.getInstance().getActiveModProfile().passEvent(new fF(var1.getBadlionEntity(), var3, var5, var7));
            net.badlion.a.eq var11 = this.cr.meshes.get("body");
            if (var11 != null) {
               jy var12 = var1.i();
               net.badlion.a.eq var13 = this.cr.meshes.get("headwear");
               net.badlion.a.eq var14 = this.cr.meshes.get("bodywear");
               net.badlion.a.eq var15 = this.cr.meshes.get("left_armwear");
               net.badlion.a.eq var16 = this.cr.meshes.get("left_legwear");
               net.badlion.a.eq var17 = this.cr.meshes.get("right_armwear");
               net.badlion.a.eq var18 = this.cr.meshes.get("right_legwear");
               if (var11.texture == null || !var12.b().equals(var11.texture.ait()) || !var12.a().equals(var11.texture.ais())) {
                  var11.texture = db.jd.dY(var12.toString());
                  var13.texture = var11.texture;
                  var14.texture = var11.texture;
                  var15.texture = var11.texture;
                  var16.texture = var11.texture;
                  var17.texture = var11.texture;
                  var18.texture = var11.texture;
               }

               var13.visible = var1.a(wo.g);
               var14.visible = var1.a(wo.b);
               var15.visible = var1.a(wo.c);
               var16.visible = var1.a(wo.e);
               var17.visible = var1.a(wo.d);
               var18.visible = var1.a(wo.f);
               if (!var1.ax()) {
                  var11.alpha = var13.alpha = var14.alpha = var15.alpha = var16.alpha = var17.alpha = var18.alpha = 1.0F;
                  var11.visible = true;
               } else if (!var1.f(ave.A().h)) {
                  var11.alpha = var13.alpha = var14.alpha = var15.alpha = var16.alpha = var17.alpha = var18.alpha = 0.15F;
                  var11.visible = true;
               } else {
                  var11.visible = var13.visible = var14.visible = var15.visible = var16.visible = var17.visible = var18.visible = false;
               }

               if (!this.cw && !var1.l().equals("default")) {
                  this.cm = db.getInstance().fk().oQ;
                  this.cr.a(db.getInstance().fk().oS);
                  if (this.co != null) {
                     this.co.startAnimation(this.cC);
                  }

                  this.cw = true;
               }
            }

            eA var19 = this.cm.oY.qb.get("Armature");
            this.a(var1, var2, var19, var3, var5, var7, var9);
            if (var10) {
               var2.b(var1, var3, var5, var7);
            }

            if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().getValue()) {
               ap.d(var1, var9);
            }
         }

         return this.cB();
      }
   }

   public void a(bet var1, bln var2, eA var3, double var4, double var6, double var8, float var10) {
      if (this.cm != null && this.cm.oZ.size() > 0) {
         float var11 = var1.aJ + (var1.aI - var1.aJ) * var10;
         float var12 = this.cr.scale;
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslated(var4, var6, var8);
         net.badlion.clientcommon.util.aF.glScalef(var12, var12, var12);
         net.badlion.clientcommon.util.aF.glRotatef(180.0F - (var11 - 180.0F), 0.0F, 1.0F, 0.0F);
         if (ais.s(var1.getBadlionEntity())) {
            float var13 = ais.t(var1.getBadlionEntity());
            net.badlion.clientcommon.util.aF.glScalef(var13, var13, var13);
         }

         this.a(var2, var1, var3, var11, var10);
         if (this.co != null && !ave.A().V()) {
            int var14 = (int)this.cn.u(0.0F);
            this.co.progressAnimation(this.cC, var3, var14, var10);
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   private void a(bln var1, bet var2, eA var3, float var4, float var5) {
      db.iW.adT();
      db.iW.adZ();
      db.iW.aW(770, 771);

      for (eA var7 : this.cm.oY.qb.values()) {
         if (var7.enabled) {
            for (eB var9 : var7.pG) {
               var9.reset();
            }

            eB var13 = var7.pF.get(this.cr.head);
            if (var13 != null) {
               float var15 = var2.aL + (var2.aK - var2.aL) * var5;
               float var10 = var2.B + (var2.z - var2.B) * var5;
               var15 = (var4 - var15) / 180.0F * (float) Math.PI;
               var10 = var10 / 180.0F * (float) Math.PI;
               var13.pA = var10;
               var13.pB = var15;
            }

            if (this.cn != null) {
               this.cn.a(var7, var5);
            }

            for (eB var19 : var7.pG) {
               var7.pH[var19.index] = var19.kh();
            }
         }
      }

      for (em var12 : this.cm.oZ) {
         if (var12.pc.enabled) {
            net.badlion.a.eq var14 = this.cr.meshes.get(var12.name);
            if (var14 == null || var14.visible) {
               var12.jX();
            }
         }
      }

      GL11.glEnable(32826);
      this.e(var2, var5);
      GL11.glDisable(32826);
      if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideHeldItemsInEmotes().booleanValue()) {
         this.a(var2, var3);
      }

      this.a(var2, var3.pF.get(this.cr.head));
      db.iW.aea();
      db.iW.adS();
      ap.renderCosmetic(var1, var2, 0.0F, 0.0F, var5, 0.0F, 0.0F, 0.0F, 0.0625F, this.cD);
   }

   private void e(pr var1, float var2) {
      net.badlion.a.eq var3 = this.cr.meshes.get("armor_helmet");
      net.badlion.a.eq var4 = this.cr.meshes.get("armor_chest");
      net.badlion.a.eq var5 = this.cr.meshes.get("armor_leggings");
      net.badlion.a.eq var6 = this.cr.meshes.get("armor_feet");
      if (var3 != null) {
         this.a(var3, var1, 4);
      }

      if (var4 != null) {
         this.a(var4, var1, 3);
      }

      if (var5 != null) {
         this.a(var5, var1, 2);
      }

      if (var6 != null) {
         this.a(var6, var1, 1);
      }

      for (em var8 : this.cm.oZ) {
         if (var8.pc.enabled) {
            var8.a(this.cr.meshes.get(var8.name));
         }
      }

      for (em var13 : this.cm.oZ) {
         if (var13.name.startsWith("armor_")) {
            zx var9 = null;
            String var10 = var13.name;
            switch (var10) {
               case "armor_helmet":
                  var9 = var1.p(4);
                  break;
               case "armor_chest":
                  var9 = var1.p(3);
                  break;
               case "armor_leggings":
                  var9 = var1.p(2);
                  break;
               case "armor_feet":
                  var9 = var1.p(1);
            }

            if (var9 != null && var9.b() instanceof yj && var9.w()) {
               this.a(var13, var1.W + var2);
            }
         }
      }
   }

   private void a(em var1, float var2) {
      net.badlion.a.eq var3 = new net.badlion.a.eq();
      float var4 = var2 - this.cJ;
      float var5 = 0.05F;
      this.cH += var5 * var4 / 5.0F;
      this.cI += var5 * var4;
      if (this.cH > 5.0F) {
         this.cH = 0.0F;
      }

      if (this.cI > 5.0F) {
         this.cI = 0.0F;
      }

      this.cJ = var2;
      var3.pq = true;
      var3.texture = new aQl(cj);
      var3.cH = this.cH;
      var3.cI = this.cI;
      bfl.c(514);
      bfl.a(false);
      db.iW.adW();
      bfl.l();
      bfl.b(768, 769);
      var1.a(var3);
      bfl.b(1, 0);
      bfl.k();
      db.iW.adV();
      bfl.a(true);
      bfl.c(515);
   }

   private void a(net.badlion.a.eq var1, pr var2, int var3) {
      boolean var4 = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideArmorInEmotes().getValue();
      zx var5 = var4 ? null : var2.p(var3);
      if (var5 != null && var5.b() instanceof yj) {
         yj var6 = (yj)var5.b();
         var1.visible = true;
         var1.texture = this.b(var6, this.t(var3));
         var1.po = this.c(var6, this.t(var3));
         var1.color = var6.b(var5);
      } else {
         var1.visible = false;
         var1.color = -1;
      }
   }

   private boolean t(int var1) {
      return var1 == 2;
   }

   private WJ b(yj var1, boolean var2) {
      String var3 = String.format(Locale.ROOT, "textures/models/armor/%s_layer_%d.png", var1.x_().c(), var2 ? 2 : 1);
      WJ var4 = ch.get(var3);
      if (var4 == null) {
         var4 = db.jd.dY(var3);
         ch.put(var3, var4);
      }

      return var4;
   }

   private WJ c(yj var1, boolean var2) {
      if (!var1.x_().c().equals("leather")) {
         return null;
      } else {
         String var3 = String.format(Locale.ROOT, "textures/models/armor/leather_layer_%d_overlay.png", var2 ? 2 : 1);
         WJ var4 = ch.get(var3);
         if (var4 == null) {
            var4 = db.jd.dY(var3);
            ch.put(var3, var4);
         }

         return var4;
      }
   }

   private void a(pr var1, eB var2) {
      zx var3 = var1.p(4);
      if (var3 != null && var2 != null) {
         zw var4 = var3.b();
         if (!(var4 instanceof yj) || ((yj)var4).b != 4) {
            bfl.E();
            this.a(var2);
            bfl.b(0.0F, 0.25F, 0.0F);
            if (!(var4 instanceof aat)) {
               bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            } else {
               bfl.b(0.0F, 0.05F, 0.0F);
            }

            bfl.a(0.625F, 0.625F, 0.625F);
            this.mc.ah().a(var1, var3, bgr.b.d);
            bfl.F();
         }
      }
   }

   private void a(pr var1, eA var2) {
      if (this.cr.renderHeldItems && !db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideHeldItemsInEmotes().getValue()) {
         float var3 = this.cr.scaleItems;
         zx var4 = var1.bA();
         if (this.cE != null) {
            if (this.cF > 0.0F) {
               for (net.badlion.a.ey var7 : this.cG ? this.cr.rightHands.values() : this.cr.leftHands.values()) {
                  this.a(var1, this.cE, var2, var7, var7.pz, var3 * this.cF, this.cG);
               }
            }
         } else if (var4 != null && this.cr.rightHands != null) {
            for (net.badlion.a.ey var9 : this.cr.rightHands.values()) {
               this.a(var1, var4, var2, var9, var9.pz, var3, true);
            }
         }
      }
   }

   private void a(pr var1, zx var2, eA var3, net.badlion.a.ey var4, String var5, float var6, boolean var7) {
      zw var8 = var2.b();
      eB var9 = var3.pF.get(var5);
      if (var9 != null) {
         bfl.E();
         this.a(var9);
         if (!var7) {
            bfl.b(0.0625F * (2.0F - 3.0F * (1.0F - this.cF)), -0.125F, 0.1875F);
            bfl.b(90.0F, 0.0F, 0.0F, 1.0F);
            bfl.b(-45.0F, 0.0F, 1.0F, 0.0F);
         } else {
            bfl.b(0.0F, -0.0625F, 0.0625F);
         }

         bfl.a(var6 * var4.dK, var6 * var4.dL, var6 * var4.dM);
         if (var8 instanceof yo && afh.a(var8).b() == 2) {
            bfl.b(0.0F, 0.1875F, -0.3125F);
            bfl.b(20.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(45.0F, 0.0F, 1.0F, 0.0F);
            bfl.a(-0.375F, -0.375F, 0.375F);
         }

         this.mc.ah().a(var1, var2, bgr.b.b);
         bfl.F();
      }
   }

   public void d(pr var1) {
      for (Runnable var3 : this.cq) {
         var3.run();
      }

      this.cq.clear();
      if (this.cn != null && this.counter <= 0) {
         this.cn.update();
         double var14 = var1.s - this.ct;
         double var4 = var1.t - this.cu;
         double var6 = var1.u - this.cv;
         boolean var8 = var14 * var14 + var4 * var4 + var6 * var6 > 0.0025000000000000005;
         boolean var9 = var1.ar && var1.az == 0.0F && !var1.bJ();
         boolean var10 = var1.av() || var9;
         boolean var11 = var1.equals(this.mc.h);
         long var12 = System.currentTimeMillis();
         if (var8) {
            var10 |= !this.cn.supportsRunning;
            if (!var10 && !var11 && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSeeOthersRunningEmotes().isFalse()) {
               this.cx = true;
            }
         } else if (!var10 && this.cx) {
            if (this.cy == -1L) {
               this.cy = var12;
            } else if (this.cy + 1000L < var12) {
               this.cx = false;
               this.cy = -1L;
            }
         }

         if (var11) {
            if (this.cz + 5000L <= var12) {
               ej.jU().execute(() -> ej.a(this.cp, false, 2));
               this.cz = var12;
            }
         } else if (this.cz + 11000L < System.currentTimeMillis()) {
            this.v(0);
         }

         if (this.cn != null && this.cn.isFinished() || var11 && var10) {
            this.cC.cL = var1;
            if (var10) {
               this.v(0);
            } else {
               this.cA();
            }
         }
      }

      if (this.counter >= 0) {
         if (this.cs && this.cn == null && this.counter == 0) {
            this.cs = false;
            db.minecraft.getGameSettings().dv(0);
            db.minecraft.Vk();
         }

         this.counter--;
      }

      this.ct = var1.s;
      this.cu = var1.t;
      this.cv = var1.u;
   }

   public void a(eB var1) {
      Matrix4f var2 = var1.pM;
      ((Buffer)cg).clear();
      cg.put(var2.get(ck));
      ((Buffer)cg).flip();
      GL11.glMultMatrix(cg);
   }

   public void cA() {
      this.v(5);
   }

   public void v(int var1) {
      if (this.co != null) {
         this.co.stopAnimation(this.cC);
         bew var2 = ave.A().h;
         if (var2 != null && var2.controller.equals(this)) {
            int var3 = this.cp;
            if (db.getInstance().fC().isRecording()) {
               JsonObject var4 = new JsonObject();
               var4.add("keepAlive", new JsonPrimitive(1));
               db.getInstance().fC().ayk().a(new net.badlion.clientcommon.type.cosmetics.response.g(var2.aK(), aNH.EMOTE, var3).r(var4));
            }

            ej.jU().execute(() -> ej.a(var3, false, 1));
            String var6 = this.co.nextId;
            if (var6 != null) {
               Emote var5 = db.getInstance().fk().ad(var6);
               this.a(var2, var5, null);
               this.counter = 0;
               this.cx = false;
               this.cy = -1L;
               this.cz = -1L;
               return;
            }
         }
      }

      this.co = null;
      this.cp = -1;
      this.cn = null;
      this.counter = var1;
      this.cx = false;
      this.cy = -1L;
      this.cz = -1L;
   }

   public void a(pr var1, Emote var2, Float var3) {
      if (db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
         if (var2 != null) {
            ez var4 = this.cm.oY.qa.get(var2.getActionName());
            if (var4 != null) {
               ew var5 = new ew(var4);
               var5.px = var2.getRepetitions();
               if (var3 != null) {
                  var5.pt = var3;
               }

               dF var6 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
               if (var1.equals(this.mc.h)) {
                  if (var6.getAllowRunningInEmotes().isTrue()) {
                     var5.supportsRunning = true;
                  }
               } else {
                  var5.supportsRunning = var2.supportsRunning;
               }

               if (var5.px > 1) {
                  var5.pw = true;
               }

               if (!this.cB()) {
                  this.counter = 5;
               }

               this.cC.cL = var1;
               if (this.co != null) {
                  this.co.stopAnimation(this.cC);
               }

               this.cn = var5;
               this.co = var2;
               this.cp = db.getInstance().fk().ac(this.co.getId());
               this.co.startAnimation(this.cC);
               this.cz = System.currentTimeMillis();
               dF.d var7 = var6.getEmotePerspective();
               if (db.getInstance().getActiveModProfile().getAFKDetector().bcj()) {
                  var7 = dF.d.THIRD_PERSON;
               }

               if (var1 == this.mc.h && db.minecraft.getGameSettings().ahf() != var7.getIndex()) {
                  db.minecraft.getGameSettings().dv(var7.getIndex());
                  db.minecraft.Vk();
                  this.cs = true;
               }
            }
         }
      }
   }

   public boolean cB() {
      return this.cn != null && this.counter <= 0 && !this.cx;
   }

   public void cC() {
      this.cz = System.currentTimeMillis();
   }
}
