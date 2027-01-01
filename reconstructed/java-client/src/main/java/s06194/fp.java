package mc;
import java.util.List;
import java.util.UUID;

public class fp implements ff<fj> {
   private int a;
   private UUID b;
   private int c;
   private int d;
   private int e;
   private byte f;
   private byte g;
   private int h;
   private pz i;
   private List<pz.a> j;

   public fp() {
   }

   public fp(wn var1) {
      this.a = var1.F();
      this.b = var1.cd().getId();
      this.c = ns.c(var1.s * 32.0);
      this.d = ns.c(var1.t * 32.0);
      this.e = ns.c(var1.u * 32.0);
      this.f = (byte)(var1.y * 256.0F / 360.0F);
      this.g = (byte)(var1.z * 256.0F / 360.0F);
      zx var2 = var1.bi.h();
      this.h = var2 == null ? 0 : zw.b(var2.b());
      this.i = var1.H();
      this.j = this.i.c();
   }

   public void a(em var1) throws java.io.IOException {
      this.a = var1.e();
      this.b = var1.g();
      this.c = var1.readInt();
      this.d = var1.readInt();
      this.e = var1.readInt();
      this.f = var1.readByte();
      this.g = var1.readByte();
      this.h = var1.readShort();
      this.j = pz.b(var1);
   }

   public void b(em var1) {
      var1.b(this.a);
      var1.a(this.b);
      var1.writeInt(this.c);
      var1.writeInt(this.d);
      var1.writeInt(this.e);
      var1.writeByte(this.f);
      var1.writeByte(this.g);
      var1.writeShort(this.h);
      pz.a(this.j, var1);
   }

   public void a(fj var1) {
      var1.a(this);
   }

   public List<pz.a> a() {
      if (this.j == null && this.i != null) {
         this.j = this.i.c();
      }

      return this.j;
   }

   public int b() {
      return this.a;
   }

   public UUID c() {
      return this.b;
   }

   public int d() {
      return this.c;
   }

   public int e() {
      return this.d;
   }

   public int f() {
      return this.e;
   }

   public byte g() {
      return this.f;
   }

   public byte h() {
      return this.g;
   }

   public int i() {
      return this.h;
   }
}
