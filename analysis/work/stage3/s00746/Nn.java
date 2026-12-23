package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Calendar;
import java.util.TimeZone;

@aBN
public class Nn {
   private static final TimeZone UTC = TimeZone.getTimeZone("UTC");
   private final No type;
   private final JsonObject data;
   private final long timeStampMillis;

   public Nn(No var1, JsonObject var2) {
      this.type = var1;
      this.data = var2;
      this.timeStampMillis = Calendar.getInstance(UTC).getTime().getTime();
   }
}
