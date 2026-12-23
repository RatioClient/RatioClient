package net.hypixel.modapi.error;
import mc.*;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.badlion.a.aBN;

@aBN
public enum BuiltinErrorReason implements ErrorReason {
   DISABLED(1),
   INTERNAL_SERVER_ERROR(2),
   RATE_LIMITED(3),
   INVALID_PACKET_VERSION(4),
   NO_LONGER_SUPPORTED(5);

   private static final Map<Integer, BuiltinErrorReason> BY_ID = Arrays.stream(values())
      .collect(Collectors.toMap(BuiltinErrorReason::getId, Function.identity()));
   private final int id;

   static BuiltinErrorReason getById(int var0) {
      return BY_ID.get(var0);
   }

   private BuiltinErrorReason(int var3) {
      this.id = var3;
   }

   @Override
   public int getId() {
      return this.id;
   }
}
