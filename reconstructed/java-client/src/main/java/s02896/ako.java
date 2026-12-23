package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class ako extends aiP {
   private static final Pattern bri = Pattern.compile(" {5,50}Test of (?<test>\\w+) OBJECTIVES");
   private final List<akn> brj = new ArrayList<>();
   private akp brk = null;
   @aiG
   private ajZ.a brl = new ajZ.a().b(bri).a((var1, var2) -> {
      if (this.brk != null) {
         for (akn var4 : this.brj) {
            if (var4.a(this.brk)) {
               var4.aIp();
            }
         }
      }

      this.brk = akp.valueOf(var2.group("test").toUpperCase(Locale.ROOT));

      for (akn var6 : this.brj) {
         if (var6.a(this.brk)) {
            if (!var6.isEnabled()) {
               this.brk = null;
               return;
            }

            var6.aIo();
         }
      }
   });
   @aiG
   private ajZ.a brm = new ajZ.a().aHZ().a(ake.EQUALS, "CHALLENGE COMPLETED").a((java.util.function.BiConsumer<net.badlion.a.aka, java.util.regex.Matcher>)(var1, var2) -> this.aIq());
   @aiG
   private ajZ.a brn = new ajZ.a().aHZ().a(ake.EQUALS, "CHALLENGE FAILED").a((java.util.function.BiConsumer<net.badlion.a.aka, java.util.regex.Matcher>)(var1, var2) -> this.aIq());

   public ako() {
      this.brj.add(new akr());
      this.brj.add(new akt());
      this.brj.add(new akv());
      this.brj.add(new akq());
      this.brj.add(new aku());
   }

   @aiG
   private void a(fo var1) {
      if (var1.kw().lb()) {
         this.aIq();
      }
   }

   @aiG
   private void e(fT var1) {
      if (this.brk != null) {
         if (db.minecraft.kA() != null) {
            for (akn var3 : this.brj) {
               if (var3.a(this.brk)) {
                  var3.KO();
               }
            }
         }
      }
   }

   @aiG
   private void b(ft var1) {
      if (this.brk != null) {
         for (akn var3 : this.brj) {
            if (var3.a(this.brk)) {
               var3.a(var1);
            }
         }
      }
   }

   @aiG
   private void b(eV var1) {
      if (this.brk != null) {
         for (akn var3 : this.brj) {
            if (var3.a(this.brk)) {
               var3.b(var1);
            }
         }
      }
   }

   @aiG
   private void a(eL var1) {
      if (this.brk != null) {
         for (akn var3 : this.brj) {
            if (var3.a(this.brk)) {
               var3.a(var1);
            }
         }
      }
   }

   @aiG
   public void c(fY var1) {
      if (this.brk != null) {
         float var2 = db.minecraft.UR().ake();

         for (akn var4 : this.brj) {
            if (var4.a(this.brk)) {
               var4.cM(var2);
            }
         }
      }
   }

   private void aIq() {
      if (this.brk != null) {
         for (akn var2 : this.brj) {
            if (var2.a(this.brk)) {
               var2.aIp();
            }
         }
      }

      this.brk = null;
   }

   public boolean x(UI var1) {
      if (this.brk == null) {
         return false;
      } else {
         for (akn var3 : this.brj) {
            if (var3.a(this.brk) && var3.x(var1)) {
               return true;
            }
         }

         return false;
      }
   }
}
