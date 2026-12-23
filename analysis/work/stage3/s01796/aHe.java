package net.badlion.a;
import mc.*;

public abstract class aHe implements aHf {
   @aBP
   private boolean objectEnabled;
   @aBP
   private String objectName;
   private transient boolean subMenuOpen = false;
   private transient boolean confirmingDeletion = false;

   public aHe(String var1, boolean var2) {
      this.objectName = var1;
      this.objectEnabled = var2;
   }

   protected aHe() {
   }

   @Override
   public boolean isEnabled() {
      return this.objectEnabled;
   }

   @Override
   public void setEnabled(boolean var1) {
      this.objectEnabled = var1;
   }

   @Override
   public String aqI() {
      return this.apv();
   }

   @Override
   public String getName() {
      return this.objectName;
   }

   @Override
   public void setName(String var1) {
      this.objectName = var1;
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
}
