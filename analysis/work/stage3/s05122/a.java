package net.badlion.clientcommon.manager.buffer;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class a {
   private static final Logger LOGGER = LogManager.getLogger(a.class);
   public final Map<Integer, h> asI = new HashMap<>();
   public int id = 0;
   public int asJ;
   public d asK = new d();

   public void b(int var1, ByteBuffer var2) {
      h var3 = this.asI.get(var1);
      if (var3 != null) {
         int var4 = var2.limit();
         int var5 = Integer.compare(var4, var3.length);
         this.asK.ao(var3.start, var4);
         if (var5 < 1) {
            this.a(var2, var3.start);
            if (var5 != 0) {
               int var6 = var3.start + var3.length;
               this.r(var6, this.asJ, var3.start + var4);
            }
         } else {
            int var10 = var3.start + var3.length;
            this.r(var10, this.asJ, var3.start + var4);
            this.a(var2, var3.start);
         }

         ((Buffer)var2).flip();
         this.asJ = this.asJ - var3.length;
         this.asJ += var4;
         int var11 = var4 - var3.length;
         var3.length = var4;

         for (Entry var8 : this.asI.entrySet()) {
            h var9 = (h)var8.getValue();
            if (var9.index > var3.index) {
               var9.start += var11;
            }
         }
      }
   }

   public final e b(ByteBuffer var1) {
      if (var1.remaining() == 0) {
         LOGGER.error(new Throwable("Uploading zero data to abstractBufferManager"));
      }

      int var2 = var1.limit();
      this.asK.ao(this.asJ, var2);
      this.a(var1, this.asJ);
      ((Buffer)var1).flip();
      h var3 = new h(this.asJ, var2, this.asI.size());
      this.asJ += var2;
      int var4 = this.id++;
      this.asI.put(var4, var3);
      return new e(var4, var3);
   }

   public final boolean bD(int var1) {
      h var2 = this.asI.remove(var1);
      if (var2 == null) {
         return false;
      } else {
         int var3 = var2.start + var2.length;
         this.r(var3, this.asJ, var2.start);
         this.asJ = this.asJ - var2.length;

         for (Entry var5 : this.asI.entrySet()) {
            h var6 = (h)var5.getValue();
            if (var6.index > var2.index) {
               var6.start = var6.start - var2.length;
               var6.index--;
            }
         }

         return true;
      }
   }

   public void reset() {
      this.id = 0;
      this.asJ = 0;
      this.asK.reset();
      this.asI.clear();
   }

   public d Ms() {
      return this.asK;
   }

   public abstract void a(ByteBuffer var1, int var2);

   public abstract void r(int var1, int var2, int var3);

   public Map<Integer, h> Mt() {
      return this.asI;
   }
}
