package net.badlion.a;
import mc.*;


import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import java.util.Base64;
import java.util.Collection;

public class ayo extends net.badlion.a.ayn {
   public static final int cnA = 0;
   private final ByteArrayOutputStream cnB = new ByteArrayOutputStream();
   private final DataOutputStream cnC = new DataOutputStream(this.cnB);
   private final net.badlion.a.ayr cnD = new net.badlion.a.ayr();
   private final ayq cnE = new ayq();

   public ayo(Collection<axS> var1) {
      super(var1);
   }

   @Override
   public String bmM() throws IOException {
      net.badlion.a.ays.push("Encoding");
      net.badlion.a.ays.comment("Data version");
      net.badlion.a.ays.log("Byte(0)");
      net.badlion.a.ays.hx(8);
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      DataOutputStream var2 = new DataOutputStream(var1);
      var2.writeByte(-128);
      net.badlion.a.ays.push("Groups");
      net.badlion.a.ays.comment("Group Count");
      this.ar(this.cnz.size());

      for (axS var4 : this.cnz) {
         var4.a(this);
      }

      net.badlion.a.ays.pop();
      ByteArrayOutputStream var5 = new ByteArrayOutputStream();
      DataOutputStream var6 = new DataOutputStream(var5);
      this.cnD.a(var6, this.cnE);
      this.cnE.b(var2);
      var2.write(var5.toByteArray());
      var2.write(this.cnB.toByteArray());
      net.badlion.a.ays.pop();
      return this.f(var1.toByteArray());
   }

   private String f(byte[] var1) {
      return "BLCWP:" + Base64.getEncoder().encodeToString(var1) + ";";
   }

   public void writeString(String var1) throws IOException {
      net.badlion.a.ays.push("String(\"" + var1 + "\")");
      this.cnD.a(var1, this);
      net.badlion.a.ays.pop();
   }

   public void gL(boolean var1) {
      this.cnE.gM(var1);
   }

   public void hw(int var1) throws IOException {
      net.badlion.a.ays.push("IntMaybeByte(" + var1 + ")");
      net.badlion.a.ays.comment("whether value is bigger than a byte");
      if (var1 <= 127 && var1 >= -128) {
         this.gL(false);
         this.writeByte(var1);
      } else {
         this.gL(true);
         net.badlion.a.ays.comment("whether value is an int");
         if (var1 <= 32767 && var1 >= -32768) {
            this.gL(false);
            this.writeShort(var1);
         } else {
            this.gL(true);
            this.writeInt(var1);
         }
      }

      net.badlion.a.ays.pop();
   }

   private void writeShort(int var1) throws IOException {
      net.badlion.a.ays.log("Short(" + var1 + ")");
      net.badlion.a.ays.hx(16);
      this.cnC.writeShort(var1);
   }

   public void writeInt(int var1) throws IOException {
      net.badlion.a.ays.log("Int(" + var1 + ")");
      net.badlion.a.ays.hx(32);
      this.cnC.writeInt(var1);
   }

   public void writeFloat(float var1) throws IOException {
      net.badlion.a.ays.log("Float(" + var1 + ")");
      net.badlion.a.ays.hx(32);
      this.cnC.writeFloat(var1);
   }

   public void dE(float var1) throws IOException {
      short var2 = (short)Math.round(var1 * 4.0F);
      net.badlion.a.ays.log("FixedNumber(" + var2 / 4.0 + ")");
      net.badlion.a.ays.hx(16);
      this.cnC.writeShort(var2);
   }

   public void writeByte(int var1) throws IOException {
      net.badlion.a.ays.log("Byte(" + var1 + ")");
      net.badlion.a.ays.hx(8);
      this.cnC.writeByte(var1);
   }

   public void ar(long var1) throws IOException {
      net.badlion.a.ays.push("UnsignedIntMaybeByte(" + var1 + ")");
      net.badlion.a.ays.comment("whether value is bigger than a byte");
      if (var1 > 255L) {
         this.gL(true);
         net.badlion.a.ays.comment("whether value is an int");
         if (var1 > 65535L) {
            this.gL(true);
            this.writeUnsignedInt(var1);
         } else {
            this.gL(false);
            this.writeUnsignedShort((int)var1);
         }
      } else {
         this.gL(false);
         this.writeUnsignedByte((int)var1);
      }

      net.badlion.a.ays.pop();
   }

   private void writeUnsignedShort(int var1) throws IOException {
      net.badlion.a.ays.log("UnsignedShort(" + var1 + ")");
      int var2 = var1 + -32768;
      net.badlion.a.ays.hx(32);
      this.cnC.writeShort(var2);
   }

   public void writeUnsignedInt(long var1) throws IOException {
      net.badlion.a.ays.log("UnsignedInt(" + var1 + ")");
      int var3 = (int)(var1 + -2147483648L);
      net.badlion.a.ays.hx(32);
      this.cnC.writeInt(var3);
   }

   public void writeUnsignedByte(int var1) throws IOException {
      net.badlion.a.ays.log("UnsignedByte(" + var1 + ")");
      int var2 = var1 + -128;
      net.badlion.a.ays.hx(8);
      this.cnC.writeByte(var2);
   }

   public void J(aCN var1) throws IOException {
      net.badlion.a.ays.push("Color");
      this.gL(var1.isEnabled());
      if (!var1.isEnabled()) {
         net.badlion.a.ays.pop();
      } else {
         net.badlion.a.ays.push("Enum(DynamicColorMode." + var1.bqU().name() + ")");
         this.ar(var1.bqU().ordinal());
         net.badlion.a.ays.pop();
         switch (var1.bqU()) {
            case BREATHING:
               this.writeByte(var1.Ay().getRedByte());
               this.writeByte(var1.Ay().getGreenByte());
               this.writeByte(var1.Ay().getBlueByte());
               this.dF(var1.brd());
               net.badlion.a.ays.pop();
               return;
            case RAINBOW:
            case CHROMA:
               this.writeByte(var1.Ay().getAlphaByte());
               this.dF(var1.brd());
               net.badlion.a.ays.pop();
               return;
            case STATIC:
               this.writeByte(var1.Ay().getRedByte());
               this.writeByte(var1.Ay().getGreenByte());
               this.writeByte(var1.Ay().getBlueByte());
               this.writeByte(var1.Ay().getAlphaByte());
               net.badlion.a.ays.pop();
               return;
            case GRADIENT:
               this.writeByte(var1.Ay().getRedByte());
               this.writeByte(var1.Ay().getGreenByte());
               this.writeByte(var1.Ay().getBlueByte());
               this.writeByte(var1.Ay().getAlphaByte());
               this.dF(var1.brd());
               this.writeByte(var1.bqW().getRedByte());
               this.writeByte(var1.bqW().getGreenByte());
               this.writeByte(var1.bqW().getBlueByte());
               this.ar(var1.bqX().ordinal());
               this.gL(var1.bqY().isTrue());
               net.badlion.a.ays.pop();
               return;
            default:
               net.badlion.a.ays.pop();
               throw new IllegalStateException("Missing color mode encoding!");
         }
      }
   }

   public void dF(float var1) throws IOException {
      net.badlion.a.ays.push("TinyFraction(" + var1 + ")");
      int var2 = (int)(var1 * 255.0F);
      this.writeUnsignedByte(var2);
      net.badlion.a.ays.pop();
   }
}
