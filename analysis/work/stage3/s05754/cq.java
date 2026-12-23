package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.Xl;
import net.badlion.a.aCN;
import org.apache.commons.lang3.mutable.MutableInt;

public class cq {
   private final MutableInt cJn;
   private final Xl cJo;
   private final float size;
   private final aCN color;

   public cq(MutableInt var1, Xl var2) {
      this(var1, var2, 1.0F);
   }

   public cq(MutableInt var1, Xl var2, aCN var3) {
      this(var1, var2, 1.0F, var3);
   }

   public cq(MutableInt var1, Xl var2, float var3) {
      this(var1, var2, var3, null);
   }

   public cq(MutableInt var1, Xl var2, float var3, aCN var4) {
      this.cJn = var1;
      this.cJo = var2;
      this.size = var3;
      this.color = var4;
   }

   public cq(MutableInt var1, String var2) {
      this(var1, var2, 1.0F);
   }

   public cq(MutableInt var1, String var2, aCN var3) {
      this(var1, var2, 1.0F, var3);
   }

   public cq(MutableInt var1, String var2, float var3) {
      this(var1, var2, var3, null);
   }

   public cq(MutableInt var1, String var2, float var3, aCN var4) {
      this.cJn = var1;
      this.cJo = ab.mp(var2);
      this.size = var3;
      this.color = var4;
   }

   public float getSize() {
      return this.size;
   }

   public MutableInt bDi() {
      return this.cJn;
   }

   public Xl bDj() {
      return this.cJo;
   }

   public aCN getColor() {
      return this.color;
   }
}
