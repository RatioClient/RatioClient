package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class zf {
   private final List<net.badlion.clientcommon.util.U> Vj = Arrays.asList(
      new net.badlion.clientcommon.util.U(255, 0, 0),
      new net.badlion.clientcommon.util.U(0, 255, 0),
      new net.badlion.clientcommon.util.U(0, 0, 255),
      new net.badlion.clientcommon.util.U(255, 255, 0),
      new net.badlion.clientcommon.util.U(0, 255, 255),
      new net.badlion.clientcommon.util.U(255, 0, 255)
   );
   private final List<ze> Vk = new ArrayList<>();
   private float x;
   private float y;
   private float width;
   private float height;
   private long Vl = System.nanoTime();
   private int Vm;
   private float Vn;
   private float Vo;
   private float Vp;
   private float Vq;
   private boolean Vr = false;

   public zf() {
      this.Vp = 0.0F;
      this.Vo = 0.98F;
      this.Vq = 30.0F;
      this.x = 0.0F;
      this.y = 0.0F;
      this.width = 1.0F;
      this.height = -0.1F;
   }

   public void tick() {
      if (this.Vr) {
         this.Vm = 0;
         this.Vk.clear();
         this.Vr = false;
      } else {
         float var1 = db.minecraft.UH();
         float var2 = db.minecraft.UI();
         float var3 = this.x * var1;
         float var4 = this.y * var2;
         float var5 = this.width * var1;
         float var6 = this.height * var2;
         Iterator var7 = this.Vk.iterator();

         while (var7.hasNext()) {
            ze var8 = (ze)var7.next();
            if (var8.getY() - var8.Aw() - var8.Av() > var2) {
               var7.remove();
            }

            var8.ag(var8.At() * this.Vo);
            var8.ah(var8.Au() + this.Vp);
         }

         for (int var10 = 0; var10 < Math.random() * this.Vn && this.Vm != 0; var10++) {
            net.badlion.clientcommon.util.U var9 = this.Vj.get((int)Math.round(Math.random() * (this.Vj.size() - 1)));
            this.Vk.add(new ze(var3 + (float)Math.random() * var5, var4 + (float)Math.random() * var6, this.Vq, var9));
            this.Vm--;
         }
      }
   }

   public void render() {
      long var1 = System.nanoTime();
      long var3 = var1 - this.Vl;
      float var5 = (float)var3 / 1.0E9F;

      for (ze var7 : this.Vk) {
         var7.setX(var7.getX() + var7.At() * var5);
         var7.setY(var7.getY() + var7.Au() * var5);
         var7.ai(var7.getRotation() + var7.Ax() * var5);
         db.iW.aes();
         db.iW.s(var7.getX() + var7.Av() / 2.0F, var7.getY() + var7.Aw() / 2.0F, 0.0F);
         db.iW.A(var7.getRotation(), 0.0F, 0.0F, 1.0F);
         net.badlion.clientcommon.util.W.a(var7.Ay());
         float var8 = -var7.Av() / 2.0F;
         float var9 = -var7.Aw() / 2.0F;
         float var10 = var7.Av();
         float var11 = var7.Aw();
         db.ja.a(7, Wf.a.POSITION);
         db.ja.A(var8, var9, 0.0).endVertex();
         db.ja.A(var8, var9 + var11, 0.0).endVertex();
         db.ja.A(var8 + var10, var9 + var11, 0.0).endVertex();
         db.ja.A(var8 + var10, var9, 0.0).endVertex();
         db.ja.RH();
         db.iW.aet();
      }

      this.Vl = var1;
   }

   public void no() {
   }

   public void c(int var1, float var2) {
      this.Vm = var1;
      this.Vn = var2;
   }

   public void aj(float var1) {
      this.Vq = var1;
   }

   public void ak(float var1) {
      this.Vo = var1;
   }

   public void al(float var1) {
      this.Vp = var1;
   }

   public void l(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   public List<net.badlion.clientcommon.util.U> Az() {
      return this.Vj;
   }

   public void AA() {
      this.Vr = true;
   }
}
