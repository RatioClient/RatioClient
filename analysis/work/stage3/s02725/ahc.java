package net.badlion.a;
import mc.*;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class ahc {
   private static final String bfd = "timelines.json";
   private final ahb bfe;

   public ahc(ahb var1) {
      this.bfe = var1;
   }

   public String m(Map<String, ahH> var1) {
      StringWriter var2 = new StringWriter();
      JsonWriter var3 = new JsonWriter(var2);
      var3.beginObject();

      for (Entry var5 : var1.entrySet()) {
         ahH var6 = (ahH)var5.getValue();
         var3.name((String)var5.getKey()).beginArray();

         for (ahE var8 : var6.getPaths()) {
            var3.beginObject();
            var3.name("keyframes").beginArray();

            for (ahD var10 : var8.aAX()) {
               var3.beginObject();
               var3.name("time").value(var10.getTime());
               var3.name("properties").beginObject();

               for (ahL var12 : var10.aAV()) {
                  var3.name((var12.aBu() == null ? "" : var12.aBu().getId() + ":") + var12.getId());
                  a(var3, var10, var12);
               }

               var3.endObject();
               var3.endObject();
            }

            var3.endArray();
            LinkedHashMap var14 = new LinkedHashMap();
            var3.name("segments").beginArray();

            for (ahG var17 : var8.aAY()) {
               ahy var19 = var17.aBd();
               if (var19 == null) {
                  var3.nullValue();
               } else {
                  Integer var13 = (Integer)var14.get(var19);
                  if (var13 == null) {
                     var14.put(var19, var13 = var14.size());
                  }

                  var3.value(var13);
               }
            }

            var3.endArray();
            var3.name("interpolators").beginArray();

            for (ahy var18 : var14.keySet()) {
               var3.beginObject();
               var3.name("type");
               this.bfe.a(var3, var18);
               var3.name("properties").beginArray();

               for (ahL var21 : var18.aBn()) {
                  var3.value((var21.aBu() == null ? "" : var21.aBu().getId() + ":") + var21.getId());
               }

               var3.endArray();
               var3.endObject();
            }

            var3.endArray();
            var3.endObject();
         }

         var3.endArray();
      }

      var3.endObject();
      var3.flush();
      return var2.toString();
   }

   private static <T> void a(JsonWriter var0, ahD var1, ahL<T> var2) {
      var2.a(var0, var1.d(var2).get());
   }

   public Map<String, ahH> gk(String var1) {
      JsonReader var2 = new JsonReader(new StringReader(var1));
      LinkedHashMap var3 = new LinkedHashMap();
      var2.beginObject();

      while (var2.hasNext()) {
         ahH var4 = this.bfe.aAw();
         var3.put(var2.nextName(), var4);
         var2.beginArray();

         while (var2.hasNext()) {
            ahE var5 = var4.aBe();
            var2.beginObject();
            ArrayList var6 = new ArrayList();
            ArrayList var7 = new ArrayList();

            while (var2.hasNext()) {
               String var8 = var2.nextName();
               switch (var8) {
                  case "keyframes":
                     var2.beginArray();

                     while (var2.hasNext()) {
                        long var26 = 0L;
                        HashMap var30 = new HashMap();
                        var2.beginObject();

                        while (var2.hasNext()) {
                           String var32 = var2.nextName();
                           switch (var32) {
                              case "time":
                                 var26 = var2.nextLong();
                                 break;
                              case "properties":
                                 var2.beginObject();

                                 while (var2.hasNext()) {
                                    String var15 = var2.nextName();
                                    ahL var16 = var4.gl(var15);
                                    if (var16 == null) {
                                       throw new IOException("Unknown property: " + var15);
                                    }

                                    Object var17 = var16.x(var2);
                                    var30.put(var16, var17);
                                 }

                                 var2.endObject();
                           }
                        }

                        var2.endObject();
                        ahD var33 = var5.A(var26);

                        for (Entry var36 : var30.entrySet()) {
                           var33.b((ahL<Object>)var36.getKey(), var36.getValue());
                        }
                     }

                     var2.endArray();
                     break;
                  case "segments":
                     var2.beginArray();

                     while (var2.hasNext()) {
                        if (var2.peek() == JsonToken.NULL) {
                           var2.nextNull();
                           var6.add(null);
                        } else {
                           var6.add(var2.nextInt());
                        }
                     }

                     var2.endArray();
                     break;
                  case "interpolators":
                     var2.beginArray();

                     while (var2.hasNext()) {
                        var2.beginObject();
                        ahy var25 = null;
                        HashSet var11 = new HashSet();

                        while (var2.hasNext()) {
                           String var12 = var2.nextName();
                           switch (var12) {
                              case "type":
                                 var25 = this.bfe.v(var2);
                                 break;
                              case "properties":
                                 var2.beginArray();

                                 while (var2.hasNext()) {
                                    var11.add(var2.nextString());
                                 }

                                 var2.endArray();
                           }
                        }

                        if (var25 == null) {
                           throw new IOException("Missing interpolator type");
                        }

                        for (String var31 : var11) {
                           ahL var14 = var4.gl(var31);
                           if (var14 == null) {
                              throw new IOException("Timeline does not know property '" + var31 + "'");
                           }

                           var25.f(var14);
                        }

                        var7.add(var25);
                        var2.endObject();
                     }

                     var2.endArray();
                     break;
                  case "jumpframes":
                     var2.beginArray();

                     while (var2.hasNext()) {
                        ahC var24 = ail.C(var2);
                        if (var24 != null) {
                           var4.a(var24);
                        }
                     }

                     var2.endArray();
                     break;
                  case "effectframes":
                     var2.beginArray();

                     while (var2.hasNext()) {
                        agS var10 = aik.B(var2);
                        if (var10 != null) {
                           agV.a(var10, var4);
                        }
                     }

                     var2.endArray();
               }
            }

            Iterator var22 = var6.iterator();

            for (ahG var27 : var5.aAY()) {
               Integer var28 = (Integer)var22.next();
               if (var28 != null) {
                  var27.b((ahy)var7.get(var28));
               }
            }

            var2.endObject();
         }

         var2.endArray();
      }

      var2.endObject();

      for (ahH var19 : var3.values()) {
         for (ahE var21 : var19.getPaths()) {
            var21.aBa();
            ((agC)var19).a(var21);
         }
      }

      return var3;
   }
}
