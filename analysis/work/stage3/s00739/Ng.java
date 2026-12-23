package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.HashSet;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class Ng {
   private static final Logger LOGGER = LogManager.getLogger(Ng.class);
   private final Set<Nd> aAp = new HashSet<>();

   public Nd a(int var1, int var2, Function<Nd, Nd> var3) {
      int var4 = this.Qh();
      if (var4 == -1) {
         return null;
      } else {
         Nd var5 = new Nd(var4, var1, var2);
         var5 = (Nd)var3.apply(var5);
         this.dl(false);
         this.aAp.add(var5);
         return var5;
      }
   }

   public Nd aw(int var1, int var2) {
      int var3 = this.Qh();
      if (var3 == -1) {
         return null;
      } else {
         Nd var4 = new Nd(var3, var1, var2);
         this.a(var4, Nc.b.TEXTURE, Nc.c.COLOR, new Nc.a(), 0);
         this.dl(false);
         this.aAp.add(var4);
         return var4;
      }
   }

   public Nd a(int var1, int var2, net.badlion.clientcommon.util.ac<Nd> var3) {
      int var4 = this.Qh();
      if (var4 == -1) {
         return null;
      } else {
         Nd var5 = new Nd(var4, var1, var2);
         var3.accept(var5);
         this.dl(false);
         this.aAp.add(var5);
         return var5;
      }
   }

   public Nd ax(int var1, int var2) {
      return this.a(var1, var2, Nc.c.DEPTH);
   }

   public Nd a(int var1, int var2, Nc.c var3) {
      int var4 = this.Qh();
      if (var4 == -1) {
         return null;
      } else {
         Nd var5 = new Nd(var4, var1, var2);
         this.a(var5, Nc.b.TEXTURE, Nc.c.COLOR, new Nc.a(), 0);
         this.a(var5, Nc.b.TEXTURE, var3, new Nc.a(), 0);
         this.dl(false);
         this.aAp.add(var5);
         return var5;
      }
   }

   public Nd ay(int var1, int var2) {
      int var3 = this.Qh();
      if (var3 == -1) {
         return null;
      } else {
         Nd var4 = new Nd(var3, var1, var2);
         this.a(var4, Nc.b.BUFFER_MULTI_SAMPLE, Nc.c.COLOR, new Nc.a(), 0);
         this.a(var4, Nc.b.BUFFER_MULTI_SAMPLE, Nc.c.DEPTH, new Nc.a(), 0);
         this.dl(false);
         this.aAp.add(var4);
         return var4;
      }
   }

   public Nd az(int var1, int var2) {
      int var3 = this.Qh();
      if (var3 == -1) {
         return null;
      } else {
         Nd var4 = new Nd(var3, var1, var2);
         this.a(var4, Nc.b.TEXTURE, Nc.c.DEPTH, new Nc.a(), 0);
         this.dl(false);
         this.aAp.add(var4);
         return var4;
      }
   }

   public void aA(int var1, int var2) {
      Nf.at(var1, var2);
   }

   public void b(@NotNull Nd var1) {
      this.a(var1, true);
   }

   public void a(@NotNull Nd var1, boolean var2) {
      Nf.at(Nf.GL_FRAMEBUFFER, var1.getId());
      if (var2) {
         GL11.glClear(16640);
         net.badlion.clientcommon.util.aF.viewport(0, 0, var1.getWidth(), var1.getHeight());
      }
   }

   public void dl(boolean var1) {
      this.g(db.minecraft.UH(), db.minecraft.UI(), var1);
   }

   public void g(int var1, int var2, boolean var3) {
      int var4 = db.minecraft.Vv().getId();
      if (!db.minecraft.Vv().isEnabled()) {
         var4 = -1;
      }

      Nf.at(Nf.GL_FRAMEBUFFER, var4 == -1 ? 0 : var4);
      if (var3) {
         net.badlion.clientcommon.util.aF.viewport(0, 0, var1, var2);
      }
   }

   public Set<Nd> Qg() {
      return this.aAp;
   }

   public void c(Nd var1) {
      if (var1 != null) {
         this.aAp.remove(var1);
         Nf.cf(var1.getId());
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Nd var1, Nc.b var2, Nc.c var3, Nc.a var4, int var5) {
      short var10 = 5121;
      int var7;
      int var8;
      int var9;
      switch (var3) {
         case COLOR_FLOAT:
            var7 = Nf.GL_COLOR_ATTACHMENT0 + var5;
            var8 = 34836;
            var9 = 6408;
            var10 = 5126;
            break;
         case COLOR:
            var7 = Nf.GL_COLOR_ATTACHMENT0 + var5;
            var8 = 32856;
            var9 = 6408;
            break;
         case DEPTH:
            var7 = Nf.GL_DEPTH_ATTACHMENT;
            var8 = 33191;
            var9 = 6402;
            break;
         case DEPTH_16:
            var7 = Nf.GL_DEPTH_ATTACHMENT;
            var8 = 33189;
            var9 = 6402;
            break;
         case MC_DEPTH:
            var7 = Nf.GL_DEPTH_ATTACHMENT;
            var8 = 6402;
            var9 = 6402;
            var10 = 5126;
            break;
         case STENCIL:
            var7 = Nf.GL_STENCIL_ATTACHMENT;
            var8 = Nf.GL_STENCIL_INDEX16;
            var9 = Nf.GL_DEPTH24_STENCIL8;
            break;
         default:
            return;
      }

      int var6;
      switch (var2) {
         case BUFFER:
            var6 = this.a(var1, var7, var8, var4, false);
            break;
         case BUFFER_MULTI_SAMPLE:
            var6 = this.a(var1, var7, var8, var4, true);
            break;
         case TEXTURE:
            var6 = this.a(var1, var7, var8, var4, var9, var10);
            break;
         default:
            return;
      }

      Nc var11 = new Nc(var6, var2, var3, var4, var5);
      var1.a(var11);
   }

   public int Qh() {
      if (!Nf.isSupported()) {
         LOGGER.error("Framebuffers are not supported!");
         return -1;
      } else {
         int var1 = Nf.Qe();
         Nf.at(Nf.GL_FRAMEBUFFER, var1);
         GL11.glDrawBuffer(Nf.GL_COLOR_ATTACHMENT0);
         return var1;
      }
   }

   public void b(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      Nf.b(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   private int a(Nd var1, int var2, int var3, Nc.a var4, int var5, int var6) {
      int var7 = GL11.glGenTextures();
      db.iW.cw(var7);
      GL11.glTexImage2D(3553, 0, var3, var1.getWidth(), var1.getHeight(), 0, var5, var6, (ByteBuffer)null);
      GL11.glTexParameteri(3553, 10240, var4.aAm);
      GL11.glTexParameteri(3553, 10241, var4.aAm);
      if (var4.aAl == 33069) {
         GL11.glTexParameteri(3553, 10242, 33069);
         GL11.glTexParameteri(3553, 10243, 33069);
         FloatBuffer var8 = BufferUtils.createFloatBuffer(4);
         ((Buffer)var8.put(1.0F).put(1.0F).put(1.0F).put(1.0F)).flip();
         db.jh.a(3553, 4100, var8);
      } else {
         GL11.glTexParameteri(3553, 10242, var4.aAl);
         GL11.glTexParameteri(3553, 10243, var4.aAl);
      }

      Nf.av(var2, var7);
      db.iW.cw(0);
      return var7;
   }

   private int a(Nd var1, int var2, int var3, Nc.a var4, boolean var5) {
      int var6 = Nf.Qf();
      Nf.ce(var6);
      Nf.a(var5, 8, var3, var1.getWidth(), var1.getHeight());
      Nf.au(var6, var2);
      Nf.ce(0);
      return var6;
   }
}
