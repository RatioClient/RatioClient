package net.optifine.config;

public class GlVersion {
   public int major;
   public int minor;
   public int revision;
   public String vendor;
   public GlVersion(int major, int minor) { this(major, minor, 0); }
   public GlVersion(int major, int minor, int revision) {
      this.major = major; this.minor = minor; this.revision = revision;
   }
   public String getVendor() { return this.vendor; }
   public String getVersion() { return this.major + "." + this.minor + "." + this.revision; }
   @Override public String toString() { return getVersion(); }
}
