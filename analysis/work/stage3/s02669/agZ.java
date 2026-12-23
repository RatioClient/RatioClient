package net.badlion.a;
import mc.*;

import com.google.common.base.Charsets;
import com.google.common.io.ByteStreams;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class agZ {
   private static final Logger LOGGER = LogManager.getLogger(agZ.class);
   private final ZipFile beM;
   private BufferedInputStream beN;
   private boolean beO = false;

   public agZ(File var1) {
      this.beM = new ZipFile(var1, StandardCharsets.UTF_8);
      this.beN = new BufferedInputStream(this.beM.getInputStream(this.gg("recording.tmcpr")));
   }

   public ZipEntry gg(String var1) {
      return this.beM.getEntry(var1);
   }

   public BufferedInputStream gh(String var1) {
      ZipEntry var2 = this.gg(var1);
      return var2 == null ? null : new BufferedInputStream(this.beM.getInputStream(var2));
   }

   public ain aAI() {
      if (this.beO) {
         return null;
      } else {
         ain var1 = null;

         while (var1 == null) {
            try {
               int var2 = net.badlion.a.aip.readInt(this.beN);
               int var3 = net.badlion.a.aip.readInt(this.beN);
               if (var2 == -1 || var3 == -1) {
                  this.beO = true;
                  break;
               }

               byte[] var4 = new byte[var3];
               int var5 = this.beN.read(var4);
               if (var5 == -1) {
                  this.beO = true;
                  break;
               }

               var1 = new ain(var2, var4);
            } catch (IOException var6) {
               LOGGER.warn("Failed to read packet data", var6);
            }
         }

         return var1;
      }
   }

   public aio aAJ() {
      try (BufferedInputStream var1 = this.gh("metaData.json")) {
         return var1 != null ? (aio)db.iR.fromJson(new InputStreamReader(var1), aio.class) : null;
      } catch (Exception var16) {
         return null;
      }
   }

   public BufferedImage aAK() {
      try (BufferedInputStream var1 = this.gh("thumb.jpg")) {
         if (var1 != null) {
            return ImageIO.read(var1);
         } else {
            BufferedImage var5;
            try (BufferedInputStream var3 = this.gh("thumb")) {
               if (var3 == null) {
                  return null;
               }

               var5 = ImageIO.read(var3);
            }

            return var5;
         }
      } catch (Exception var38) {
         LOGGER.error("Error loading Replay thumb");
         LOGGER.catching(var38);
         return null;
      }
   }

   public Map<Integer, String> aAL() {
      try (BufferedInputStream var1 = this.gh("resourcepack/index.json")) {
         if (var1 != null) {
            HashMap var22 = new HashMap();
            JsonObject var4 = (JsonObject)db.iR.fromJson(new InputStreamReader(var1), JsonObject.class);

            for (Entry var6 : var4.entrySet()) {
               try {
                  var22.put(Integer.parseInt((String)var6.getKey()), ((JsonElement)var6.getValue()).getAsString());
               } catch (NumberFormatException var18) {
               }
            }

            return var22;
         } else {
            return null;
         }
      } catch (Exception var21) {
         return null;
      }
   }

   public InputStream gi(String var1) {
      try {
         return this.gh(String.format(Locale.ROOT, "resourcepack/%s.zip", var1));
      } catch (Exception var3) {
         return null;
      }
   }

   public List<agO> aAM() {
      try (BufferedInputStream var1 = this.gh("markers.json")) {
         if (var1 == null) {
            return null;
         } else {
            String var3 = new String(ByteStreams.toByteArray(var1), Charsets.UTF_8);

            try {
               return agP.gf(var3);
            } catch (Exception var18) {
               return new ArrayList<>();
            }
         }
      } catch (IOException var21) {
         return null;
      }
   }

   public Map<String, ahH> aAN() {
      try (BufferedInputStream var1 = this.gh("timelines.json")) {
         if (var1 == null) {
            return null;
         } else {
            agD var3 = new agD();
            net.badlion.a.ahc var4 = new net.badlion.a.ahc(var3);
            String var5 = new String(ByteStreams.toByteArray(var1), Charsets.UTF_8);

            try {
               return var4.gk(var5);
            } catch (Exception var20) {
               LOGGER.error("Failed to parse timeline", var20);
               return new LinkedHashMap<>();
            }
         }
      } catch (IOException var23) {
         return null;
      }
   }

   @NotNull
   public Set<UUID> aAO() {
      try (BufferedInputStream var1 = this.gh("visibility.json")) {
         JsonObject var3;
         if (var1 == null) {
            try (BufferedInputStream var4 = this.gh("visibility")) {
               if (var4 == null) {
                  return Collections.emptySet();
               }

               var3 = (JsonObject)db.iR.fromJson(new InputStreamReader(var4), JsonObject.class);
            }
         } else {
            var3 = (JsonObject)db.iR.fromJson(new InputStreamReader(var1), JsonObject.class);
         }

         HashSet var39 = new HashSet();

         for (JsonElement var42 : var3.getAsJsonArray("hidden")) {
            var39.add(UUID.fromString(var42.getAsString()));
         }

         return var39;
      } catch (Exception var38) {
         return Collections.emptySet();
      }
   }

   public aif aAP() {
      try (BufferedInputStream var1 = this.gh("badlion.json")) {
         return var1 != null ? (aif)db.iR.fromJson(new InputStreamReader(var1), aif.class) : new aif();
      } catch (JsonSyntaxException | JsonIOException | IOException var16) {
         LOGGER.error("Something went wrong parsing Replay Badlion Data", var16);
         return new aif();
      }
   }

   public boolean aAQ() {
      return this.beO;
   }

   public ZipFile aAR() {
      return this.beM;
   }

   public void ayJ() {
      this.beO = false;

      try {
         this.beN.close();
         this.beN = new BufferedInputStream(this.beM.getInputStream(this.gg("recording.tmcpr")));
      } catch (IOException var2) {
      }
   }

   public void close() {
      this.beN.close();
      this.beM.close();
   }
}
