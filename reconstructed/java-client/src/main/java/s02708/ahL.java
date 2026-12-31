package net.badlion.a;
import mc.*;


import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.Collection;

public interface ahL<T> {
   String getLocalizedName();

   ahM aBu();

   String getId();

   T getNewValue();

   Collection<ahN<T>> aAx();

   void b(T var1, Object var2);

   void a(JsonWriter var1, T var2) throws IOException;

   T x(JsonReader var1) throws IOException;
}
