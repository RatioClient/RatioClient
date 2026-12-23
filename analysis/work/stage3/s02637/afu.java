package net.badlion.a;
import mc.*;

import com.google.gson.JsonSyntaxException;
import java.util.List;

class afu implements net.badlion.clientcommon.util.cx<net.badlion.clientcommon.util.t.a> {
   afu(aft var1) {
      this.bbD = var1;
   }

   public void a(net.badlion.clientcommon.util.t.a var1) {
      if (var1.isSuccess()) {
         try {
            aft.a(this.bbD).set(db.iR.fromJson(var1.getContent(), new afv(this).getType()));
            aft.eR().info("Loaded {} words", ((List)aft.a(this.bbD).get()).size());
            return;
         } catch (JsonSyntaxException var3) {
            aft.eR().error("Failed to load nick hider words", var3);
         }
      }

      aft.b(this.bbD);
   }
}
