package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class qh extends yM {
   private static final Logger LOGGER = LogManager.getLogger(qh.class);
   private final Gs Lh;
   private final List<String> Li = new ArrayList<>();
   private boolean loaded = false;
   private boolean Lj = false;
   private int Lk;
   private int step;

   public qh() {
      this.g(yQ.Aj());
      this.aM(true);
      this.aN(true);
      Ab var1 = (Ab)((Ab)new Ab().bT("advertisement-popup-container"))
         .d(new zu[]{new Aa(LC.b("Latest News")).BU(), this.Lh = new Gs(80.0F).bT("advertisement-popup-image-carousel").F(new qi(this))});
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      super.tick();
      short var1 = 140;
      if (this.Lh.Fe().size() > this.step) {
         String var2 = this.Lh.Fe().get(this.step);
         if (db.jl.md(var2)) {
            String var3 = this.Li.get(this.step);
            db.getInstance().fu().hs().add(var3);
            this.Lk++;
         }
      }

      if (this.Lk >= var1) {
         this.vH();
         this.Lk = 0;
      }

      this.vG();
   }

   private void vG() {
      if (yk.imagePanels != null && !this.loaded) {
         ArrayList var1 = new ArrayList<>(yk.imagePanels.mainImagePanels);
         ArrayList var2 = new ArrayList();
         Iterator var3 = var1.iterator();

         while (var3.hasNext()) {
            ye var4 = (ye)var3.next();
            if (!var4.yR() && !db.getInstance().fu().hs().contains(var4.yQ())) {
               var2.add(var4);
               var3.remove();
            }
         }

         var2.addAll(var1);

         for (ye var5 : var2) {
            gN var6 = var5.getTextureKey();
            if (var6 != null) {
               this.Lh.a(var6.nz(), new qj(this, var5));
               this.Li.add(var5.yQ());
            }
         }

         this.loaded = true;
      }
   }

   private void vH() {
      if (!this.Lj) {
         this.step++;
         if (this.step > this.Lh.Fe().size() - 1) {
            this.step = 0;
         }

         this.Lh.aI(this.step);
      }
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      yk var2 = yk.imagePanels;
      if (var2 != null) {
         for (ye var4 : var2.mainImagePanels) {
            if (!var4.yR()) {
               db.jl.mg(var4.getTextureKey().nz());
            }
         }
      }
   }
}
