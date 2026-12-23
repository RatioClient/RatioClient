package net.optifine.entity.model;

public interface IEntityRenderer<T> {
   boolean a();
   void renderTileEntityFast(T entity, double x, double y, double z, float partialTicks, int destroyStage, Object buffer);
   Class getEntityClass();
   void setEntityClass(Class entityClass);
}
