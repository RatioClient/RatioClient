package net.badlion.a;
import mc.*;


import java.io.DataInputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class anC implements anA<anC> {
   private final int x;
   private final int y;
   private final int z;
   private final List<anC> bBs = new ArrayList<>();

   public anC(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   @Override
   public int getX() {
      return this.x;
   }

   @Override
   public int getY() {
      return this.y;
   }

   @Override
   public int getZ() {
      return this.z;
   }

   @Override
   public Stream<anC> aPY() {
      return this.bBs.stream();
   }

   // Renamed from 'a': the obfuscated bytecode inherits anA.a(Point):double
   // (same erasure after <anC> substitution) and declares its own void a(anC) —
   // same-name/different-return is legal in bytecode but not in javac source.
   // Callers synced: anD.ib; truth anz.a(anG,int,int,int,anC,anC) references
   // it too, but that method is not staged yet.
   public void b(anC var1) {
      this.bBs.add(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         anC var2 = (anC)var1;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.x, this.y, this.z);
   }

   public void a(DataOutputStream var1) throws IOException {
      var1.writeInt(this.x);
      var1.writeInt(this.y);
      var1.writeInt(this.z);
   }

   public static anC f(DataInputStream var0) throws IOException {
      return new anC(var0.readInt(), var0.readInt(), var0.readInt());
   }
}
