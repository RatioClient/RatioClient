package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class apI extends ajU {
   private static final Pattern bMd = Pattern.compile("You have (?<time>\\w+)ф left before the rift collapses!");
   private transient int bMe;
   private transient boolean bMf;

   protected apI(String var1, ajW var2) {
      super(var1, var2);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      super.init();
   }

   @Override
   protected boolean f(ais var1) {
      boolean var2 = this.aVg().isTrue() && asw.isInTheRift();
      if (!var2 && this.bMf) {
         this.bMe = 0;
      }

      this.bMf = var2;
      return var2;
   }

   @Override
   public void setDisabled() {
      this.aVg().setValue(false);
      super.setDisabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.bMe == 0 && var1 instanceof eO) {
         String var2 = WY.getTextWithoutFormattingCodes(((eO)var1).kE().ajq()).trim();
         Matcher var3 = bMd.matcher(var2);
         if (var3.matches()) {
            this.bMe = iZ(var3.group("time"));
         }
      }

      super.onEvent(var1);
   }

   protected int aVe() {
      UP var1 = db.minecraft.UP();
      Yc var2 = db.minecraft.kA();
      if (var1 != null && var2 != null) {
         Wy var3 = var1.YV();
         if (var3 == null) {
            return 0;
         } else {
            Wx var4 = var3.dr(2);
            return var4 == null ? 0 : var3.a(var1.getName(), var4).getValue();
         }
      } else {
         return 0;
      }
   }

   protected int aVf() {
      return this.bMe;
   }

   protected String gz(int var1) {
      String var2 = "";
      int var3 = var1 / 3600;
      boolean var4 = var3 > 0;
      int var5 = var1 % 3600 / 60;
      boolean var6 = var5 > 0;
      int var7 = var1 % 60;
      String var8 = "";
      if (var4) {
         var8 = var8 + "%02dh";
      }

      if (var6) {
         var8 = var8 + "%02dm";
      }

      var8 = var8 + "%02ds";
      if (var4) {
         var2 = String.format(var8, var3, var5, var7);
      } else {
         var2 = String.format(var8, var5, var7);
      }

      return var2;
   }

   private static int iZ(String var0) {
      String[] var1 = var0.split("[hms]");
      Collections.reverse(Arrays.asList(var1));
      byte var2 = 1;
      int var3 = 0;

      for (String var7 : var1) {
         try {
            var3 += Integer.parseInt(var7) * var2;
         } catch (Exception var9) {
            var9.printStackTrace();
         }

         var2 *= 60;
      }

      return var3;
   }

   public abstract MutableBoolean aVg();

   @Override
   public String aDP() {
      return LC.b("Rift Timer Bar");
   }
}
