package net.optifine;

public class RandomEntity implements IRandomEntity {
   private Object entity;
   private Object locationBase;
   public Object getEntity() { return this.entity; }
   public void setEntity(Object entity) { this.entity = entity; }
   public Object getLocationBase(Object loc) { return this.locationBase; }
   public Object getSprite(Object icon) { return null; }
   @Override public Object getTextureLocation(Object loc, Object rand) { return loc; }
}
