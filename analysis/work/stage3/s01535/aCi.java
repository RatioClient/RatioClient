package net.badlion.a;
import mc.*;

public class aCi extends aCd {
   private final WJ csk;
   private String csl;

   public aCi(aBZ var1, String var2, String var3, String var4) {
      super(var1, var2, var3);
      if (var3.contains("INSIDER")) {
         this.csk = db.jd.dY("blc/textures/gui/premium/" + var4);
      } else {
         this.csk = db.jd.dY("blc/textures/slideout/mods/chatui/flags/" + var4);
      }

      this.setHidden(true);
   }

   public void init() {
      if (this.csl == null) {
         this.csl = db.jl.ad(this.channel, this.csk.ais());
      }
   }

   public String bqi() {
      return this.csl;
   }
}
