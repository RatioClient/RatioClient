package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public enum aCb {
   ENGLISH("English", "LC:ENGLISH", "united-states.png"),
   GERMAN("Deutsch", "LC:GERMAN", "germany.png", "de_DE"),
   SPANISH("Español", "LC:SPANISH", "spain.png", "es_AR", "es_ES", "es_MX", "es_UY", "es_VE"),
   FRENCH("Français", "LC:FRENCH", "france.png", "fr_CA", "fr_FR"),
   ITALIAN("Italiano", "LC:ITALIAN", "italy.png", "it_IT"),
   PORTUGUESE("Português", "LC:PORTUGUESE", "portugal.png", "pt_BR", "pt_PT"),
   TURKISH("Türkçe", "LC:TURKISH", "turkey.png", "tr_TR"),
   RUSSIAN("Русский язык", "LC:RUSSIAN", "russia.png", "ru_RU");

   private final String name;
   private final String channel;
   private final String icon;
   private final Set<String> locales;

   private aCb(String var3, String var4, String var5, String... var6) {
      this.name = var3;
      this.channel = var4;
      this.icon = var5;
      this.locales = new HashSet<>(Arrays.asList(var6));
   }

   public String getName() {
      return this.name;
   }

   public String getChannel() {
      return this.channel;
   }

   public String getIcon() {
      return this.icon;
   }

   public Set<String> getLocales() {
      return this.locales;
   }
}
