package mc;

import com.google.common.collect.Sets;
import mc.a;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;

public class aul extends auq {
   private final auo a;
   private final String b;
   private final Set<String> c = Sets.newHashSet();
   private String d;
   private String e = "";
   private String f = "";
   private boolean g = true;
   private boolean h = true;
   private auq.a i = auq.a.a;
   private auq.a j = auq.a.a;
   private String k = null;

   public aul(auo var1, String var2) {
      this.a = var1;
      this.b = var2;
      this.d = var2;
   }

   public String b() {
      return this.b;
   }

   public String c() {
      return this.d;
   }

   public void a(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Name cannot be null");
      } else {
         this.d = var1;
         this.a.b(this);
      }
   }

   public Collection<String> d() {
      return this.c;
   }

   public String e() {
      return this.e;
   }

   public void b(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Prefix cannot be null");
      } else {
         if (!Objects.equals(var1, this.e)) {
            this.e = var1;
         }

         this.a.b(this);
      }
   }

   public String f() {
      return this.f;
   }

   public void c(String var1) {
      if (!Objects.equals(var1, this.f)) {
         this.f = var1;
      }

      this.a.b(this);
   }

   public String d(String var1) {
      return this.e() + var1 + this.f();
   }

   public static String a(auq var0, String var1) {
      return var0 == null ? var1 : var0.d(var1);
   }

   public boolean g() {
      return this.g;
   }

   public void a(boolean var1) {
      this.g = var1;
      this.a.b(this);
   }

   public boolean h() {
      return this.h;
   }

   public void b(boolean var1) {
      this.h = var1;
      this.a.b(this);
   }

   public auq.a i() {
      return this.i;
   }

   public auq.a j() {
      return this.j;
   }

   public void a(auq.a var1) {
      this.i = var1;
   }

   public void b(auq.a var1) {
      this.j = var1;
      this.a.b(this);
   }

   public int k() {
      byte var1 = 0;
      if (this.g()) {
         var1 |= 1;
      }

      if (this.h()) {
         var1 |= 2;
      }

      return var1;
   }

   public void a(int var1) {
      this.a((var1 & 1) > 0);
      this.b((var1 & 2) > 0);
   }

   public void c(int var1) {
      this.k = ANames.chName(ANames.aByInt(var1));
   }

   public String lName() {
      return this.k == null ? ANames.chName(ANames.vEnum()) : this.k;
   }

   public String l() {
      return this.k == null ? ANames.chName(ANames.vEnum()) : this.k;
   }

   public int b0() {
      return ANames.bInt(this.k == null ? ANames.vEnum() : ANames.chFromName(this.k));
   }
}
