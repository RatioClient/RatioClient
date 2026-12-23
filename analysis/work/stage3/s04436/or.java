package net.badlion.a;
import mc.*;

public class or extends Ay<or> {
   private final afK HR;

   public or(afK var1) {
      this.HR = var1;
      this.Bc().bT("quickplay-game").d(new zu[]{new Ae(this.HR.axZ()).bT("quickplay-game-icon"), new Ah(this.HR.getName()).bT("quickplay-game-text")});
   }

   public or() {
      this.HR = null;
      this.Bc().bT("quickplay-game").d(new zu[]{new Ae(gP.xr).bT("quickplay-game-icon"), new Ah(LC.cW("Party Mode")).bT("quickplay-game-text")});
   }

   public afK tq() {
      return this.HR;
   }
}
