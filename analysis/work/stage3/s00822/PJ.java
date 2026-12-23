package net.badlion.a;
import mc.*;

public class PJ {
   public final int id;
   public String name;
   private boolean aGs;
   public boolean talking;
   public boolean micMuted;
   public boolean soundMuted;
   public boolean whispering;
   public boolean commander;
   public int userTalkPower;
   public boolean aGt;

   public PJ(int var1, String var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, int var9) {
      this.id = var1;
      this.name = var2;
      this.aGs = var3;
      this.talking = var4;
      this.micMuted = var5;
      this.soundMuted = var6;
      this.whispering = var7;
      this.commander = var8;
      this.userTalkPower = var9;
      this.aGt = false;
   }

   public String getName() {
      return this.aGs ? LC.translate(this.name) : this.name;
   }
}
