package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;
import java.util.Set;

public class aRr implements aRs {
   public static final aRr dai = new aRr();

   @Override
   public Set<String> getKeys() {
      return Collections.emptySet();
   }

   @Override
   public aRs nr(String var1) {
      return this;
   }

   @Override
   public <T> List<T> ns(String var1) {
      return Collections.emptyList();
   }

   @Override
   public List<aRs> nt(String var1) {
      return Collections.emptyList();
   }

   @Override
   public String getString(String var1, String var2) {
      return var2;
   }

   @Override
   public Integer a(String var1, Integer var2) {
      return var2;
   }

   @Override
   public Long getLong(String var1, Long var2) {
      return var2;
   }

   @Override
   public Double a(String var1, Double var2) {
      return var2;
   }

   @Override
   public Boolean c(String var1, Boolean var2) {
      return var2;
   }

   @Override
   public byte[] getByteArray(String var1) {
      return null;
   }

   @Override
   public boolean ej(String var1) {
      return false;
   }

   @Override
   public byte b(String var1, byte var2) {
      return var2;
   }
}
