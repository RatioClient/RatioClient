package net.badlion.a;
import mc.*;

@aBN
public class Jq extends Js {
   public aCN outlineColor = new aCN(false);
   public aCN quadColor = new aCN(false);
   public aCN buttonColor = new aCN(false);
   public aCN hoverButtonColor = new aCN(false);
   public aCN activeButtonColor = new aCN(false);
   public aCN textColor = new aCN(false);

   public aCN Jd() {
      return this.outlineColor.isEnabled() ? this.outlineColor : this.JI().HE().getColor();
   }

   public aCN Iz() {
      return this.quadColor.isEnabled() ? this.quadColor : this.JI().HA().Iz();
   }

   public aCN getTextColor() {
      return this.textColor.isEnabled() ? this.textColor : this.JI().om().getTextColor();
   }

   public aCN Ib() {
      return this.buttonColor.isEnabled() ? this.buttonColor : this.JI().HE().getColor();
   }

   public aCN JE() {
      return this.hoverButtonColor.isEnabled() ? this.hoverButtonColor : this.JI().HE().oh();
   }

   public aCN JF() {
      return this.activeButtonColor.isEnabled() ? this.activeButtonColor : this.JI().HF().getColor();
   }
}
