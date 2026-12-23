package net.badlion.odin.settings;

public class AudioDevice {
   private final String name;
   public AudioDevice(String name) { this.name = name; }
   public String getName() { return this.name; }
   @Override public String toString() { return this.name; }
}
