package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.SystemUtils;

public class CL extends Ab<CL> {
   private final Ah<?> abu;
   private final Ah<?> abv;
   private final zt abw;
   private final zt abx;
   private EI<?> RL;
   private EC Zq;
   private zt aby;
   private UD abz;
   private int abA = 1;

   public CL(UE var1, UD var2, Jm var3) {
      this.abz = var2;
      String var4 = "";
      String var5 = "";
      if (this.abz != null) {
         var5 = this.abz.getName();
         var4 = this.b(var1);
      }

      this.c(Kc.KEY_PRESS);
      this.bT("data-pack-file-editor");
      this.d(
         new zu[]{
            this.abx = new zt()
               .bT("data-pack-top-row-container")
               .d(
                  new zu[]{
                     this.abu = new Ah<Ah<Ah<?>>>(var5).bT("data-pack-edit-menu-file-name").a(var3),
                     new zt()
                        .bT("data-pack-top-row-right")
                        .d(new zu[]{new zt().nX().R(8.0F).p(24.0F, 24.0F), this.RL = new EI<EI<EI<EI<EI<?>>>>>(LC.b("Search (case sensitive)")).A(var1x -> {
                           this.RL.Eg().cb(true);
                           this.Zq.a(EC.f.AHEAD);
                           this.Dd();
                        }).z(var1x -> {
                           this.Zq.aK(var1x);
                           this.Dd();
                        }).bT("data-pack-search-field").L(1.0F), (zu)((AC)((AC)((AC)new AC(gP.vi).bT("data-pack-search-nav-icon")).f(() -> {
                           this.Zq.a(EC.f.BEHIND);
                           this.Dd();
                        })).L(1.0F)).aJ(32).at(1.0F).nx(), (zu)((AC)((AC)((AC)new AC(gP.vj).f(() -> {
                           this.Zq.a(EC.f.AHEAD);
                           this.Dd();
                        })).bT("data-pack-search-nav-icon")).L(1.0F)).aJ(32).at(1.0F).nx()})
                  }
               ),
            this.aby = new zt()
               .bT("data-pack-file-scroll")
               .d(
                  new zu[]{
                     ((Ab)new Ab().bT("data-pack-file-editor-lines"))
                        .d(new zu[]{this.abv = new Ah<Ah<Ah<?>>>("1", 1.15F).bT("data-pack-file-editor-lines-text").a(var3)}),
                     this.abw = new zt()
                        .bT("data-pack-file-editor-input-anchor")
                        .y(this.Zq = new EC.a().cg(true).v(new CM(this)).DX().bT("data-pack-file-editor-input").a(var3).cf(var4))
                  }
               )
         }
      );
      this.abx.bj(this.abz == null);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      if (this.Zq.getLineCount() != this.abA) {
         this.abA = this.Zq.getLineCount();
         StringBuilder var2 = new StringBuilder();

         for (int var3 = 1; var3 <= this.abA; var3++) {
            if (var3 != 1) {
               var2.append("\n");
            }

            var2.append(var3);
         }

         this.abv.ca(var2.toString());
         this.bm(true);
      }
   }

   @Override
   public boolean d(char var1, int var2) {
      if (var2 != db.jG.j(Xv.a.KEY_F) || (SystemUtils.IS_OS_MAC_OSX ? !net.badlion.clientcommon.util.aP.bBG() : !net.badlion.clientcommon.util.aP.bBE())) {
         return super.d(var1, var2);
      } else {
         this.RL.Eg().cb(true);
         this.RL.Eg().selectAll();
         return true;
      }
   }

   public void a(UE var1, UD var2) {
      if (this.abz != null && !this.abz.Wq()) {
         this.abz.dM(null);
         this.abz.dN(null);
      }

      this.abz = var2;
      if (this.abz == null) {
         this.Zq.cf("");
         this.abu.ca("");
      } else {
         String var3 = this.b(var1);
         this.Zq.cf(var3);
         this.abu.ca(var2.getName());
      }

      this.abx.bj(this.abz == null);
      this.bm(true);
   }

   private String b(UE var1) {
      String var2;
      if (this.abz.Wq()) {
         var2 = this.abz.Wr();
      } else {
         var2 = db.minecraft.VM().a(var1, this.abz.getPath());
         if (var2 == null) {
            var2 = "";
         } else {
            var2 = var2.replaceAll("\r", "");
         }

         this.abz.dM(var2);
      }

      return var2;
   }

   private void Dd() {
      this.abw.Bj().By().y(this.Zq.DR());
      this.aby.Bj().Bz().y(this.Zq.DS());
   }

   public void d(Xv.a var1) {
      float var2 = this.Zq.DR() + 20.0F;
      float var3 = this.Zq.DS() + 20.0F;
      gL var4 = this.abw.Bj().By();
      gL var5 = this.aby.Bj().Bz();
      if (var2 - 10.0F < var4.nC()) {
         if (var1 == Xv.a.KEY_LEFT) {
            var4.y(var4.nC() - 20.0F);
         } else if (var1 == Xv.a.KEY_UP || var1 == Xv.a.KEY_DOWN || var1 == Xv.a.KEY_RIGHT) {
            var4.y(var2 - 50.0F);
         }
      } else if (var2 + 10.0F > var4.nC() + var4.nH()) {
         if (var1 == Xv.a.KEY_RIGHT) {
            var4.y(var4.nC() + 20.0F);
         } else if (var1 == Xv.a.KEY_UP || var1 == Xv.a.KEY_DOWN || var1 == Xv.a.KEY_LEFT) {
            var4.y(var2 - var4.nH() + 50.0F);
         }
      } else if (var3 - 10.0F < var5.nC()) {
         if (var1 == Xv.a.KEY_UP && var3 - 10.0F < var5.nC()) {
            var5.y(var5.nC() - 20.0F);
         }
      } else if (var3 + 10.0F > var5.nC() + var5.nH() && var1 == Xv.a.KEY_DOWN && var3 - 10.0F < var5.nC()) {
         var5.y(var5.nC() + 20.0F);
      }
   }
}
