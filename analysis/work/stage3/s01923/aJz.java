package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;

public interface aJz extends aJy {
   Class<? extends aJA> bDv();

   ByteOrder order();

   long bDn();

   long iF(int var1);

   int bDo();

   int limit();

   int position();

   int capacity();

   int remaining();

   boolean hasRemaining();

   aJz bDp();

   aJz iG(int var1);

   aJz iH(int var1);

   aJz iI(int var1);

   aJz bDq();

   aJz bDr();

   aJz bDs();

   aJz bDt();

   aJz bDw();

   aJz cf(int var1, int var2);

   aJz bDx();

   aJz bDy();

   byte get();

   aJz l(byte var1);

   char getChar();

   aJz m(char var1);

   short getShort();

   aJz d(short var1);

   int getInt();

   aJz iK(int var1);

   float getFloat();

   aJz ef(float var1);

   double getDouble();

   aJz az(double var1);

   long getLong();

   aJz aQ(long var1);

   byte get(int var1);

   aJz a(int var1, byte var2);

   char getChar(int var1);

   aJz a(int var1, char var2);

   short getShort(int var1);

   aJz b(int var1, short var2);

   int getInt(int var1);

   aJz cg(int var1, int var2);

   float getFloat(int var1);

   aJz p(int var1, float var2);

   double getDouble(int var1);

   aJz a(int var1, double var2);

   long getLong(int var1);

   aJz k(byte[] var1);

   aJz l(byte[] var1);

   aJz a(int var1, long var2);

   aJz i(ByteBuffer var1);

   aJz a(aJz var1);

   aJz a(int var1, ByteBuffer var2, int var3, int var4);

   aJz a(int var1, aJz var2, int var3, int var4);

   ByteBuffer bDz();

   ByteBuffer bDA();

   ShortBuffer asShortBuffer();

   IntBuffer asIntBuffer();

   FloatBuffer asFloatBuffer();

   DoubleBuffer asDoubleBuffer();

   LongBuffer asLongBuffer();
}
