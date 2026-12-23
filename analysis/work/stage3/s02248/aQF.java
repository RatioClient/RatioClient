package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileInputStream;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;

public class aQF implements XZ {
   private final String fileName;
   private final String displayName;
   private final long cXw;
   private final long cXx;
   private final boolean cXy;
   private final int cXz;
   private final boolean cXA;
   private final boolean cXB;
   private final int position;
   private final long bjD;

   public aQF(ats var1, int var2) {
      this.fileName = var1.a();
      this.displayName = var1.b();
      this.cXw = var1.e();
      this.cXx = var1.c();
      this.cXy = var1.d();
      this.cXz = var1.f().a();
      this.cXA = var1.g();
      this.cXB = var1.h();
      this.position = var2;
      this.bjD = net.badlion.clientcommon.util.ay.mu(this.fileName);
   }

   @Override
   public int amF() {
      return this.cXz;
   }

   @Override
   public Object amG() {
      return this.bJM().B();
   }

   @Override
   public long amH() {
      return this.bJM().b();
   }

   @Override
   public boolean amI() {
      return this.bJM().s();
   }

   @Override
   public boolean amJ() {
      return this.bJM().v();
   }

   @Override
   public aJr amK() {
      oj var1 = this.bJM().y();
      return var1 == null ? null : aJr.valueOf(var1.name());
   }

   @Override
   public aJs amL() {
      return this.bJM().t() ? aJs.HARDCORE : aJs.valueOf(this.bJM().r().name());
   }

   @Override
   public aJt amM() {
      return aJt.getTypeFromMcName(this.bJM().u().a());
   }

   @Override
   public long amN() {
      return this.cXw;
   }

   @Override
   public long getSizeOnDisk() {
      return this.cXx;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   @Override
   public String getFileName() {
      return this.fileName;
   }

   @Override
   public boolean amO() {
      return this.cXB;
   }

   @Override
   public boolean isHardcore() {
      return this.cXA;
   }

   @Override
   public boolean isRequiresConversion() {
      return this.cXy;
   }

   @Override
   public void amP() {
   }

   @Override
   public void dC(String var1) {
      ave.A().f().a(this.fileName, var1);
   }

   @Override
   public void amQ() {
   }

   @Override
   public void amR() {
   }

   @Override
   public void amS() {
   }

   @Override
   public void amT() {
   }

   @Override
   public void amU() {
   }

   @Override
   public boolean amV() {
      String var1 = this.fileName;
      if (var1 == null) {
         var1 = "World" + this.position;
      }

      String var2 = this.displayName;
      if (StringUtils.isEmpty(var1)) {
         var2 = bnq.a("selectWorld.world", new Object[0]) + " " + (this.position + 1);
      }

      if (var2 == null) {
         var2 = "World" + this.position;
      }

      if (ave.A().f().f(var1)) {
         ave.A().a(var1, var2, null);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void flushCache() {
      ave.A().f().d();
   }

   @Override
   public void delete() {
      ave.A().f().e(this.fileName);
   }

   @Override
   public String getVersion() {
      File var1 = new File(db.minecraft.UE(), "saves");
      if (var1.exists()) {
         File var2 = new File(var1, this.fileName + "/level.dat");
         if (var2.exists()) {
            try {
               dn var3 = dx.a(new FileInputStream(var2));
               if (var3.c("Data")) {
                  dn var4 = var3.m("Data");
                  if (var4.c("Version")) {
                     dn var5 = var4.m("Version");
                     if (var5.c("Name")) {
                        return var5.j("Name");
                     }
                  }
               }
            } catch (Exception var6) {
               LogManager.getLogger().catching(var6);
            }
         }
      }

      return "Unknown";
   }

   @Override
   public long getCreationTime() {
      return this.bjD;
   }

   private ato bJM() {
      atp var1 = ave.A().f().a(this.fileName, false);
      return var1.d();
   }
}
