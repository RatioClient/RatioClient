package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;

public class nz extends yM {
   private final zu<?> ET;
   private final EN<?> EU;

   public nz() {
      zu var1 = ((Ab)new Ab().bT("jei-main-container"))
         .d(new zu[]{this.ET = new zV().bT("jei-items-list").bn(false).l(this.rt()), this.EU = ((EN)new EN().bT("jei-search-field")).B(new nA(this))});
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.aG(false);
   }

   @Override
   public boolean a(char var1, int var2, boolean var3, boolean var4) {
      if (this.sR().awe().mh() != Xv.a.KEY_UNKNOWN && this.sR().awe().aa(var2)) {
         JD var5 = db.getInstance().fI().Ae();

         for (zu var7 : this.ET.getChildren()) {
            if (((zJ)var7).Q(var5.getX(), var5.getY())) {
               break;
            }
         }
      }

      return super.a(var1, var2, var3, var4);
   }

   public boolean rr() {
      return this.EU.Eg().isFocused();
   }

   public boolean rs() {
      float var1 = db.minecraft.UH();
      float var2 = db.minecraft.UI();
      JD var3 = db.getInstance().fI().Ae();
      float var4 = var3.getX() + 10;
      float var5 = var3.getY() + 20;
      if (var4 < 0.0F) {
         var4 = 0.0F;
      } else if (var4 + this.EU.width > var1) {
         var4 = var1 - this.EU.width;
      }

      if (var5 < 0.0F) {
         var5 = 0.0F;
      } else if (var5 + this.EU.height > var2) {
         var5 = var2 - this.EU.height;
      }

      return this.ET.H((int)var4, (int)var5);
   }

   private Collection<zu<?>> rt() {
      return this.aO("");
   }

   private Collection<zu<?>> aO(String var1) {
      ArrayList var2 = new ArrayList();

      for (aeN var5 : var1.isEmpty() ? this.sR().awc() : this.sR().fH(var1)) {
         var2.add(new zJ(var5).O(10.0F).R(5.0F));
      }

      return var2;
   }

   private void ru() {
      for (zu var2 : this.ET.getChildren()) {
         var2.rE();
      }

      this.ET.getChildren().clear();
   }

   private aeO sR() {
      return db.getInstance().getWrapper().getActiveModProfile().getJustEnoughItems();
   }
}
