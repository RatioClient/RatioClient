package net.badlion.a;
import mc.*;

import java.util.Objects;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class aFt {
   private final aFy cyk;
   private final aFu cyl;
   private final Vector4f cA = new Vector4f();
   private final Matrix4f cB = new Matrix4f();
   public final net.badlion.a.ex cr;
   public final el cm;
   public Emote co;
   public ew cn;
   public final Vector3f position = new Vector3f();

   public aFt(el var1, net.badlion.a.ex var2) {
      this.cm = var1;
      this.cr = new net.badlion.a.ex();
      this.cr.a(var2);
      this.cyk = new aFy(this);
      this.cyl = new aFu(this);
      net.badlion.a.eq var3 = this.cr.meshes.get("body");
      if (var3 != null) {
         net.badlion.clientcommon.util.b var4 = db.getInstance().fo();
         WJ var5 = var4.Q(db.minecraft.lT().getPlayerUUID());
         net.badlion.a.eq var6 = this.cr.meshes.get("headwear");
         net.badlion.a.eq var7 = this.cr.meshes.get("bodywear");
         net.badlion.a.eq var8 = this.cr.meshes.get("left_armwear");
         net.badlion.a.eq var9 = this.cr.meshes.get("left_legwear");
         net.badlion.a.eq var10 = this.cr.meshes.get("right_armwear");
         net.badlion.a.eq var11 = this.cr.meshes.get("right_legwear");
         if (var3.texture == null || var5 != null && !Objects.equals(var3.texture, var5)) {
            var3.texture = var5;
            var6.texture = var3.texture;
            var7.texture = var3.texture;
            var8.texture = var3.texture;
            var9.texture = var3.texture;
            var10.texture = var3.texture;
            var11.texture = var3.texture;
         }

         var6.visible = true;
         var7.visible = true;
         var8.visible = true;
         var9.visible = true;
         var10.visible = true;
         var11.visible = true;
         var3.visible = true;
      }
   }

   public void a(eB var1) {
      Matrix4f var2 = var1.pM;
      net.badlion.clientcommon.util.aF.multMatrix(var2);
   }

   public Vector4f a(eB var1, float var2, float var3, float var4, float var5) {
      float var6 = (float) Math.PI;
      this.cA.set(var2, var3, var4, 1.0F);
      var1.pM.transform(this.cA);
      this.cB.identity();
      this.cB.rotateY((float) (Math.PI * 2));
      this.cB.transform(this.cA);
      this.cA.mul(this.cr.scale);
      this.cA.x = this.cA.x + this.position.x();
      this.cA.y = this.cA.y + this.position.y();
      this.cA.z = this.cA.z + this.position.z();
      return this.cA;
   }

   public void ab(float var1, float var2) {
      eA var3 = this.cm.oY.qb.get("Armature");
      if (this.cm != null && this.cm.oZ.size() > 0) {
         float var4 = db.minecraft.UR().ake();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslated(this.position.x(), this.position.y(), this.position.z() - 200.0F);
         net.badlion.clientcommon.util.aF.glScalef(140.0F * var1, 140.0F * var1, 100.0F);
         net.badlion.clientcommon.util.aF.glRotatef(180.0F, 1.0F, 0.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glRotatef(-var2 % 360.0F, 0.0F, 1.0F, 0.0F);
         this.dU(var4);
         if (this.co != null && this.cn != null) {
            int var5 = (int)this.cn.u(var4);
            this.co.progressAnimation(this.cyk, var3, var5, var4);
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }

   private void dU(float var1) {
      for (eA var3 : this.cm.oY.qb.values()) {
         if (var3.enabled) {
            for (eB var5 : var3.pG) {
               var5.reset();
            }

            eB var11 = var3.pF.get(this.cr.head);
            if (this.cn != null) {
               this.cn.a(var3, var1);
            }

            for (eB var6 : var3.pG) {
               var3.pH[var6.index] = var6.kh();
            }
         }
      }

      for (em var9 : this.cm.oZ) {
         if (var9.pc.enabled) {
            net.badlion.a.eq var12 = this.cr.meshes.get(var9.name);
            if (var12 == null || var12.visible) {
               var9.jX();
            }
         }
      }

      for (em var10 : this.cm.oZ) {
         if (var10.pc.enabled) {
            net.badlion.a.eq var13 = this.cr.meshes.get(var10.name);
            var10.a(var13, var10.name, null);
         }
      }
   }

   public void bwc() {
      if (this.cn != null) {
         this.cn.update();
      }
   }

   public void e(Emote var1) {
      if (var1 != null) {
         ez var2 = this.cm.oY.qa.get(var1.getActionName());
         ew var3 = new ew(var2);
         var3.pw = true;
         if (this.co != null) {
            this.co.stopAnimation(this.cyk);
         }

         this.co = var1;
         this.cn = var3;
         this.co.startAnimation(this.cyk);
      }
   }
}
