package mc;
import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.List;

public class gz implements ff<fj> {

   public a a;
   public final List<gz.b> b = Lists.newArrayList();

   public gz() {
   }

   public gz(a var1, lf... var2) {
      this.a = var1;

      for (lf var6 : var2) {
         this.b.add(new gz.b(var6.cd(), var6.h, var6.c.b(), var6.E()));
      }
   }

   public gz(a var1, Iterable<lf> var2) {
      this.a = var1;

      for (lf var4 : var2) {
         this.b.add(new gz.b(var4.cd(), var4.h, var4.c.b(), var4.E()));
      }
   }

   public void a(em var1) throws java.io.IOException {
      this.a = (a)var1.a(a.class);
      int var2 = var1.e();

      for (int var3 = 0; var3 < var2; var3++) {
         GameProfile var4 = null;
         int var5 = 0;
         adp.a var6 = null;
         eu var7 = null;
         switch (this.a) {
            case a:
               var4 = new GameProfile(var1.g(), var1.c(16));
               int var8 = var1.e();
               int var9 = 0;

               for (; var9 < var8; var9++) {
                  String var10 = var1.c(32767);
                  String var11 = var1.c(32767);
                  if (var1.readBoolean()) {
                     var4.getProperties().put(var10, new Property(var10, var11, var1.c(32767)));
                  } else {
                     var4.getProperties().put(var10, new Property(var10, var11));
                  }
               }

               var6 = adp.a.a(var1.e());
               var5 = var1.e();
               if (var1.readBoolean()) {
                  var7 = var1.d();
               }
               break;
            case b:
               var4 = new GameProfile(var1.g(), (String)null);
               var6 = adp.a.a(var1.e());
               break;
            case c:
               var4 = new GameProfile(var1.g(), (String)null);
               var5 = var1.e();
               break;
            case d:
               var4 = new GameProfile(var1.g(), (String)null);
               if (var1.readBoolean()) {
                  var7 = var1.d();
               }
               break;
            case e:
               var4 = new GameProfile(var1.g(), (String)null);
         }

         this.b.add(new gz.b(var4, var5, var6, var7));
      }
   }

   public void b(em var1) throws java.io.IOException {
      var1.a(this.a);
      var1.b(this.b.size());

      for (gz.b var3 : this.b) {
         switch (this.a) {
            case a:
               var1.a(var3.a().getId());
               var1.a(var3.a().getName());
               var1.b(var3.a().getProperties().size());

               for (Property var5 : var3.a().getProperties().values()) {
                  var1.a(var5.getName());
                  var1.a(var5.getValue());
                  if (var5.hasSignature()) {
                     var1.writeBoolean(true);
                     var1.a(var5.getSignature());
                  } else {
                     var1.writeBoolean(false);
                  }
               }

               var1.b(var3.c().a());
               var1.b(var3.b());
               if (var3.d() == null) {
                  var1.writeBoolean(false);
               } else {
                  var1.writeBoolean(true);
                  var1.a(var3.d());
               }
               break;
            case b:
               var1.a(var3.a().getId());
               var1.b(var3.c().a());
               break;
            case c:
               var1.a(var3.a().getId());
               var1.b(var3.b());
               break;
            case d:
               var1.a(var3.a().getId());
               if (var3.d() == null) {
                  var1.writeBoolean(false);
               } else {
                  var1.writeBoolean(true);
                  var1.a(var3.d());
               }
               break;
            case e:
               var1.a(var3.a().getId());
         }
      }
   }

   public void a(fj var1) {
      var1.a(this);
   }

   public List<gz.b> a() {
      return this.b;
   }

   public a b() {
      return this.a;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("action", this.a).add("entries", this.b).toString();
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;
   }

   public static class b {
      private final int b;
      private final adp.a c;
      private final GameProfile d;
      private final eu e;

      public b(GameProfile var1, int var2, adp.a var3, eu var4) {
         this.d = var1;
         this.b = var2;
         this.c = var3;
         this.e = var4;
      }

      public GameProfile a() {
         return this.d;
      }

      public int b() {
         return this.b;
      }

      public adp.a c() {
         return this.c;
      }

      public eu d() {
         return this.e;
      }

      @Override
      public String toString() {
         return Objects.toStringHelper(this)
            .add("latency", this.b)
            .add("gameMode", this.c)
            .add("profile", this.d)
            .add("displayName", this.e == null ? null : eu.a.a(this.e))
            .toString();
      }
   }
}
