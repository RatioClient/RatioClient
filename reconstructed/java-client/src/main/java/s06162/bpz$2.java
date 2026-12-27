package mc;
import mc.bph.a;

class bpz$2 implements bqb<bpw> {
   private final bpz this$0;
   private final String val$s1;
   private final a val$soundentry;
   final jy a;

   bpz$2(bpz var1, String var2, a var3) {
      this.this$0 = var1;
      this.val$s1 = var2;
      this.val$soundentry = var3;
      this.a = new jy(this.val$s1, this.val$soundentry.a());
   }

   public int a() {
      bpy var1 = (bpy)this.this$0.e.a(this.a);
      return var1 == null ? 0 : var1.a();
   }

   public bpw g() {
      return this.b();
   }

   public bpw b() {
      bpy var1 = (bpy)this.this$0.e.a(this.a);
      return var1 == null ? bpz.a : var1.b();
   }
}
