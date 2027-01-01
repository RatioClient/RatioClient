package net.badlion.a;
import mc.*;
import mc.ave;
import mc.jy;


import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class aQm implements WK {
   private final bnm.a cXc;

   public aQm(bnm.a var1) {
      this.cXc = var1;
   }

   public bnm.a bJD() {
      return this.cXc;
   }

   @Override
   public Object aiu() {
      return this.cXc;
   }

   @Override
   public File getResourcePackFile() {
      return this.cXc.getResourcePackFile();
   }

   @Override
   public void aiv() {
      this.cXc.a(ave.A().P());
   }

   @Override
   public void aiw() {
      this.cXc.unbindTexturePackIcon(ave.A().P());
   }

   @Override
   public String aix() {
      return this.cXc.d();
   }

   @Override
   public int aiy() {
      int var1 = this.cXc.f();
      if (var1 < 1) {
         return 0;
      } else {
         return var1 > 1 ? 2 : 1;
      }
   }

   @Override
   public String aiz() {
      return this.cXc.e();
   }

   @Override
   public String getId() {
      return this.aix();
   }

   @Override
   public WJ getResourceLocation() {
      return this.cXc.f == null ? null : new aQl(this.cXc.f);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aQm var2 = (aQm)var1;
         return this.getResourcePackFile() != null ? this.getResourcePackFile().equals(var2.getResourcePackFile()) : this.cXc.equals(var2.cXc);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.getResourcePackFile() != null ? this.getResourcePackFile().hashCode() : Objects.hashCode(this.cXc);
   }

   @Override
   public boolean aiA() {
      return false;
   }

   @Override
   public void aiB() throws IOException {
      this.cXc.a();
   }

   @Override
   public InputStream s(WJ var1) throws IOException {
      jy var2 = ((aQl)var1).getResourceLocation();
      return this.cXc.c().a(var2);
   }

   @Override
   public boolean t(WJ var1) throws IOException {
      return this.cXc.c().b(((aQl)var1).getResourceLocation());
   }

   @Override
   public void close() {
      net.badlion.clientcommon.util.x.M(this.cXc.c());
   }
}
