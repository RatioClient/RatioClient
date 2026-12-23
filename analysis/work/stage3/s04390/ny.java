package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ny extends yM {
   private static int GZ = 0;
   private static int Ha = -1;
   private final zt Hb;
   private final zJ Hc;
   private final List<aeN> Hd;

   public ny(List<aeN> var1) {
      if (Ha != var1.size()) {
         GZ = 0;
         Ha = var1.size();
      }

      aeN var2 = (aeN)var1.get(GZ);
      this.Hd = var1;
      zu var3 = new zt()
         .bT("jei-crafting-main-container")
         .d(
            new zu[]{
               new Aa("jei", var2.BB().getDisplayName() + LC.b(" Recipe")),
               ((Ab)new Ab().bT("jei-crafting-content-container"))
                  .d(
                     new zu[]{
                        this.Hb = new zt().bT("jei-crafting-grid").l(this.d(var2)),
                        new Ae(gP.xs).bx(true).bT("jei-crafting-arrow"),
                        ((Ab)new Ab().bT("jei-crafting-result")).d(new zu[]{this.Hc = new zJ(var2)})
                     }
                  )
            }
         );
      this.aM(true);
      this.zy().v(var3);
      this.p(var3);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.qr();
      db.getInstance().fI().k(nz.class);
   }

   public ny(aeN var1) {
      this(c(var1));
   }

   private static List<aeN> c(aeN var0) {
      ArrayList var1 = new ArrayList();
      var1.add(var0);
      if (var0.avZ() != null) {
         var1.addAll(var0.avZ());
      }

      return var1;
   }

   @Override
   public boolean a(char var1, int var2, boolean var3, boolean var4) {
      if (this.sR().awe().mh() != Xv.a.KEY_UNKNOWN && this.sR().awe().aa(var2)) {
         JD var5 = db.getInstance().fI().Ae();
         if (this.Hc == null || !this.Hc.Q(var5.getX(), var5.getY())) {
            for (zu var7 : this.Hb.getChildren()) {
               for (zu var9 : var7.getChildren()) {
                  if (((zJ)var9).Q(var5.getX(), var5.getY())) {
                     break;
                  }
               }
            }
         }
      }

      return super.a(var1, var2, var3, var4);
   }

   public zJ sQ() {
      return this.Hc;
   }

   private Collection<zu<?>> d(aeN var1) {
      ArrayList var2 = new ArrayList();
      int var3 = 0;

      for (int var4 = 0; var4 < 3; var4++) {
         aeL var5 = var1.avY();

         for (int var6 = 0; var6 < 3; var6++) {
            zu var7 = new Ab().bT("jei-crafting-grid-slot");
            if (var3 < var5.avT().length && var6 < var5.avU()) {
               Vg var12 = var5.avT()[var3];
               if (var12 == null) {
                  var7.y(new zJ(null));
               } else {
                  String var9 = var12.kC().aap() + "_" + var12.aaI();
                  aeN var10 = this.sR().fI(var9);
                  zu var11 = new zJ(var10 == null ? new aeN(var12, null) : var10).bT("jei-crafting-item");
                  var7.y(var11);
               }

               var3++;
            } else {
               zu var8 = new zJ(null).bT("jei-crafting-item");
               var7.y(var8);
            }

            var2.add(var7);
         }
      }

      return var2;
   }

   @Override
   public void render() {
      if (!db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled()) {
         db.iW.s(0.0F, 0.0F, -100.0F);
         gI.a(0.0F, 0.0F, (float)db.minecraft.UH(), (float)db.minecraft.UI(), this.TW.HJ());
         db.iW.s(0.0F, 0.0F, 100.0F);
      }

      super.render();
   }

   @Override
   public void tick() {
      super.tick();
      if (this.Hd.size() > 1 && this.zO() >= 30) {
         GZ++;
         GZ = GZ % this.Hd.size();
         db.getInstance().fI().o(ny.class);
         db.getInstance().fI().f(new ny(this.Hd));
      }
   }

   private aeO sR() {
      return db.getInstance().getWrapper().getActiveModProfile().getJustEnoughItems();
   }
}
