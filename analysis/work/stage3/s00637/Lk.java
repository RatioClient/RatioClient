package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.IntBuffer;
import org.joml.Vector2f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public class Lk {
   public static final aCN ard = new aCN(0);
   private static IntBuffer are = BufferUtils.createIntBuffer(2);
   private final float arf;
   private Nd arg;
   private Nd arh;
   private Nd ari;
   private Pz arj;
   private Pz ark;
   private PB arl;
   private boolean arm = false;
   private boolean arn = false;
   private boolean aro = false;

   public Lk(float var1) {
      this.arf = var1;
      if (Nf.isSupported()) {
         int var2 = db.minecraft.UH();
         int var3 = db.minecraft.UI();
         this.arg = db.jm.a(var2, var3, new Ll(this));
         this.arh = db.jm.a(var2, var3, new Lm(this));
         this.ari = db.jm.a(var2, var3, new Ln(this));
         this.arj = new Pz(this.arf, new Vector2f(1.0F, 0.0F));
         this.ark = new Pz(this.arf, new Vector2f(0.0F, 1.0F));
         this.arl = new PB();
      }
   }

   private void resize(int var1, int var2) {
      if (this.isSupported()) {
         this.arg.as(var1, var2);
         this.arh.as((int)(var1 / this.arf), (int)(var2 / this.arf));
         this.ari.as(var1, var2);
      }
   }

   public void LK() {
      if (this.isSupported() && !this.arm) {
         int var1 = db.minecraft.UH();
         int var2 = db.minecraft.UI();
         this.resize(var1, var2);
         Nf.at(Nf.GL_READ_FRAMEBUFFER, db.minecraft.Vv().getId());
         Nf.at(Nf.GL_DRAW_FRAMEBUFFER, this.arg.getId());
         GL11.glDrawBuffer(Nf.GL_COLOR_ATTACHMENT0);
         GL11.glClear(16640);
         Nf.b(0, 0, var1, var2, 0, 0, var1, var2, 16640, 9728);
         Nf.at(Nf.GL_FRAMEBUFFER, this.arg.getId());
         db.minecraft.Va().adK();
         this.arm = true;
      }
   }

   public void LL() {
      this.cZ(false);
   }

   public void cZ(boolean var1) {
      if (this.isSupported() && !this.aro) {
         if (var1) {
            GL11.glDrawBuffer(Nf.GL_COLOR_ATTACHMENT1);
         } else {
            GL20.glDrawBuffers(are);
         }

         this.aro = true;
         this.arn = true;
      }
   }

   public void LM() {
      if (this.isSupported() && this.aro) {
         GL11.glDrawBuffer(Nf.GL_COLOR_ATTACHMENT0);
         this.aro = false;
      }
   }

   public void LN() {
      if (this.isSupported() && this.arm) {
         int var1 = db.minecraft.UH();
         int var2 = db.minecraft.UI();
         this.LM();
         Nf.at(Nf.GL_READ_FRAMEBUFFER, this.arg.getId());
         Nf.at(Nf.GL_DRAW_FRAMEBUFFER, db.minecraft.Vv().getId());
         Nf.b(0, 0, var1, var2, 0, 0, var1, var2, 16640, 9728);
         Nf.at(Nf.GL_FRAMEBUFFER, db.minecraft.Vv().getId());
         this.aro = false;
         this.arm = false;
      }
   }

   public void G(float var1, float var2) {
      this.a(db.minecraft.Vv().getId(), var1, var2, ard);
   }

   public void a(float var1, float var2, aCN var3) {
      this.a(db.minecraft.Vv().getId(), var1, var2, var3);
   }

   public void a(int var1, float var2, float var3, aCN var4) {
      if (this.isSupported() && this.arn) {
         int var5 = db.minecraft.UH();
         int var6 = db.minecraft.UI();
         db.iW.i(516, 0.0F);
         db.iW.adX();
         db.iW.adZ();
         db.iW.dM(false);
         GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
         int var7 = (int)(var5 / this.arf);
         int var8 = (int)(var6 / this.arf);
         Nf.at(Nf.GL_READ_FRAMEBUFFER, this.arg.getId());
         Nf.at(Nf.GL_DRAW_FRAMEBUFFER, this.arh.getId());
         GL11.glReadBuffer(Nf.GL_COLOR_ATTACHMENT1);
         Nf.b(0, 0, var5, var6, 0, 0, var7, var8, 16384, 9729);
         GL11.glReadBuffer(Nf.GL_COLOR_ATTACHMENT0);
         this.arj.d(this.arh.cd(0).getId(), var2);
         this.ark.d(this.arj.SI(), var2);
         GL11.glViewport(0, 0, var5, var6);
         Nf.at(Nf.GL_READ_FRAMEBUFFER, var1);
         Nf.at(Nf.GL_DRAW_FRAMEBUFFER, this.ari.getId());
         GL11.glClear(16384);
         Nf.b(0, 0, var5, var6, 0, 0, var5, var6, 16384, 9728);
         Nf.at(Nf.GL_FRAMEBUFFER, var1);
         this.arl.a(this.ari.cd(0).getId(), this.ark.SI(), var3, var4);
         Nf.at(Nf.GL_DRAW_FRAMEBUFFER, this.arg.getId());
         GL20.glDrawBuffers(are);
         GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
         GL11.glClear(16640);
         Nf.at(Nf.GL_FRAMEBUFFER, var1);
         db.iW.adY();
         db.iW.dM(true);
         db.minecraft.Va().adK();
         db.iW.i(516, 0.1F);
         this.arn = false;
      }
   }

   public boolean isSupported() {
      return !WF.aic() && !WF.aif() && Nf.isSupported();
   }

   static {
      are.put(Nf.GL_COLOR_ATTACHMENT0);
      are.put(Nf.GL_COLOR_ATTACHMENT1);
      ((Buffer)are).flip();
   }
}
