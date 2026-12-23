package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;

public class aeE {
   private final int bam;
   private final int ban;
   private final aej bao;
   private final ByteBuffer buffer;

   public aeE(int var1, int var2) {
      this.bam = var1;
      this.ban = var2;
      this.bao = aej.minContaining(var2);
      this.buffer = BufferUtils.createByteBuffer(this.bam * this.bao.getBytes());
   }

   public void put(int var1) {
      this.bao.put(this.buffer, var1);
   }

   public int get(int var1) {
      return this.bao.get(this.buffer, var1 * this.bao.getBytes());
   }

   public ByteBuffer getBuffer() {
      return this.buffer;
   }

   public aej auX() {
      return this.bao;
   }

   public int avI() {
      return this.bam;
   }

   public void flip() {
      ((Buffer)this.buffer).flip();
   }

   public int avJ() {
      return this.ban;
   }
}
