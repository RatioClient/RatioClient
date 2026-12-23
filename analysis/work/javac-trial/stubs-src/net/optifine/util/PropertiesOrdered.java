package net.optifine.util;

import java.util.Properties;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Enumeration;

public class PropertiesOrdered extends Properties {
   private final Map<Object, Object> ordered = new LinkedHashMap<>();
   @Override public synchronized Object put(Object key, Object value) {
      this.ordered.put(key, value);
      return super.put(key, value);
   }
   @Override public synchronized Enumeration<Object> keys() {
      return java.util.Collections.enumeration(new java.util.ArrayList<>(this.ordered.keySet()));
   }
}
