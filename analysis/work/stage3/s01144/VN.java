package net.badlion.a;
import mc.*;

import java.io.DataOutput;
import java.util.Set;

public interface VN {
   int aLo = 1;
   int aLp = 2;
   int aLq = 3;
   int aLr = 4;
   int aLs = 5;
   int aLt = 6;
   int aLu = 7;
   int aLv = 8;
   int aLw = 9;
   int aLx = 10;
   int aLy = 11;
   int aLz = 12;
   int aLA = 99;

   boolean ej(String var1);

   boolean m(String var1, int var2);

   byte getByte(String var1);

   double getDouble(String var1);

   String getString(String var1);

   byte[] getByteArray(String var1);

   short getShort(String var1);

   int ek(String var1);

   long getLong(String var1);

   int[] el(String var1);

   VO n(String var1, int var2);

   VO em(String var1);

   Object get(String var1);

   VN en(String var1);

   void setString(String var1, String var2);

   void setByteArray(String var1, byte[] var2);

   void setShort(String var1, short var2);

   void o(String var1, int var2);

   void b(String var1, int[] var2);

   void a(String var1, VN var2);

   void a(String var1, VO var2);

   void eo(String var1);

   Set<String> ady();

   void a(String var1, DataOutput var2);

   @Override
   String toString();

   VN adz();
}
