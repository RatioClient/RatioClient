package net.badlion.a;
import mc.*;


import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class aeH {
   private final Connection bap;

   public aeH(Connection var1) {
      this.bap = var1;
   }

   public void avK() throws SQLException {
      int var1 = this.avL();
      if (var1 != 3) {
         this.eS(var1);
      }
   }

   private void eS(int var1) throws SQLException {
      try (Statement var2 = this.bap.createStatement()) {
         this.a(var2);
      }
   }

   private void a(Statement var1) throws SQLException {
      this.b(var1);
      var1.execute("DROP TABLE IF EXISTS lod_data");
      var1.execute("CREATE TABLE lod_data (world_id integer,region_x integer,region_z integer,lod_tier integer,data BLOB)");
      var1.execute("CREATE UNIQUE INDEX idx_world_pos_tier ON lod_data (world_id, region_x, region_z, lod_tier)");
      var1.execute("DROP TABLE IF EXISTS dirty_lod");
      var1.execute("CREATE TABLE dirty_lod (world_id integer,region_x integer,region_z integer,timestamp integer)");
      var1.execute("CREATE UNIQUE INDEX idx_world_pos ON dirty_lod (world_id, region_x, region_z)");
   }

   private void b(Statement var1) throws SQLException {
      var1.execute("DROP TABLE IF EXISTS db_version");
      var1.execute("CREATE TABLE db_version (version integer)");

      try (PreparedStatement var2 = this.bap.prepareStatement("INSERT INTO db_version VALUES (?)")) {
         var2.setInt(1, 3);
         var2.executeUpdate();
      }
   }

   private int avL() throws SQLException {
      if (this.fG("db_version")) {
         int var3;
         try (Statement var1 = this.bap.createStatement()) {
            var3 = var1.executeQuery("SELECT version FROM db_version").getInt("version");
         }

         return var3;
      } else {
         return 0;
      }
   }

   private boolean fG(String var1) throws SQLException {
      boolean var4;
      try (PreparedStatement var2 = this.bap.prepareStatement("SELECT name FROM sqlite_master WHERE type='table' AND name=?")) {
         var2.setString(1, var1);
         var4 = var2.executeQuery().next();
      }

      return var4;
   }
}
