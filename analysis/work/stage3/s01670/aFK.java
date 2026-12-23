package net.badlion.a;
import mc.*;

@aBN
public class aFK {
   private static int nextId = 0;
   private Double xCoord;
   private Double yCoord;
   private Double zCoord;
   private Xe sideOfBlock;
   private Integer centerBlockX;
   private Integer centerBlockY;
   private Integer centerBlockZ;
   private Integer sprayId;
   private transient int index;
   private transient long ticksToLive = 200L;
   private transient Xk centerBlockPos;

   public static int bwn() {
      return nextId;
   }

   public static int bwo() {
      return nextId - db.getInstance().eY().bsE().bwz();
   }

   public aFK(double var1, double var3, double var5, Xe var7, int var8, int var9, int var10, int var11) {
      this.xCoord = var1;
      this.yCoord = var3;
      this.zCoord = var5;
      this.sideOfBlock = var7;
      this.centerBlockX = var8;
      this.centerBlockY = var9;
      this.centerBlockZ = var10;
      this.sprayId = var11;
      this.index = -1;
   }

   public void L(Xk var1) {
      this.centerBlockPos = var1;
   }

   public Xk bwp() {
      return this.centerBlockPos;
   }

   public double bwq() {
      return this.xCoord;
   }

   public double bwr() {
      return this.yCoord;
   }

   public double bws() {
      return this.zCoord;
   }

   public Xe bwt() {
      return this.sideOfBlock;
   }

   public int bwu() {
      return this.centerBlockX;
   }

   public int bwv() {
      return this.centerBlockY;
   }

   public int bww() {
      return this.centerBlockZ;
   }

   public int bwx() {
      return this.sprayId;
   }

   public int getIndex() {
      if (this.index == -1) {
         this.index = nextId++;
      }

      return this.index;
   }

   public boolean isComplete() {
      if (this.sideOfBlock == null || this.sprayId == null) {
         return false;
      } else {
         return this.xCoord == null || this.yCoord == null || this.zCoord == null
            ? false
            : this.centerBlockX != null && this.centerBlockY != null && this.centerBlockZ != null;
      }
   }

   public void az(long var1) {
      this.ticksToLive = var1;
   }

   public long bwy() {
      return this.ticksToLive;
   }
}
