package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class qt extends yM {
   private static final Logger LOGGER = LogManager.getLogger(qt.class);
   private final List<String> Ft = new ArrayList<>();
   private final Gw<?> Fr;
   private final AC<?> Lv;
   private final AC<?> Lw;
   private final zt Lx;
   private boolean Ly = false;
   private int Lz;

   public qt() {
      this.g(yQ.Aj());
      this.aN(true);
      this.aM(true);
      zu var1 = new zt()
         .bT("lite-advertisement-popup-container")
         .d(
            new zu[]{
               new zt()
                  .bT("lite-advertisement-popup-image-slider-anchor")
                  .d(
                     new zu[]{
                        this.Lv = new AC<AC<AC<AC<AC<?>>>>>("lite-advertisement-popup", gP.uX).f(new qv(this)).aH(2).bj(true).h(new qu(this)),
                        this.Fr = new Gw<Gw<Gw<?>>>().bT("lite-advertisement-popup-image-slider").j(new qw(this)),
                        this.Lw = new AC<AC<AC<AC<AC<?>>>>>("lite-advertisement-popup", gP.uY).f(new qy(this)).aH(2).bj(true).h(new qx(this))
                     }
                  ),
               this.Lx = new zt().bT("lite-advertisement-popup-image-sub-anchor"),
               new zt().bT("lite-advertisement-popup-image-button-anchor").d(new zu[]{new AO("lite-advertisement-popup-exit", LC.b("Exit")).f(new qz(this))})
            }
         );
      this.rD();
      this.Lx.l(this.vI());
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      if (this.Ly && this.Lz++ > 0 && this.Lz % 200 == 0) {
         this.Fr.a(Gw.a.FORWARD);
      }

      this.Lv.bj(this.Fr.getIndex() == 0);
      this.Lw.bj(this.Fr.getIndex() == this.Fr.Ff() - 1);
      super.tick();
   }

   @Override
   public boolean aj(int var1) {
      boolean var2 = super.aj(var1);
      if (!var2) {
         if (var1 > 0) {
            this.Fr.a(Gw.a.FORWARD);
            this.Ly = false;
            return true;
         }

         if (var1 < 0) {
            this.Fr.a(Gw.a.BACKWARD);
            this.Ly = false;
            return true;
         }
      }

      return var2;
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4) {
         this.close(true);
      }

      return var4;
   }

   private void rD() {
      if (yk.imagePanels != null) {
         ArrayList var1 = new ArrayList<>(yk.imagePanels.mainImagePanels);
         ArrayList var2 = new ArrayList();
         Iterator var3 = var1.iterator();

         while (var3.hasNext()) {
            ye var4 = (ye)var3.next();
            if (!db.getInstance().fu().hs().contains(var4.yQ())) {
               var2.add(var4);
               var3.remove();
            }
         }

         var2.addAll(var1);

         try {
            for (ye var5 : var2) {
               var5.aB(true);
               if (var5.getTextureKey() != null) {
                  this.Fr.cx(var5.getTextureKey().nz());
                  this.Ft.add(var5.bC("litemainmenu"));
               }
            }
         } catch (Exception var6) {
            LOGGER.warn(var6);
         }
      }
   }

   private Collection<zu<?>> vI() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < this.Fr.Ff(); var2++) {
         String var3 = this.Fr.bn(var2);
         var1.add(
            ((AM)((AM)new AM("lite-advertisement-popup").bT("lite-advertisement-popup-image-sub-image")).j(new qB(this, var2)).f(new qA(this, var2)))
               .d(new zu[]{new Ae(var3).bT("lite-advertisement-popup-image-sub-image-icon")})
         );
      }

      return var1;
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      yk var2 = yk.imagePanels;
      if (var2 != null) {
         for (ye var4 : var2.mainImagePanels) {
            if (!var4.yR()) {
               var4.yN();
            }
         }
      }
   }
}
