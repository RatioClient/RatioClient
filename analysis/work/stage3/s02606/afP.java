package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class afP implements Vq.a {
   private static final Logger LOGGER = LogManager.getLogger(afP.class);
   private final String bcb;
   private final String bcc;

   public afP(String var1) {
      this(var1, "leave");
   }

   public afP(String var1, String var2) {
      this.bcb = var1;
      this.bcc = var2;
   }

   @Override
   public String getCommandName() {
      return this.bcb;
   }

   @Override
   public int abK() {
      return 0;
   }

   @Override
   public String abL() {
      return "/" + this.bcb;
   }

   @Override
   public List<String> abM() {
      return new ArrayList<>();
   }

   @Override
   public void i(String[] var1) {
      afH var2 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
      if (var1.length == 0) {
         db.minecraft.UP().dP("/" + this.bcc);
      } else if (var1.length == 1) {
         try {
            int var3 = Integer.parseInt(var1[0]);
            db.minecraft.UP().dP("/swaplobby " + var3);
         } catch (Exception var5) {
            db.minecraft.UP().dP("/" + this.bcc + " " + var1[0]);
         }
      } else {
         try {
            int var6 = Integer.parseInt(var1[1]);
            db.minecraft.UP().dP("/" + this.bcc + " " + var1[0]);
            var2.fW("/swaplobby " + var6);
         } catch (NumberFormatException var4) {
            LOGGER.error(var4.getMessage());
         }
      }
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      return new ArrayList<>();
   }

   @Override
   public boolean isEnabled() {
      afH var1 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
      boolean var2 = var1.axN();
      var1.eQ(false);
      return var1.isEnabled() && (var1.axU().isTrue() || var2) && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA();
   }
}
