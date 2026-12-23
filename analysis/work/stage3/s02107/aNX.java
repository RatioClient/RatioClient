package net.badlion.a;
import mc.*;

@aNJ
public class aNX {
   private int cosmeticId;
   private aNW emote;

   public int bru() {
      return this.cosmeticId;
   }

   public aNW bIt() {
      return this.emote;
   }

   public void jp(int var1) {
      this.cosmeticId = var1;
   }

   public void a(aNW var1) {
      this.emote = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNX)) {
         return false;
      } else {
         aNX var2 = (aNX)var1;
         if (!var2.G(this)) {
            return false;
         } else if (this.bru() != var2.bru()) {
            return false;
         } else {
            aNW var3 = this.bIt();
            aNW var4 = var2.bIt();
            return var3 == null ? var4 == null : var3.equals(var4);
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNX;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + this.bru();
      aNW var3 = this.bIt();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }

   @Override
   public String toString() {
      return "EmoteData(cosmeticId=" + this.bru() + ", emote=" + this.bIt() + ")";
   }
}
