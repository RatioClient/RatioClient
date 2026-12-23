package net.optifine;

public class RandomTileEntity implements IRandomEntity {
   private Object tileEntity;
   public Object getTileEntity() { return this.tileEntity; }
   public void setTileEntity(Object tileEntity) { this.tileEntity = tileEntity; }
   @Override public Object getTextureLocation(Object loc, Object rand) { return loc; }
}
