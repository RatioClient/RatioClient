package mc;
// Ported from mc-src-sanitized/iu.java (client-server status/resource-pack
// response packet, ff<ic>). This class was missing from the staged tree while
// bcy/bcy$1..3 kept 8 references; jar bytecode verified: ctor truncates the
// message to 40 chars (no Badlion specialization), enums a..d.

public class iu implements ff<ic> {
   private String a;
   private iu.a b;

   public iu() {
   }

   public iu(String var1, iu.a var2) {
      if (var1.length() > 40) {
         var1 = var1.substring(0, 40);
      }

      this.a = var1;
      this.b = var2;
   }

   public void a(em var1) {
      this.a = var1.c(40);
      this.b = var1.a(iu.a.class);
   }

   public void b(em var1) {
      var1.a(this.a);
      var1.a(this.b);
   }

   public void a(ic var1) {
      var1.a(this);
   }

   public static enum a {
      a,
      b,
      c,
      d;
   }
}
