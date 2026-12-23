package net.badlion.a;
import mc.*;

@aBN
public class acj extends acg {
   private acf sessionKey;
   private long keepAliveRate;
   private long tipWaveRate;
   private long tipCycleRate;

   public acj() {
   }

   public acj(boolean var1) {
      super(var1);
   }

   public acf asF() {
      return this.sessionKey;
   }

   public long asG() {
      return this.keepAliveRate;
   }

   public long asH() {
      return this.tipWaveRate;
   }

   public long asI() {
      return this.tipCycleRate;
   }

   @Override
   public ace asD() {
      return ace.LOGIN;
   }
}
