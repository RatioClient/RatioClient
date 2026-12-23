package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;

public class em {
   private static er pa;
   public String name;
   private final eF.c pb;
   public eA pc;
   private FloatBuffer pd;
   private FloatBuffer pe;
   private FloatBuffer pf;
   protected FloatBuffer pg;
   private IntBuffer ph;
   private FloatBuffer pi;
   private int lG;
   private int pj;
   private long pk;
   private int pl;
   private final int pm;

   public em(String var1, eF.c var2) {
      this.name = var1;
      this.pb = var2;
      this.pc = this.pb.kp();
      this.pc.kf();
      this.pm = this.pb.ko().length;
   }

   private void jW() {
      if (pa == null) {
         pa = new er();
      }

      this.pd = BufferUtils.createFloatBuffer(this.pb.kj().length);
      ((Buffer)this.pd.put(this.pb.kj())).flip();
      this.pe = BufferUtils.createFloatBuffer(this.pb.kl().length);
      ((Buffer)this.pe.put(this.pb.kl())).flip();
      this.pf = BufferUtils.createFloatBuffer(this.pb.kk().length);
      ((Buffer)this.pf.put(this.pb.kk())).flip();
      IntBuffer var1 = BufferUtils.createIntBuffer(this.pb.ko().length);
      ((Buffer)var1.put(this.pb.ko())).flip();
      this.pg = BufferUtils.createFloatBuffer(320);
      this.ph = BufferUtils.createIntBuffer(this.pb.kn().length);
      ((Buffer)this.ph.put(this.pb.kn())).flip();
      this.pi = BufferUtils.createFloatBuffer(this.pb.km().length);
      ((Buffer)this.pi.put(this.pb.km())).flip();
      this.lG = aKt.bDY();
      aKt.iO(this.lG);
      this.pj = GL15.glGenBuffers();
      GL15.glBindBuffer(34962, this.pj);
      GL15.glBufferData(
         34962, this.pd.remaining() * 4L + this.pe.remaining() * 4L + this.pf.remaining() * 4L + this.ph.remaining() * 4L + this.pi.remaining() * 4L, 35044
      );
      long var2 = 0L;
      GL20.glEnableVertexAttribArray(0);
      GL20.glVertexAttribPointer(0, 4, 5126, false, 16, 0L);
      GL15.glBufferSubData(34962, var2, this.pd);
      var2 += this.pd.remaining() * 4L;
      GL20.glEnableVertexAttribArray(1);
      GL20.glVertexAttribPointer(1, 3, 5126, false, 12, var2);
      GL15.glBufferSubData(34962, var2, this.pe);
      var2 += this.pe.remaining() * 4L;
      GL20.glEnableVertexAttribArray(2);
      GL20.glVertexAttribPointer(2, 2, 5126, false, 8, var2);
      GL15.glBufferSubData(34962, this.pk = var2, this.pf);
      var2 += this.pf.remaining() * 4L;
      GL20.glEnableVertexAttribArray(3);
      GL20.glVertexAttribPointer(3, 4, 5124, false, 16, var2);
      GL15.glBufferSubData(34962, var2, this.ph);
      var2 += this.ph.remaining() * 4L;
      GL20.glEnableVertexAttribArray(4);
      GL20.glVertexAttribPointer(4, 4, 5126, false, 16, var2);
      GL15.glBufferSubData(34962, var2, this.pi);
      this.pl = GL15.glGenBuffers();
      GL15.glBindBuffer(34963, this.pl);
      GL15.glBufferData(34963, var1, 35044);
      aKt.iO(db.iW.aeI());
      GL15.glBindBuffer(34962, db.iW.aeJ());
      GL15.glBindBuffer(34963, db.iW.aeK());
      this.pb.free();
   }

   public void delete() {
      GL15.glDeleteBuffers(this.pj);
      GL15.glDeleteBuffers(this.pl);
      this.pd = null;
      this.pe = null;
      this.pf = null;
      this.ph = null;
      this.pi = null;
      aKt.iO(db.iW.aeI());
      aKt.iP(this.lG);
   }

   public void jX() {
      if (db.getInstance().fr().legacyGL()) {
         if (!WF.aif()) {
            return;
         }
      } else if (net.badlion.clientcommon.hooks.k.KV() <= 0) {
         return;
      }

      if (this.pd == null) {
         this.jW();
      }

      Vector4f var1 = net.badlion.clientcommon.util.bi.bBT();
      Vector4f var2 = net.badlion.clientcommon.util.bi.G(0.0F, 0.0F, 0.0F, 0.0F);
      Vector3f var3 = net.badlion.clientcommon.util.bi.bBQ();
      Vector3f var4 = net.badlion.clientcommon.util.bi.N(0.0F, 0.0F, 0.0F);
      float[] var5 = this.pb.kj();
      float[] var6 = new float[var5.length];
      float[] var7 = this.pb.kl();
      float[] var8 = new float[var7.length];
      Matrix4f[] var9 = this.pc.pH;
      int var10 = 0;

      for (int var11 = var6.length / 4; var10 < var11; var10++) {
         int var12 = 0;

         for (int var13 = 0; var13 < 4; var13++) {
            float var14 = this.pi.get(var10 * 4 + var13);
            if (var14 > 0.0F) {
               int var15 = this.ph.get(var10 * 4 + var13);
               var1.set(var5[var10 * 4], var5[var10 * 4 + 1], var5[var10 * 4 + 2], 1.0F);
               var9[var15].transform(var1);
               var2.add(var1.mul(var14));
               var3.set(var7[var10 * 3], var7[var10 * 3 + 1], var7[var10 * 3 + 2]);
               var9[var15].transformDirection(var3);
               var4.add(var3.mul(var14));
               var12++;
            }
         }

         if (var12 == 0) {
            var2.set(var5[var10 * 4], var5[var10 * 4 + 1], var5[var10 * 4 + 2], 1.0F);
            var4.set(var7[var10 * 3], var7[var10 * 3 + 1], var7[var10 * 3 + 2]);
         }

         var6[var10 * 4] = var2.x;
         var6[var10 * 4 + 1] = var2.y;
         var6[var10 * 4 + 2] = var2.z;
         var6[var10 * 4 + 3] = var2.w;
         var8[var10 * 3] = var4.x;
         var8[var10 * 3 + 1] = var4.y;
         var8[var10 * 3 + 2] = var4.z;
         var2.set(0.0F, 0.0F, 0.0F, 0.0F);
         var4.set(0.0F, 0.0F, 0.0F);
      }

      this.b(var6);
      this.c(var8);
   }

   private void b(float[] var1) {
      ((Buffer)this.pd).clear();
      ((Buffer)this.pd.put(var1)).flip();
   }

   private void c(float[] var1) {
      ((Buffer)this.pe).clear();
      ((Buffer)this.pe.put(var1)).flip();
   }

   public void a(net.badlion.a.eq var1) {
      this.a(var1, null, null);
   }

   public void a(net.badlion.a.eq var1, String var2, UI var3) {
      if (var1 != null && var1.visible) {
         if (this.pd == null) {
            this.jW();
         }

         if (db.getInstance().fr().legacyGL() && WF.aif()) {
            this.b(var1);
         } else {
            var1.ka();
            if (net.badlion.clientcommon.hooks.k.KV() > 0) {
               this.b(var1, var2, var3);
            } else {
               this.e(var1);
            }
         }
      }
   }

   private void b(net.badlion.a.eq var1, String var2, UI var3) {
      Runnable var4 = () -> {
         GL15.glBindBuffer(34963, this.pl);
         GL11.glDrawElements(4, this.pm, 5125, 0L);
         GL15.glBindBuffer(34963, db.iW.aeK());
      };
      Object var5 = var1.po != null && var2 != null && var3 != null ? var1.po.getResourceLocation() : null;
      net.badlion.clientcommon.hooks.k.b var6 = new net.badlion.clientcommon.hooks.k.b<>(
         new net.badlion.a.en(this, this.pm, 4, 0, this.pd),
         new net.badlion.a.eo(this, this.pm, 2, 0, this.pf),
         new ep(this, this.pm, 3, 0, this.pe),
         var4,
         true,
         null
      );
      var6.apa = var5;
      var6.apb = var2;
      var6.qw = var3;
      net.badlion.clientcommon.hooks.k.aoS.renderAsEntity(var6);
   }

   private void b(net.badlion.a.eq var1) {
      if (var1 == null) {
         this.jY();
      } else {
         this.c(var1);
         this.jY();
         if (var1.po != null) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.minecraft.UM().q(var1.po);
            this.jY();
         }

         this.d(var1);
      }
   }

   private void jY() {
      GL11.glVertexPointer(4, 5126, 16, aJv.getAddress(this.pd));
      GL11.glNormalPointer(5126, 12, aJv.getAddress(this.pe));
      GL15.glBindBuffer(34962, this.pj);
      GL11.glTexCoordPointer(2, 5126, 8, this.pk);
      GL11.glEnableClientState(32884);
      GL11.glEnableClientState(32885);
      GL11.glEnableClientState(32888);
      GL15.glBindBuffer(34963, this.pl);
      GL11.glDrawElements(4, this.pm, 5125, 0L);
      GL15.glBindBuffer(34962, db.iW.aeJ());
      GL15.glBindBuffer(34963, db.iW.aeK());
      GL11.glDisableClientState(32884);
      GL11.glDisableClientState(32885);
      GL11.glDisableClientState(32888);
   }

   private void c(net.badlion.a.eq var1) {
      if (var1 != null && var1.visible) {
         var1.ka();
         int var2 = var1.color;
         float var3 = (var2 >> 16 & 0xFF) / 255.0F;
         float var4 = (var2 >> 8 & 0xFF) / 255.0F;
         float var5 = (var2 & 0xFF) / 255.0F;
         db.iW.color(var3, var4, var5, var1.alpha);
         if (var1.smooth) {
            db.iW.dg(7425);
         }
      }
   }

   private void d(net.badlion.a.eq var1) {
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (var1 != null) {
         if (var1.smooth) {
            db.iW.dg(7424);
         }
      }
   }

   private void e(net.badlion.a.eq var1) {
      db.iW.dh(33985);
      net.badlion.clientcommon.util.aF.bindLightmap();
      var1.kb();
      db.iW.dh(33984);
      OP var2 = pa.getShaderProgram();
      var2.enable();
      pa.a(var1, this);
      db.iW.adZ();
      db.iW.adY();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      aKt.iO(this.lG);
      GL11.glDrawElements(4, this.pm, 5125, 0L);
      aKt.iO(db.iW.aeI());
      var2.disable();
   }
}
