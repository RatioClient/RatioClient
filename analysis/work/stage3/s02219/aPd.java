package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.Futures;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class aPd implements Vy {
   private final bnm cUR;

   public aPd(bnm var1) {
      this.cUR = var1;
   }

   @Override
   public List<WK> acC() {
      ArrayList var1 = new ArrayList();

      for (bnm.a var3 : this.cUR.c()) {
         var1.add(new aQm(var3));
      }

      return var1;
   }

   @Override
   public List<WK> acD() {
      return this.acC();
   }

   @Override
   public List<WK> acE() {
      ArrayList var1 = new ArrayList();

      for (bnm.a var3 : this.cUR.b()) {
         var1.add(new aQm(var3));
      }

      return var1;
   }

   @Override
   public File acF() {
      return this.cUR.d();
   }

   @Override
   public boolean D(List<WK> var1) {
      List var2 = this.acC();
      if (var1.size() != var2.size()) {
         return false;
      } else {
         for (int var3 = 0; var3 < var1.size(); var3++) {
            if (!((aQm)var1.get(var3)).bJD().equals(((aQm)var2.get(var3)).bJD())) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public void E(List<WK> var1) {
      LinkedList var2 = new LinkedList();

      for (WK var4 : var1) {
         var2.add(((aQm)var4).bJD());
      }

      this.cUR.a(var2);
   }

   @Override
   public String acG() {
      return azp.d.d();
   }

   @Override
   public void acH() {
      this.cUR.a();
   }

   @Override
   public void a(File var1, Runnable var2) {
      bnm var3 = this.cUR;
      net.badlion.clientcommon.util.x.M(var3.g);
      var3.g = new bnc(var1);
      Futures.addCallback(ave.A().B(), new aPe(this, var2));
   }

   @Override
   public File acI() {
      return this.cUR.f;
   }

   @Override
   public boolean acJ() {
      return false;
   }

   public bnm bJl() {
      return this.cUR;
   }

   @Override
   public boolean p(WJ var1) {
      return false;
   }
}
