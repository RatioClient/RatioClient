package net.hypixel.data.rank;
import mc.*;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.badlion.a.aBN;

@aBN
public enum MonthlyPackageRank {
   NONE(1),
   SUPERSTAR(2);

   private static final Collection<MonthlyPackageRank> VALUES = Arrays.asList(values());
   private static final Map<Integer, MonthlyPackageRank> BY_ID = VALUES.stream().collect(Collectors.toMap(MonthlyPackageRank::getId, Function.identity()));
   private final int id;

   public static Collection<MonthlyPackageRank> getValues() {
      return VALUES;
   }

   public static Optional<MonthlyPackageRank> getById(int var0) {
      return Optional.ofNullable(BY_ID.get(var0));
   }

   private MonthlyPackageRank(int var3) {
      this.id = var3;
   }

   public int getId() {
      return this.id;
   }
}
