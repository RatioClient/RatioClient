package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL42;

public final class Mx {
   private static final Logger LOGGER = LogManager.getLogger(Mx.class);
   private static final Matrix4f awL = new Matrix4f();
   private static final Mx awM = new Mx();
   private final ByteBuffer awN = BufferUtils.createByteBuffer(576);
   private net.badlion.clientcommon.manager.buffer.c awO;
   private int asp;
   private int asn;
   private final Map<Class<?>, Map<String, Mx.b>> awP = new IdentityHashMap<>();
   private final Map<Integer, Mx.b> awQ = new HashMap<>();
   private OP awR;
   private int id = 0;
   private Matrix4f aoU = awL;
   private boolean awS;
   public static String awT;
   public final Matrix4f awU = new Matrix4f();
   private boolean lF = true;
   public double awV = 0.0;
   public double awW = 0.0;
   public double awX = 0.0;
   private MD awY;
   private Mw awZ;
   private final boolean axa;

   public Mx() {
      String var1 = GL11.glGetString(7937);
      this.axa = Objects.equals(var1, "Intel(R) HD Graphics 4000") || Objects.equals(var1, "Intel HD Graphics 4000 OpenGL Engine");
      if (db.iW.aeF() && db.getInstance().fr().is1_8() && !this.axa) {
         this.awO = new net.badlion.clientcommon.manager.buffer.c("entity-batch-manager", new Mx.a());
         this.awO.bind();
         this.asp = GL15.glGenBuffers();
         GL15.glBindBuffer(34962, this.asp);
         byte var2 = 24;
         GL20.glEnableVertexAttribArray(3);
         GL30.glVertexAttribIPointer(3, 1, 5124, var2, 0L);
         GL33.glVertexAttribDivisor(3, 1);
         GL20.glEnableVertexAttribArray(4);
         GL20.glVertexAttribPointer(4, 4, 5121, false, var2, 4L);
         GL33.glVertexAttribDivisor(4, 1);
         GL20.glEnableVertexAttribArray(5);
         GL20.glVertexAttribPointer(5, 1, 5126, false, var2, 8L);
         GL33.glVertexAttribDivisor(5, 1);
         GL20.glEnableVertexAttribArray(6);
         GL20.glVertexAttribPointer(6, 4, 5121, true, var2, 12L);
         GL33.glVertexAttribDivisor(6, 1);
         GL20.glEnableVertexAttribArray(7);
         GL20.glVertexAttribPointer(7, 4, 5121, true, var2, 16L);
         GL33.glVertexAttribDivisor(7, 1);
         GL20.glEnableVertexAttribArray(8);
         GL20.glVertexAttribPointer(8, 1, 5126, false, var2, 20L);
         GL33.glVertexAttribDivisor(8, 1);
         this.asn = GL15.glGenBuffers();
         GL15.glBindBuffer(37074, this.asn);
         GL30.glBindBufferBase(37074, 9, this.asn);
         LOGGER.debug(
            "Max SSBO Block size {}, Max SSBO Bindings {}, SSBO SIZE {}", GL11.glGetInteger(37086), GL11.glGetInteger(37085), GL11.glGetInteger(37077)
         );
         GL30.glBindVertexArray(db.iW.aeI());
         GL15.glBindBuffer(34962, db.iW.aeJ());
         GL15.glBindBuffer(37074, 0);
         this.Mj();
         this.awZ = new Mw(this.asp, this.asn, this);
         this.awY = new MD(this);
      } else {
         this.lF = false;
      }
   }

   private void Mj() {
      this.awR = new OP(My.Op(), My.Oq(), false, true, false);
      this.awR.dp("entityTexture");
      this.awR.dp("lightTexture");
      this.awR.dp("first");
      this.awR.dp("useTextureArray");
      this.awR.dp("playerTextures");
      this.awR.dp("projectionMatrix");
      this.awR.dp("viewMatrix");
      this.awR.dp("overlayTexture");
      this.awR.dp("hasOverlay");
      this.awR.dp("glintTexture");
      this.awR.dp("eyesOverlay");
      this.awR.dp("hitColor");
      this.awR.dp("fogStart");
      this.awR.dp("fogEnd");
      this.awR.dp("fogColor");
      this.awR.dp("fogDensity");
      this.awR.dp("fogType");
      this.awR.dp("capeTextures");
      this.awR.dp("capeBoxID");
      this.awR.dp("isSpectating");
      this.awR.dp("lerp");
      this.awR.enable();
      GL20.glUniform1i(this.awR.dq("entityTexture"), 0);
      GL20.glUniform1i(this.awR.dq("lightTexture"), 1);
      GL20.glUniform1i(this.awR.dq("playerTextures"), 2);
      GL20.glUniform1i(this.awR.dq("overlayTexture"), 3);
      GL20.glUniform1i(this.awR.dq("glintTexture"), 4);
      GL20.glUniform1i(this.awR.dq("capeTextures"), 5);
      this.awR.disable();
      this.awR.RF();
      if (this.awR.getProgram() == -1) {
         this.lF = false;
      }
   }

   public int a(ByteBuffer var1, Class<?> var2, String var3) {
      ((Buffer)var1).flip();
      net.badlion.clientcommon.manager.buffer.e var4 = this.awO.b(var1);
      Object var5 = this.awP.get(var2);
      if (var5 == null) {
         var5 = new HashMap();
         this.awP.put(var2, (Map<String, Mx.b>)var5);
      }

      Mx.b var6 = (Mx.b)var5.get(var3);
      if (var6 == null) {
         var6 = new Mx.b(this.id, var4.asU, var2);
         this.awQ.put(this.id, var6);
         var5.put(var3, var6);
      } else {
         var6.a(this.id, var4.asU);
      }

      return this.id++;
   }

   public void a(Class<?> var1, int var2, String var3) {
      Mx.b var4 = this.awQ.get(var2);
      Map var5 = this.awP.get(var1);
      var5.put(var3, var4);
   }

   public Mx.b bN(int var1) {
      return this.awQ.get(var1);
   }

   public void bO(int var1) {
      this.awY.ca(var1);
   }

   public void render() {
      if (this.lF) {
         if (!this.awY.isEmpty()) {
            this.awZ.a(this.awY);
            this.awR.enable();
            GL20.glUniform1f(this.awR.dq("fogStart"), db.iW.aee());
            GL20.glUniform1f(this.awR.dq("fogEnd"), db.iW.aef());
            GL20.glUniform4f(this.awR.dq("fogColor"), VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
            GL20.glUniform1f(this.awR.dq("fogDensity"), db.iW.aeg());
            GL20.glUniform1i(this.awR.dq("fogType"), !VQ.adC() ? 0 : db.iW.aed().ordinal());
            GL20.glUniform1i(this.awR.dq("isSpectating"), db.minecraft.UP().YO() ? 1 : 0);
            float var1 = db.minecraft.UR().ake();
            GL20.glUniform1f(this.awR.dq("lerp"), var1);
            this.Od();
            db.iW.aej();
            db.iW.adY();
            db.iW.adZ();
            db.iW.aW(770, 771);
            db.iW.dM(true);
            db.iW.dh(33988);
            db.iW.aem();
            db.minecraft.UM().q(WN.aMz);
            db.iW.dh(33984);
            this.awO.bind();
            int var2 = 0;
            net.badlion.clientcommon.util.U var3 = db.getInstance().getWrapper().getActiveModProfile().getHitColor().beS();
            GL20.glUniform4f(this.awR.dq("hitColor"), var3.getRed() / 255.0F, var3.getGreen() / 255.0F, var3.getBlue() / 255.0F, var3.getAlpha() / 255.0F);
            List var4 = this.awY.Pd();
            List var5 = this.awY.Pe();
            if (!var4.isEmpty() || !var5.isEmpty()) {
               db.iW.adZ();
               db.iW.n(770, 771, 1, 0);
               GL20.glUniform1i(this.awR.dq("useTextureArray"), 1);
               db.iW.dh(33986);
               this.awY.Pi();
               db.iW.dh(33989);
               this.awY.Pj();
               db.iW.dh(33984);
               if (!var4.isEmpty()) {
                  Mx.b var6 = ((MC)var4.get(0)).Oz();
                  GL20.glUniform1i(this.awR.dq("first"), var6.first);
                  GL20.glUniform1i(this.awR.dq("capeBoxID"), var6.axh);
                  GL15.glBindBuffer(34963, var6.axg);
                  GL31.glDrawElementsInstanced(7, var6.count, 5125, 0L, var4.size());
                  var2 += var4.size();
               }

               if (!var5.isEmpty()) {
                  Mx.b var21 = ((MC)var5.get(0)).Oz();
                  GL20.glUniform1i(this.awR.dq("first"), var21.first);
                  GL20.glUniform1i(this.awR.dq("capeBoxID"), var21.axh);
                  GL15.glBindBuffer(34963, var21.axg);
                  GL42.glDrawElementsInstancedBaseInstance(7, var21.count, 5125, 0L, var5.size(), var2);
                  var2 += var5.size();
               }

               GL15.glBindBuffer(34963, db.iW.aeK());
               GL20.glUniform1i(this.awR.dq("useTextureArray"), 0);
            }

            for (Entry var7 : this.awY.Pf().entrySet()) {
               Map var8 = (Map)var7.getValue();

               for (Entry var10 : var8.entrySet()) {
                  if (!((List)var10.getValue()).isEmpty()) {
                     String var11 = (String)var10.getKey();
                     boolean var12 = var11.equals("playerSkulls");
                     Mx.b var13 = this.awP.get(var7.getKey()).get(var11);
                     if (var12) {
                        GL20.glUniform1i(this.awR.dq("useTextureArray"), 1);
                        db.iW.dh(33986);
                        this.awY.Pk();
                        db.iW.dh(33984);
                        db.iW.adZ();
                        db.iW.n(770, 771, 1, 0);
                     }

                     if (var11.contains("::/::slim")) {
                        var11 = var11.substring(0, var11.length() - "::/::slim".length());
                     }

                     GL20.glUniform1i(this.awR.dq("first"), var13.first);
                     boolean var14 = var11.contains("leather");
                     boolean var15 = var11.contains("spider.png");
                     boolean var16 = var11.contains("enderman.png");
                     boolean var17 = var15 || var16;
                     boolean var18 = var14 || var17;
                     WJ var19 = ais.bhn.aGt();
                     String var20 = "";
                     if (var18) {
                        if (var14) {
                           var20 = var11.replace(".png", "_overlay.png");
                        } else if (var15) {
                           if (var11.contains("cave")) {
                              var20 = var11.replace("spider/cave_spider", "spider_eyes");
                           } else {
                              var20 = var11.replace("spider/spider", "spider_eyes");
                           }
                        } else if (ais.bhn.aGs()) {
                           var20 = var11.replace(var19.ais(), "minecraft:textures/entity/enderman/enderman_eyes.png");
                        } else {
                           var20 = var11.replace("enderman.png", "enderman_eyes.png");
                        }
                     }

                     if (var11.equals(var19.ais())) {
                        var11 = var19.toString();
                     }

                     GL20.glUniform1i(this.awR.dq("hasOverlay"), var14 ? 1 : 0);
                     GL20.glUniform1i(this.awR.dq("eyesOverlay"), var17 ? 1 : 0);
                     if (!var11.equals("playerSkulls")) {
                        db.minecraft.UM().q(db.jd.dY(var11));
                     }

                     if (var18) {
                        db.iW.dh(33987);
                        db.iW.aem();
                        db.minecraft.UM().q(db.jd.dY(var20));
                        db.iW.dh(33984);
                     }

                     GL42.glDrawArraysInstancedBaseInstance(7, var13.first, var13.count, ((List)var10.getValue()).size(), var2);
                     var2 += ((List)var10.getValue()).size();
                     if (var17) {
                        GL20.glUniform1i(this.awR.dq("eyesOverlay"), 0);
                     }

                     if (var14) {
                        GL20.glUniform1i(this.awR.dq("hasOverlay"), 0);
                     }

                     if (var12) {
                        GL20.glUniform1i(this.awR.dq("useTextureArray"), 0);
                        db.iW.aea();
                     }
                  }
               }
            }

            GL30.glBindVertexArray(db.iW.aeI());
            db.iW.aei();
            db.iW.dh(33989);
            GL11.glBindTexture(35866, 0);
            db.iW.aen();
            db.iW.dh(33988);
            db.iW.cw(0);
            db.iW.aen();
            db.iW.dh(33987);
            db.iW.cw(0);
            db.iW.aen();
            db.iW.dh(33986);
            GL11.glBindTexture(35866, 0);
            db.iW.aen();
            db.iW.dh(33984);
            this.awR.disable();
            this.aoU = awL;
            this.awY.reset();
            db.minecraft.Va().dK(true);
         }
      }
   }

   public MC a(Class<?> var1, UI var2, String var3, Vector4f var4, boolean var5, float var6, Mv var7) {
      return this.awY.a(var1, var2, var3, var7 != null, var7 != null ? var7.ordinal() : 0, var4, var5, var6);
   }

   public void Od() {
      net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
      db.jh.glUniformMatrix4(this.awR.dq("projectionMatrix"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
      net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
      db.jh.glUniformMatrix4(this.awR.dq("viewMatrix"), false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
   }

   public void Oe() {
      int var1 = net.badlion.clientcommon.util.aF.cFV;
      net.badlion.clientcommon.util.aF.matrixMode(5888, false);
      net.badlion.clientcommon.util.aF.glPushMatrix(false);
      Matrix4f var2 = this.aoU.mul(net.badlion.clientcommon.util.aF.cFW.bzy().bBy(), awL);
      net.badlion.clientcommon.util.aF.cFW.bzy().bBy().set(var2);
      net.badlion.clientcommon.util.aF.cFW.bzw();
      GL11.glLoadMatrix(net.badlion.clientcommon.util.aF.cFW.bzx());
      net.badlion.clientcommon.util.aF.glPopMatrix(false);
      net.badlion.clientcommon.util.aF.matrixMode(var1, false);
   }

   public net.badlion.clientcommon.util.aF.b Of() {
      int var1 = net.badlion.clientcommon.util.aF.cFV;
      net.badlion.clientcommon.util.aF.matrixMode(5888, false);
      net.badlion.clientcommon.util.aF.b var2 = net.badlion.clientcommon.util.aF.push(true);
      this.awU.set(net.badlion.clientcommon.util.aF.cFW.bzy().bBy());
      Matrix4f var3 = this.aoU.mul(net.badlion.clientcommon.util.aF.cFW.bzy().bBy(), net.badlion.clientcommon.util.bi.bBW());
      net.badlion.clientcommon.util.aF.cFW.bzy().bBy().set(var3);
      net.badlion.clientcommon.util.aF.cFW.bzw();
      GL11.glLoadMatrix(net.badlion.clientcommon.util.aF.cFW.bzx());
      net.badlion.clientcommon.util.aF.cFW.bzy().bBy().set(this.aoU);
      net.badlion.clientcommon.util.aF.matrixMode(var1, false);
      return var2;
   }

   public boolean Og() {
      return this.lF
         && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().getValue()
         && this.awS
         && !WF.aif()
         && !db.getInstance().fC().ayv();
   }

   public List<String> Nf() {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().getValue() && this.lF && !WF.aif()) {
         return null;
      } else if (db.getInstance().fr().is1_12AndUp()) {
         return null;
      } else {
         ArrayList var1 = new ArrayList();
         if (!db.iW.aeF()) {
            var1.add(LC.b("Computer does not support OpenGL 4.3"));
         } else if (this.awR != null && this.awR.getProgram() == -1) {
            var1.add(LC.b("Failed to compiled Shader"));
         }

         if (WF.aif()) {
            var1.add(LC.b("Optifine Shaders are active"));
         }

         if (this.axa) {
            var1.add(LC.b("Not supported on") + " Intel(R) HD Graphics 4000");
         }

         return var1;
      }
   }

   public boolean b(Class<?> var1, String var2) {
      Map var3 = this.awP.get(var1);
      if (var3 == null) {
         return false;
      } else {
         Mx.b var4 = (Mx.b)var3.get(var2);
         return var4 != null;
      }
   }

   public MD Oh() {
      return this.awY;
   }

   public Mx.b c(Class<?> var1, String var2) {
      return this.awP.get(var1).get(var2);
   }

   public static ByteBuffer Oi() {
      return Ok().awN;
   }

   public Matrix4f Oj() {
      return this.aoU;
   }

   public static Mx Ok() {
      return awM;
   }

   public void bP(int var1) {
   }

   public boolean isSupported() {
      return this.lF;
   }

   public void dc(boolean var1) {
      this.awS = var1;
   }

   public void reload() {
      this.awR.delete();
      this.Mj();
   }

   public void q(double var1, double var3, double var5) {
      this.awV = var1;
      this.awW = var3;
      this.awX = var5;
   }

   public Map<Class<?>, Map<String, Mx.b>> Ol() {
      return this.awP;
   }

   static class a implements Runnable {
      @Override
      public void run() {
         byte var1 = 24;
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, var1, 0L);
         GL20.glEnableVertexAttribArray(1);
         GL20.glVertexAttribPointer(1, 2, 5126, false, var1, 12L);
         GL20.glEnableVertexAttribArray(2);
         GL20.glVertexAttribPointer(2, 4, 5120, true, var1, 20L);
      }
   }

   public static final class b {
      final int first;
      public final int axb;
      int count;
      Map<Integer, net.badlion.clientcommon.manager.buffer.h> axc = new HashMap<>();
      int[] axd;
      int[] axe;
      IntBuffer axf;
      int axg = -1;
      public int axh = -1;
      Class<?> axi;
      public Pair<Integer, Integer> axj = Pair.of(-1, -1);
      int axk = -1;

      public b(int var1, net.badlion.clientcommon.manager.buffer.h var2, Class<?> var3) {
         this.first = var2.start / 24;
         this.count = var2.length / 24;
         this.axc.put(var1, var2);
         this.axb = var1;
         this.axi = var3;
      }

      public void a(int var1, net.badlion.clientcommon.manager.buffer.h var2) {
         this.axc.put(var1, var2);
         this.count = this.count + var2.length / 24;
      }

      public void f(int[] var1) {
         this.axd = var1;
         this.axe = new int[this.axc.size() - var1.length];
         int var2 = 0;

         for (Integer var4 : this.axc.keySet()) {
            boolean var5 = false;

            for (int var9 : var1) {
               if (var4 == var9) {
                  var5 = true;
                  break;
               }
            }

            if (!var5) {
               this.axe[var2] = var4;
               var2++;
            }
         }

         this.axf = BufferUtils.createIntBuffer(this.count);

         for (int var16 : this.axe) {
            net.badlion.clientcommon.manager.buffer.h var18 = this.axc.get(var16);
            int var20 = var18.start / 24;

            for (int var22 = 0; var22 < var18.length / 24; var22++) {
               this.axf.put(var20 + var22);
            }
         }

         for (int var17 : this.axd) {
            net.badlion.clientcommon.manager.buffer.h var19 = this.axc.get(var17);
            int var21 = var19.start / 24;

            for (int var23 = 0; var23 < var19.length / 24; var23++) {
               this.axf.put(var21 + var23);
            }
         }

         ((Buffer)this.axf).flip();
         this.axg = GL15.glGenBuffers();
         GL15.glBindBuffer(34963, this.axg);
         GL15.glBufferData(34963, this.axf, 35044);
         GL15.glBindBuffer(34963, db.iW.aeK());
      }

      public void bQ(int var1) {
         this.axh = var1 - this.axb;
      }

      public void b(Pair<Integer, Integer> var1) {
         this.axj = Pair.of((Integer)var1.getA() - this.axb, (Integer)var1.getB() - this.axb);
      }

      public void bR(int var1) {
         this.axk = var1 - this.axb;
      }

      public int Om() {
         return this.axk;
      }

      public int On() {
         return this.axc.size();
      }

      public Class<?> Oo() {
         return this.axi;
      }

      @Override
      public String toString() {
         return "EntityModelData{first="
            + this.first
            + ", baseIndex="
            + this.axb
            + ", count="
            + this.count
            + ", capeBoxIndex="
            + this.axh
            + ", entityType="
            + this.axi.getName()
            + ", headBoxIndex="
            + this.axj
            + ", headArmorBoxIndex="
            + this.axk
            + '}';
      }
   }
}
