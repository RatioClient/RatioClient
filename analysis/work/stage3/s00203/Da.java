package net.badlion.a;
import mc.*;

public class Da {
   private CY aci;
   private CY acj;
   private final zu<?> VI;
   private int ack;
   private Object key;
   private boolean abX = true;
   private boolean acl = true;
   private boolean acm = false;
   private boolean acn = false;

   public Da(zu<?> var1) {
      this.VI = var1;
   }

   public void e(CY var1) {
      this.aci = var1;
   }

   public void f(CY var1) {
      this.acj = var1;
   }

   public Da bT(boolean var1) {
      this.abX = var1;
      return this;
   }

   public Da bU(boolean var1) {
      this.acl = var1;
      return this;
   }

   public Da bV(boolean var1) {
      this.acm = var1;
      return this;
   }

   public Da bW(boolean var1) {
      this.acn = var1;
      return this;
   }

   public <T> Da g(T var1) {
      this.key = var1;
      return this;
   }

   public Da aW(int var1) {
      this.ack = var1;
      return this;
   }

   public <T> T getKey() {
      return (T)this.key;
   }

   public boolean Do() {
      return this.abX;
   }

   public boolean Dp() {
      return this.acl;
   }

   public boolean Dq() {
      return this.acm;
   }

   public boolean Dr() {
      return this.acn;
   }

   public zu<?> BP() {
      return this.VI;
   }

   public CY Ds() {
      return this.aci;
   }

   public CY Dt() {
      return this.acj;
   }

   public int Du() {
      return this.ack;
   }

   public boolean H(int var1, int var2) {
      return this.VI != null && this.VI.H(var1, var2);
   }
}
