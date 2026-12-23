package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class afQ {
   protected static final Logger LOGGER = LogManager.getLogger(afQ.class);
   protected final afR jC;
   protected afZ bcd;

   public afQ(afR var1) {
      this.jC = var1;
   }

   public abstract void dE();

   public abstract void tick();

   protected void ayh() {
      for (Entry var2 : db.getInstance().eY().bsE().bwK().entrySet()) {
         JsonObject var3 = db.iR.toJsonTree(var2.getValue()).getAsJsonObject();
         db.getInstance()
            .fC()
            .ayk()
            .a(
               new net.badlion.clientcommon.type.cosmetics.response.g(db.minecraft.UP().WI(), aNH.SPRAY, ((aFK)var2.getValue()).bwx())
                  .r(var3)
                  .f((float)(200L - ((aFK)var2.getValue()).bwy()))
            );
      }
   }

   public void c(afZ var1) {
      if (!db.getInstance().fC().ayv()) {
         this.bcd = var1;
      }
   }

   protected void ayi() {
      if (this.bcd != null) {
         db.getInstance().fC().d(this.bcd);
      }
   }
}
