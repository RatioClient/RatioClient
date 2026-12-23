package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aha {
   private static final Logger LOGGER = LogManager.getLogger(aha.class);
   private final agW MX;
   private boolean beP;
   private boolean beQ = false;
   private final Set<String> beR = new HashSet<>();
   private aio beS = null;
   private BufferedImage beT = null;
   private Map<Integer, String> beU = null;
   private final Map<String, byte[]> beV = new ConcurrentHashMap<>();
   private List<agO> beW = null;
   private Map<String, ahH> beX = null;
   private List<ahH> beY = null;
   private Set<UUID> beZ = null;
   private aif bfa = null;
   private FileSystem bfb;
   private OutputStream bfc;

   public aha(agW var1, File var2, boolean var3) {
      this.MX = var1;
      this.beP = var3;
      this.bfb = FileSystems.newFileSystem(URI.create("jar:" + var2.toURI()), Collections.singletonMap("create", "true"));
   }

   public void a(ain var1) {
      try {
         net.badlion.a.aip.a(this.bfc, (int)var1.getTime());
         net.badlion.a.aip.a(this.bfc, var1.getPacketData().length);
         this.write(var1.getPacketData());
      } catch (IOException var3) {
         LOGGER.error("Failed to write packet data {}", var1, var3);
      }
   }

   public void c(aio var1) {
      if (this.beQ) {
         this.beS = var1;
      } else {
         this.MX.a(var1);
         this.beS = null;

         try {
            this.gj("metaData.json");
            String var2 = db.iR.toJson(var1);
            this.write(var2.getBytes());
            this.beR.add("metaData.json");
         } catch (IOException var3) {
         }
      }
   }

   public void j(BufferedImage var1) {
      if (this.beQ) {
         this.beT = var1;
      } else {
         this.beT = null;

         try {
            this.gj("thumb.jpg");
            ImageIO.write(var1, "jpg", this.bfc);
            this.beR.add("thumb.jpg");
         } catch (IOException var3) {
            LOGGER.error("Error saving Replay thumbnail");
            LOGGER.catching(var3);
         }
      }
   }

   public void k(Map<Integer, String> var1) {
      if (this.beQ) {
         this.beU = var1;
      } else {
         this.beU = null;

         try {
            this.gj("resourcepack/index.json");
            this.write(db.iR.toJson(var1).getBytes());
            this.beR.add("resourcepack/index.json");
         } catch (IOException var3) {
         }
      }
   }

   public void c(String var1, byte[] var2) {
      if (this.beQ) {
         this.beV.put(var1, var2);
      } else {
         this.beV.remove(var1);

         try {
            String var3 = String.format(Locale.ROOT, "resourcepack/%s.zip", var1);
            this.gj(var3);
            this.write(var2);
            this.beR.add(var3);
         } catch (IOException var4) {
         }
      }
   }

   public void O(List<agO> var1) {
      if (this.beQ) {
         this.beW = var1;
      } else {
         this.MX.q(var1);
         this.beW = null;

         try {
            this.gj("markers.json");
            this.write(agP.N(var1).getBytes());
            this.beR.add("markers.json");
         } catch (IOException var3) {
         }
      }
   }

   public void l(Map<String, ahH> var1) {
      if (this.beQ) {
         this.beX = var1;
      } else {
         this.MX.j(var1);
         this.beX = null;

         try {
            this.gj("timelines.json");
            agD var2 = new agD();
            net.badlion.a.ahc var3 = new net.badlion.a.ahc(var2);
            this.write(var3.m(var1).getBytes());
            this.beR.add("timelines.json");
         } catch (IOException var4) {
         }
      }
   }

   public void e(Set<UUID> var1) {
      if (!this.beQ && !this.beP) {
         this.beZ = null;

         try {
            this.gj("visibility.json");
            JsonArray var2 = new JsonArray();

            for (UUID var4 : var1) {
               var2.add(new JsonPrimitive(var4.toString()));
            }

            JsonObject var6 = new JsonObject();
            var6.add("hidden", var2);
            this.write(db.iR.toJson(var6).getBytes());
            this.beR.add("visibility.json");
         } catch (IOException var5) {
         }
      } else {
         this.beZ = var1;
      }
   }

   public void b(aif var1) {
      if (this.beQ) {
         this.bfa = var1;
      } else {
         this.MX.a(var1);
         this.bfa = null;

         try {
            var1.p(this.MX.azj());
            this.gj("badlion.json");
            this.write(db.iR.toJson(var1).getBytes(StandardCharsets.UTF_8));
            this.beR.add("badlion.json");
         } catch (IOException var3) {
            LOGGER.catching(var3);
         }
      }
   }

   public void eU(boolean var1) {
      this.beQ = var1;
      if (var1) {
         this.gj("recording.tmcpr");
         this.beR.add("recording.tmcpr");
      } else {
         if (this.beS != null) {
            this.c(this.beS);
         }

         if (this.beT != null) {
            this.j(this.beT);
         }

         if (this.beU != null) {
            this.k(this.beU);
         }

         if (!this.beV.isEmpty()) {
            for (Entry var3 : this.beV.entrySet()) {
               this.c((String)var3.getKey(), (byte[])var3.getValue());
            }
         }

         if (this.beW != null) {
            this.O(this.beW);
         }

         if (this.beX != null) {
            this.l(this.beX);
         }

         if (this.beZ != null) {
            this.e(this.beZ);
         }

         if (this.bfa != null) {
            this.b(this.bfa);
         }
      }
   }

   public aha.a aAS() {
      if (this.beP) {
         this.beP = false;
         if (this.beZ != null) {
            this.e(this.beZ);
         }

         this.beP = true;
         return this.beR.isEmpty() ? aha.a.DELETE : aha.a.MOVE;
      } else {
         return aha.a.NOTHING;
      }
   }

   public void gj(String var1) {
      try {
         if (this.bfc != null) {
            this.bfc.close();
            this.bfc = null;
         }

         Path var2 = this.bfb.getPath(var1);
         Path var3 = var2.getParent();
         if (var3 != null) {
            Files.createDirectories(var3);
         }

         this.bfc = Files.newOutputStream(var2);
      } catch (Throwable var4) {
         LOGGER.error("Failed to create new entry", var4);
      }
   }

   public void write(byte[] var1) {
      this.bfc.write(var1);
   }

   public void close() {
      if (this.bfc != null) {
         this.bfc.close();
         this.bfc = null;
      }

      this.bfb.close();
   }

   public boolean isRecording() {
      return this.beQ;
   }

   public static enum a {
      DELETE,
      MOVE,
      NOTHING;
   }
}
