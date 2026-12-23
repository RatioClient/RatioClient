package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.db;
import org.lwjgl.opengl.GL15;

public class bK {
   private static final int cIx;
   private final int id;
   private final int type;
   private boolean cIy;
   private boolean cIz;
   private boolean cIA;
   private long cIB;

   protected bK() {
      this.type = cIx;
      this.id = GL15.glGenQueries();
   }

   public void start() {
      GL15.glBeginQuery(this.type, this.id);
      this.cIy = true;
   }

   public void end() {
      GL15.glEndQuery(this.type);
      this.cIB = System.currentTimeMillis();
   }

   public void delete() {
      GL15.glDeleteQueries(this.id);
   }

   private boolean bCI() {
      return GL15.glGetQueryObjecti(this.id, 34919) == 1;
   }

   private int getResult() {
      this.cIz = true;
      return GL15.glGetQueryObjecti(this.id, 34918);
   }

   private void reset() {
      this.cIA = false;
      this.cIz = false;
      this.cIy = false;
   }

   public boolean hD(boolean var1) {
      if (!this.cIz && this.bCI()) {
         this.cIA = this.getResult() == 0;
         return this.cIA;
      } else {
         if (this.cIz) {
            long var2 = System.currentTimeMillis();
            int var4 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getOcclusionCulling().getSpeed();
            if (var1 || var2 - this.cIB > var4) {
               this.reset();
            }
         }

         return this.cIA;
      }
   }

   public boolean bCJ() {
      return this.cIy;
   }

   public static void init() {
   }

   static {
      char var0 = '褔';
      if (db.iW.aeD()) {
         var0 = '谯';
      }

      cIx = var0;
   }
}
