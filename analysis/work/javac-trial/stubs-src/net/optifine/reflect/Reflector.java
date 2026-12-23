package net.optifine.reflect;

public class Reflector {
   public static Object getFieldValue(ReflectorField field) { return field.getValue(); }
   public static int getFieldValueInt(ReflectorField field, int def) { return def; }
   public static void setFieldValueInt(ReflectorField field, int value) {}
}
