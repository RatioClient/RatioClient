package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class atu implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   final atn bZf;
   atu(atn var1) {
      this.bZf = var1;
   }

   @Override
   public void update(MutableBoolean var1) {
      if (var1.booleanValue() && !atn.a(this.bZf).bcu()) {
         atn.a(this.bZf).gh(true);
         qk var2 = new qk(
            LC.b("Anti-cheat Notice"),
            LC.b("The following option may be considered an unfair advantage and may be punished: {0}* Inventory Sneak", "\n"),
            LC.b("Okay"),
            null,
            null
         );
         db.getInstance().fI().a(var2, true);
      }
   }
}
