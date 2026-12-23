package net.badlion.a;
import mc.*;

import java.text.SimpleDateFormat;
import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HT extends Ab<HT> {
   private static final Logger LOGGER = LogManager.getLogger(HT.class);
   private final wQ ajV;
   private final aAi ajU;
   private final Aw ajW;
   private boolean selected = false;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public HT(wQ var1, aAi var2) {
      this.ajV = var1;
      this.ajU = var2;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK});
      aAi.a var3 = var2.boX();
      String var4 = "";
      switch (var3) {
         case APPROVED:
            var4 = "hd-skin-menu-skin-info-approved";
            break;
         case DENIED:
            var4 = "hd-skin-menu-skin-info-denied";
      }

      this.bT("hd-skin-menu-skin-container")
         .d(
            new zu[]{
               new zt()
                  .bT("hd-skin-menu-skin-labels-container")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Name:")).bT("hd-skin-menu-skin-label"),
                        new Ah(LC.b("Date:")).bT("hd-skin-menu-skin-label"),
                        new Ah(LC.b("Status:")).bT("hd-skin-menu-skin-label"),
                        new Ah(LC.b("Active:")).bT("hd-skin-menu-skin-label")
                     }
                  ),
               new zt()
                  .bT("hd-skin-menu-skin-info-container")
                  .d(
                     new zu[]{
                        new Ah(var2.getSkinName()).bT("hd-skin-menu-skin-info-text"),
                        new Ah(LC.b(new SimpleDateFormat("MM/dd/yyyy").format(var2.boV()))).bT("hd-skin-menu-skin-info-text"),
                        ((Ah)new Ah(LC.b(var3.name().charAt(0) + var3.name().substring(1).toLowerCase(Locale.ROOT))).bT("hd-skin-menu-skin-info-text"))
                           .bT(var4),
                        new zt()
                           .bT("hd-skin-menu-skin-info-line")
                           .d(new zu[]{this.ajW = new Aw(new MutableBoolean(), new HU(this)).bT("hd-skin-menu-skin-info-toggle")})
                     }
                  ),
               new zt()
                  .bT("hd-skin-menu-skin-skin-container")
                  .d(new zu[]{new HS(var2).bT("hd-skin-menu-skin-skin"), ((AC)new AC(gP.vk).bT("hd-skin-menu-skin-delete-icon")).f(new HV(this))})
            }
         );
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      if (this.selected) {
         gI.c(this.x, this.y, this.width, this.height, 4.0F, 4.0F, var1.HF().getColor());
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      boolean var4 = super.m(var1, var2, var3);
      if (!var4 && this.H(var1, var2)) {
         this.ajV.a(this);
         return true;
      } else {
         return var4;
      }
   }

   public void setSelected(boolean var1) {
      this.selected = var1;
   }

   public void cx(boolean var1) {
      this.ajW.BZ().setValue(var1);
   }

   public aAi Gg() {
      return this.ajU;
   }
}
