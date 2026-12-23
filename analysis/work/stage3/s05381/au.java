package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.clientcommon.event.Event;

public class au extends bF {
   private transient auh aUF = new auh(this);
   private int cbo = 0;
   private String cbp = "Example";

   public au() {
      super("Custom Text Ex.", "Example mod for testing custom text", false);
      this.a(new gb[]{gb.GRAPHICS});
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 120.0F, 30.0F, 1920, 1080));
   }

   @Override
   public void init() {
      this.customModText.b(this);
      auf.registerCallback(this, auf.EXAMPLE, new av(this));
      super.init();
      this.customModText.bhM().a(auf.EXAMPLE, this.graphicModeSettings.ji().bBe());
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fq && this.isEnabled()) {
         this.cbo++;
         if (this.cbo > 69) {
            this.cbo = 0;
         }

         this.cbp = "Example".substring(this.cbo / 10);
      } else if (var1 instanceof fC) {
         this.customModText.bhQ();
         this.eF(((fC)var1).lw());
      }
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         this.customModText.bhR();
         boolean var2 = !net.badlion.a.db.jn.Mm() || var1;
         this.c(this.customModText.bhT(), this.customModText.bhS(), var2);
         this.customModText.a(this.aUF, var1);
         this.fe(var2);
      }
   }

   @Override
   public int ayg() {
      return this.customModText.bhT();
   }

   @Override
   public int ayf() {
      return this.customModText.bhS();
   }
}
