package net.badlion.a;
import mc.*;

import java.io.File;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aeI implements aeG {
   private static final Logger LOGGER = LogManager.getLogger(aeI.class);
   private final Connection bap;
   private final Path baq;
   private final Map<aeI.a, aeI.a> bar = new HashMap<>();
   private final ThreadLocal<PreparedStatement> bas;
   private final ThreadLocal<PreparedStatement> bat;
   private final AtomicBoolean aZY = new AtomicBoolean(false);

   public aeI(Path var1) {
      try {
         String var2 = var1.toString();
         if (var2.endsWith("/.")) {
            var2 = var2.substring(0, var2.length() - 2);
         }

         this.bap = DriverManager.getConnection("jdbc:sqlite:" + var2 + File.separator + "blcdh.db");
         this.avM();
         this.bas = ThreadLocal.withInitial(() -> {
            try {
               return this.bap.prepareStatement("SELECT data FROM lod_data WHERE world_id = ? AND region_x = ? AND region_z = ? AND lod_tier = ?");
            } catch (SQLException var2x) {
               throw new RuntimeException(var2x);
            }
         });
         this.bat = ThreadLocal.withInitial(
            () -> {
               try {
                  return this.bap
                     .prepareStatement(
                        "SELECT lod_tier FROM lod_data WHERE world_id = ? AND region_x = ? AND region_z = ? AND lod_tier >= ? ORDER BY lod_tier ASC"
                     );
               } catch (SQLException var2x) {
                  throw new RuntimeException(var2x);
               }
            }
         );
         this.avN();
      } catch (SQLException var3) {
         this.a(var3);
         throw new Exception(var3);
      }

      this.baq = var1;
   }

   private void a(SQLException var1) {
      for (Throwable var3 : var1) {
         LOGGER.throwing(var3);
      }
   }

   private void avM() {
      new aeH(this.bap).avK();
   }

   private synchronized void avN() {
      try (PreparedStatement var1 = this.bap.prepareStatement("SELECT * FROM dirty_lod")) {
         ResultSet var3 = var1.executeQuery();

         while (var3.next()) {
            aeI.a var4 = new aeI.a(var3.getInt("world_id"), var3.getInt("region_x"), var3.getInt("region_z"), var3.getLong("timestamp"), null);
            this.bar.put(var4, var4);
         }
      } catch (SQLException var15) {
         this.a(var15);
      }
   }

   @Override
   public synchronized boolean b(int var1, int var2, int var3, long var4) {
      if (this.avO()) {
         return false;
      } else {
         aeI.a var6 = this.bar.get(new aeI.a(var1, var2, var3, 0L, null));
         return var6 != null && System.currentTimeMillis() - var6.timestamp > var4;
      }
   }

   private boolean a(aeI.a var1) {
      return this.bar.containsKey(var1);
   }

   @Override
   public synchronized void aa(int var1, int var2, int var3) {
      if (!this.avO()) {
         aeI.a var4 = new aeI.a(var1, var2, var3, System.currentTimeMillis(), null);
         if (!this.a(var4)) {
            this.bar.put(var4, var4);

            try (PreparedStatement var5 = this.bap.prepareStatement("INSERT INTO dirty_lod VALUES (?, ?, ?, ?)")) {
               var5.setInt(1, var1);
               var5.setInt(2, var2);
               var5.setInt(3, var3);
               var5.setLong(4, var4.timestamp);
               var5.executeUpdate();
            } catch (SQLException var18) {
               this.a(var18);
            }
         }
      }
   }

   private synchronized void ab(int var1, int var2, int var3) {
      if (!this.avO()) {
         aeI.a var4 = new aeI.a(var1, var2, var3, 0L, null);
         if (this.a(var4)) {
            this.bar.remove(var4);

            try (PreparedStatement var5 = this.bap.prepareStatement("DELETE FROM dirty_lod WHERE world_id = ? AND region_x = ? AND region_z = ?")) {
               var5.setInt(1, var1);
               var5.setInt(2, var2);
               var5.setInt(3, var3);
               var5.executeUpdate();
            } catch (SQLException var18) {
               this.a(var18);
            }
         }
      }
   }

   @Override
   public byte[] s(int var1, int var2, int var3, int var4) {
      if (this.avO()) {
         return null;
      } else {
         try {
            PreparedStatement var5 = this.bas.get();
            var5.setInt(1, var1);
            var5.setInt(2, var2);
            var5.setInt(3, var3);
            var5.setInt(4, var4);
            ResultSet var6 = var5.executeQuery();
            if (var6.next()) {
               return var6.getBytes("data");
            }
         } catch (SQLException var7) {
            this.a(var7);
         }

         return null;
      }
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, byte[] var5) {
      if (!this.avO()) {
         this.ab(var1, var2, var3);

         try (PreparedStatement var6 = this.bap.prepareStatement("INSERT OR REPLACE INTO lod_data VALUES (?, ?, ?, ?, ?)")) {
            var6.setInt(1, var1);
            var6.setInt(2, var2);
            var6.setInt(3, var3);
            var6.setInt(4, var4);
            var6.setBytes(5, var5);
            var6.executeUpdate();
         } catch (SQLException var19) {
            this.a(var19);
         }
      }
   }

   @Override
   public int t(int var1, int var2, int var3, int var4) {
      if (this.avO()) {
         return 0;
      } else {
         try {
            PreparedStatement var5 = this.bat.get();
            var5.setInt(1, var1);
            var5.setInt(2, var2);
            var5.setInt(3, var3);
            var5.setInt(4, var4);
            ResultSet var6 = var5.executeQuery();
            if (var6.next()) {
               return var6.getInt("lod_tier");
            }
         } catch (SQLException var7) {
            this.a(var7);
         }

         return 0;
      }
   }

   @Override
   public boolean b(Path var1) {
      return this.baq.equals(var1);
   }

   private boolean avO() {
      return this.aZY.get();
   }

   @Override
   public void close() {
      this.aZY.set(true);
      this.bap.close();
   }

   private static class a {
      private final int bau;
      private final int x;
      private final int z;
      private final long timestamp;

      private a(int var1, int var2, int var3, long var4) {
         this.bau = var1;
         this.x = var2;
         this.z = var3;
         this.timestamp = var4;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            aeI.a var2 = (aeI.a)var1;
            return this.bau == var2.bau && this.x == var2.x && this.z == var2.z;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.bau, this.x, this.z);
      }
   }
}
