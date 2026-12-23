package net.badlion.a;
import mc.*;

import java.util.UUID;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

@aBN
public class aeP extends aHF {
   private final UUID owner;
   private final aeQ markerType;
   private final aCN actualColor;
   private transient Xk blockPos;
   private final transient Vector3f topLeft = new Vector3f();
   private final transient Vector3f bottomLeft = new Vector3f();
   private final transient Vector3f bottomRight = new Vector3f();
   private final transient Vector3f topRight = new Vector3f();

   public aeP() {
      super(0.0, 0.0, 0.0, null);
      this.owner = null;
      this.markerType = aeQ.LOCATION;
      this.actualColor = new aCN();
   }

   public aeP(UUID var1, aeQ var2, double var3, double var5, double var7, aCN var9) {
      super(var3, var5, var7, null);
      this.owner = var1;
      this.markerType = var2;
      this.actualColor = var9;
   }

   public UUID awl() {
      return this.owner;
   }

   public aeQ awm() {
      return this.markerType;
   }

   @Override
   public Xk awn() {
      if (this.blockPos == null) {
         this.blockPos = db.minecraft.Vr().T((int)this.x, (int)this.y, (int)this.z);
      }

      return this.blockPos;
   }

   @Override
   public double getX() {
      return this.x;
   }

   @Override
   public double lg() {
      return this.z;
   }

   public boolean awo() {
      return this.owner == null || this.markerType == null || Double.isNaN(this.x) || Double.isNaN(this.y) || Double.isNaN(this.z);
   }

   @Override
   public void cO(float var1) {
      this.topLeft.set(var1 / 2.0F, var1 / 2.0F, 0.0F);
      this.bottomLeft.set(var1 / 2.0F, -var1 / 2.0F, 0.0F);
      this.bottomRight.set(-var1 / 2.0F, -var1 / 2.0F, 0.0F);
      this.topRight.set(-var1 / 2.0F, var1 / 2.0F, 0.0F);
      float var2 = 0.0F;
      float var3 = (float)Math.toRadians(-90.0);
      if (db.minecraft.kA() != null) {
         var2 = (float)Math.toRadians(-db.minecraft.getRenderManager().getPlayerViewY());
         var3 = (float)Math.toRadians(db.minecraft.getRenderManager().getPlayerViewX());
      }

      Quaternionf var4 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(var2, 0.0F, 1.0F, 0.0F));
      Quaternionf var5 = net.badlion.clientcommon.util.bi.a(net.badlion.clientcommon.util.bi.H(var3, 1.0F, 0.0F, 0.0F));
      float var6 = (float)db.minecraft.getRenderManager().acs();
      float var7 = (float)db.minecraft.getRenderManager().act();
      float var8 = (float)db.minecraft.getRenderManager().acu();
      Vector3f var9 = net.badlion.clientcommon.util.bi.N(var6, var7, var8);
      Vector3f var10 = net.badlion.clientcommon.util.bi.N((float)this.x, (float)this.y, (float)this.z);
      this.topLeft.rotate(var5).rotate(var4).add(var10).sub(var9);
      this.bottomLeft.rotate(var5).rotate(var4).add(var10).sub(var9);
      this.bottomRight.rotate(var5).rotate(var4).add(var10).sub(var9);
      this.topRight.rotate(var5).rotate(var4).add(var10).sub(var9);
   }

   @Override
   public void cM(float var1) {
      net.badlion.clientcommon.util.U var2 = this.Ay();
      Vector4f var3 = net.badlion.clientcommon.util.bi.G(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, var1);
      db.ja.A(this.topLeft.x, this.topLeft.y, this.topLeft.z).b(0.0, 0.0).B(var3.x, var3.y, var3.z, var3.w).endVertex();
      db.ja.A(this.bottomLeft.x, this.bottomLeft.y, this.bottomLeft.z).b(0.0, 1.0).B(var3.x, var3.y, var3.z, var3.w).endVertex();
      db.ja.A(this.bottomRight.x, this.bottomRight.y, this.bottomRight.z).b(1.0, 1.0).B(var3.x, var3.y, var3.z, var3.w).endVertex();
      db.ja.A(this.topRight.x, this.topRight.y, this.topRight.z).b(1.0, 0.0).B(var3.x, var3.y, var3.z, var3.w).endVertex();
   }

   @Override
   public String getTexture() {
      return this.markerType.getTextureKey();
   }

   @Override
   public net.badlion.clientcommon.util.U Ay() {
      return this.actualColor.Ay();
   }

   public aCN awp() {
      return this.actualColor;
   }

   public void awq() {
      this.actualColor.awq();
   }
}
