package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class Zj extends YN<Zj, aCN> {
   private final aCN color;
   private final boolean Zb;
   private boolean Zc = true;
   private boolean Zd = false;
   private final net.badlion.clientcommon.util.cx<aCN> Pk;
   protected net.badlion.clientcommon.util.cx<Boolean> ago;
   private MutableBoolean aSn;

   public Zj(String var1, aCN var2) {
      this(var1, var2, true);
   }

   public Zj(String var1, aCN var2, net.badlion.clientcommon.util.cx<aCN> var3) {
      this(var1, var2, true, var3);
   }

   public Zj(String var1, String var2, aCN var3) {
      this(var1, var2, var3, true);
   }

   public Zj(String var1, aCN var2, boolean var3) {
      super(var1);
      this.color = var2;
      this.Zb = var3;
      this.Pk = null;
   }

   public Zj(String var1, aCN var2, boolean var3, net.badlion.clientcommon.util.cx<aCN> var4) {
      super(var1);
      this.color = var2;
      this.Zb = var3;
      this.Pk = var4;
   }

   public Zj(String var1, String var2, aCN var3, boolean var4) {
      super(var1, var2);
      this.color = var3;
      this.Zb = var4;
      this.Pk = null;
   }

   public Zj(String var1, String var2, aCN var3, net.badlion.clientcommon.util.cx<aCN> var4) {
      super(var1, var2);
      this.color = var3;
      this.Zb = true;
      this.Pk = var4;
   }

   public Zj eA(boolean var1) {
      this.a(var1, null);
      return this;
   }

   public Zj a(boolean var1, net.badlion.clientcommon.util.cx<Boolean> var2) {
      if (var1) {
         this.aSn = new MutableBoolean(this.color.isEnabled());
      } else {
         this.aSn = null;
      }

      if (var2 != null) {
         this.ago = var2;
      }

      return this;
   }

   public Zj O(MutableBoolean var1) {
      this.aSn = var1;
      return this;
   }

   public Zj a(MutableBoolean var1, net.badlion.clientcommon.util.cx<Boolean> var2) {
      this.aSn = var1;
      this.ago = var2;
      return this;
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   public MutableBoolean aoC() {
      return this.aSn;
   }

   public aCN getColor() {
      return this.color;
   }

   public boolean aoJ() {
      return this.Zb;
   }

   public Zj aoK() {
      this.Zc = false;
      return this;
   }

   public Zj aoL() {
      this.Zd = true;
      return this;
   }

   public boolean aoM() {
      return this.Zc;
   }

   public boolean aoN() {
      return this.Zd;
   }

   public net.badlion.clientcommon.util.cx<aCN> aoI() {
      return this.Pk;
   }

   public net.badlion.clientcommon.util.cx<Boolean> aoO() {
      return this.ago;
   }
}
