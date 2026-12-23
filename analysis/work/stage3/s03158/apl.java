package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;

public class apl {
   private final Map<String, String> values = new HashMap<>();
   private final Map<String, String> bFq = new HashMap<>();
   private final List<String> dH = new ArrayList<>();
   private final List<String> bFr = new ArrayList<>();
   private String name = "";
   private String value = "";
   private String bFs;

   public void iE(String var1) {
      if (this.bFs == null) {
         this.bFs = var1;
         this.aSJ();
      } else {
         this.bFs = this.bFs + " " + var1;
         this.aSJ();
      }
   }

   private void aSJ() {
      String[] var1 = this.bFs.split(":", 2);
      if (var1.length == 2) {
         this.name = var1[0].trim();
         this.value = var1[1].trim();
      }
   }

   public void M(String var1, String var2) {
      this.dH.add(var1);
      this.bFr.add(var2);
      if (var1.contains(":")) {
         String[] var3 = var1.split(":");
         this.values.put(var3[0].trim(), var3[1].trim());
         this.bFq.put(var3[0].trim(), var2);
      }
   }

   public String getName() {
      return this.name;
   }

   public String getValue() {
      return this.value;
   }

   public Optional<String> iF(String var1) {
      return Optional.ofNullable(this.values.get(var1));
   }

   public Optional<String> iG(String var1) {
      return Optional.ofNullable(this.bFq.get(var1));
   }

   public Set<Entry<String, String>> entrySet() {
      return this.values.entrySet();
   }

   public Set<String> keySet() {
      return this.values.keySet();
   }

   public List<String> aSK() {
      return this.dH;
   }

   public List<String> aSL() {
      return this.bFr;
   }
}
