package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class akv extends akn {
   private static final aCN brC = new aCN(1.0F, 0.0F, 0.0F, 1.0F);
   private static final aCN brD = new aCN(1.0F, 0.0F, 0.0F, 0.39215687F);
   private final List<akv.a> brE = new ArrayList<>();
   private final Set<UI> brF = new HashSet<>();

   public akv() {
      super(akp.TENACITY);
   }

   @Override
   public void aIo() {
   }

   @Override
   public void aIp() {
      this.brE.clear();
      this.brF.clear();
   }

   @Override
   public void KO() {
      for (UI var2 : db.minecraft.kA().getEntities()) {
         if (var2.WL() && !this.brF.contains(var2)) {
            UO var3 = (UO)var2;
            Vg var4 = var3.cI(0);
            if (!var4.isEmpty() && var4.aaF().equals("coal_block")) {
               this.brF.add(var2);
               this.brE.add(new akv.a(var3));
            }
         }
      }

      Iterator var5 = this.brE.iterator();

      while (var5.hasNext()) {
         akv.a var6 = (akv.a)var5.next();
         var6.tick();
         if (var6.aEk()) {
            var5.remove();
         }
      }
   }

   @Override
   public void cM(float var1) {
      for (akv.a var3 : this.brE) {
         var3.cM(var1);
      }
   }

   @Override
   public void a(ft var1) {
      if (var1.lq().Ya()) {
         akv.a var2 = null;
         double var3 = 25.0;

         for (akv.a var6 : this.brE) {
            double var7 = var6.z(var1.lq());
            if (var7 < var3) {
               var3 = var7;
               var2 = var6;
            }
         }

         if (var2 != null) {
            var2.b(var1);
         }
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.dojoTenacityHelper.isTrue();
   }

   private static class a {
      private final UI brG;
      private final Vector3dc brH;
      private final Vector3d brI = new Vector3d(0.0, 0.0, 0.0);
      private int brJ = 0;
      private Xk brK = null;

      public a(UI var1) {
         this.brG = var1;
         this.brH = this.aIy();
      }

      public void cM(float var1) {
         Vector3dc var2 = this.aIy();
         Vector3d var3 = var2.add(this.H(50.0), new Vector3d());
         net.badlion.clientcommon.util.ci.a(var2, var3, akv.brC, 3.0F, true, var1);
         if (this.brK != null) {
            net.badlion.clientcommon.util.ci.a(this.brK, akv.brC, 3.0F, false, true, var1);
            net.badlion.clientcommon.util.ci.a(this.brK, akv.brD, 3.0F, true, true, var1);
         }
      }

      public void b(ft var1) {
         Vector3dc var2 = this.aIz();
         Vector3d var3 = new Vector3d(var1.lk(), var1.ll(), var1.lm());
         this.brJ++;
         this.brI.add(var3.sub(var2, new Vector3d()));
      }

      private Vector3dc aIx() {
         return this.brJ == 0 ? this.brI : this.brI.div(this.brJ, new Vector3d());
      }

      private Vector3dc aIy() {
         Vector3dc var1 = this.aIx();
         return new Vector3d(this.brG.lO() + var1.get(0), this.brG.lP() + var1.get(1), this.brG.lQ() + var1.get(2));
      }

      private Vector3dc aIz() {
         return new Vector3d(this.brG.lO(), this.brG.lP(), this.brG.lQ());
      }

      private Vector3dc H(double var1) {
         Vector3dc var3 = this.aIz();
         return var3.sub(this.brH, new Vector3d()).normalize(var1);
      }

      public void tick() {
         Vector3dc var1 = this.aIy();
         Vector3dc var2 = this.H(0.1);

         for (int var3 = 0; var3 < 500; var3++) {
            Xk var4 = db.minecraft
               .Vr()
               .T((int)Math.floor(var1.x() + var2.x() * var3), (int)Math.floor(var1.y() + var2.y() * var3), (int)Math.floor(var1.z() + var2.z() * var3));
            XX var5 = db.minecraft.kA().k(var4);
            if (!var5.alW().akK() && !var5.alW().aks() && !var5.alW().aaq()) {
               this.brK = var4;
               return;
            }
         }

         this.brK = null;
      }

      public boolean aEk() {
         return this.brG.isDead();
      }

      public double z(UI var1) {
         Vector3dc var2 = this.aIy();
         return var2.distance(var1.lO(), var1.lP(), var1.lQ());
      }
   }
}
