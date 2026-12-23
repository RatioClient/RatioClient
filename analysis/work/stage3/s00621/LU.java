package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.util.List;
import org.joml.Vector3i;

public interface LU {
   void a(Vector3i var1, Vector3i var2);

   void MT();

   void a(ByteBuffer var1, Vector3i var2, int var3, int[] var4);

   void a(Vector3i var1, int var2);

   void a(List<Vector3i> var1, int var2, double var3, double var5, double var7);
}
