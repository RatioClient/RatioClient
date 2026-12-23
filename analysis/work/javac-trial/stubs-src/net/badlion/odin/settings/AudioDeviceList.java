package net.badlion.odin.settings;

import java.util.ArrayList;
import java.util.List;

public class AudioDeviceList {
   private final List<AudioDevice> devices = new ArrayList<>();
   public List<AudioDevice> getDevices() { return this.devices; }
   public AudioDevice getDefault() { return null; }
}
