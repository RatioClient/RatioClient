package net.badlion.a;
import mc.*;

import com.google.common.collect.Collections2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;

public class mh extends Ab<mh> {
   private final zu<?> ET;
   private final EN<?> EU;
   private final Collection<aeN> EV;

   public mh(Collection<aeN> var1) {
      this.EV = var1;
      this.bT("jei-main-container-tiny").d(new zu[]{this.ET = new zV().bT("jei-items-list").l(this.rt()), this.EU = this.rv().B(new mi(this))});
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
      Collection var3;
      if (var1.isEmpty()) {
         var3 = this.EV;
      } else {
         String var4 = var1.toLowerCase(Locale.ROOT);
         var3 = Collections2.filter(this.EV, new mj(this, var4));
      }

      for (aeN var5 : var3) {
         var2.add(this.a(var5));
      }

      return var2;
   }

   private void ru() {
      for (zu var2 : this.ET.getChildren()) {
         var2.rE();
      }

      this.ET.getChildren().clear();
   }

   protected EN<?> rv() {
      return new EN<EN<?>>().bT("jei-search-field");
   }

   protected zJ a(aeN var1) {
      return (zJ)new zJ(var1).bT("jei-item-stack-tiny");
   }
}
