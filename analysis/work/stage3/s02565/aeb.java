package net.badlion.a;
import mc.*;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.function.Consumer;

public class aeb {
   private final short y;
   private final int width;
   private final int aYa;
   private final aem aYb = new aem(0);
   private final aef aYc = new aef();
   private final aem aYd;
   private int aYe;

   public aeb(int var1, short var2) {
      this.y = var2;
      this.width = 64 / var1;
      this.aYa = 31 - Integer.numberOfLeadingZeros(this.width);
      int var3 = this.width * this.width;
      this.aYd = new aem(var3).auY();
   }

   private int a(byte var1, byte var2) {
      return (var1 & this.width - 1) + (var2 << this.aYa);
   }

   public void a(byte var1, byte var2, byte var3, int var4) {
      int var5 = this.a(var1, var2);
      int var6 = this.a(var3, var4);
      this.aYd.put(var5, var6);
   }

   public boolean b(byte var1, byte var2) {
      return this.aYd.get(this.a(var1, var2)) != 0;
   }

   public void c(Consumer<adZ.a> var1) {
      adZ.a var2 = new adZ.a();
      var2.y = this.y;

      for (byte var3 = 0; var3 < this.width; var3++) {
         for (byte var4 = 0; var4 < this.width; var4++) {
            int var5 = this.aYd.get(this.a(var4, var3));
            if (var5 != 0) {
               var2.aXV = var4;
               var2.aXW = var3;
               var2.colorIndex = this.aYb.get(var5 - 1);
               var2.aXX = this.aYc.get(var5 - 1);
               var1.accept(var2);
            }
         }
      }
   }

   private int a(byte var1, int var2) {
      for (int var3 = 0; var3 < this.aYe; var3++) {
         if (this.aYc.get(var3) == var1 && this.aYb.get(var3) == var2) {
            return var3 + 1;
         }
      }

      this.aYc.c(var1);
      this.aYb.push(var2);
      return ++this.aYe;
   }

   public void a(DataOutputStream var1) {
      var1.writeShort(this.y);
      var1.writeInt(this.aYe);
      aej var2 = this.aYb.auX();
      var2.write(var1);

      for (int var3 = 0; var3 < this.aYe; var3++) {
         var1.writeByte(this.aYc.get(var3));
         var2.writeTo(this.aYb.eA(var3), var1);
      }

      aej var8 = this.aYd.auX();
      var8.write(var1);
      int var4 = this.width * this.width;

      for (int var5 = 0; var5 < var4; var5++) {
         int var6 = this.aYd.get(var5);
         var8.writeToUnsigned(var6, var1);
         if (var6 == 0) {
            int var7;
            for (var7 = 1; var5 + 1 < var4 && this.aYd.get(var5 + 1) == 0 && var7 < 126; var7++) {
               var5++;
            }

            var1.writeByte(var7);
         }
      }
   }

   public static aeb a(DataInputStream var0, int var1) {
      short var2 = var0.readShort();
      aeb var3 = new aeb(var1, var2);
      var3.aYe = var0.readInt();
      aej var4 = aej.read(var0);
      var3.aYb.a(var4, var3.aYe);

      for (int var5 = 0; var5 < var3.aYe; var5++) {
         var3.aYc.put(var5, var0.readByte());
         var3.aYb.bi(var5, var4.readFrom(var0));
      }

      aej var11 = aej.read(var0);
      int var6 = var3.width * var3.width;
      var3.aYd.a(var11, var6);
      byte var7 = 0;

      while (var7 < var6) {
         int var8 = var11.readFromUnsigned(var0);
         byte var9 = 1;
         if (var8 == 0) {
            var9 = var0.readByte();
         }

         for (int var10 = 0; var10 < var9; var10++) {
            var3.aYd.put(var7 + var10, var8);
         }

         var7 += var9;
      }

      return var3;
   }
}
