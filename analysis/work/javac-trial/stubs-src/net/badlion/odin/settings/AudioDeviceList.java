package net.badlion.odin.settings;

import java.util.ArrayList;
import java.util.List;

public class AudioDeviceList {
   private final List<AudioDevice> devices = new ArrayList<>();
   public List<AudioDevice> getDevices() { return this.devices; }
   public AudioDevice getDefault() { return null; }

   public static class AudioDevice {
      private final String name;
      public AudioDevice(String name) { this.name = name; }
      public String getName() { return this.name; }
      @Override public String toString() { return this.name; }
   }
}
