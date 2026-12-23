package net.badlion.a;
import mc.*;

@aBN
public class Jp extends Js {
   public aCN enableColor = new aCN(false);
   public aCN disableColor = new aCN(false);

   public aCN JC() {
      return this.disableColor.isEnabled() ? this.disableColor : this.JI().om().getTextColor();
   }

   public aCN JD() {
      return this.enableColor.isEnabled() ? this.enableColor : this.JI().HF().getColor();
   }
}
