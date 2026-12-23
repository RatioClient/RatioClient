package net.badlion.a;
import mc.*;

import java.util.Date;

public class adG extends adz {
   private final Date start;
   private final Date aWR;

   public adG(Date var1, Date var2) {
      if (var1.after(var2)) {
         throw new IllegalArgumentException("Start date is after end date");
      } else {
         this.start = var1;
         this.aWR = var2;
      }
   }

   public Date aul() {
      return this.start;
   }

   public Date aum() {
      return this.aWR;
   }

   public String aun() {
      return DATE_FORMATTER.format(this.start);
   }

   public String auo() {
      return DATE_FORMATTER.format(this.aWR);
   }

   public adG c(adz var1) {
      if (var1 instanceof adG) {
         throw new UnsupportedOperationException("Cannot merge StatsRange with StatsRange");
      } else if (!(var1 instanceof adF)) {
         throw new IllegalArgumentException("Cannot merge with StatsRange");
      } else {
         Date var2 = ((adF)var1).date;
         if (!var2.before(this.start) && !var2.after(this.aWR)) {
            super.a(var1);
            return this;
         } else {
            throw new IllegalArgumentException("Date is not in range");
         }
      }
   }
}
