package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class afL {
   private final MutableBoolean partModePickable = new MutableBoolean(true);
   private final String mainGameName;
   private final String name;
   private final String joinCommand;
   private Xv.a keyBind = Xv.a.KEY_UNKNOWN;
   private boolean migratedKeys = false;
   private gm keybinding = new gm();

   public afL(String var1, String var2, String var3) {
      this.mainGameName = var1;
      this.name = var2;
      this.joinCommand = var3;
   }

   public MutableBoolean ayb() {
      return this.partModePickable;
   }

   public String getName() {
      return this.name;
   }

   public String ayc() {
      return this.joinCommand;
   }

   public String ayd() {
      return this.mainGameName;
   }

   public gm aye() {
      if (this.keybinding == null) {
         this.keybinding = new gm();
      }

      if (!this.migratedKeys) {
         this.keybinding.b(this.keyBind);
         this.migratedKeys = true;
      }

      return this.keybinding;
   }
}
