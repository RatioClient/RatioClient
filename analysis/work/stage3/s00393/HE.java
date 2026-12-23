package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HE extends HA {
   private static final Logger LOGGER = LogManager.getLogger(HE.class);
   private final String ajy = LC.b("Loading");
   private final AtomicReference<String> ajz = new AtomicReference<>(this.ajy);
   private final net.badlion.clientcommon.util.cx<File> PF;
   private final File ajA;
   protected final Av ajB;
   protected final II ahN;
   protected final Ah<?> CG;
   protected final EC Zq;
   private boolean Kh = false;
   protected final Ae<?> CF;
   private boolean sz = false;
   private boolean editable = true;
   private boolean ajC = false;

   public HE(uT var1, File var2, net.badlion.clientcommon.util.cx<File> var3, String var4) {
      super(var1);
      db.jp.l(new HF(this));
      this.ajA = var2;
      this.PF = var3;
      this.bT("resource-pack-menu-column-folder-entry-container");
      this.d(
         new zu[]{
            this.ajB = new Av(new HG(this)).bT("resource-pack-menu-column-folder-entry-toggle"),
            this.CF = new Ae<Ae<?>>(gP.vd).bT("resource-pack-menu-column-folder-entry-icon"),
            this.CG = new Ah<Ah<?>>(var4).bT((db.eX() ? "lite-" : "") + "resource-pack-menu-column-folder-entry-name")
         }
      );
      this.Zq = new EC.a().w(new HH(this)).DX().nY().oa().p(470.0F, 22.0F);
      this.Zq.cf(var2.getName());
      this.CF.d(new zu[]{this.ahN = new II(this.ajz.get()).a(IJ.a.MOUSE_RIGHT)});
      this.a(new Kc[]{Kc.MOUSE_DOUBLE_CLICK});
   }

   private String FV() {
      File[] var1 = this.ajA.listFiles();
      String var2 = LC.b("N/A");
      int var3 = 0;
      if (var1 != null) {
         var3 = var1.length;
         long var4 = FileUtils.sizeOfDirectory(this.ajA);
         String var6 = net.badlion.clientcommon.util.ay.aF(var4);
         if (var6 != null) {
            var2 = var6;
         }
      }

      return LC.b("Packs: {0}", var3) + "\n" + LC.b("Space: {0}", var2);
   }

   @Override
   public void a(IR var1) {
      String var2 = this.ajz.get();
      if (!var2.equals(this.ajy) && !var2.equals(this.ahN.getText())) {
         this.ahN.cA(this.ajz.get());
         this.ahN.bm(true);
      }

      if (this.sz) {
         this.CF.a(gP.ve);
      } else {
         this.CF.a(gP.vd);
      }

      super.a(var1);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      boolean var4 = this.selected;
      boolean var5 = super.m(var1, var2, var3);
      if (!var5 && var4 && this.CG.H(var1, var2)) {
         this.FW();
         var5 = true;
      }

      return var5;
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      if (this.H(var1, var2)) {
         if (this.PF != null) {
            this.PF.update(this.ajA);
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void FS() {
      super.FS();
      if (this.Kh) {
         this.Kh = false;
         this.Zq.rE();
         this.x(this.Zq);
         this.y(this.CG);
         this.CG.k(this.Hv);
         this.CG.ca(this.Zq.DU());
         this.Bl();
      }
   }

   public void FW() {
      if (this.editable) {
         this.Kh = true;
         this.Zq.rE();
         this.x(this.Zq);
         this.CG.rE();
         this.x(this.CG);
         this.y(this.Zq);
         this.Zq.k(this.Hv);
         this.Zq.cb(true);
         this.Zq.selectAll();
         this.Bl();
      }
   }

   public void bX(boolean var1) {
      this.sz = var1;
   }

   public File FX() {
      return this.ajA;
   }

   public HE cw(boolean var1) {
      this.editable = var1;
      this.ajB.bj(!this.editable);
      return this;
   }

   public boolean FY() {
      return this.ajC;
   }

   public boolean isEditable() {
      return this.editable;
   }

   @Override
   public boolean FR() {
      return this.sz || super.FR();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof HE)) {
         return false;
      } else {
         HE var2 = (HE)var1;
         return Objects.equals(this.ajA, var2.ajA);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.ajA);
   }
}
