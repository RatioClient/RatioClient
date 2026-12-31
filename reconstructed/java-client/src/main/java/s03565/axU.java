package net.badlion.a;
import mc.*;


import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.zip.DataFormatException;

public class axU extends axT {
   private DataInputStream cnp;
   private axW cnq;
   private axX cnr;

   public axU(String var1) {
      super(var1);
   }

   @Override
   public Collection<axS> bmA() throws IOException {
      if (this.data.startsWith("BLCWP:") && this.data.endsWith(";")) {
         byte[] var1 = Base64.getDecoder().decode(this.data.substring(6, this.data.length() - 1));
         this.cnp = new DataInputStream(new ByteArrayInputStream(var1));
         int var2 = this.readUnsignedByte();
         if (var2 > 0) {
            throw new IOException();
         } else {
            this.cnq = new axW(this);

            try {
               this.cnr = new axX(this);
            } catch (DataFormatException var8) {
               throw new IOException();
            }

            ArrayList var3 = new ArrayList();
            long var4 = this.bmE();

            for (long var6 = 0L; var6 < var4; var6++) {
               var3.add(axS.c(this, var2));
            }

            return var3;
         }
      } else {
         throw new IOException();
      }
   }

   public String readString() throws IOException {
      return this.cnr.readString();
   }

   public boolean bmB() throws IOException {
      return this.cnq.read();
   }

   public int bmC() throws IOException {
      boolean var1 = this.bmB();
      if (!var1) {
         return this.readByte();
      } else {
         boolean var2 = this.bmB();
         return !var2 ? this.readShort() : this.readInt();
      }
   }

   private short readShort() throws IOException {
      return this.cnp.readShort();
   }

   public int readInt() throws IOException {
      return this.cnp.readInt();
   }

   public float readFloat() throws IOException {
      return this.cnp.readFloat();
   }

   public float bmD() throws IOException {
      return this.cnp.readShort() / 4.0F;
   }

   public byte readByte() throws IOException {
      return this.cnp.readByte();
   }

   public long bmE() throws IOException {
      boolean var1 = this.bmB();
      if (!var1) {
         return this.readUnsignedByte();
      } else {
         boolean var2 = this.bmB();
         return !var2 ? this.readUnsignedShort() : this.readUnsignedInt();
      }
   }

   private int readUnsignedShort() throws IOException {
      return this.cnp.readShort() - -32768;
   }

   public long readUnsignedInt() throws IOException {
      return this.cnp.readInt() - Integer.MIN_VALUE;
   }

   public int readUnsignedByte() throws IOException {
      return this.cnp.readByte() - -128;
   }

   public aCN bmF() throws IOException {
      aCN var1 = new aCN();
      boolean var2 = this.bmB();
      var1.setEnabled(var2);
      if (!var2) {
         return var1;
      } else {
         aCN.a var3 = aCN.a.values()[(int)this.bmE()];
         var1.d(var3);
         switch (var3) {
            case BREATHING:
               var1.Ay().setRed(this.readByte());
               var1.Ay().setGreen(this.readByte());
               var1.Ay().setBlue(this.readByte());
               var1.dK(this.bmG());
               return var1;
            case RAINBOW:
            case CHROMA:
               var1.Ay().setAlpha(this.readByte());
               var1.dK(this.bmG());
               return var1;
            case STATIC:
               var1.Ay().setRed(this.readByte());
               var1.Ay().setGreen(this.readByte());
               var1.Ay().setBlue(this.readByte());
               var1.Ay().setAlpha(this.readByte());
               return var1;
            case GRADIENT:
               var1.Ay().setRed(this.readByte());
               var1.Ay().setGreen(this.readByte());
               var1.Ay().setBlue(this.readByte());
               var1.Ay().setAlpha(this.readByte());
               var1.dK(this.bmG());
               var1.bqW().setRed(this.readByte());
               var1.bqW().setGreen(this.readByte());
               var1.bqW().setBlue(this.readByte());
               var1.a(aCN.c.values()[(int)this.bmE()]);
               var1.bqY().setValue(this.bmB());
               return var1;
            default:
               throw new IllegalStateException("Missing color mode decoding!");
         }
      }
   }

   public float bmG() throws IOException {
      return this.readUnsignedByte() / 255.0F;
   }

   public byte[] hv(int var1) throws IOException {
      byte[] var2 = new byte[var1];
      this.cnp.read(var2);
      return var2;
   }
}
