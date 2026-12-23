package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class Jb {
   protected aCN buttonColor;
   protected aCN backgroundColor;
   protected MutableBoolean highlight;
   protected aCN highlightColor;
   protected Jg outlineData;

   public Jb(aCN var1, aCN var2, MutableBoolean var3, aCN var4, Jg var5) {
      this.buttonColor = var1;
      this.backgroundColor = var2;
      this.highlight = var3;
      this.highlightColor = var4;
      this.outlineData = var5;
   }

   public void q(aCN var1) {
      this.buttonColor = var1;
   }

   public void r(aCN var1) {
      this.backgroundColor = var1;
   }

   public void M(MutableBoolean var1) {
      this.highlight = var1;
   }

   public void s(aCN var1) {
      this.highlightColor = var1;
   }

   public aCN Ib() {
      return this.buttonColor;
   }

   public aCN Ic() {
      return this.backgroundColor;
   }

   public MutableBoolean Id() {
      return this.highlight;
   }

   public aCN Ie() {
      return this.highlightColor;
   }

   public Jg op() {
      return this.outlineData;
   }
}
