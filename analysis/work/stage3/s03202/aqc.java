package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class aqc extends aiP {
   public static final aqG bNj = new aqG();
   public static final aqD bNk = new aqD();
   private final List<aqb> bNl = new ArrayList<>();
   private aqb bNm = null;
   private amM bNn = null;
   private amK bNo = null;
   @aiG
   private final ajZ.a bNp = new ajZ.a().aHU().a(akb.bqC).b(Pattern.compile("(\\w+) opened a (?:WITHER|BLOOD) door!")).a((var0, var1) -> bNk.js(var1.group(1)));

   public aqc() {
      this.bNl.add(bNj);
      this.bNl.add(new aqe());
      this.bNl.add(bNk);
      this.bNl.add(new aqf());
   }

   private void aVT() {
      Wr var1 = db.minecraft.US();
      if (this.bNm != null) {
         if (var1 == null) {
            this.bNm.uY();
            this.bNm = null;
         } else {
            boolean var2 = this.bNm.p(var1);
            if (!var2) {
               this.bNm.uY();
               this.bNm = null;
            }
         }
      } else {
         if (var1 == null) {
            return;
         }

         for (aqb var3 : this.bNl) {
            if (var3.p(var1)) {
               this.bNm = var3;
               this.bNm.aVO();
               db.minecraft.VQ();
               return;
            }
         }
      }
   }

   public boolean aVU() {
      return this.bNm != null && db.minecraft.US() != null;
   }

   public boolean C(Class<?> var1) {
      return !this.aVU() ? true : this.bNm.C(var1);
   }

   public boolean aVP() {
      return !this.aVU() ? true : this.bNm.aVP();
   }

   public aqb aVV() {
      return this.bNm;
   }

   @aiG
   private void e(fT var1) {
      this.aVW();
      this.aVT();

      for (aqb var3 : this.bNl) {
         var3.aVN();
      }

      if (this.aVU()) {
         this.aVV().KO();
      }
   }

   @aiG
   private void b(net.badlion.a.fb var1) {
      if (this.bNo != null) {
         this.bNo.close();
         this.bNo = null;
      }
   }

   private void aVW() {
      if (this.bNn != null) {
         Wr var1 = db.minecraft.US();
         boolean var2 = ais.bia.C(amM.class) && var1 != null && var1.afJ() == Wk.EDIT_SIGN;
         if (!var2) {
            this.bNn.close();
            this.bNn = null;
         }
      }
   }

   public amM aVX() {
      if (this.bNn == null) {
         this.bNn = new amM();
         db.getInstance().fI().d(this.bNn);
      }

      return this.bNn;
   }

   public amK aVY() {
      if (this.bNo == null) {
         this.bNo = new amK();
         db.getInstance().fI().d(this.bNo);
      }

      return this.bNo;
   }
}
