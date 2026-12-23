package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

public class ajf extends ajb {
   private final Map<String, ajg> bja = new HashMap<>();
   private final ajm bjb;

   public ajf() {
      super("route");
      this.bja.put("help", this.bjb = new ajm());
      this.bja.put("save", new ajr());
      this.bja.put("start", new ajw());
      this.bja.put("clone", new ajj());
      this.bja.put("cancel", new aji());
      this.bja.put("reset", new ajq());
      this.bja.put("info", new ajn());
      this.bja.put("show", new ajv());
      this.bja.put("delete", new ajk());
      this.bja.put("select", new aju());
      this.bja.put("deselect", new ajl());
      this.bja.put("section", new ajs());
      this.bja.put("list", new ajo());
      this.bja.put("meta", new ajp());
      this.bja.put("sectionmeta", new ajt());
      this.bja.put("whitelist", new ajx());
      this.bja.put("blacklist", new ajh());
   }

   @Override
   public String abL() {
      return "/" + this.getCommandName() + " [" + String.join("/", this.bja.keySet()) + "]";
   }

   @Override
   public void i(String[] var1) {
      String var2;
      if (var1.length == 0) {
         var2 = "help";
      } else {
         var2 = var1[0].toLowerCase(Locale.ROOT);
      }

      ajg var3 = this.bja.getOrDefault(var2, this.bjb);
      var3.k(var1);
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      String var2;
      if (var1.length > 0) {
         var2 = var1[var1.length - 1].toLowerCase(Locale.ROOT);
      } else {
         var2 = "";
      }

      Stream var3 = Stream.empty();
      if (var1.length == 1) {
         var3 = this.bja.keySet().stream();
      }

      if (var1.length >= 2) {
         String var4 = var1[0].toLowerCase(Locale.ROOT);
         ajg var5 = this.bja.getOrDefault(var4, this.bjb);
         var3 = var5.p(var1);
      }

      return var3.filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(var2)).collect(Collectors.toList());
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return asw.isOnSkyblock() && asw.isInDungeon() && var1.secretRoutesEnabled.isTrue();
   }
}
