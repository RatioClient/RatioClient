package net.badlion.a;
import mc.*;

public abstract class ahI<T> implements ahL<T> {
   private final String id;
   private final String bfL;
   private final ahM bfM;
   private final T initialValue;

   public ahI(String var1, String var2, ahM var3, T var4) {
      this.id = var1;
      this.bfL = var2;
      this.bfM = var3;
      this.initialValue = (T)var4;
      if (var3 != null) {
         var3.getProperties().add(this);
      }
   }

   @Override
   public String getLocalizedName() {
      return "";
   }

   @Override
   public ahM aBu() {
      return this.bfM;
   }

   @Override
   public String getId() {
      return this.id;
   }

   @Override
   public T getNewValue() {
      return this.initialValue;
   }
}
