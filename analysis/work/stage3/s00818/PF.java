package net.badlion.a;
import mc.*;

import com.google.common.base.Charsets;
import com.google.common.base.Joiner;
import java.awt.Color;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PF {
   private static final Logger LOGGER = LogManager.getLogger(PF.class);
   private static final Pair<PI, List<PJ>> aFP = Pair.of(null, null);
   private final Map<String, String> aFQ = new HashMap<>(5);
   private final Queue<String> aFR = new ConcurrentLinkedQueue<>();
   private volatile Socket aFS;
   private volatile PrintWriter aFT;
   private Thread aFU;
   private final Map<Integer, PJ> aFV;
   private final Map<Integer, PI> aFW;
   private final List<PI> aFX;
   private final List<String> aFY;
   private final List<String> aFZ;
   private final List<PI> aGa = new ArrayList<>();
   public final Object aGb = new Object();
   public final Object aGc = new Object();
   public final Object aGd = new Object();
   private AtomicBoolean aGe = new AtomicBoolean(false);
   private AtomicBoolean aGf = new AtomicBoolean(false);
   private AtomicBoolean aGg = new AtomicBoolean(false);
   private final PK aGh = new PK();
   private final Color[] colors;
   private String name = null;
   private int aGi = -1;

   public PF() {
      this.aFS = null;
      this.aFT = null;
      this.aFQ.put("\\", "\\\\");
      this.aFQ.put("/", "\\/");
      this.aFQ.put(" ", "\\s");
      this.aFQ.put("|", "\\p");
      this.aFQ.put(";", "\\;");
      this.colors = new Color[16];

      for (int var1 = 0; var1 < 16; var1++) {
         int var2 = (var1 >> 3 & 1) * 85;
         int var3 = (var1 >> 2 & 1) * 170 + var2;
         int var4 = (var1 >> 1 & 1) * 170 + var2;
         int var5 = (var1 & 1) * 170 + var2;
         if (var1 == 6) {
            var3 += 85;
         }

         this.colors[var1] = new Color((var3 & 0xFF) << 16 | (var4 & 0xFF) << 8 | var5 & 0xFF);
      }

      this.aFV = new ConcurrentHashMap<>();
      this.aFW = new ConcurrentHashMap<>();
      this.aFX = new ArrayList<>();
      this.aFY = new LinkedList<>();
      this.aFZ = new LinkedList<>();
   }

   public Map<Integer, PJ> SQ() {
      return this.aFV;
   }

   public Map<Integer, PI> SR() {
      return this.aFW;
   }

   public List<PI> SS() {
      return this.aFX;
   }

   public List<String> ST() {
      return this.aFY;
   }

   public String getName() {
      return this.name;
   }

   public int SU() {
      return this.aGi;
   }

   public PJ SV() {
      return this.aFV.get(this.aGi);
   }

   public void SW() {
      this.aFU = new Thread(new PG(this), "TeamSpeak Thread-" + System.currentTimeMillis());
      this.aFU.start();
   }

   public void SX() {
      if (this.aFS != null) {
         try {
            this.aFS.close();
         } catch (IOException var2) {
         }

         this.aFS = null;
      }

      if (this.aFU != null) {
         this.aFU.interrupt();
         this.aFU = null;
      }
   }

   public boolean SY() {
      return this.aFU != null && !this.aFU.isInterrupted();
   }

   private void SZ() {
      boolean var1 = true;

      while (true) {
         while (true) {
            if (Thread.currentThread().isInterrupted()) {
               return;
            }

            if (var1) {
               try {
                  Thread.sleep(3000L);
               } catch (InterruptedException var33) {
               }
            }

            var1 = true;

            while (db.getInstance() == null || db.getInstance().getWrapper() == null) {
               try {
                  Thread.sleep(10L);
               } catch (InterruptedException var34) {
                  return;
               }
            }

            try {
               this.aFT = null;
               this.aFS = new Socket("127.0.0.1", 25639);
               break;
            } catch (Exception var37) {
            }
         }

         try {
            File var2 = new File(System.getenv("APPDATA") + "/TS3Client/clientquery.ini");
            PrintWriter var3 = new PrintWriter(new OutputStreamWriter(this.aFS.getOutputStream(), Charsets.UTF_8), true);
            String var4 = null;

            try (Scanner var5 = new Scanner(new FileInputStream(var2))) {
               while (var5.hasNextLine()) {
                  String var7 = var5.nextLine();
                  if (var7.startsWith("api_key=")) {
                     var4 = var7.split("=")[1];
                  }
               }
            } catch (IOException var40) {
               throw new IOException("Failed to read clientquery.ini file", var40);
            }

            if (var4 == null) {
               throw new IOException("Failed to get api key in clientquery.ini file");
            }

            InputStream var43 = this.aFS.getInputStream();
            BufferedReader var44 = new BufferedReader(new InputStreamReader(var43, Charsets.UTF_8));

            String var45;
            while ((var45 = this.a(var44)) != null && !var45.startsWith("selected ")) {
            }

            var3.println("auth apikey=" + var4);
            String var8 = this.a(var44);
            if (!"error id=0 msg=ok".equals(var8)) {
               throw new IOException("Failed to auth to TeamSpeak : " + var8);
            }

            aJn var9 = new aJn();
            var3.println("whoami");
            var8 = this.a(var44);
            if (var8 != null && !var8.startsWith("error")) {
               var9.type = aJk.SELF;
               var9.userId = Integer.parseInt(this.g(var8.split(" ")).get("clid"));
               this.a(var9);
               var8 = this.a(var44);
            }

            if (!"error id=1794 msg=not\\sconnected".equals(var8) && !"id=512 msg=invalid\\sclientID".equals(var8)) {
               if (!"error id=0 msg=ok".equals(var8)) {
                  throw new IOException("Failed to fetch self info from TeamSpeak : " + var8);
               }

               var3.println("servervariable virtualserver_name");
               var8 = this.a(var44);
               if (var8 != null && !var8.startsWith("error")) {
                  var9.type = aJk.SERVER_NAME;
                  var9.serverName = this.g(var8.split(" ")).get("virtualserver_name");
                  this.a(var9);
                  var8 = this.a(var44);
               }

               if (!"error id=0 msg=ok".equals(var8)) {
                  throw new IOException("Failed to fetch server info from TeamSpeak : " + var8);
               }

               var3.println("channellist -flags -voice");
               var8 = this.a(var44);
               if (var8 != null && !var8.startsWith("error")) {
                  String[] var10 = var8.split("\\|");

                  for (String var14 : var10) {
                     Map var15 = this.g(var14.split(" "));
                     var9.type = aJk.CHANNEL_CREATED;
                     var9.channelId = Integer.parseInt((String)var15.get("cid"));
                     var9.channelParent = Integer.parseInt((String)var15.get("pid"));
                     var9.channelName = (String)var15.get("channel_name");
                     var9.channelOrder = Integer.parseInt((String)var15.get("channel_order"));
                     var9.channelVisible = Integer.parseInt((String)var15.get("channel_flag_are_subscribed")) != 0;
                     var9.channelTalkPower = Integer.parseInt((String)var15.get("channel_needed_talk_power"));
                     var9.channelHasPassword = Integer.parseInt((String)var15.get("channel_flag_password")) != 0;
                     this.a(var9);
                  }

                  var8 = this.a(var44);
               }

               if (!"error id=0 msg=ok".equals(var8)) {
                  throw new IOException("Failed to fetch channels from TeamSpeak : " + var8);
               }

               var3.println("clientlist -voice -groups");
               var8 = this.a(var44);
               if (var8 != null && !var8.startsWith("error")) {
                  String[] var52 = var8.split("\\|");

                  for (String var64 : var52) {
                     Map var66 = this.g(var64.split(" "));
                     var9.type = aJk.USER_CONNECT;
                     var9.userId = Integer.parseInt((String)var66.get("clid"));
                     var9.userName = (String)var66.get("client_nickname");
                     var9.channelId = Integer.parseInt((String)var66.get("cid"));
                     var9.talking = Integer.parseInt((String)var66.get("client_flag_talking")) != 0;
                     var9.micMuted = Integer.parseInt((String)var66.get("client_input_muted")) != 0;
                     var9.soundMuted = Integer.parseInt((String)var66.get("client_output_muted")) != 0;
                     var9.whispering = false;
                     var9.commander = Integer.parseInt((String)var66.get("client_is_channel_commander")) != 0;
                     var9.userTalkPower = Integer.parseInt((String)var66.get("client_talk_power"));
                     this.a(var9);
                  }

                  var8 = this.a(var44);
               }

               if (!"error id=0 msg=ok".equals(var8)) {
                  throw new IOException("Failed to fetch clients from TeamSpeak : " + var8);
               }
            }

            var3.println("clientnotifyregister schandlerid=0 event=any");
            var8 = this.a(var44);
            if (!"error id=0 msg=ok".equals(var8)) {
               throw new IOException("Failed to register events to TeamSpeak : " + var8);
            }

            String var53;
            while ((var53 = this.aFR.peek()) != null) {
               this.aFR.poll();
               var3.println(var53);
            }

            this.aFT = var3;

            label659:
            while ((var45 = this.a(var44)) != null) {
               String[] var54 = var45.split(" ");
               if (var54.length > 0) {
                  Map var57 = this.g(var54);
                  if (var54[0].equals("error") || "1".equals(var57.get("schandlerid"))) {
                     String var61 = var54[0];
                     switch (var61) {
                        case "notifytalkstatuschange":
                           boolean var65 = ((String)var57.get("status")).equals("1");
                           boolean var67 = ((String)var57.get("isreceivedwhisper")).equals("1");
                           var9.type = aJk.TALKING;
                           var9.userId = Integer.parseInt((String)var57.get("clid"));
                           var9.talking = var65;
                           var9.whispering = var67;
                           this.a(var9);
                           break;
                        case "notifychannelcreated":
                           String var16 = (String)var57.get("channel_needed_talk_power");
                           String var17 = (String)var57.get("channel_flag_password");
                           var9.type = aJk.CHANNEL_CREATED;
                           var9.channelId = Integer.parseInt((String)var57.get("cid"));
                           var9.channelParent = Integer.parseInt((String)var57.get("cpid"));
                           var9.channelName = (String)var57.get("channel_name");
                           var9.channelOrder = Integer.parseInt((String)var57.get("channel_order"));
                           var9.channelVisible = false;
                           var9.channelTalkPower = Integer.parseInt(var16 == null ? "0" : var16);
                           var9.channelHasPassword = Integer.parseInt(var17 == null ? "0" : var17) != 0;
                           this.a(var9);
                           break;
                        case "notifychannelsubscribed":
                           var9.type = aJk.CHANNEL_SUB;

                           for (String var87 : var45.split("\\|")) {
                              var57 = this.g(var87.split(" "));
                              var9.channelId = Integer.parseInt((String)var57.get("cid"));
                              var9.channelVisible = true;
                              this.a(var9);
                           }
                           break;
                        case "notifychannelunsubscribed":
                           var9.type = aJk.CHANNEL_SUB;

                           for (String var86 : ((String)var57.get("cid")).split("\\|")) {
                              String[] var89 = var86.split("=");
                              var9.channelId = Integer.parseInt(var89[var89.length - 1]);
                              var9.channelVisible = false;
                              this.a(var9);
                           }
                           break;
                        case "notifychannelmoved":
                           var9.type = aJk.CHANNEL_MOVED;
                           var9.channelId = Integer.parseInt((String)var57.get("cid"));
                           var9.channelParent = Integer.parseInt((String)var57.get("cpid"));
                           var9.channelOrder = Integer.parseInt((String)var57.get("order"));
                           this.a(var9);
                           break;
                        case "notifychanneledited":
                           if (var57.containsKey("channel_order")) {
                              var9.type = aJk.CHANNEL_MOVED;
                              var9.channelId = Integer.parseInt((String)var57.get("cid"));
                              var9.channelParent = -1;
                              var9.channelOrder = Integer.parseInt((String)var57.get("channel_order"));
                              this.a(var9);
                           }

                           if (var57.containsKey("channel_name")) {
                              var9.type = aJk.CHANNEL_CHANGED;
                              var9.channelName = (String)var57.get("channel_name");
                              var9.channelTalkPower = null;
                              var9.channelHasPassword = null;
                              this.a(var9);
                           }

                           if (var57.containsKey("channel_needed_talk_power")) {
                              var9.type = aJk.CHANNEL_CHANGED;
                              var9.channelName = null;
                              var9.channelTalkPower = Integer.valueOf((String)var57.get("channel_needed_talk_power"));
                              var9.channelHasPassword = null;
                              this.a(var9);
                           }

                           if (var57.containsKey("channel_flag_password")) {
                              var9.type = aJk.CHANNEL_CHANGED;
                              var9.channelName = null;
                              var9.channelTalkPower = null;
                              var9.channelHasPassword = Integer.valueOf((String)var57.get("channel_flag_password")) != 0;
                              this.a(var9);
                           }
                           break;
                        case "notifychanneldeleted":
                           var9.type = aJk.CHANNEL_DELETED;
                           var9.channelId = Integer.parseInt((String)var57.get("cid"));
                           this.a(var9);
                           break;
                        case "notifyclientmoved":
                           var9.type = aJk.USER_SWITCH;
                           var9.userId = Integer.parseInt((String)var57.get("clid"));
                           var9.channelId = Integer.parseInt((String)var57.get("ctid"));
                           this.a(var9);
                           break;
                        case "notifyclientupdated":
                           if (var57.containsKey("client_output_muted")) {
                              var9.type = ((String)var57.get("client_output_muted")).equals("1") ? aJk.SOUND_MUTED : aJk.SOUND_UNMUTED;
                              var9.userId = Integer.parseInt((String)var57.get("clid"));
                              this.a(var9);
                           } else if (var57.containsKey("client_input_muted")) {
                              var9.type = ((String)var57.get("client_input_muted")).equals("1") ? aJk.MIC_MUTED : aJk.MIC_UNMUTED;
                              var9.userId = Integer.parseInt((String)var57.get("clid"));
                              this.a(var9);
                           }
                           break;
                        case "notifytextmessage":
                           if ("2".equals(var57.get("targetmode"))) {
                              var9.type = aJk.CHAT_MESSAGE;
                              var9.chatContent = (String)var57.get("msg");
                              var9.chatAuthor = (String)var57.get("invokername");
                              this.a(var9);
                           }
                           break;
                        case "notifycliententerview":
                           String[] var55 = var45.split("\\|");

                           for (String var85 : var55) {
                              var57 = this.g(var85.split(" "));
                              var9.type = aJk.USER_CONNECT;
                              var9.userId = Integer.parseInt((String)var57.get("clid"));
                              var9.userName = (String)var57.get("client_nickname");
                              var9.talking = false;
                              var9.micMuted = Integer.parseInt((String)var57.get("client_input_muted")) != 0;
                              var9.soundMuted = Integer.parseInt((String)var57.get("client_output_muted")) != 0;
                              var9.whispering = false;
                              var9.commander = Integer.parseInt((String)var57.get("client_is_channel_commander")) != 0;
                              var9.userTalkPower = Integer.parseInt((String)var57.get("client_talk_power"));
                              if (var57.containsKey("ctid")) {
                                 var9.channelId = Integer.parseInt((String)var57.get("ctid"));
                              }

                              this.a(var9);
                           }
                           break;
                        case "notifyclientleftview":
                           var9.type = aJk.USER_DISCONNECT;

                           for (String var84 : ((String)var57.get("clid")).split("\\|")) {
                              String[] var88 = var84.split("=");
                              var9.userId = Integer.parseInt(var88[var88.length - 1]);
                              this.a(var9);
                           }
                           break;
                        case "notifyserveredited":
                           if (var57.containsKey("virtualserver_name")) {
                              var9.type = aJk.SERVER_NAME;
                              var9.serverName = (String)var57.get("virtualserver_name");
                              this.a(var9);
                           }
                           break;
                        case "notifyconnectstatuschange":
                           String var69 = (String)var57.get("status");
                           switch (var69) {
                              case "connected":
                                 var1 = false;
                                 break label659;
                              case "disconnected":
                                 var9.type = aJk.CLEAR;
                                 this.a(var9);
                              default:
                                 continue;
                           }
                        case "channellist":
                           for (String var21 : var45.split("\\|")) {
                              Map var22 = this.g(var21.split(" "));
                              var9.type = aJk.CHANNEL_CREATED;
                              var9.channelId = Integer.parseInt((String)var22.get("cid"));
                              var9.channelParent = Integer.parseInt((String)var22.get("cpid"));
                              var9.channelName = (String)var22.get("channel_name");
                              var9.channelOrder = Integer.parseInt((String)var22.get("channel_order"));
                              var9.channelVisible = false;
                              var9.channelTalkPower = Integer.parseInt((String)var22.get("channel_needed_talk_power"));
                              var9.channelHasPassword = Integer.parseInt((String)var22.get("channel_flag_password")) != 0;
                              this.a(var9);
                           }
                           break;
                        case "error":
                           String var18 = (String)var57.get("msg");
                           switch (var18) {
                              case "command not found":
                                 db.getInstance()
                                    .fJ()
                                    .a(
                                       new aHI()
                                          .lM(LC.b("TeamSpeak"))
                                          .lN(LC.b("This feature is not supported by your TeamSpeak version. Please update it."))
                                          .a(aHH.a.ERROR)
                                          .byS()
                                    );
                                 break;
                              case "client is flooding":
                                 db.getInstance().fJ().a(new aHI().lM(LC.b("TeamSpeak")).lN(LC.b("Please do not spam.")).a(aHH.a.WARNING).byS());
                              case "convert error":
                              case "ok":
                           }
                     }
                  }
               }
            }
         } catch (Exception var41) {
            LOGGER.log(Level.WARN, "Error in teamspeak handling : " + var41.getMessage(), var41);

            try {
               this.aFT = null;
               this.aFS.close();
            } catch (Exception var35) {
            }
         }

         aJn var42 = new aJn();
         var42.type = aJk.CLEAR;
         this.a(var42);
      }
   }

   private String a(BufferedReader var1) {
      String var2 = var1.readLine();
      if (var2 == null) {
         return null;
      } else {
         return var2.isEmpty() ? this.a(var1) : var2;
      }
   }

   private Map<String, String> g(String[] var1) {
      HashMap var2 = new HashMap();

      for (String var6 : var1) {
         String[] var7 = var6.split("=");
         String var8 = var7.length == 1 ? "true" : Joiner.on('=').join(Arrays.copyOfRange(var7, 1, var7.length));

         for (Entry var10 : this.aFQ.entrySet()) {
            var8 = var8.replace((CharSequence)var10.getValue(), (CharSequence)var10.getKey());
         }

         String var11 = var7[0];
         String var12 = (String)var2.get(var11);
         if (var12 != null) {
            var8 = var12 + "|" + var8;
         }

         var2.put(var11, var8);
      }

      return var2;
   }

   public void a(String var1, Map<String, String> var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1).append(" ");

      for (Entry var5 : var2.entrySet()) {
         String var6 = (String)var5.getValue();

         for (Entry var8 : this.aFQ.entrySet()) {
            var6 = var6.replace((CharSequence)var8.getKey(), (CharSequence)var8.getValue());
         }

         var3.append((String)var5.getKey()).append("=").append(var6).append(" ");
      }

      if (this.aFT == null) {
         this.aFR.add(var3.toString());
      } else {
         this.aFT.println(var3.toString());
      }
   }

   public List<String> Ta() {
      synchronized (this.aGd) {
         return new ArrayList<>(this.aFZ);
      }
   }

   public Pair<PI, List<PJ>> Tb() {
      PJ var1 = this.aFV.get(this.aGi);
      if (var1 == null) {
         return aFP;
      } else {
         for (PI var3 : this.aFW.values()) {
            synchronized (var3.aGn) {
               if (var3.aGm.contains(var1)) {
                  return Pair.of(var3, new ArrayList<>(var3.aGm));
               }
            }
         }

         return aFP;
      }
   }

   public void a(aJn var1) {
      switch (var1.type) {
         case TALKING:
            PJ var39 = this.aFV.get(var1.userId);
            if (var39 != null) {
               var39.talking = var1.talking;
               var39.whispering = var1.whispering;
            }
            break;
         case CHANNEL_CREATED:
            PI var45 = new PI(
               var1.channelId, var1.channelOrder, var1.channelName, var1.channelVisible, var1.channelTalkPower, var1.channelHasPassword, var1.channelParent
            );
            this.aFW.put(var1.channelId, var45);
            List var46;
            if (var1.channelParent == 0) {
               var46 = this.aFX;
            } else {
               PI var52 = this.aFW.get(var1.channelParent);
               if (var52 == null) {
                  this.aGa.add(var45);
                  break;
               }

               var46 = var52.aGl;
            }

            synchronized (this.aGb) {
               var46.add(var45);
               this.C(var46);
               this.a(var45);
            }

            this.Te();
            break;
         case CHANNEL_MOVED:
            PI var44 = this.aFW.get(var1.channelId);
            if (var44 != null) {
               if (var1.channelParent == -1) {
                  var1.channelParent = var44.aGr;
               }

               List var4;
               if (var1.channelParent == 0) {
                  var4 = this.aFX;
               } else {
                  PI var49 = this.aFW.get(var1.channelParent);
                  if (var49 == null) {
                     return;
                  }

                  var4 = var49.aGl;
               }

               for (PI var59 : this.aFW.values()) {
                  var59.aGl.remove(var44);
               }

               var44.channelOrder = var1.channelOrder;
               synchronized (this.aGb) {
                  var4.add(var44);
                  this.C(var4);
                  this.a(var44);
               }

               var44.aGr = var1.channelParent;
               this.Te();
            }
            break;
         case CHANNEL_CHANGED:
            PI var43 = this.aFW.get(var1.channelId);
            if (var43 != null) {
               if (var1.channelName != null) {
                  var43.aGo = var1.channelName.matches("\\[.*spacer.*\\].*");
                  var43.name = var1.channelName;
               }

               if (var1.channelTalkPower != null) {
                  var43.aGp = var1.channelTalkPower;
               }

               if (var1.channelHasPassword != null) {
                  var43.aGq = var1.channelHasPassword;
               }

               this.Te();
            }
            break;
         case CHANNEL_SUB:
            PI var42 = this.aFW.get(var1.channelId);
            if (var42 != null) {
               var42.visible = var1.channelVisible;
               this.Te();
            }
            break;
         case CHANNEL_DELETED:
            PI var41 = this.aFW.remove(var1.channelId);
            if (var41 != null) {
               synchronized (this.aGb) {
                  this.aFX.remove(var41);

                  for (PI var67 : this.aFW.values()) {
                     var67.aGl.remove(var41);
                  }
               }

               this.Te();
            }
            break;
         case USER_SWITCH:
            PJ var38 = this.aFV.get(var1.userId);
            if (var38 != null) {
               PI var47 = null;

               for (PI var64 : this.aFW.values()) {
                  synchronized (var64.aGn) {
                     if (var64.aGm.remove(var38)) {
                        var47 = var64;
                     }
                  }
               }

               PI var40 = this.aFW.get(var1.channelId);
               if (var40 != null) {
                  synchronized (var40.aGn) {
                     var40.aGm.add(var38);
                     Collections.sort(var40.aGm, this.aGh);
                  }

                  if (var1.userId == this.aGi) {
                     this.du(LC.b("You switched to {0}", var40.name));
                  } else {
                     PJ var57 = this.aFV.get(this.aGi);
                     boolean var65 = false;
                     if (var47 != null) {
                        synchronized (var47.aGn) {
                           var65 = var47.aGm.contains(var57);
                        }
                     }

                     if (var65) {
                        this.du(LC.b("{0}{1} has left the chat", WY.GRAY, var38.name));
                     } else {
                        synchronized (var40.aGn) {
                           var65 = var40.aGm.contains(var57);
                        }

                        if (var65) {
                           this.du(LC.b("{0} has entered the chat", var38.name));
                        }
                     }
                  }
               }

               var38.aGt = false;
               this.Te();
            }
            break;
         case MIC_MUTED:
            PJ var37 = this.aFV.get(var1.userId);
            if (var37 != null) {
               var37.micMuted = true;
            }

            this.Tc();
            break;
         case MIC_UNMUTED:
            PJ var36 = this.aFV.get(var1.userId);
            if (var36 != null) {
               var36.micMuted = false;
            }

            this.Tc();
            break;
         case SOUND_MUTED:
            PJ var35 = this.aFV.get(var1.userId);
            if (var35 != null) {
               var35.soundMuted = true;
            }

            this.Tc();
            break;
         case SOUND_UNMUTED:
            PJ var34 = this.aFV.get(var1.userId);
            if (var34 != null) {
               var34.soundMuted = false;
            }

            this.Tc();
            break;
         case CHAT_MESSAGE:
            String var5 = var1.chatAuthor + ": " + this.dt(var1.chatContent);
            synchronized (this.aGc) {
               if (this.aFY.size() >= 100) {
                  this.aFY.remove(99);
               }

               this.aFY.add(var5);
            }

            for (String var68 : this.h(var5.split(" "))) {
               this.du(var68);
            }

            this.Tg();
            break;
         case USER_CHANGED:
            PJ var33 = this.aFV.get(var1.userId);
            if (var33 != null) {
               var33.name = var1.userName;
               var33.commander = var1.commander;
            }
            break;
         case TALK_GRANTED:
            PJ var32 = this.aFV.get(var1.userId);
            if (var32 != null) {
               var32.aGt = true;
            }
            break;
         case TALK_REVOKED:
            PJ var31 = this.aFV.get(var1.userId);
            if (var31 != null) {
               var31.aGt = false;
            }
            break;
         case USER_CONNECT:
            PJ var30 = new PJ(
               var1.userId, var1.userName, false, var1.talking, var1.micMuted, var1.soundMuted, var1.whispering, var1.commander, var1.userTalkPower
            );
            this.aFV.put(var1.userId, var30);
            PI var3 = this.aFW.get(var1.channelId);
            if (var3 != null) {
               synchronized (var3.aGn) {
                  var3.aGm.add(var30);
                  Collections.sort(var3.aGm, this.aGh);
               }
            }

            this.Te();
            break;
         case USER_DISCONNECT:
            PJ var2 = this.aFV.remove(var1.userId);
            if (var2 != null) {
               for (PI var8 : this.aFW.values()) {
                  synchronized (var8.aGn) {
                     var8.aGm.remove(var2);
                  }
               }
            }

            this.Te();
            break;
         case SERVER_NAME:
            this.name = var1.serverName;
            this.Te();
            break;
         case CLEAR:
            this.aGi = -1;
            this.name = "";
            this.aFV.clear();
            this.aFW.clear();
            synchronized (this.aGb) {
               this.aFX.clear();
            }

            synchronized (this.aGc) {
               this.aFY.clear();
            }

            this.Tc();
            this.Te();
            this.Tg();
            break;
         case SELF:
            this.aGi = var1.userId;
      }
   }

   private void C(List<PI> var1) {
      ArrayList var2 = new ArrayList();
      int var3 = 0;

      for (PI var5 : var1) {
         if (var5.channelId > var3) {
            var3 = var5.channelId;
         }
      }

      int var6 = 0;

      while (var1.size() > 0 && var6 <= var3) {
         PI var7 = this.a(var1, var6);
         if (var7 == null) {
            var6++;
         } else {
            var2.add(var7);
            var1.remove(var7);
            var6 = var7.channelId;
         }
      }

      if (var1.size() != 0) {
         var2.addAll(var1);
         var1.clear();
      }

      var1.addAll(var2);
   }

   private void a(PI var1) {
      Iterator var2 = this.aGa.iterator();
      boolean var3 = false;

      while (var2.hasNext()) {
         PI var4 = (PI)var2.next();
         if (var4.aGr == var1.channelId) {
            var1.aGl.add(var4);
            var2.remove();
            var3 = true;
         }
      }

      if (var3) {
         this.C(var1.aGl);
      }
   }

   private PI a(List<PI> var1, int var2) {
      for (PI var4 : var1) {
         if (var4.channelOrder == var2) {
            return var4;
         }
      }

      return null;
   }

   private List<String> h(String[] var1) {
      String[] var2 = new String[var1.length];
      System.arraycopy(var1, 0, var2, 0, var1.length);
      var1 = var2;
      int var3 = db.badlionFontRenderer.a(" ", 6.0F, net.badlion.clientcommon.util.h.a.TEXT);
      ArrayList var4 = new ArrayList();
      StringBuilder var5 = new StringBuilder();
      int var6 = 0;
      int var7 = 0;

      for (int var8 = var2.length; var7 < var8; var7++) {
         String var9 = var1[var7];
         int var10 = db.badlionFontRenderer.a(var9, 6.0F, net.badlion.clientcommon.util.h.a.TEXT);
         if (var6 == 0 && var10 > 72) {
            Pair var11 = db.badlionFontRenderer.a(72, var9, 6, net.badlion.clientcommon.util.h.a.TEXT);
            var4.add(var11.getA());
            String var12 = var9.substring(((String)var11.getA()).length());
            if (!var12.isEmpty()) {
               var1[var7] = var12;
               var7--;
            }
         } else {
            var6 += var10;
            if (var6 > 72) {
               var4.add(var5.toString());
               var5 = new StringBuilder();
               var6 = 0;
               var7--;
            } else {
               var6 += var3;
               if (var5.length() != 0) {
                  var5.append(" ");
               }

               var5.append(var9);
            }
         }
      }

      if (var6 != 0) {
         var4.add(var5.toString());
      }

      return var4;
   }

   private String dt(String var1) {
      String var2 = "§";
      var1 = var1.replace(var2, var2 + var2);
      StringBuilder var3 = new StringBuilder();
      String var4 = var2 + "f";
      boolean var5 = false;
      int var6 = 0;

      label130:
      for (int var7 = var1.length(); var6 < var7; var6++) {
         char var8 = var1.charAt(var6);
         if (var8 != '[') {
            var3.append(var8);
         } else {
            for (int var9 = var6; var9 < var7; var9++) {
               char var10 = var1.charAt(var9);
               if (var10 == ']') {
                  String var11 = var1.substring(var6 + 1, var9).toUpperCase(Locale.ROOT);
                  if (var11.equals("/NOPARSE")) {
                     var5 = false;
                  }

                  if (var5) {
                     break;
                  }

                  switch (var11) {
                     case "NOPARSE":
                        var5 = true;
                        break;
                     case "B":
                        var4 = var4 + var2 + "l";
                        var3.append(var2).append("l");
                        break;
                     case "/B":
                        var4 = var4.replaceFirst(var2 + "l", "");
                        var3.append(var4);
                        break;
                     case "I":
                        var4 = var4 + var2 + "o";
                        var3.append(var2).append("o");
                        break;
                     case "/I":
                        var4 = var4.replaceFirst(var2 + "o", "");
                        var3.append(var4);
                        break;
                     case "U":
                        var4 = var4 + var2 + "n";
                        var3.append(var2).append("n");
                        break;
                     case "/U":
                        var4 = var4.replaceFirst(var2 + "n", "");
                        var3.append(var4);
                        break;
                     case "S":
                        var4 = var4 + var2 + "m";
                        var3.append(var2).append("m");
                        break;
                     case "/S":
                        var4 = var4.replaceFirst(var2 + "m", "");
                        var3.append(var4);
                        break;
                     case "/COLOR":
                        var4 = var2 + "f" + var4.substring(2);
                        var3.append(var4);
                     case "URL":
                     case "/URL":
                        break;
                     default:
                        if (var11.startsWith("COLOR=")) {
                           Color var14 = null;
                           String var15 = var11.substring(6);
                           if (var15.startsWith("#")) {
                              var14 = Color.decode(var15);
                           } else {
                              try {
                                 var14 = (Color)Color.class.getDeclaredField(var15.toLowerCase(Locale.ROOT)).get(null);
                              } catch (Exception var24) {
                              }
                           }

                           if (var14 == null) {
                              var3.append(var8);
                              continue label130;
                           }

                           int var16 = 0;
                           double var17 = Double.MAX_VALUE;
                           int var19 = 0;

                           for (int var20 = this.colors.length; var19 < var20; var19++) {
                              Color var21 = this.colors[var19];
                              double var22 = this.a(var14, var21);
                              if (var22 < var17) {
                                 var16 = var19;
                                 var17 = var22;
                              }
                           }

                           var4 = var2 + (char)(var16 < 10 ? var16 + 48 : var16 + 97 - 10) + var4.substring(2);
                           var3.append(var4);
                        } else if (!var11.startsWith("URL=")) {
                           var3.append(var8);
                           continue label130;
                        }
                  }

                  var6 = var9;
                  break;
               }
            }
         }
      }

      return var3.toString();
   }

   private void du(String var1) {
      synchronized (this.aGd) {
         this.aFZ.add(var1);
         if (this.aFZ.size() > 2) {
            this.aFZ.remove(0);
         }
      }
   }

   private double a(Color var1, Color var2) {
      int var3 = var1.getRed();
      int var4 = var2.getRed();
      int var5 = var3 + var4 >> 1;
      int var6 = var3 - var4;
      int var7 = var1.getGreen() - var2.getGreen();
      int var8 = var1.getBlue() - var2.getBlue();
      return Math.sqrt(((512 + var5) * var6 * var6 >> 8) + 4 * var7 * var7 + ((767 - var5) * var8 * var8 >> 8));
   }

   private void Tc() {
      this.aGe.set(true);
   }

   public boolean Td() {
      return this.aGe.getAndSet(false);
   }

   private void Te() {
      this.aGf.set(true);
   }

   public boolean Tf() {
      return this.aGf.getAndSet(false);
   }

   private void Tg() {
      this.aGg.set(true);
   }

   public boolean Th() {
      return this.aGg.getAndSet(false);
   }
}
