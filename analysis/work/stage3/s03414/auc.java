package net.badlion.a;
import mc.*;

import java.util.Objects;
import org.apache.commons.lang3.mutable.MutableInt;

public class auc {
   @aBP
   private String text = null;
   @aBP
   private auf variable = null;
   @aBP
   private aCN modColor = new aCN(-1);
   private transient MutableInt renderStringId = new MutableInt(-1);

   public auc() {
      this.renderStringId = new MutableInt(-1);
   }

   public auc(String var1) {
      this.text = var1;
   }

   public auc(auf var1) {
      this.variable = var1;
   }

   public auc(auf var1, aCN var2) {
      this.variable = var1;
      this.modColor = var2;
   }

   public auc(String var1, aCN var2) {
      this.text = var1;
      this.modColor = var2;
   }

   public boolean bhH() {
      return this.text != null;
   }

   public boolean bhI() {
      return this.variable != null;
   }

   public String getText() {
      return this.text;
   }

   public auf bhJ() {
      return this.variable;
   }

   public String bfX() {
      return this.text != null ? this.text : "%" + this.variable.toString() + "%";
   }

   public String bhK() {
      if (this.bhI()) {
         return this.variable.getText();
      } else {
         return this.bhH() ? this.text : "";
      }
   }

   public aCN getModColor() {
      return this.modColor;
   }

   public void setText(String var1) {
      this.text = var1;
   }

   public void G(aCN var1) {
      this.modColor = var1;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.text, this.variable, this.modColor);
   }

   public MutableInt getRenderStringId() {
      return this.renderStringId;
   }
}
