package net.badlion.a;
import mc.*;

import java.util.Locale;

public class aeK implements aHf {
   @aBP
   private boolean enabled;
   @aBP
   private String itemName;
   @aBP
   private aCN itemGlintColor;
   @aBP
   private String variant;
   @aBP
   private int meta;
   private transient Ve bav;
   private transient String baw = "";
   private transient boolean subMenuOpen = false;
   private transient boolean confirmingDeletion = false;
   private transient boolean bax = false;

   public aeK() {
   }

   public aeK(Vg var1) {
      this.enabled = true;
      this.itemGlintColor = new aCN(this.getEnchantGlint().getGlintColor().brc());
      this.w(var1);
   }

   public Ve avR() {
      if (this.bav == null && !this.bax) {
         Vg var1;
         if (db.getInstance().fr().is1_14AndUp()) {
            if (this.itemName == null) {
               var1 = Vm.aLl;
               this.baw = WY.RED + LC.b("Failed to load item data");
            } else {
               var1 = net.badlion.clientcommon.util.aW.H(this.itemName.replace(" ", "_"), 0);
               if (!var1.isEmpty()) {
                  this.baw = var1.aaF().replace("_", " ");
               } else {
                  this.bax = true;
               }
            }
         } else {
            var1 = net.badlion.clientcommon.util.aW.H(this.variant, this.meta);
            this.baw = var1.aaF().replace("_", " ");
         }

         if (!var1.isEmpty()) {
            this.bav = var1.kC();
         } else {
            this.bax = true;
         }
      }

      return this.bav;
   }

   public void w(Vg var1) {
      this.itemName = var1.aaF().replace("minecraft:", "").toLowerCase(Locale.ROOT);
      this.bav = var1.kC();
      this.baw = this.itemName.replace("_", " ");
      if (db.getInstance().fr().is1_14AndUp()) {
         this.variant = net.badlion.clientcommon.util.ba.getOldName(this.itemName.toUpperCase(Locale.ROOT));
         if (this.variant == null) {
            this.variant = var1.aaF();
         }

         this.meta = net.badlion.clientcommon.util.ba.getMetaNumber(this.itemName.toUpperCase(Locale.ROOT));
      } else {
         this.variant = var1.aaF();
         this.meta = var1.aaI();
         this.itemName = net.badlion.clientcommon.util.ba.oldNameToNewName(this.variant, this.meta);
      }
   }

   public String aaF() {
      return this.itemName;
   }

   public aCN avS() {
      return this.itemGlintColor;
   }

   @Override
   public boolean isEnabled() {
      return this.enabled;
   }

   @Override
   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   @Override
   public String apv() {
      return this.baw != null && !this.baw.isEmpty() ? this.baw : this.variant.replace("_", " ");
   }

   @Override
   public String aqI() {
      return this.apv();
   }

   @Override
   public String getName() {
      return this.itemName;
   }

   @Override
   public void setName(String var1) {
      this.itemName = var1;
   }

   @Override
   public boolean aqJ() {
      return this.subMenuOpen;
   }

   @Override
   public void eH(boolean var1) {
      this.subMenuOpen = var1;
   }

   @Override
   public boolean aqK() {
      return this.confirmingDeletion;
   }

   @Override
   public void eI(boolean var1) {
      this.confirmingDeletion = var1;
   }

   private aak getEnchantGlint() {
      return db.getInstance().getWrapper().getActiveModProfile().getEnchantGlint();
   }
}
