package net.optifine.reflect;

public class ReflectorField {
   private Object value;
   public ReflectorField(ReflectorClass cls, String fieldName) {}
   public Object getValue() { return value; }
   public void setValue(Object v) { this.value = v; }
}
