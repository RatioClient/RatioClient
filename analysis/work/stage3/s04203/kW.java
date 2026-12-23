package net.badlion.a;
import mc.*;

import java.util.List;

public class kW extends yM {
   private final Object Dq = new Object();
   private final CN Dr;
   private final CL Ds;
   private static UE Dt;
   private static UD Du = null;
   private static List<UD> Dv;
   private HJ Dw;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public kW() {
      this.aG(true);
      dH var1 = db.getInstance().fu().hS();
      IR var2 = db.getInstance().fI().zX().HX();
      aCN var3 = new aCN();
      Jm var4 = new Jm(var1.iP().getValue());
      String var5 = "";
      String var6 = "";
      switch (var1.iO()) {
         case TRANSPARENT:
            var3 = var2.HU();
            break;
         case DARK:
            var3 = var2.HV();
            break;
         case LIGHT:
            var3 = new aCN(-986896);
            var4 = new Jm(var1.iP().getValue(), new aCN(-15068648));
            var5 = " data-pack-edit-menu-sub-dark";
            var6 = " data-pack-file-tree-dark";
      }

      zu var7 = ((Ab)((Ab)new Ab().bT("data-pack-edit-menu")).a(var3))
         .d(
            new zu[]{
               new Ac(LC.b("Data Pack Editor")),
               ((Ab)new Ab().bT("data-pack-edit-menu-sub" + var5))
                  .d(
                     new zu[]{
                        new AO("data-pack-edit-menu-select", LC.b("Select Data Pack")).f(new kX(this)),
                        new AO("data-pack-edit-menu-select", LC.b("Save all files")).f(new net.badlion.a.le(this)),
                        new AO("data-pack-edit-menu-select", LC.b("Save current file")).f(new lf(this)),
                        new AO("data-pack-edit-menu-select", LC.b("Reload Data Packs")).f(new lg(this)),
                        new AC("data-pack-edit-menu-settings", gP.vv).f(new lh(this))
                     }
                  ),
               new zt().bT("data-pack-edit-menu-anchor").d(new zu[]{this.Dr = new CN(Dt, Dv, var4).bT(var6), this.Ds = new CL(Dt, Du, var4)})
            }
         );
      this.p(var7);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   protected void open() {
      super.open();
      if (Dt == null) {
         db.jp.b(() -> db.getInstance().fI().a(new lm(this), true), 50L);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean a(char var1, int var2, boolean var3, boolean var4) {
      if (var3 && Dt != null && var2 == db.jG.j(Xv.a.KEY_S) && net.badlion.clientcommon.util.aP.bBE()) {
         if (net.badlion.clientcommon.util.aP.bBF()) {
            this.qM();
         } else if (Du != null && Du.Wq()) {
            boolean var7 = this.c(Du);
            if (var7) {
               db.getInstance().fJ().a(new aHI().a(aHH.a.SUCCESS).lM(LC.b("Data Packs")).lN(LC.b("File successfully saved!")).byS());
            }
         }

         return true;
      } else {
         boolean var5 = super.a(var1, var2, var3, var4);
         if (var5) {
            Xv.a var6 = db.jG.dL(var2);
            switch (var6) {
               case KEY_UP:
               case KEY_DOWN:
               case KEY_LEFT:
               case KEY_RIGHT:
                  this.Ds.d(var6);
            }
         }

         return var5;
      }
   }

   public void a(UE var1) {
      Dt = var1;
      Dv = db.minecraft.VM().d(Dt);
      this.Dr.a(Dt, Dv);
      this.Ds.a(Dt, null);
      this.qK();
   }

   public UE qJ() {
      return Dt;
   }

   public void qK() {
      this.Dr.bm(true);
   }

   public void a(UD var1) {
      this.Ds.a(Dt, var1);
      Du = var1;
   }

   public UD qL() {
      return Du;
   }

   private void qM() {
      synchronized (this.Dq) {
         for (UD var3 : Dv) {
            boolean var4 = this.b(var3);
            if (!var4) {
               return;
            }
         }

         db.getInstance().fJ().a(new aHI().a(aHH.a.SUCCESS).lM(LC.b("Data Packs")).lN(LC.b("Files successfully saved!")).byS());
      }
   }

   private boolean b(UD var1) {
      synchronized (this.Dq) {
         if (var1.Wp().isAllowEdit()) {
            if (var1.Wq()) {
               return this.c(var1);
            }
         } else if (var1.Wp() == UD.a.DIRECTORY) {
            for (UD var4 : var1.getChildren()) {
               boolean var5 = this.b(var4);
               if (!var5) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private boolean c(UD var1) {
      if (Dt != null && var1 != null && var1.Wr() != null) {
         boolean var2 = db.minecraft.VM().a(Dt, var1.getPath(), var1.Wr());
         if (var2) {
            var1.dN(null);
            var1.dy(false);
            if (!var1.equals(Du)) {
               var1.dM(null);
            }
         } else {
            db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Data Packs")).lN(LC.b("Failed to save file {0}", var1.getPath())).byS());
         }

         return var2;
      } else {
         return false;
      }
   }

   public void a(UD var1, int var2, int var3) {
      if (this.Dw != null) {
         this.Dw.rE();
         this.getElements().remove(this.Dw);
         this.Dw = null;
      }

      if (var1 != null) {
         this.Dw = new HJ(250, 400, new li(this)).a(new Ku(var2), new Ku(var3 + 10)).bT("right-click-right-margin");
         if (var1.Wp() == UD.a.DIRECTORY) {
            this.Dw.a(new lj(this, var1), new Ah(LC.b("Add File")).bT("right-click-option-text"));
            this.Dw.a(new lk(this, var1), new Ah(LC.b("Add Folder")).bT("right-click-option-text"));
         } else {
            this.Dw.a(new net.badlion.a.ll(this, var1), new Ah(LC.b("Rename")).bT("right-click-option-text"));
         }

         this.Dw.a(new kY(this, var1), new Ah(LC.b("Delete")).bT("right-click-option-text"));
         this.p(this.Dw);
         this.Dw.k(this);
         this.Dw.Bl();
      }
   }

   private void d(UD var1) {
      qp var2 = new qp(LC.b("New File"), LC.b("Enter File Name"), LC.b("Cancel"), LC.b("Create"), null, new kZ(this, var1));
      db.getInstance().fI().a(var2, true);
   }

   private void e(UD var1) {
      qp var2 = new qp(LC.b("New Folder"), LC.b("Enter Folder Name"), LC.b("Cancel"), LC.b("Create"), null, new la(this, var1));
      db.getInstance().fI().a(var2, true);
   }

   private void f(UD var1) {
      qp var2 = new qp(var1.getName(), LC.b("Rename"), LC.b("Enter New Name"), LC.b("Cancel"), LC.b("Rename"), null, new lb(this, var1));
      db.getInstance().fI().a(var2, true);
   }

   private void g(UD var1) {
      qk var2 = new qk(
         LC.b("Delete {0}", var1.getName()),
         LC.b("Are you sure you want to delete {0}", var1.getName()),
         LC.b("Delete"),
         LC.b("Cancel"),
         qk.a.DELETE,
         new lc(this, var1)
      );
      db.getInstance().fI().a(var2, true);
   }
}
