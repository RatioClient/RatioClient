package net.badlion.a;
import mc.*;

public class UE {
   private final String id;
   private final Xl aLj;
   private final Xl aLk;
   private final WJ qt;
   private final boolean readOnly;

   public UE(String var1, Xl var2, Xl var3, WJ var4, boolean var5) {
      this.id = var1;
      this.aLj = var2;
      this.aLk = var3;
      this.qt = var4;
      this.readOnly = var5;
   }

   public String getId() {
      return this.id;
   }

   public Xl Wt() {
      return this.aLj;
   }

   public Xl Wu() {
      return this.aLk;
   }

   public WJ Wv() {
      return this.qt;
   }

   public boolean isReadOnly() {
      return this.readOnly;
   }
}
