package net.badlion.a;
import mc.*;

import java.util.Locale;

public class acT {
   private String serverIp;
   private long lastLogin;

   public String Vy() {
      return this.serverIp;
   }

   public long atM() {
      return this.lastLogin;
   }

   public Xl afA() {
      return db.minecraft.UT().afv().afA();
   }

   private void atN() {
      db.minecraft.UT().afv().k(null);
   }

   public void a(aaN var1, fJ var2) {
      acQ var3 = aaN.aTA;
      acK var4 = aaN.aTE;
      aaN.aTz.atb();
      this.serverIp = var2.getServerName().toLowerCase(Locale.ROOT);
      this.lastLogin = System.currentTimeMillis();
      var3.atL().execute(new acU(this, var4, var1));
   }

   public void c(aaN var1) {
      acK var2 = aaN.aTE;
      aaN.aTz.atb();
      this.serverIp = db.minecraft.Vy();
      this.lastLogin = System.currentTimeMillis();
      if (var2.atA() && var1.apB().isEnabled()) {
         var1.login();
      }
   }

   public void atO() {
      acQ var1 = aaN.aTA;
      acK var2 = aaN.aTE;
      var1.a(acQ.a.LOGOUT, new acW(this, var2));
      this.atN();
   }
}
