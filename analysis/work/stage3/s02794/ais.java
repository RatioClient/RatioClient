package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.FairySoulWaypoints;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ais extends Ys {
   public static final Pattern TD = Pattern.compile("\\w{3,16}");
   private static final Logger LOGGER = LogManager.getLogger(ais.class);
   public static final Pattern bgO = Pattern.compile("✧?(?<damage>(\\d[,.]?)+)[⚔+✧❤♞☄✷]*");
   public static final Pattern bgP = Pattern.compile("[^a-z A-Z:0-9_/'.!§\\[\\]❤]");
   public static final Pattern bgQ = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");
   private static final Pattern bgR = Pattern.compile("(?:\\[[a-zA-Z0-9_]+\\+*] )?([a-zA-Z0-9_]+) has disbanded the party!");
   private static final Pattern aVw = Pattern.compile(
      "-+\n(?:\\[[a-zA-Z0-9_]+\\+*] )?([a-zA-Z0-9_]+) has invited you to join their party!\nYou have 60 seconds to accept. Click here to join!\n-+"
   );
   public static final Pattern bgS = Pattern.compile("((?<!^,)\\d+(,(?!$)|$))*");
   public static final Pattern bgT = Pattern.compile(" {10,50}(?<boss>BLADESOUL|MAGMA BOSS|BARBARIAN DUKE X|MAGE OUTLAW|ASHFANG) DOWN!");
   public static Xk bgU;
   @aiR
   public final transient ajI bgV = new ajI();
   public final transient List<String> baY;
   public final transient net.badlion.clientcommon.util.cx<MutableBoolean> refreshSettings = var1 -> this.refreshSettingsPage();
   @aiR
   public static final anV bgW = new anV();
   public static final aQQ bgX = new aQQ(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.H::he, new anr(), new JsonArray());
   public static final aQQ bgY = new aQQ(new anp(), new anr(), new JsonArray());
   public static final aQQ bgZ = new aQQ(new anq(), new anr(), new JsonArray());
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u bha = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.z bhb = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.z();
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.d bhc = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.d();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.n bhd = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.n();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.f bhe = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.f();
   @aiR
   public static final ash bhf = new ash();
   @aiR
   public static final asj bhg = new asj();
   @aiR
   public static final ask bhh = new ask();
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.k bhi = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.k();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.l bhj = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.l();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.r bhk = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.r();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.x bhl = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.x();
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K bhm = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.F bhn = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.F();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.i bho = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.i();
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.j bhp = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.j();
   public static final PersistentValuesManager bhq = new PersistentValuesManager();
   public static final anQ bhr = new anQ();
   public static final apn bhs = new apn();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.a bht = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.a();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.m bhu = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.m();
   public static final apr bhv = new apr();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.e bhw = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.e();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C bhx = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C();
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.E bhy = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.E();
   @aiR
   public static final amO bhz = new amO();
   @aiR
   public static final aph bhA = new aph();
   public static final api bhB = new api();
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.G bhC = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.G();
   @aiR
   public static final akC bhD = new akC();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w bhE = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.w();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.I bhF = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.I();
   @aiR
   public static final aoA bhG = new aoA();
   public static final akx bhH = new akx();
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.t bhI = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.t();
   @aiR
   public static final anK bhJ = new anK();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c bhK = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c();
   @aiR
   public static final net.badlion.a.amy bhL = new net.badlion.a.amy();
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h bhM = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.h();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.M bhN = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.M();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.g bhO = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.g();
   public static final aqI bhP = new aqI();
   @aiR
   public static final ann bhQ = new ann();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ao bhR = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ao();
   @aiR
   public static final amT bhS = new amT();
   @aiR
   public static final amU bhT = new amU();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.o bhU = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.o();
   @aiR
   public static final aqH bhV = new aqH();
   @aiR
   public static final apW bhW = new apW();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b bhX = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.b();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.s bhY = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.s();
   @aiR
   public static final ako bhZ = new ako();
   @aiR
   public static final aqc bia = new aqc();
   @aiR
   public static final aqT bib = new aqT();
   @aiR
   public static final amF bic = new amF();
   public static final amL bid = new amL();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.k bie = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.k();
   @aiR
   public static final aod bif = new aod();
   @aiR
   public static final aob big = new aob();
   @aiR
   public static final anZ bih = new anZ();
   @aiR
   public static final aoi bii = new aoi();
   @aiR
   public static final aoe bij = new aoe();
   @aiR
   public static final anf bik = new anf();
   @aiR
   public static final aoc bil = new aoc();
   @aiR
   public static final aoh bim = new aoh();
   @aiR
   public static final anW bio = new anW();
   @aiR
   public static final anY bip = new anY();
   public static final amd biq = new amd();
   @aiR
   public static final amX bir = new amX();
   @aiR
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.c bis = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.c();
   @aiR
   public static final akf bit = new akf();
   public static final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aF biu = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aF();
   @aiR
   public static final amC biv = new amC();
   private static int biw = 1;
   private static long bix = System.currentTimeMillis();
   private static int biy = 0;
   public final transient net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.a biz = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.a();
   @aiR
   @aBP
   public final aqQ m7P5Stuff = new aqQ();
   @aiR
   @aBP
   public final afj customEnchantColorSettings = new afj();
   @aiR
   @aBP
   public final aqR secretCollectIndicator = new aqR();
   @aBP
   public final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.az triviaAskerSolver = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.az();
   @aBP
   public final arV waterRoomSolver = new arV();
   @aBP
   private final MutableBoolean lockInventorySlots = new MutableBoolean(false);
   @aBP
   private final MutableBoolean bindInventorySlots = new MutableBoolean(false);
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.m darkAuctionTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.m();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ak skeletonHelmetCounter = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ak();
   @aBP
   private final apy healthBar = new apy();
   @aBP
   @aiR
   private final apY trophyFishExchange = new apY();
   @aBP
   private final apz healthTextBar = new apz();
   @aBP
   private final apA healthUpdatesBar = new apA();
   @aBP
   private final apJ riftTimeBar = new apJ();
   @aBP
   private final apK riftTimeTextBar = new apK();
   @aBP
   private final apB manaBar = new apB();
   @aBP
   private final apC manaTextBar = new apC();
   @aBP
   private final apw defenceTextBar = new apw();
   @aBP
   private final apv defencePercentageBar = new apv();
   @aBP
   private final apG speedPercentageBar = new apG();
   @aBP
   private final apE skillTextBar = new apE();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.W itemPickupLogBar = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.W();
   @aBP
   private final apF slayerIndicatorBar = new apF();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aJ zealotCounterMod = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aJ();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ac powerOrbStatus = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ac();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aw totalZealotCount = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aw();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.an summoningEyeCount = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.an();
   @aBP
   @aiR
   private final aon riftSlayerFeatures = new aon();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.d showAverageZealotsPerEye = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.d();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.av tickerChargesDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.av();
   @aBP
   @Deprecated
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ap tabEffectTimers = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ap();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.f birchParkRainmakerTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.f();
   @aBP
   private final asc denRainTimer = new asc();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.j combatTimerDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.j();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C endstoneProtectorDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C();
   @aBP
   private final ars dropshipAlert = new ars();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.e baitList = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.e();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.b adBlock = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.b();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.g breadCrumbs = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.g();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.M ferocityIndicator = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.M();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O heartOfTheMountainShowcase = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aa petDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aa();
   @aBP
   private final amH skymartCopperValues = new amH();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.X jacobsContestTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.X();
   @aBP
   private final apD skillBar = new apD();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.s dungeonMap = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.s();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.t dungeonMapTwo = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.t();
   @aBP
   private final ali mapSettings = new ali();
   @aBP
   private final aqJ dungeonRoomName = new aqJ();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.q dungeonCollectedEssencesDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.q();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.F essenceDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.F();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ag scathaDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ag();
   @aBP
   @aiR
   public final aof riftWizardman4InARow = new aof();
   @aBP
   public final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.r dungeonDeathCounter = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.r();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.u dungeonMilestoneDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.u();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.A dungeonSecrets = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.A();
   @aBP
   @aiR
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.B dungeonsHealerCooldownDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.B();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.k cookieBuffTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.k();
   @aBP
   private final arF revenantSlayerTracker = new arF();
   @aBP
   private final arJ tarantulaSlayerTracker = new arJ();
   @aBP
   private final arI svenSlayerTracker = new arI();
   @aBP
   private final arK voidgloomSlayerTracker = new arK();
   @aBP
   private final arE demonlordSlayerTracker = new arE();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aH witherImpactTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aH();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.Y legionCounter = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.Y();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.p dragonTrackerDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.p();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.af rockPetDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.af();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.o dolphinPetCounter = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.o();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.H expGlobes = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.H();
   @aBP
   private final apL bazaarHelper = new apL();
   @aBP
   private final apP bazaarSuggestions = new apP();
   @aBP
   @aiR
   private final arz keyGuardianTimer = new arz();
   @aBP
   private final arL blazeRoomSolver = new arL();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.as ticTacToeSolver = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.as();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aG weirdosRiddleSolver = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aG();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ai silverfishPathSolver = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ai();
   @aBP
   private final arU teleportPadSolver = new arU();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.l creeperRoom = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.l();
   @aBP
   private final arS iceFillSolver = new arS();
   @aBP
   private final arN boulderSolver = new arN();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aq terminalSolver = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aq();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v dungeonProfitCalculator = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v();
   @aBP
   private final FairySoulWaypoints fairySoulWaypoints = new FairySoulWaypoints();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.p gemstoneWaypoints = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.p();
   @aBP
   private final aqP lividHealthDisplayMod = new aqP();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x dungeonSecretWaypoints = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x();
   @aBP
   private final asf skyblockStatsDisplay = new asf();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.N fishingUtilitiesDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.N();
   @aBP
   private final asd dungeonStatsDisplay = new asd();
   @aBP
   private final DwarvenMinesScoreboard dwarvenMinesScoreboard = new DwarvenMinesScoreboard();
   @aBP
   private final apx drillFuelBar = new apx();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.am soulflowShowcase = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.am();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aC voidgloomInfo = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aC();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aE voidgloomNukeTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aE();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.l dwarvenMinesWaypoints = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.l();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.a automatonPartsDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.a();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ad prehistoricEggDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ad();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.s miningPassDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.s();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.h dwarvenMinesMap = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.h();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.e crystalHollowsMap = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.e();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.r metalDetectorDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.r();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.a abilityCooldownTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.a();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.V invincibilityTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.V();
   @aBP
   @aiR
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.f crystalHollowsWaypoints = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.f();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.t pickonimbusDurabilityDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.t();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ay treasureChestHelper = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ay();
   @aBP
   private final aqL dungeonTimers = new aqL();
   @aBP
   private final apX kuudraTimers = new apX();
   @aBP
   private final aqK dungeonScoreCalculator = new aqK();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.D enhancedMinionMenuDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.D();
   @aBP
   private final apQ bingoMod = new apQ();
   @aBP
   private final apV crimsonIsleMap = new apV();
   @aBP
   private final arq jerryBoxCooldownTimer = new arq();
   @aBP
   private final arr jerryBoxTracker = new arr();
   @aBP
   private final ant glowingMushroomHighlight = new ant();
   @aBP
   private final ans endNodeHighlight = new ans();
   @aBP
   private final akJ mobHealthDisplay = new akJ();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.a gemstoneMiningProfit = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.a();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.j powderMiningTracker = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.j();
   @aBP
   private final akK terminalWaypoints = new akK();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.i chumBucketHider = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.i();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.h chatLocation = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.h();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.n disableEndermanTeleportation = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.n();
   @aBP
   public final aou deadCatWaypoints = new aou();
   @aBP
   public final aov enigmaSoulWaypoints = new aov();
   @aBP
   @aiR
   private final aiS exampleMod = new aiS();
   @aBP
   @aiR
   private final aiT exampleGuiComponentMod = new aiT();
   @aBP
   private final ard cropMilestoneTracker = new ard();
   @aBP
   private final arC skillExpTracker = new arC();
   @aBP
   private final arB riftMap = new arB();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.Z lobbyDay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.Z();
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ax toxicArrowPoisonCounter = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ax();
   @aBP
   private final arD totemOfCorruptionTimer = new arD();
   @aBP
   private final aqU blessingDisplay = new aqU();
   @aBP
   @aiR
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ae quiverDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ae();
   @aBP
   @aiR
   private final arf farmingPestTimer = new arf();
   @aBP
   @aiR
   private final ari gardenVisitorDisplay = new ari();
   @aBP
   @aiR
   private final arj pestRepellentDuration = new arj();
   @aBP
   @aiR
   public final arg farmingTracker = new arg();
   @aBP
   @aiR
   public final apT centuryCakeTimer = new apT();
   @aBP
   @aiR
   public final ark pestsHighlight = new ark();
   @aBP
   @aiR
   public final aqO highlightStarredMobs = new aqO();
   @aBP
   @aiR
   public final arv zombieShootout = new arv();
   @aBP
   @aiR
   public final art minesweeper = new art();
   @aBP
   private final aro chestWorth = new aro();
   @aBP
   @aiR
   public final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.al skyblockScoreboard = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.al();
   @aBP
   @aiR
   public final aqX terminalSolvers = new aqX();
   @aBP
   @aiR
   private final aqS spiritBearHighlight = new aqS();
   @aBP
   @aiR
   public final ana clientSideMining = new ana();
   @aBP
   @aiR
   public final amV smoothAote = new amV();
   @aBP
   @aiR
   private final arx glaciteTunnelsWaypoints = new arx();
   @aBP
   public MutableBoolean fancyFont = new MutableBoolean(false);
   @aBP
   public MutableBoolean hidePlayersNearNPCs = new MutableBoolean(false);
   @aBP
   public MutableBoolean hidePlayersInLobby = new MutableBoolean(false);
   @aBP
   public MutableBoolean ignoreItemFrameClicks = new MutableBoolean(false);
   @aBP
   @Deprecated
   public net.badlion.clientcommon.util.az showMagmaBossTimer = new net.badlion.clientcommon.util.az(false);
   @aBP
   @Deprecated
   public MutableBoolean showMagmaBossTimerInOtherGames = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDarkAuctionTimer = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDarkAuctionTimerInOtherGames = new MutableBoolean(false);
   @aBP
   public MutableBoolean showBackpackPreview = new MutableBoolean(false);
   @aBP
   public MutableBoolean showBackpackPreviewShift = new MutableBoolean(false);
   @aBP
   public MutableBoolean makeBackpackInventoriesColored = new MutableBoolean(false);
   @aBP
   public MutableBoolean hideBones = new MutableBoolean(false);
   @aBP
   public MutableBoolean skeletonHelmetBar = new MutableBoolean(false);
   @aBP
   public MutableBoolean avoidBreakingStems = new MutableBoolean(false);
   @aBP
   public MutableBoolean onlyMineOresDeepCavern = new MutableBoolean(false);
   @aBP
   public MutableBoolean stopBowChargeReset = new MutableBoolean(false);
   @aBP
   public MutableBoolean disableEmberRod = new MutableBoolean(false);
   @aBP
   public MutableBoolean dontResetCursorInventory = new MutableBoolean(false);
   @aBP
   public MutableBoolean hideFoodAndArmorBars = new MutableBoolean(false);
   @aBP
   public MutableBoolean hideVanillaHealthBar = new MutableBoolean(false);
   @aBP
   public MutableBoolean showManaBar = new MutableBoolean(false);
   @aBP
   public MutableBoolean showManaText = new MutableBoolean(false);
   @aBP
   public MutableBoolean showHealthBar = new MutableBoolean(false);
   @aBP
   public MutableBoolean showHealthText = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDefenceText = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDefencePercentage = new MutableBoolean(false);
   @aBP
   public MutableBoolean showHealthUpdates = new MutableBoolean(false);
   @aBP
   public MutableBoolean showSpeedPercentage = new MutableBoolean(false);
   @aBP
   public MutableBoolean showCollectionProgress = new MutableBoolean(false);
   @aBP
   public MutableBoolean slayerIndicator = new MutableBoolean(false);
   @aBP
   public MutableBoolean changeBarColorForPotions = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean changeBarColorForAbsorption = new MutableBoolean(false);
   @aBP
   @Deprecated
   public MutableBoolean alertMagmaBoss = new MutableBoolean(false);
   @aBP
   public MutableBoolean alertInventoryFull = new MutableBoolean(false);
   @aBP
   public MutableBoolean alertSummoningEye = new MutableBoolean(false);
   @aBP
   public MutableBoolean alertSpecialZealot = new MutableBoolean(false);
   @aBP
   public aCN alertsColor = new aCN(-43691);
   @aBP
   public MutableBoolean alertStoppedMinions = new MutableBoolean(false);
   @aBP
   public MutableBoolean alertFullMinions = new MutableBoolean(false);
   @aBP
   public aCN minionWarningsColor = new aCN(-43691);
   @aBP
   public MutableDouble warningCooldown = new MutableDouble(4.0);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean showVoidgloomLazerTimer = new MutableBoolean(false);
   @aBP
   public MutableBoolean alertVoidgloomBeacon = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean voidgloomBeaconRedScreen = new MutableBoolean(false);
   @aBP
   public MutableBoolean voidgloomBeaconHighlight = new MutableBoolean(false);
   @aBP
   public aCN voidgloomBeaconColor = new aCN(-855703552);
   @aBP
   public MutableBoolean voidgloomBeaconBeam = new MutableBoolean(false);
   @aBP
   public axJ.b voidgloomBeaconBeamMode = axJ.b.SINGLE;
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean voidgloomBeaconTimer = new MutableBoolean(false);
   @aBP
   public MutableBoolean alertVoidgloomSkull = new MutableBoolean(false);
   @aBP
   public MutableBoolean voidgloomSkullHighlight = new MutableBoolean(false);
   @aBP
   public aCN voidgloomSkullColor = new aCN(-855703552);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showVoidgloomInfo = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean slayerMinibossHighlight = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean slayerMinibossSpawnAlert = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean slayerMinibossSpawnPing = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean slayerAreaMinibossHighlight = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean slayerMinibossDisableWhenBoss = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean colorBlazeSlayer = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean enableSoulflowShowcase = new MutableBoolean(false);
   @aBP
   public MutableBoolean showWitherImpactTimer = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "showWitherImpactTimer"
   )
   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aH.a witherImpactDisplayMode = net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aH.a.FULL;
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "showWitherImpactTimer"
   )
   public MutableBoolean witherImpactHideWhenReady = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "showWitherImpactTimer"
   )
   public MutableBoolean witherImpact1Dp = new MutableBoolean(false);
   @aBP
   public MutableBoolean showLegionCounter = new MutableBoolean(false);
   @aBP
   public MutableBoolean greenEnderChests = new MutableBoolean(false);
   @aBP
   public MutableBoolean dropConfirmation = new MutableBoolean(false);
   @aBP
   public MutableBoolean dropConfirmationInOtherGames = new MutableBoolean(false);
   @aBP
   public MutableBoolean preventDropSellRareItems = new MutableBoolean(false);
   @aBP
   public net.badlion.clientcommon.util.az showEnchantmentsReforges = new net.badlion.clientcommon.util.az(false);
   @aBP
   public MutableBoolean legendarySeaCreatureWarning = new MutableBoolean(false);
   @aBP
   public MutableBoolean onlyBreakLogsPark = new MutableBoolean(false);
   @aBP
   public MutableBoolean bossApproachAlert = new MutableBoolean(false);
   @aBP
   public MutableBoolean disableTeleportPadMessages = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableBaitList = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableAdBlock = new MutableBoolean(false);
   @aBP
   public MutableBoolean enablePetDisplay = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aa.a petDisplayType = net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aa.a.BOTH;
   @aBP
   public MutableDouble hiddenPlayerRadius = new MutableDouble(0.0);
   @aBP
   public MutableBoolean showJacobContestTimer = new MutableBoolean(false);
   @aBP
   public MutableBoolean showJacobContestTimerInOtherGames = new MutableBoolean(false);
   @aBP
   public MutableBoolean showPersonalCompactorPreview = new MutableBoolean(false);
   @aBP
   public MutableBoolean showExpGlobes = new MutableBoolean(false);
   @aBP
   public MutableBoolean betterBatphone = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableBazaarHelper = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableBazaarSuggestions = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableChestWorth = new MutableBoolean(false);
   @aBP
   public aro.b enableChestWorthWhere = aro.b.WHITELIST;
   @aBP
   public MutableBoolean enableBlazeSolver = new MutableBoolean(false);
   @aBP
   public arL.a blazeSolverMode = arL.a.OUTLINE;
   @aBP
   public aCN blazeSmallTextColor = new aCN(-256);
   @aBP
   public aCN blazeLargeTextColor = new aCN(-16711936);
   @aBP
   public MutableBoolean blazeSolverSimpleMode = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "blazeSolverSimpleMode"
   )
   public MutableBoolean blazeSolverRenderLine = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableSilverfishPathSolver = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableTicTacToeSolver = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableTeleportPadSolver = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableIceFillSolver = new MutableBoolean(false);
   @aBP
   public aCN iceFillSolverColor = new aCN(-65536);
   @aBP
   public MutableDouble iceFillSolverLineWidth = new MutableDouble(3.0);
   @aBP
   public MutableBoolean enableBoulderSolver = new MutableBoolean(false);
   @aBP
   public MutableBoolean boulderSolverButtons = new MutableBoolean(false);
   @aBP
   public net.badlion.clientcommon.util.az enableTerminalSolver = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.17",
      bpX = "enableTerminalSolver"
   )
   public net.badlion.clientcommon.util.az terminalSolverHideTooltip = new net.badlion.clientcommon.util.az(true);
   @aBP
   public net.badlion.clientcommon.util.az enableDungeonProfitCalculator = new net.badlion.clientcommon.util.az(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean highlightUnopenedCroesusChests = new MutableBoolean(false);
   @aBP
   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v.a dungeonProfitCalculatorType = net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v.a.LOWEST_BIN;
   @aBP
   public MutableBoolean enableExperimentationSolver = new MutableBoolean(false);
   @aBP
   public MutableBoolean autoAcceptRepartyInvites = new MutableBoolean(false);
   @aBP
   public MutableBoolean realLividTracker = new MutableBoolean(false);
   @aBX(
      bpW = "3.16"
   )
   @aBP
   public MutableBoolean lividTrackerOverwriteColor = new MutableBoolean(false);
   @aBX(
      bpW = "3.16"
   )
   @aBP
   public aCN lividTrackerOverwriteColorColor = new aCN(-16711936);
   @aBP
   public MutableBoolean lividHealthDisplay = new MutableBoolean(false);
   @aBP
   public MutableBoolean lividHealthDisplayOnlyInBossRoom = new MutableBoolean(false);
   @aBX(
      bpW = "3.5"
   )
   @aBP
   public MutableBoolean skyMallBuffWarning = new MutableBoolean(false);
   @aBX(
      bpW = "3.5"
   )
   @aBP
   public MutableBoolean radiusShowcase = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showDwarvenMinesMap = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public aCN dwarvenMinesMapColor = new aCN(-65536);
   @aBP
   public Xv.a lockInventorySlotsKey = Xv.a.KEY_O;
   @aBP
   public gm lockInventorySlotKeybinding = new gm(Xv.a.KEY_O, false, false, false);
   @aBP
   public gm bindInventorySlotKeybinding = new gm();
   @aBP
   public Xv.a repartyKey = Xv.a.KEY_UNKNOWN;
   @aBP
   public gm repartyKeybinding = new gm();
   @aBP
   public gm fairySoulWaypointKeybinding = new gm();
   @aBP
   public gm itemsAndRecipeUiKeybinding = new gm();
   @aBP
   public gm sendChatLocation = new gm();
   @aBP
   public gm chatLocationTemporaryWaypoint = new gm();
   @aBP
   private Set<Integer> lockedSlots = new HashSet<>();
   @aBP
   private Set<Integer> lockedSlotsRift = new HashSet<>();
   @aBP
   private Map<Integer, Integer> boundSlots = new HashMap<>();
   @aBP
   private Map<Integer, Integer> boundSlotsRift = new HashMap<>();
   @aBP
   public MutableBoolean replaceRomanNumerals = new MutableBoolean(false);
   @aBP
   public MutableBoolean showAnvilUses = new MutableBoolean(false);
   @aBP
   public MutableBoolean fishingSoundIndicator = new MutableBoolean(false);
   @aBP
   public MutableBoolean avoidBlinkingNightVision = new MutableBoolean(false);
   @aBP
   public MutableBoolean disableMinionLocationWarning = new MutableBoolean(false);
   @aBP
   public MutableBoolean disableDungeonsNPCMessages = new MutableBoolean(false);
   @aBP
   public net.badlion.clientcommon.util.az preventMovementOnDeath = new net.badlion.clientcommon.util.az(false);
   @aBP
   public MutableBoolean showItemCooldowns = new MutableBoolean(false);
   @aBP
   public MutableBoolean jungleAxeCooldown = new MutableBoolean(false);
   @aBP
   public MutableBoolean hideGreyEnchants = new MutableBoolean(false);
   @aBP
   public MutableBoolean organizeEnchantments = new MutableBoolean(false);
   @aBP
   public MutableBoolean craftingPatterns = new MutableBoolean(false);
   @aBP
   public MutableBoolean itemPickupLog = new MutableBoolean(false);
   @aBP
   public MutableBoolean zealotCounter = new MutableBoolean(false);
   @aBP
   public MutableBoolean zealotCounterNestOnly = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.12"
   )
   public MutableBoolean zealotCounterEndOnly = new MutableBoolean(false);
   @aBP
   public MutableBoolean onlyMineValuablesNether = new MutableBoolean(false);
   @aBP
   public MutableBoolean hidePetHealthBar = new MutableBoolean(false);
   @aBP
   public MutableBoolean disableMagicalSoupMessages = new MutableBoolean(false);
   @aBP
   @Deprecated
   public MutableBoolean hideNightVisionFromTimers = new MutableBoolean(false);
   @aBP
   public MutableBoolean noArrowsLeftAlert = new MutableBoolean(false);
   @aBP
   public MutableBoolean cakeBagPreview = new MutableBoolean(false);
   @aBP
   public MutableBoolean disableSBAMiningMessages = new MutableBoolean(false);
   @aBP
   public MutableBoolean showBrokenFragments = new MutableBoolean(false);
   @aBP
   public MutableBoolean turnBowGreenToxicArrowPoison = new MutableBoolean(false);
   @aBP
   public MutableBoolean toxicArrowPoisonHud = new MutableBoolean(false);
   @aBP
   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ax.a toxicArrowPoisonMode = net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ax.a.FULL;
   @aBP
   public MutableBoolean fancyWarpMenu = new MutableBoolean(false);
   @aBP
   public MutableBoolean fancyWarpMenuDoubleWarp = new MutableBoolean(false);
   @aBP
   public MutableBoolean showPowerOrbStatus = new MutableBoolean(false);
   @aBP
   public MutableBoolean powerOrbDetailedMode = new MutableBoolean(false);
   @aBP
   public MutableBoolean showTotalZealotCount = new MutableBoolean(false);
   @aBP
   public MutableBoolean showSummoningEyeCount = new MutableBoolean(false);
   @aBP
   public MutableBoolean showShowAverageZealotsPerEye = new MutableBoolean(false);
   @aBP
   public MutableBoolean showTickerChargesDisplay = new MutableBoolean(false);
   @aBP
   @Deprecated
   public MutableBoolean showTabEffectTimers = new MutableBoolean(false);
   @aBP
   public MutableBoolean showBirchParkRainmakerTimer = new MutableBoolean(false);
   @aBP
   public MutableBoolean showCombatTimerDisplay = new MutableBoolean(false);
   @aBP
   public MutableBoolean showEndstoneProtectorDisplay = new MutableBoolean(false);
   @aBP
   public MutableBoolean changeZealotColor = new MutableBoolean(false);
   @aBP
   public MutableBoolean itemRarityShowcase = new MutableBoolean(false);
   @aBP
   public MutableBoolean itemRarityShowcaseRounded = new MutableBoolean(true);
   @aBP
   private final MutableBoolean glowingDroppedItems = new MutableBoolean(false);
   @aBP
   public MutableBoolean glowingDungeonTeammates = new MutableBoolean(false);
   @aBP
   public MutableBoolean showGlowingItemsOnIsland = new MutableBoolean(false);
   @aBP
   public MutableBoolean showBaseStatBoost = new MutableBoolean(false);
   @aBP
   public MutableBoolean showBaseStatBoostColorByRarity = new MutableBoolean(false);
   @aBP
   public MutableBoolean showItemDungeonFloor = new MutableBoolean(false);
   @aBP
   public MutableBoolean showRarityUpgraded = new MutableBoolean(false);
   @aBP
   public MutableBoolean showSwordKills = new MutableBoolean(false);
   @aBP
   public MutableBoolean showExpertiseKills = new MutableBoolean(false);
   @aBP
   public MutableBoolean actionsUntilNextLevel = new MutableBoolean(false);
   @aBP
   public MutableBoolean skillPercentageInsteadOfXP = new MutableBoolean(false);
   @aBP
   public MutableBoolean showSkillXPGained = new MutableBoolean(false);
   @aBP
   public MutableBoolean showSkillBar = new MutableBoolean(false);
   @aBP
   public MutableBoolean stopBonzoStaffSounds = new MutableBoolean(false);
   @aBP
   public MutableBoolean healingCircleOverlay = new MutableBoolean(false);
   @aBP
   public MutableBoolean hideOtherPlayersPresents = new MutableBoolean(false);
   @aBP
   public MutableBoolean easierPresentOpening = new MutableBoolean(false);
   @aBP
   public MutableBoolean compactTabList = new MutableBoolean(false);
   @aBP
   public MutableBoolean muteFishHat = new MutableBoolean(false);
   @aBP
   public MutableBoolean muteStereoPants = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDungeonRoomName = new MutableBoolean(false);
   @aBP
   @Deprecated
   public MutableBoolean rotateMap = new MutableBoolean(false);
   @aBP
   @Deprecated
   public MutableBoolean rotateMapAroundPlayer = new MutableBoolean(false);
   @aBP
   @Deprecated
   public MutableDouble mapZoom = new MutableDouble(1.0);
   @aBP
   @Deprecated
   public MutableBoolean showPlayerHeadsOnMap = new MutableBoolean(false);
   @aBP
   public MutableBoolean criticalDungeonTeammates = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public MutableBoolean dungeonTeamNameHighlight = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDungeonMilestoneDisplay = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDungeonCollectedEssencesDisplay = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showScathaCounterHud = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean scathaCounterCooldown = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean scathaCounterSinceLastPet = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean scathaCounterSinceLastScatha = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean scathaCounterTimeFarming = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean scathaCounterScathaStreak = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean scathaCounterTimeAndWall = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean scathaCounterSpawnsTable = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean scathaCounterPetsCounter = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showEssenceHud = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public aCN showEssenceHudColor = new aCN(-1);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean essenceHudIslandSpecific = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showWitherEssenceInHud = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showSpiderEssenceInHud = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showUndeadEssenceInHud = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showDragonEssenceInHud = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showGoldEssenceInHud = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showDiamondEssenceInHud = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showIceEssenceInHud = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.3"
   )
   public MutableBoolean showCrimsonEssenceInHud = new MutableBoolean(true);
   @aBP
   public MutableBoolean showDungeonDeathCounter = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDungeonSecretDisplay = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDungeonsHealerCooldownDisplay = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableTriviaAskerSolver = new MutableBoolean(false);
   @aBP
   public MutableBoolean showBoosterCookieTimer = new MutableBoolean(false);
   @aBP
   public MutableBoolean boosterCookieTimeLimit = new MutableBoolean(false);
   @aBP
   public MutableBoolean showBuildersWandOverlay = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean showBuildersRulerOverlay = new MutableBoolean(false);
   @aBP
   public MutableBoolean showRockPetCounter = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDolphinPetCounter = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDragonTracker = new MutableBoolean(false);
   @aBP
   public MutableBoolean showDragonTrackerNestOnly = new MutableBoolean(false);
   @aBP
   public MutableBoolean dragonTrackerColorByRarity = new MutableBoolean(true);
   @aBP
   public MutableBoolean enableWeirdosRiddleSolver = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableWaterRoomSolver = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "enableWaterRoomSolver"
   )
   public MutableBoolean enableWaterRoomAdvancedSolver = new MutableBoolean(false);
   @aBP
   public MutableBoolean waterPuzzleRenderLever = new MutableBoolean(false);
   @aBP
   public MutableBoolean findFairySouls = new MutableBoolean(false);
   @aBP
   public MutableBoolean renderFairySoulBeam = new MutableBoolean(true);
   @aBP
   public MutableBoolean secretRoutesEnabled = new MutableBoolean(false);
   @aBP
   public MutableBoolean defaultSecretRoutesEnabled = new MutableBoolean(true);
   @aBP
   public MutableBoolean secretRoutesNamesAtStart = new MutableBoolean(false);
   @aBP
   public aCN secretRoutesNameColor = new aCN(-65536);
   @aBP
   public MutableBoolean secretRoutesAllowPearling = new MutableBoolean(false);
   @aBP
   public MutableBoolean secretRoutesDisableHelpText = new MutableBoolean(false);
   @aBP
   public amm secretRoutesPathType = amm.PARTICLES;
   @aBP
   public MutableBoolean secretRoutesDisableSuperboom = new MutableBoolean(false);
   @aBP
   public MutableBoolean secretRoutesDisableBlock = new MutableBoolean(false);
   @aBP
   public MutableBoolean secretRoutesDisableLever = new MutableBoolean(false);
   @aBP
   public MutableBoolean secretRoutesDisableEtherwarp = new MutableBoolean(false);
   @aBP
   public MutableBoolean secretRoutesDisableSecret = new MutableBoolean(false);
   @aBP
   public MutableBoolean secretRoutesDisableMisc = new MutableBoolean(false);
   @aBP
   public MutableBoolean secretRoutesDisablePearls = new MutableBoolean(false);
   @aBP
   public MutableBoolean dungeonSecretDisplay = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretDisplayFairysouls = new MutableBoolean(true);
   @aBP
   public MutableBoolean dungeonSecretDisplayBeam = new MutableBoolean(true);
   @aBP
   public MutableBoolean dungeonSecretDisplayBeamThroughWalls = new MutableBoolean(true);
   @aBP
   public MutableBoolean dungeonSecretDisplayName = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretDisplayHideClaimedFairysouls = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretDisplayBetterFit = new MutableBoolean(false);
   @aBP
   public MutableDouble dungeonSecretWaypointsOpacity = new MutableDouble(0.5);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretWaypointsHideLever = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretWaypointsHideEntrance = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.18",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretWaypointsHideSuperboom = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretWaypointsBeacon = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretWaypointsOutLines = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretDisplayHighlightWholeCrypt = new MutableBoolean(false);
   @aBP
   public MutableBoolean hideNonCrits = new MutableBoolean(false);
   @aBP
   public MutableBoolean formatDamage = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.12"
   )
   public MutableBoolean updatedCropHitboxes = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.12"
   )
   public MutableBoolean updatedCropHitboxesInOtherGames = new MutableBoolean(false);
   @aBP
   public MutableBoolean dungeonPartyMembersStats = new MutableBoolean(false);
   @aBP
   public aCN dungeonSecretTextColor = new aCN(-1);
   @aBP
   public aCN dungeonSecretBGColor = new aCN(-1);
   @aBP
   public gm removeDungeonEntranceWaypoint = new gm(Xv.a.KEY_UNKNOWN, false, false, false);
   @aBP
   @aBX(
      bpW = "3.7",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean dungeonSecretPartySupport = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showDwarvenMinesWaypoints = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showTreasureChestHelper = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showTreasureChestHelper"
   )
   public MutableBoolean treasureChestReplaceParticles = new MutableBoolean(false);
   @aBP
   public MutableBoolean dwarvenMinesWaypointsBadlionFont = new MutableBoolean(false);
   @aBP
   public aCN dwarvenMinesWaypointBackground = new aCN(1744830464, true);
   @aBP
   public aCN dwarvenMinesWaypointText = new aCN(-16727809);
   @aBP
   public gm dwarvenMinesWaypointToggle = new gm(Xv.a.KEY_UNKNOWN, false, false, false);
   @aBP
   public MutableBoolean dwarvenMinesWaypointsDynamicColor = new MutableBoolean(true);
   @aBP
   public aCN dwarvenMinesWaypointsDistanceColor = new aCN(-16727809);
   @aBP
   public MutableBoolean dwarvenMinesWaypointsTextShadow = new MutableBoolean(true);
   @aBP
   public MutableBoolean dwarvenMinesWaypointsFocusOnAim = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showAutomatonParts = new MutableBoolean(false);
   @aBP
   public MutableBoolean showAutomatonPartsMessage = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showPrehistoricEggSteps = new MutableBoolean(false);
   @aBP
   public MutableBoolean prehistoricDynamicColor = new MutableBoolean(true);
   @aBP
   public aCN prehistoricTextColor = new aCN();
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showMiningPass = new MutableBoolean(false);
   @aBP
   public MutableBoolean dynamicMiningPassColor = new MutableBoolean(true);
   @aBP
   public aCN miningPassColor = new aCN();
   @aBP
   public MutableBoolean digitalMiningPassFormat = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean wormSpawnWarning = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean minesOfDivanMetalDetectorHelper = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean minesOfDivanAllToolsAlert = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean enableBreadCrumbs = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableFerocityIndicator = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableFerocityEnderman = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableFerocityDamageBoost = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableFerocityDecimal = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableBreadCrumbsOnlyDwarvenMines = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableBreadCrumbsOnlyCrystalHollows = new MutableBoolean(false);
   @aBP
   public MutableBoolean breadCrumbsLine = new MutableBoolean(false);
   @aBP
   public MutableDouble breadCrumbsLineThickness = new MutableDouble(2.0);
   @aBP
   public aCN breadCrumbsLineColor = new aCN(-1427749597);
   @aBP
   public MutableDouble breadCrumbsSize = new MutableDouble(0.2);
   @aBP
   public MutableDouble breadCrumbsDuration = new MutableDouble(30.0);
   @aBP
   public MutableDouble breadCrumbsDistance = new MutableDouble(5.0);
   @aBP
   public aCN breadCrumbsColor = new aCN(-1427749597);
   @aBX(
      bpW = "3.6"
   )
   @aBP
   public MutableBoolean mythologicalRitualRedParticles = new MutableBoolean(false);
   @aBX(
      bpW = "3.6"
   )
   @aBP
   public MutableBoolean mythologicalRitualAnnounceMythosLoot = new MutableBoolean(false);
   @aBX(
      bpW = "3.6"
   )
   @aBP
   public MutableBoolean mythologicalRitualShowBurrowInChat = new MutableBoolean(false);
   @aBX(
      bpW = "3.6"
   )
   @aBP
   public MutableBoolean mythologicalRitualPingNearbyParticles = new MutableBoolean(false);
   @aBX(
      bpW = "3.6"
   )
   @aBP
   public MutableBoolean mythologicalRitualShowWaypoints = new MutableBoolean(false);
   @aBX(
      bpW = "3.15"
   )
   @aBP
   public MutableBoolean mythologicalRitualShowGuess = new MutableBoolean(false);
   @aBP
   public gm mythologicalRitualGuessWarp = new gm();
   @aBX(
      bpW = "3.15"
   )
   @aBP
   public MutableBoolean mythologicalRitualGiaShield = new MutableBoolean(false);
   @aBX(
      bpW = "3.6"
   )
   @aBP
   public MutableFloat mythologicalRitualSoundVolume = new MutableFloat(-10.0F);
   @aBX(
      bpW = "3.6"
   )
   @aBP
   public MutableBoolean showCrystalHollowsWaypoints = new MutableBoolean(false);
   @aBX(
      bpW = "3.7"
   )
   @aBP
   public MutableBoolean showCrystalHollowsMap = new MutableBoolean(false);
   @aBP
   public MutableBoolean showCrystalHollowsWaypointOnMap = new MutableBoolean(false);
   @aBP
   public MutableBoolean automaticallyAddWaypoints = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.7"
   )
   public MutableBoolean showPickonimbusDurability = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.7",
      bpX = "showPickonimbusDurability"
   )
   public MutableBoolean showPickonimbusDurabilityBar = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.7",
      bpX = "showPickonimbusDurability"
   )
   public MutableBoolean showPickonimbusDurabilityDisplay = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.7",
      bpX = "showPickonimbusDurability"
   )
   public MutableBoolean showPickonimbusDurabilityDisplayWhenHeld = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.7"
   )
   public MutableBoolean enableDungeonTimers = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.7",
      bpX = "enableDungeonTimers"
   )
   public MutableBoolean dungeonTimersNewBestMessage = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.7",
      bpX = "enableDungeonTimers"
   )
   public MutableBoolean dungeonTimersShowStats = new MutableBoolean(false);
   @aBP
   public akI selectedTimer = akI.BLOOD_OPEN;
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableKuudraTimers = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.7"
   )
   public MutableBoolean enableDungeonScoreCalculator = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public aqK.b scoreCalculatorRenderMode = aqK.b.FULL;
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean send270ScoreAlert = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean send300ScoreAlert = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean send270ScoreChat = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean send300ScoreChat = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public String send270ScoreChatMessage = "270 Score!";
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public String send300ScoreChatMessage = "300 Score!";
   @aBP
   @aBX(
      bpW = "3.7",
      bpX = "enableDungeonScoreCalculator"
   )
   public aCN dungeonScoreCalculatorColor = new aCN(WY.AQUA.getModColor().Ay());
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableChumBucketHider = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableChumBucketHiderShowBucket = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableChumBucketHiderShowWhenLooking = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   public MutableBoolean enableItemsUi = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.8",
      bpX = "enableItemsUi"
   )
   public nJ itemUiDisplayType = nJ.PAGINATION;
   @aBP
   @aBX(
      bpW = "3.9",
      bpX = "enableItemsUi"
   )
   public MutableBoolean itemsUiDisplayCosmetics = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   public MutableBoolean enhancedMinionMenu = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   public MutableBoolean bingoHelper = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.9"
   )
   public MutableBoolean bingoHelperShowOnlyInBingo = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8"
   )
   public MutableBoolean enableCrimsonIsleMap = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8",
      bpX = "enableCrimsonIsleMap"
   )
   public aCN crimsonMapMarkerColor = new aCN(WY.DARK_RED.getModColor().Ay());
   @aBP
   @aBX(
      bpW = "3.8",
      bpX = "enableCrimsonIsleMap"
   )
   public MutableDouble crimsonMapMarkerScale = new MutableDouble(1.0);
   @aBP
   @aBX(
      bpW = "3.8.1"
   )
   public MutableBoolean alertFirePillar = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8.1"
   )
   public MutableBoolean firePillarRedScreen = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8.1"
   )
   public MutableBoolean firePillarHighlight = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8.1",
      bpX = "firePillarHighlight"
   )
   public aCN firePillarHighlightColor = new aCN(-855703552);
   @aBP
   @aBX(
      bpW = "3.8.1"
   )
   public MutableBoolean alertFirePit = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8.1"
   )
   public MutableBoolean firePitRedScreen = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8.1"
   )
   public MutableBoolean firePitHighlight = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.8.1",
      bpX = "firePitHighlight"
   )
   public aCN firePitHighlightColor = new aCN(-855703552);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   public MutableBoolean hideFishingRods = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   public MutableBoolean enableFishTracker = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.10",
      bpX = "enableFishTracker"
   )
   public MutableBoolean playFishNotificationSound = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.10",
      bpX = "enableFishTracker"
   )
   public net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b fishTrackerMarker = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b.EXCLAMATION_MARK;
   @aBP
   @aBX(
      bpW = "3.10"
   )
   public MutableBoolean jerrySpawnAlert = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   public MutableBoolean jerrySpawnTracker = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.10"
   )
   public MutableBoolean jerrySpawnCooldown = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean showEtherwarpOverlay = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showEtherwarpOverlay"
   )
   public aCN etherwarpOverlayAllowed = new aCN(-872349952);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showEtherwarpOverlay"
   )
   public aCN etherwarpOverlayDenied = new aCN(-855703552);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public MutableBoolean showGyroOverlay = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "showGyroOverlay"
   )
   public aCN gyroOverlayColor = new aCN(-872349952);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableSendChatLocation = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableChatLocationWaypoints = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableAddOwnChatLocation = new MutableBoolean(true);
   @aBP
   public MutableDouble waypointLength = new MutableDouble(1.0);
   @aBP
   public String sendChatLocationCommand = "sendlocation";
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public MutableBoolean enableDisableEndermanTeleportation = new MutableBoolean(false);
   @aBP
   public Xv.a removeDungeonEntranceWaypointKey = Xv.a.KEY_UNKNOWN;
   @aBP
   @Deprecated
   public aCN magmaBossTimerColor = new aCN(-1);
   @aBP
   public aCN darkAuctionTimerColor = new aCN(-1);
   @aBP
   public aCN jacobsContestTimerColor = new aCN(-1);
   @aBP
   public aCN fairySoulWaypointColor = new aCN(1358916020);
   @aBP
   public aCN radiusShowcaseColor = new aCN(1090473293);
   @aBP
   public WY healthBarColor = WY.RED;
   @aBP
   public WY healthTextBarColor = WY.RED;
   @aBP
   public WY healthUpdatesBarColor = WY.WHITE;
   @aBP
   public WY manaBarColor = WY.BLUE;
   @aBP
   public WY manaTextBarColor = WY.BLUE;
   @aBP
   public WY defenceTextBarColor = WY.GREEN;
   @aBP
   public WY defencePercentageBarColor = WY.GREEN;
   @aBP
   public WY speedPercentageBarColor = WY.WHITE;
   @aBP
   public WY skillBarColor = WY.AQUA;
   @aBP
   public WY skillTextBarColor = WY.AQUA;
   @aBP
   public WY triviaChatHighlightColor = WY.DARK_RED;
   @aBP
   public WY triviaHoloHighlightColor = WY.DARK_RED;
   @aBP
   public aCN slayerIndicatorBarColor = new aCN(-1);
   @aBP
   public aCN zealotCounterModColor = new aCN(-1);
   @aBP
   public aCN totalZealotCountColor = new aCN(-1);
   @aBP
   public aCN summoningEyeCountColor = new aCN(-1);
   @aBP
   public aCN showAverageZealotsPerEyeColor = new aCN(-1);
   @aBP
   @Deprecated
   public aCN tabEffectTimersColor = new aCN(-1);
   @aBP
   public aCN birchParkRainmakerTimerColor = new aCN(-1);
   @aBP
   public aCN combatTimerDisplayColor = new aCN(-1);
   @aBP
   public aCN endstoneProtectorDisplayColor = new aCN(-1);
   @aBP
   public aCN waterPathColor = new aCN(-16711936).dL(0.3F);
   @aBP
   public aCN baitListColor = new aCN(-1);
   @aBP
   public aCN weirdosChestBorderColor = new aCN(-16711936).dL(0.5F);
   @aBP
   public WY showBaseStatBoostColor = WY.RED;
   @aBP
   public WY showExpertiseKillsColor = WY.RED;
   @aBP
   public WY showItemDungeonFloorColor = WY.RED;
   @aBP
   public WY showSwordKillsColor = WY.RED;
   @aBP
   public WY showRarityUpgradedColor = WY.LIGHT_PURPLE;
   @aBP
   public ais.a damageFormat = ais.a.ROUNDED;
   @Deprecated
   @aBP
   public MutableDouble damageFormatDecimalPoint = new MutableDouble(2.0);
   @aBP
   public aCN healingCircleOverlayColor = new aCN(-1);
   @aBP
   public aCN dungeonMapBorderColor = new aCN(-1);
   @aBP
   public aCN collectedEssencesDisplayColor = new aCN(-1);
   @aBP
   public aCN dungeonDeathCounterColor = new aCN(-1);
   @aBP
   public aCN dungeonMilestoneColor = new aCN(-12910787);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showDungeonMilestoneDisplay"
   )
   public aCN dungeonMilestoneValueColor = new aCN(-256);
   @aBP
   public aCN dungeonSecretsColor = new aCN(-1);
   @aBP
   public aCN showBuildersWandOverlayColor = new aCN(Integer.MAX_VALUE);
   @aBP
   public aCN dragonTrackerColor = new aCN(-1);
   @aBP
   public aCN changeZealotColorColor = new aCN(-65281);
   @aBP
   public aCN changeEnderchestColor = new aCN(-16711936);
   @aBP
   public aCN expGlobeInnerColor = new aCN(-16777216);
   @aBP
   public aCN expGlobeExpColor = new aCN(-16711933);
   @aBP
   public aCN expGlobeBorderColor = new aCN(-16777216);
   @aBP
   public aCN healersHudHeaderColor = new aCN(-1);
   @aBP
   public aCN healersHudNamesColor = new aCN(-1);
   @aBP
   public aCN healersHudCooldownColor = new aCN(-3726080);
   @aBP
   public aCN healersHudReviveReadyColor = new aCN(-16711936);
   @aBP
   public aCN teleportPadSolverOutlineColor = new aCN(-855703552);
   @aBP
   public aCN teleportPadSolverCorrectColor = new aCN(-872349952);
   @aBP
   public aCN boosterCookieTimerColor = new aCN(-1);
   @aBP
   public aCN tictactoeIndicatorColor = new aCN(1086849279);
   @aBP
   public aCN boulderSolverIndicatorColor = new aCN(1086849279);
   @aBP
   public aCN terminalSolverIndicatorColor = new aCN(-1056899073);
   @aBP
   public aCN terminalSolverArrowPuzzleTextColor = new aCN(-65536);
   @aBP
   @aBX(
      bpW = "4.4.1"
   )
   public MutableBoolean terminalSolverArrowPuzzleCancelMisclicks = new MutableBoolean(true);
   @aBP
   public aCN experimentationSolverColor = new aCN(-1043857153);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final aCN showBuildersRulerOverlayColor = new aCN(2130771712);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final aCN showBuildersRulerOverlayRemoveColor = new aCN(2147418112);
   @aBP
   public MutableInt hoursLeftToShowCookieTimer = new MutableInt(336);
   @aBP
   @aBX(
      bpW = "3.13"
   )
   public final MutableBoolean guiSearch = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.13"
   )
   public final aCN guiSearchColor = new aCN(-1711341568);
   @aBP
   private boolean migratedKeys = false;
   @aBP
   public MutableBoolean jungleAxeTreecapitatorIndicator = new MutableBoolean(false);
   @aBP
   @Deprecated
   public MutableBoolean auctionHouse = new MutableBoolean(false);
   @aBP
   public MutableBoolean playerViewer = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean puzzlerSolver = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public aCN puzzlerSolverColor = new aCN(-16711936);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showGemstoneBuffs = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showPowerScrollBuffs = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean alwaysShowItemBuffs = new MutableBoolean(false);
   @aBP
   public gm showGemstoneOrPowerScrollKeybind = new gm(Xv.a.KEY_LSHIFT, false, false, false);
   @aBP
   @aBX(
      bpW = "3.6"
   )
   public MutableBoolean showAbilityCooldownTimer = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "showAbilityCooldownTimer"
   )
   public MutableBoolean abilityCooldownItem = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "showAbilityCooldownTimer"
   )
   public MutableBoolean abilityCooldownDynamicColor = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "showAbilityCooldownTimer"
   )
   public aCN abilityCooldownColor = new aCN();
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "showAbilityCooldownTimer"
   )
   public MutableBoolean hideCooldownMessages = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.6"
   )
   public MutableBoolean dungeonBlockColors = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "dungeonBlockColors"
   )
   public aCN cracakedStoneBrickColor = new aCN(-16711681);
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "dungeonBlockColors"
   )
   public aCN batColor = new aCN(-15925504);
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "dungeonBlockColors"
   )
   public aCN chestColor = new aCN(-16711936);
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "dungeonBlockColors"
   )
   public aCN trappedChestColor = new aCN(-59392);
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "dungeonBlockColors"
   )
   public aCN tripwireColor = new aCN(-59392);
   @aBP
   @aBX(
      bpW = "3.6",
      bpX = "dungeonBlockColors"
   )
   public aCN dispenserColor = new aCN(-59392);
   @aBP
   public aCN gemstonesWaypointBackground = new aCN(1744830464, true);
   @aBP
   public aCN gemstonesWaypointText = new aCN(-16727809);
   @aBP
   public Set<String> dungeonRoutesRoomWhitelist = new HashSet<>();
   @aBP
   public Set<String> dungeonRoutesRoomBlacklist = new HashSet<>();
   @aBP
   public Map<String, Set<ajY>> profileEnabledChallenges = new HashMap<>();
   @aBP
   public Map<String, Set<String>> profileUnlockedItems = new HashMap<>();
   @aBP
   public aCN jungleAxeAOEIndicatorColor = new aCN(-2147418128);
   @aBP
   @Deprecated
   public gm activateAuctionHouse = new gm(Xv.a.KEY_I, false, false, false);
   @aBP
   public gm activatePlayerViewer = new gm();
   @aBP
   public Xv.a activateKey = Xv.a.KEY_I;
   @aBP
   public MutableBoolean useCustomEnchantColors = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5",
      bpX = "dungeonSecretDisplay"
   )
   public MutableBoolean customDungeonWaypointColors = new MutableBoolean(false);
   @aBP
   public List<net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.d> customDungeonWaypointColorList = new ArrayList<>();
   @aBP
   @aBX(
      bpW = "3.5"
   )
   public MutableBoolean showItemPriceInfo = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.7"
   )
   public MutableBoolean showItemPriceWithKeybind = new MutableBoolean(false);
   @aBP
   public gm showItemStackPrice = new gm(Xv.a.KEY_LSHIFT, false, false, false);
   @aBP
   @Deprecated
   public gm showItemPriceKeybind = new gm(Xv.a.KEY_UNKNOWN, false, false, false);
   @aBP
   public MutableBoolean showGemstoneOrPowerScrollInfo = new MutableBoolean(false);
   @aBP
   @Deprecated
   public MutableBoolean isShowItemStackPrice = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K.a itemStackPriceMode = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K.a.KEYBIND;
   @aBP
   public aCN defaultEnchantColor = new aCN(-11184641);
   @aBP
   public aCN globalHyperMaxColor = new aCN(this.defaultEnchantColor.Ay());
   @aBP
   public aCN globalMaxColor = new aCN(this.defaultEnchantColor.Ay());
   @aBP
   public aCN globalColor = new aCN(this.defaultEnchantColor.Ay());
   @aBP
   private final arP experimentationTableSolver = new arP();
   @aBP
   @aBX(
      bpW = "3.6"
   )
   public MutableBoolean partyFinderInfo = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.6"
   )
   public MutableBoolean partyShowPlayers = new MutableBoolean(true);
   @aBX(
      bpW = "3.13"
   )
   @aBP
   public MutableBoolean allPagesMenu = new MutableBoolean(false);
   @aBP
   public gm openPagesMenu = new gm();
   @aBP
   @aBX(
      bpW = "3.13"
   )
   public MutableBoolean hidePlayersNearFishingBob = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.13"
   )
   public MutableDouble hidePlayersNearFishingBobRadius = new MutableDouble(5.0);
   @aBP
   @aBX(
      bpW = "3.13"
   )
   public MutableBoolean trackGemstoneMine = new MutableBoolean(false);
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.n gemstoneMineTracker = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.n();
   @aBP
   @aBX(
      bpW = "3.13"
   )
   public MutableBoolean enableGemstoneWaypoints = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   @Deprecated
   public MutableBoolean hyperionBrokenAlert = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean showKuudraDropshipAlert = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.2"
   )
   public MutableBoolean showKuudraSupplyWaypoints = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.2"
   )
   public MutableBoolean showKuudraSupplyPiles = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.2"
   )
   public MutableBoolean kuudraCleanVisuals = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.2"
   )
   public MutableBoolean kuudraFreshToolsVisual = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.2"
   )
   public MutableBoolean showKuudraPearlMarkers = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.2.1"
   )
   public MutableBoolean showKuudraHp = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean highlightGlowingMushrooms = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "highlightGlowingMushrooms"
   )
   public aCN glowingMushroomColor = new aCN(-16711936);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean highlightEnderNodes = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "highlightEnderNodes"
   )
   public aCN endNodeColor = new aCN(1996553984);
   @aBX(
      bpW = "3.15"
   )
   @aBP
   public MutableBoolean showM3GuardianHp = new MutableBoolean(false);
   @aBX(
      bpW = "3.15"
   )
   @aBP
   public MutableBoolean showM7DragonHp = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean m7p5DragonBoxes = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean m7ptDragonNearAlert = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean m7p5DragonCountdown = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean m7p5DragonAlert = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean m7p5RelicWaypoints = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean m7p5DimensionalSlash = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean disableRandomBossbarsF7 = new MutableBoolean(true);
   @aBX(
      bpW = "3.15"
   )
   @aBP
   public MutableBoolean showDungeon3FireFreezeTimer = new MutableBoolean(false);
   @aBX(
      bpW = "3.15"
   )
   @aBP
   public MutableBoolean showDungeon4BearSpawnTimer = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public MutableBoolean showPowderMiningTracker = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean showGemstoneMiningProfit = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showGemstoneMiningProfit"
   )
   public MutableBoolean gemstoneMiningProfitUseNpcPrice = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showGemstoneMiningProfit"
   )
   public WY gemstoneMiningProfitKeyColor = WY.GOLD;
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showGemstoneMiningProfit"
   )
   public WY gemstoneMiningProfitValueColor = WY.WHITE;
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean crimsonMinibossRespawnNotif = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean showTerminalWaypoints = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showTerminalWaypoints"
   )
   public aCN terminalWaypointsColor = new aCN(-16711936);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public arm fishingRodCastTimer = new arm();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public arn fullThunderBottleWarning = new arn();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableFishBobTimer = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.4.2"
   )
   public MutableBoolean showFishBobTimerOnBob = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean showFishBobTimerHUD = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public aCN fishBobPrefixColor = new aCN();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public aCN fishBobTimerTextColor = new aCN();
   @aBP
   @aBX(
      bpW = "4.4.2"
   )
   public MutableBoolean showFishBobTimerHudPrefix = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean inventoryButtonsEnabled = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "inventoryButtonsEnabled"
   )
   public ArrayList<String> inventoryButtonItems = new ArrayList<>();
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "inventoryButtonsEnabled"
   )
   public ArrayList<String> inventoryButtonCommands = new ArrayList<>();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean showFallenStarTimer = new MutableBoolean();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean showFallenStarTimerInOtherGames = new MutableBoolean();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public aCN showFallenStarTimerColor = new aCN();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.m fallenStarTimer = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.m();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean shareItemInfo = new MutableBoolean(true);
   @aBP
   private final net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ab potionEffectsDisplay = new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ab();
   @aBP
   private final arG slayerTimer = new arG();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableSlayerTimer = new MutableBoolean();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableSlayerTimerHUD = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean sendSlayerTimerMessages = new MutableBoolean();
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public WY slayerTimerTitleColor = WY.DARK_AQUA;
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public WY slayerTimerPrefixColor = WY.AQUA;
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public WY slayerTimerStatColor = WY.GRAY;
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean highlightTrashDungeonsLootInTrade = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public aCN highlightTrashDungeonsLootColor = new aCN(-16711681);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean warpTabComplete = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableStatsCommands = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public MutableBoolean enableBloodCampAssist = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "enableBloodCampAssist"
   )
   public MutableBoolean bloodCampAssistShowPingBox = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "enableBloodCampAssist"
   )
   public MutableBoolean bloodCampAssistShowLine = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public MutableBoolean enableTerracorraRespawnTimer = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean locationShareShareSlayers = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean locationShareShareVanquishers = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean locationShareShareInquisitors = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean locationShareAlertOnInquis = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean blockZapperBuilderRulerTimer = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean showTerminalCompletionCounts = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean showDenRainTimer = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean showDenThunderTimer = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "showDenRainTimer"
   )
   public final MutableBoolean showDenRainTimerBackground = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "showDenRainTimer"
   )
   public final MutableBoolean showDenRainTimerOnlyInDen = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean dojoMasteryHelper = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "dojoMasteryHelper"
   )
   public final MutableBoolean dojoMasteryHelperGreen = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean dojoDisciplineHelper = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean dojoTenacityHelper = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean dojoControlHelper = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "dojoControlHelper"
   )
   public final MutableBoolean dojoControlHelperPingAccounting = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "dojoControlHelper"
   )
   public final MutableBoolean dojoControlHelperHighlightHover = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean dojoSwiftnessHelper = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean easyVisitorBzGrabEnabled = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean showPotionOverlay = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showPotionOverlay"
   )
   public final MutableBoolean showPotionOverlayBackground = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showPotionOverlay"
   )
   public final MutableBoolean potionOverlayRomanNumerals = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15",
      bpX = "showPotionOverlay"
   )
   public final MutableBoolean potionOverlayShowDisabled = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.15"
   )
   public final MutableBoolean warningWhenPotionsEnding = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean showHostageWaypoints = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean customStorageOverlay = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "customStorageOverlay"
   )
   public final MutableBoolean storageMenuAnimationsEnabled = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "customStorageOverlay"
   )
   public final MutableInt storageMenuChestsPerRow = new MutableInt(1);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "customStorageOverlay"
   )
   public final MutableInt storageMenuHeight = new MutableInt(1);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "customStorageOverlay"
   )
   public final MutableInt storageMenuStyle = new MutableInt(0);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "customStorageOverlay"
   )
   public final MutableInt storageOverlayTheme = new MutableInt(0);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "customStorageOverlay"
   )
   public final MutableBoolean storageOverlayAutofocusInputbox = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16",
      bpX = "customStorageOverlay"
   )
   public final MutableInt storageOverlayLockedSlots = new MutableInt(0);
   @aBP
   @aBX(
      bpW = "3.18",
      bpX = "customStorageOverlay"
   )
   public final MutableInt storageOverlayScale = new MutableInt(0);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean fossilExcavatorSolverEnabled = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean middleClickSkyblockGuis = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.16"
   )
   public final MutableBoolean toxicRainSlimeRecolor = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean calcInSigns = new MutableBoolean(true);
   @aBP
   public final Deque<String> pastAhSearches = new ArrayDeque<>();
   @aBP
   public final Deque<String> pastBzSearches = new ArrayDeque<>();
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean betterBzAhSearch = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean mirrorVerseSolverEnabled = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean twoPlayerEnigmaPuzzleEnabled = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean riftOrbHelper = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean mushroomCollectHelperEnabled = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean riftTerminalHelper = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean riftEnigmaSoulWaypoints = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean riftDeadCatWaypoints = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean riftButtonsHelper = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public final MutableBoolean enableRiftTimerBar = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public WY riftTimerBarColor = WY.LIGHT_PURPLE;
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public MutableBoolean enableRiftTimerText = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public WY riftTimerTextColor = WY.LIGHT_PURPLE;
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public MutableBoolean hideExperienceBarInRift = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public MutableBoolean hideHealthBarInRift = new MutableBoolean(true);
   @aBP
   public MutableBoolean hideVanillaHealthBarInRift = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public MutableBoolean riftOdonataHighlight = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public MutableBoolean riftRuneTreeSolver = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public MutableBoolean riftLeechSafe = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean glacialMineshaftCorpseLocations = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public MutableBoolean enableCropMilestoneTracker = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public MutableBoolean enableExpTracker = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.2"
   )
   public MutableBoolean enableSkymartCopperValues = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.2"
   )
   public MutableBoolean enableVisitorCopperValues = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.17"
   )
   public gm resetCropMilestoneTracker = new gm();
   @aBX(
      bpW = "3.18"
   )
   @aBP
   public MutableBoolean showRiftMap = new MutableBoolean(false);
   @aBX(
      bpW = "3.18"
   )
   @aBP
   public MutableDouble riftMapMarkerScale = new MutableDouble(1.0);
   @aBP
   public aCN riftMapMarkerColor = new aCN(-1);
   @aBX(
      bpW = "4.2"
   )
   @aBP
   public MutableBoolean enableLobbyDay = new MutableBoolean(false);
   @aBX(
      bpW = "4.2"
   )
   @aBP
   public MutableBoolean enableTitaniumAlert = new MutableBoolean(false);
   @aBX(
      bpW = "4.12"
   )
   @aBP
   public final MutableBoolean mouseLock = new MutableBoolean(false);
   @aBX(
      bpW = "4.4.2"
   )
   @aBP
   public final MutableBoolean mouseLockScatha = new MutableBoolean(false);
   @aBX(
      bpW = "4.12"
   )
   @aBP
   public final aCN mouseLockWarningColor = new aCN(-65536);
   @aBP
   public final are mouseLockMod = new are();
   @aBX(
      bpW = "4.2"
   )
   @aBP
   public final MutableBoolean invinciblilityHud = new MutableBoolean(false);
   @aBX(
      bpW = "4.2"
   )
   @aBP
   public final MutableBoolean invinciblilityHudPheonixPetOnlyWhenEquipped = new MutableBoolean(true);
   @aBX(
      bpW = "4.2"
   )
   @aBP
   public final MutableBoolean invinciblilityHudHideWhenReady = new MutableBoolean(false);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean smallPlayersEnabled = new MutableBoolean(false);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean smallPlayersSelfEnabled = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableFloat smallPlayersSelfScale = new MutableFloat(0.5F);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean smallPlayersOthersEnabled = new MutableBoolean(true);
   @aBX(
      bpW = "4.3.2"
   )
   @aBP
   public final MutableBoolean smallPlayersNoNpcs = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableFloat smallPlayersOthersScale = new MutableFloat(0.5F);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean corruptionTotemTimerEnabled = new MutableBoolean(false);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableFloat totemTimeLeftForAlert = new MutableFloat(20.0F);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean enableDungeonBlessingDisplay = new MutableBoolean();
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showBlessingDisplayTitle = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showBlessingLevelsRoman = new MutableBoolean();
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public WY blessingDisplayTitleColor = WY.AQUA;
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public WY blessingNameColor = WY.AQUA;
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public WY blessingLevelColor = WY.AQUA;
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showWatcherDoneAlert = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean hideExCoops = new MutableBoolean(false);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showBinItemPrices = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showCurrentLowestBin = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showLowestBinAvg = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showAhAvg = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showCleanLowestBin = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showAhSalesPerDay = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showAhCleanAvg = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showCleanAhSalesPerDay = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showNetworthValue = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showEstimatedPrice = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showBazaarInstaSell = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showBazaarInstaBuy = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showDungeonizationPrice = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showNpcSell = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean showChocolateUpgradeHighlight = new MutableBoolean(true);
   @aBX(
      bpW = "4.3"
   )
   @aBP
   public final MutableBoolean enableWardrobeKeybinds = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "4.3.2"
   )
   public MutableBoolean showItemTimestamp = new MutableBoolean(false);
   @aBP
   public gm showItemAgeKeybind = new gm(Xv.a.KEY_LSHIFT, false, false, false);
   @aBP
   @aBX(
      bpW = "4.5"
   )
   public gm toggleMouseLockKeybind = new gm();
   @aBP
   @aBX(
      bpW = "4.5"
   )
   public gm warpInfectedGardenPlotKeybind = new gm();
   @aBP
   @aBX(
      bpW = "4.5"
   )
   public MutableBoolean showMiningBoostAlert = new MutableBoolean(false);
   private final transient Set<Class<? extends Event>> registeredEvents = new HashSet<>();
   private final transient List<aiP> biA = new ArrayList<>();
   private final transient Map<aiO, List<aiP>> biB = new HashMap<>();
   private final transient MutableBoolean biC = new MutableBoolean(false);
   private transient String biD;
   private transient long biE;
   private transient List<String> biF;
   private transient aKv.b biG;
   private transient boolean biH = false;

   public ais() {
      super(LC.cW("Skyblock"), LC.cW("Useful features for Hypixel Skyblock"), false, true, Yv.HYPIXEL, Yv.POPULAR);
      this.iconDimension = new net.badlion.clientcommon.util.aU(80, 80);
      this.names.addAll(Arrays.asList("SBA", "Skyblock Addons", "Hypixel", "NEU", "Not Enough Updates", "Extras"));
      this.addModCredits(
         new Yu(LC.cW("Created by Biscuit"))
            .a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCYmE9-052frn0wQwqa6i8_Q")
            .a(Yu.a.TWITTER, "https://twitter.com/bisccut")
      );
      this.addModCredits(
         new Yu(LC.cW("Powered by NotEnoughUpdates"))
            .a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCPh-OKmRSS3IQi9p6YppLcw")
            .a(Yu.a.TWITTER, "https://twitter.com/moulberry")
      );
      this.addModCredits(new Yu(LC.cW("Adapted, improved and reworked by the Badlion team")));
      this.setWikiUrl("https://badlion.net/wiki/skyblock-add-ons");
      this.baY = Arrays.asList("custom", "ultimate");
      this.forceAddMod = true;
   }

   private void aCu() {
      this.biA.clear();
      aiF.f(this.getClass(), aiR.class).forEach(var1 -> {
         try {
            var1.setAccessible(true);
            aiP var2 = (aiP)var1.get(this);
            this.biA.add(var2);
         } catch (IllegalAccessException var3) {
            throw new RuntimeException(var3);
         }
      });
   }

   public Optional<aiQ> f(f var1) {
      return this.biA
         .stream()
         .flatMap(var0 -> Stream.concat(Stream.of((aiP)var0), var0.aDW()))
         .filter(var0 -> var0 instanceof aiQ)
         .map(var0 -> (aiQ)var0)
         .filter(var1x -> var1x.mz() == var1)
         .findFirst();
   }

   public void w(Class<? extends Event> var1) {
      this.registeredEvents.add(var1);
   }

   public static boolean aCv() {
      return System.currentTimeMillis() - bix > 3000L;
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.lockInventorySlotKeybinding.b(this.lockInventorySlotsKey);
         this.migratedKeys = true;
      }

      this.lockInventorySlotKeybinding.c(Xv.a.KEY_L);
      this.activateAuctionHouse.c(Xv.a.KEY_I);
      this.removeDungeonEntranceWaypoint.c(Xv.a.KEY_Z);
      super.registerKeybinds(var1);

      for (aiP var3 : this.biA) {
         var3.registerKeybinds(var1);
      }

      var1.a(
         new gn(LC.b("SkyblockAddons"), LC.b("Remove Entrance waypoint"), this.removeDungeonEntranceWaypoint, var1x -> {
            if (var1x && this.isEnabled() && asw.isInDungeon()) {
               this.dungeonSecretWaypoints.aTp();
               return true;
            } else {
               return false;
            }
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Lock Inventory Slot"), this.lockInventorySlotKeybinding, null),
         new gn(LC.b("SkyblockAddons"), LC.b("Bind Inventory Slots (held)"), this.bindInventorySlotKeybinding, var1x -> {
            if (asw.isOnSkyblock() && this.isEnabled()) {
               bhk.fg(var1x);
               return true;
            } else {
               return false;
            }
         }),
         new gn(LC.b("Player Viewer"), LC.b("Open Player Viewer"), this.activatePlayerViewer, var1x -> {
            if (var1x && this.isEnabled() && this.playerViewer.getValue() && asw.isOnSkyblock() && db.minecraft.US() == null) {
               db.getInstance().fI().k(oG.class);
               return true;
            } else {
               return false;
            }
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Reparty Dungeon's Party"), this.repartyKeybinding, var1x -> {
            UP var2 = db.minecraft.UP();
            if (var1x && this.isEnabled() && asw.isOnSkyblock() && var2 != null) {
               this.aCw();
               return true;
            } else {
               return false;
            }
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Toggle Fairysoul Waypoints"), this.fairySoulWaypointKeybinding, var1x -> {
            if (var1x && this.isEnabled() && asw.isOnSkyblock()) {
               this.findFairySouls.setValue(!this.findFairySouls.booleanValue());
               return true;
            } else {
               return false;
            }
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Show Temporary Chat Location Waypoints"), this.chatLocationTemporaryWaypoint, var1x -> {
            if (var1x && this.aDr().isEnabled() && this.isEnabled() && asw.isOnSkyblock()) {
               this.aDr().fN(!this.aDr().aTe());
            }

            return true;
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Send Location In Chat"), this.sendChatLocation, var1x -> {
            if (db.minecraft.US() != null) {
               return true;
            } else if (db.getInstance().fI().Ab() != null) {
               return true;
            } else {
               if (var1x && this.aDr().isEnabled() && this.isEnabled() && asw.isOnSkyblock()) {
                  this.aDr().aTd();
               }

               return true;
            }
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Toggle Mining Island Waypoints"), this.dwarvenMinesWaypointToggle, var1x -> {
            asw var2 = asw.getCurrentLocation();
            if (var1x && this.isEnabled() && var2 != null) {
               if (var2.isDwarvenMines() && !var2.isCrystalHollows()) {
                  this.showDwarvenMinesWaypoints.setValue(!this.showDwarvenMinesWaypoints.booleanValue());
                  return true;
               }

               if (var2.isCrystalHollows()) {
                  this.showCrystalHollowsWaypoints.setValue(!this.showCrystalHollowsWaypoints.booleanValue());
                  return true;
               }
            }

            return false;
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Toggle Items/Recipe UI"), this.itemsAndRecipeUiKeybinding, var1x -> {
            if (var1x && this.isEnabled() && asw.isOnSkyblock()) {
               this.enableItemsUi.setValue(!this.enableItemsUi.booleanValue());
               return true;
            } else {
               return false;
            }
         }),
         new gn(
            LC.b("SkyblockAddons"),
            LC.b("Open Skyblock Pages Menu"),
            this.openPagesMenu,
            var1x -> var1x && this.isEnabled() && this.allPagesMenu.getValue() && asw.isOnSkyblock() && db.minecraft.US() == null ? true : false
         ),
         new gn(LC.b("SkyblockAddons"), LC.b("Reset Crop Milestone Tracker"), this.resetCropMilestoneTracker, var1x -> {
            if (var1x && this.isEnabled() && this.enableCropMilestoneTracker.isTrue() && asw.isOnSkyblock() && asw.getCurrentLocation() == asw.THE_GARDEN) {
               biv.axI();
               return true;
            } else {
               return false;
            }
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Warp to Nearest To Mythological Guess Waypoint"), this.mythologicalRitualGuessWarp, var1x -> {
            if (asw.isOnSkyblock() && this.isEnabled() && var1x) {
               bhQ.aPP();
               return true;
            } else {
               return false;
            }
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Toggle Mouse Lock For Farming Or Scatha Hunting"), this.toggleMouseLockKeybind, var1x -> {
            if (asw.isOnSkyblock() && this.isEnabled() && var1x) {
               this.mouseLockMod.aYp();
               return true;
            } else {
               return false;
            }
         }),
         new gn(LC.b("SkyblockAddons"), LC.b("Warp To Infected Plots In Your Garden"), this.warpInfectedGardenPlotKeybind, var1x -> {
            if (asw.isOnSkyblock() && this.isEnabled() && asw.getCurrentLocation() == asw.THE_GARDEN && var1x) {
               this.pestsHighlight.aZd();
               return true;
            } else {
               return false;
            }
         })
      );
   }

   @Override
   public void init() {
      super.init();
      this.aCu();
      this.biB.clear();

      for (aiP var2 : this.biA) {
         try {
            var2.init();
         } catch (Exception var5) {
            LOGGER.error("Failed to init skyblock feature!", var5);
            this.biH = true;
         }

         if (var2.aDU() != null) {
            this.biB.computeIfAbsent(var2.aDU(), var0 -> new ArrayList<>()).add(var2);
         }
      }

      this.showEnchantmentsReforges.a(false, LC.cW("This mod is disallowed"));
      this.preventMovementOnDeath.a(false, LC.cW("This mod is disallowed"));

      for (net.badlion.clientcommon.event.a var4 : net.badlion.clientcommon.event.a.values()) {
         this.registerEvent(var4);
      }

      this.showMagmaBossTimer.a(false, LC.b("The magma boss spawn logic has been fully changed with the Crimson Isle update."));
      db.minecraft.Vl().a(new aiW());
      db.minecraft.Vl().a(new aiV());
      db.minecraft.Vl().a(new aja());
      db.minecraft.Vl().a(new ajc());
      db.minecraft.Vl().a(new aiY());
      db.minecraft.Vl().a(new ajy());
      db.minecraft.Vl().a(new ajD());
      db.minecraft.Vl().a(new ajA());
      db.minecraft.Vl().a(new ajC());
      db.minecraft.Vl().a(new ajB());
      db.minecraft.Vl().a(new ajF());
      db.minecraft.Vl().a(new ajf());
      db.minecraft.Vl().a(new aiX());
      this.defaultEnchantColor.init();
      this.globalMaxColor.init();
      this.globalColor.init();
      bhG.aRB();
      this.q(this.boundSlots);
      this.q(this.boundSlotsRift);
      this.deadCatWaypoints.aRu();
      this.enigmaSoulWaypoints.aRu();
   }

   private void q(Map<Integer, Integer> var1) {
      ArrayList var2 = new ArrayList();

      for (Entry var4 : var1.entrySet()) {
         if (!var1.containsKey(var4.getValue())) {
            var2.add(var4);
         }
      }

      for (Entry var6 : var2) {
         var1.put(var6.getValue(), var6.getKey());
      }
   }

   @Override
   public void reset() {
      this.biA.forEach(aiP::reset);
      bhq.aFe().aFg();
      this.fancyFont.setValue(false);
      this.hidePlayersNearNPCs.setValue(false);
      this.hidePlayersInLobby.setValue(false);
      this.hiddenPlayerRadius.setValue(0.0);
      this.ignoreItemFrameClicks.setValue(false);
      this.showMagmaBossTimer.setValue(false);
      this.showMagmaBossTimerInOtherGames.setValue(false);
      this.showDarkAuctionTimer.setValue(false);
      this.showDarkAuctionTimerInOtherGames.setValue(false);
      this.showJacobContestTimer.setValue(false);
      this.showJacobContestTimerInOtherGames.setValue(false);
      this.showBackpackPreview.setValue(false);
      this.showBackpackPreviewShift.setValue(false);
      this.showPersonalCompactorPreview.setValue(false);
      this.hideBones.setValue(false);
      this.skeletonHelmetBar.setValue(false);
      this.avoidBreakingStems.setValue(false);
      this.onlyMineOresDeepCavern.setValue(false);
      this.stopBowChargeReset.setValue(false);
      this.disableEmberRod.setValue(false);
      this.dontResetCursorInventory.setValue(false);
      this.hideFoodAndArmorBars.setValue(false);
      this.hideVanillaHealthBar.setValue(false);
      this.showSkillBar.setValue(false);
      this.showManaBar.setValue(false);
      this.showManaText.setValue(false);
      this.showHealthBar.setValue(false);
      this.showHealthText.setValue(false);
      this.showDefenceText.setValue(false);
      this.showDefencePercentage.setValue(false);
      this.showHealthUpdates.setValue(false);
      this.showSpeedPercentage.setValue(false);
      this.showCollectionProgress.setValue(false);
      this.showExpGlobes.setValue(false);
      this.slayerIndicator.setValue(false);
      this.changeBarColorForPotions.setValue(false);
      this.changeBarColorForAbsorption.setValue(false);
      this.alertMagmaBoss.setValue(false);
      this.alertInventoryFull.setValue(false);
      this.alertSummoningEye.setValue(false);
      this.alertSpecialZealot.setValue(false);
      this.alertsColor.setColor(-43691);
      this.alertStoppedMinions.setValue(false);
      this.alertFullMinions.setValue(false);
      this.minionWarningsColor.setColor(-43691);
      this.warningCooldown.setValue(4.0);
      this.showVoidgloomLazerTimer.setValue(false);
      this.alertVoidgloomBeacon.setValue(false);
      this.voidgloomBeaconRedScreen.setValue(false);
      this.voidgloomBeaconHighlight.setValue(false);
      this.voidgloomBeaconColor.setColor(-855703552);
      this.voidgloomBeaconBeam.setValue(false);
      this.voidgloomBeaconBeamMode = axJ.b.SINGLE;
      this.voidgloomBeaconTimer.setValue(false);
      this.alertVoidgloomSkull.setValue(false);
      this.voidgloomSkullHighlight.setValue(false);
      this.voidgloomSkullColor.setColor(-855703552);
      this.showVoidgloomInfo.setValue(false);
      this.slayerMinibossHighlight.setValue(false);
      this.slayerMinibossSpawnAlert.setValue(false);
      this.slayerMinibossSpawnPing.setValue(false);
      this.slayerAreaMinibossHighlight.setValue(false);
      this.slayerMinibossDisableWhenBoss.setValue(false);
      this.colorBlazeSlayer.setValue(false);
      this.enableSoulflowShowcase.setValue(false);
      this.showWitherImpactTimer.setValue(false);
      this.witherImpactDisplayMode = net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aH.a.FULL;
      this.witherImpactHideWhenReady.setValue(false);
      this.witherImpact1Dp.setValue(false);
      this.showLegionCounter.setValue(false);
      this.hideNonCrits.setValue(false);
      this.formatDamage.setValue(false);
      this.updatedCropHitboxes.setValue(true);
      this.updatedCropHitboxesInOtherGames.setValue(false);
      this.greenEnderChests.setValue(false);
      this.dropConfirmation.setValue(false);
      this.dropConfirmationInOtherGames.setValue(false);
      this.preventDropSellRareItems.setValue(false);
      this.showEnchantmentsReforges.setValue(false);
      this.lockInventorySlots.setValue(false);
      this.bindInventorySlots.setValue(false);
      this.lockInventorySlotKeybinding.reset();
      this.bindInventorySlotKeybinding.reset();
      this.lockedSlots.clear();
      this.lockedSlotsRift.clear();
      this.boundSlots.clear();
      this.boundSlotsRift.clear();
      this.replaceRomanNumerals.setValue(false);
      this.showAnvilUses.setValue(false);
      this.fishingSoundIndicator.setValue(false);
      this.avoidBlinkingNightVision.setValue(false);
      this.disableMinionLocationWarning.setValue(false);
      this.preventMovementOnDeath.setValue(false);
      this.showItemCooldowns.setValue(false);
      this.jungleAxeCooldown.setValue(false);
      this.hideGreyEnchants.setValue(false);
      this.organizeEnchantments.setValue(false);
      this.craftingPatterns.setValue(false);
      this.itemPickupLog.setValue(false);
      this.zealotCounter.setValue(false);
      this.zealotCounterNestOnly.setValue(false);
      this.zealotCounterEndOnly.setValue(false);
      this.onlyMineValuablesNether.setValue(false);
      this.hidePetHealthBar.setValue(false);
      this.disableMagicalSoupMessages.setValue(false);
      this.noArrowsLeftAlert.setValue(false);
      this.cakeBagPreview.setValue(false);
      this.disableSBAMiningMessages.setValue(false);
      this.disableDungeonsNPCMessages.setValue(false);
      this.showBrokenFragments.setValue(false);
      this.turnBowGreenToxicArrowPoison.setValue(false);
      this.toxicArrowPoisonHud.setValue(false);
      this.toxicArrowPoisonMode = net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ax.a.FULL;
      this.fancyWarpMenu.setValue(false);
      this.fancyWarpMenuDoubleWarp.setValue(false);
      this.showPowerOrbStatus.setValue(false);
      this.powerOrbDetailedMode.setValue(false);
      this.showTotalZealotCount.setValue(false);
      this.showSummoningEyeCount.setValue(false);
      this.showShowAverageZealotsPerEye.setValue(false);
      this.showTickerChargesDisplay.setValue(false);
      this.showBirchParkRainmakerTimer.setValue(false);
      this.showCombatTimerDisplay.setValue(false);
      this.showEndstoneProtectorDisplay.setValue(false);
      this.legendarySeaCreatureWarning.setValue(false);
      this.onlyBreakLogsPark.setValue(false);
      this.bossApproachAlert.setValue(false);
      this.disableTeleportPadMessages.setValue(false);
      this.enableBaitList.setValue(false);
      this.enableAdBlock.setValue(false);
      this.compactTabList.setValue(false);
      this.hideOtherPlayersPresents.setValue(false);
      this.easierPresentOpening.setValue(false);
      this.muteFishHat.setValue(false);
      this.muteStereoPants.setValue(false);
      this.enableBazaarHelper.setValue(false);
      this.enableBazaarSuggestions.setValue(false);
      this.enableChestWorth.setValue(false);
      this.enableChestWorthWhere = aro.b.WHITELIST;
      this.blazeSolverMode = arL.a.OUTLINE;
      this.enableBlazeSolver.setValue(false);
      this.blazeSmallTextColor.setColor(-65536);
      this.blazeLargeTextColor.setColor(-16711936);
      this.blazeSolverSimpleMode.setValue(true);
      this.blazeSolverRenderLine.setValue(false);
      this.enablePetDisplay.setValue(false);
      this.petDisplayType = net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aa.a.BOTH;
      this.enableTriviaAskerSolver.setValue(false);
      this.enableSilverfishPathSolver.setValue(false);
      this.enableTerminalSolver.setValue(false);
      this.terminalSolverHideTooltip.setValue(true);
      this.enableTicTacToeSolver.setValue(false);
      this.enableTeleportPadSolver.setValue(false);
      this.teleportPadSolverOutlineColor.setColor(-855703552);
      this.teleportPadSolverCorrectColor.setColor(-872349952);
      this.enableWaterRoomSolver.setValue(false);
      this.enableWaterRoomAdvancedSolver.setValue(false);
      this.waterPuzzleRenderLever.setValue(false);
      this.findFairySouls.setValue(false);
      this.renderFairySoulBeam.setValue(true);
      this.fairySoulWaypointKeybinding.reset();
      this.dungeonSecretDisplay.setValue(false);
      this.dungeonPartyMembersStats.setValue(false);
      this.waterPathColor.setColor(-16711936);
      this.waterPathColor.dL(0.3F);
      this.enableIceFillSolver.setValue(false);
      this.iceFillSolverColor.setColor(-65536);
      this.iceFillSolverLineWidth.setValue(3.0);
      this.dungeonSecretBGColor.setColor(-1);
      this.dungeonSecretTextColor.setColor(-1);
      this.magmaBossTimerColor.setColor(-1);
      this.darkAuctionTimerColor.setColor(-1);
      this.jacobsContestTimerColor.setColor(-1);
      this.fairySoulWaypointColor.setColor(1358916020);
      this.healthBarColor = WY.RED;
      this.healthTextBarColor = WY.RED;
      this.healthUpdatesBarColor = WY.WHITE;
      this.manaBarColor = WY.BLUE;
      this.manaTextBarColor = WY.BLUE;
      this.defenceTextBarColor = WY.GREEN;
      this.defencePercentageBarColor = WY.GREEN;
      this.speedPercentageBarColor = WY.WHITE;
      this.skillBarColor = WY.AQUA;
      this.skillTextBarColor = WY.AQUA;
      this.triviaChatHighlightColor = WY.DARK_RED;
      this.triviaHoloHighlightColor = WY.DARK_RED;
      this.riftTimerBarColor = WY.LIGHT_PURPLE;
      this.riftTimerTextColor = WY.LIGHT_PURPLE;
      this.slayerIndicatorBarColor.setColor(-1);
      this.zealotCounterModColor.setColor(-1);
      this.totalZealotCountColor.setColor(-1);
      this.summoningEyeCountColor.setColor(-1);
      this.showAverageZealotsPerEyeColor.setColor(-1);
      this.birchParkRainmakerTimerColor.setColor(-1);
      this.combatTimerDisplayColor.setColor(-1);
      this.endstoneProtectorDisplayColor.setColor(-1);
      this.baitListColor.setColor(-1);
      this.itemRarityShowcase.setValue(false);
      this.itemRarityShowcaseRounded.setValue(true);
      this.highlightTrashDungeonsLootInTrade.setValue(false);
      this.highlightTrashDungeonsLootColor.setColor(-16711681);
      this.changeZealotColor.setValue(false);
      this.changeZealotColorColor.setColor(-65281);
      this.changeEnderchestColor.setColor(-16711936);
      this.glowingDroppedItems.setValue(false);
      this.glowingDungeonTeammates.setValue(false);
      this.showGlowingItemsOnIsland.setValue(false);
      this.enableBoulderSolver.setValue(false);
      this.expGlobeInnerColor.setColor(-16777216);
      this.expGlobeExpColor.setColor(-16711933);
      this.expGlobeBorderColor.setColor(-16777216);
      this.enableBloodCampAssist.setValue(false);
      this.bloodCampAssistShowPingBox.setValue(false);
      this.bloodCampAssistShowLine.setValue(true);
      this.enableTerracorraRespawnTimer.setValue(false);
      this.boosterCookieTimerColor.setColor(-1);
      this.showBoosterCookieTimer.setValue(false);
      this.boosterCookieTimeLimit.setValue(false);
      this.hoursLeftToShowCookieTimer.setValue(336);
      this.enableDungeonProfitCalculator.setValue(false);
      this.highlightUnopenedCroesusChests.setValue(false);
      this.darkAuctionTimer.reset();
      this.skeletonHelmetCounter.reset();
      this.healthBar.reset();
      this.healthTextBar.reset();
      this.healthUpdatesBar.reset();
      this.riftTimeBar.reset();
      this.riftTimeTextBar.reset();
      this.manaBar.reset();
      this.manaTextBar.reset();
      this.defenceTextBar.reset();
      this.defencePercentageBar.reset();
      this.speedPercentageBar.reset();
      this.skillTextBar.reset();
      this.itemPickupLogBar.reset();
      this.slayerIndicatorBar.reset();
      this.zealotCounterMod.reset();
      this.powerOrbStatus.reset();
      this.totalZealotCount.reset();
      this.summoningEyeCount.reset();
      this.showAverageZealotsPerEye.reset();
      this.tickerChargesDisplay.reset();
      this.birchParkRainmakerTimer.reset();
      this.denRainTimer.reset();
      this.combatTimerDisplay.reset();
      this.endstoneProtectorDisplay.reset();
      this.baitList.reset();
      this.breadCrumbs.reset();
      this.ferocityIndicator.reset();
      this.heartOfTheMountainShowcase.reset();
      this.petDisplay.reset();
      this.skymartCopperValues.reset();
      this.jacobsContestTimer.reset();
      this.skillBar.reset();
      this.dungeonMap.reset();
      this.dungeonMapTwo.reset();
      this.mapSettings.reset();
      this.dungeonRoomName.reset();
      this.dungeonCollectedEssencesDisplay.reset();
      this.essenceDisplay.reset();
      this.scathaDisplay.reset();
      this.dungeonDeathCounter.reset();
      this.dungeonMilestoneDisplay.reset();
      this.dungeonSecrets.reset();
      this.cookieBuffTimer.reset();
      this.revenantSlayerTracker.reset();
      this.revenantSlayerTracker.setEnabled(false);
      this.tarantulaSlayerTracker.reset();
      this.tarantulaSlayerTracker.setEnabled(false);
      this.svenSlayerTracker.reset();
      this.svenSlayerTracker.setEnabled(false);
      this.voidgloomSlayerTracker.reset();
      this.voidgloomSlayerTracker.setEnabled(false);
      this.demonlordSlayerTracker.reset();
      this.demonlordSlayerTracker.setEnabled(false);
      this.dragonTrackerDisplay.reset();
      this.rockPetDisplay.reset();
      this.dolphinPetCounter.reset();
      this.expGlobes.reset();
      this.bazaarHelper.reset();
      this.bazaarSuggestions.reset();
      this.lividHealthDisplayMod.reset();
      this.skyblockStatsDisplay.reset();
      this.fishingUtilitiesDisplay.reset();
      this.dungeonStatsDisplay.reset();
      this.dwarvenMinesScoreboard.reset();
      this.drillFuelBar.reset();
      this.soulflowShowcase.reset();
      this.voidgloomInfo.reset();
      this.voidgloomNukeTimer.reset();
      this.dwarvenMinesWaypoints.reset();
      this.dwarvenMinesMap.reset();
      this.crystalHollowsMap.reset();
      this.treasureChestHelper.reset();
      this.riftMap.reset();
      this.toxicArrowPoisonCounter.reset();
      this.totemOfCorruptionTimer.reset();
      this.riftMapMarkerScale.setValue(1.0);
      this.riftMapMarkerColor.setColor(-1);
      this.riftMapMarkerColor.d(aCN.a.STATIC);
      this.chestWorth.reset();
      this.blessingDisplay.reset();
      this.blessingDisplay.setDisabled();
      this.showBlessingDisplayTitle.setTrue();
      this.showBlessingLevelsRoman.setFalse();
      this.blessingDisplayTitleColor = WY.AQUA;
      this.blessingNameColor = WY.AQUA;
      this.blessingLevelColor = WY.AQUA;
      this.enableWeirdosRiddleSolver.setValue(false);
      this.weirdosChestBorderColor.setColor(-16711936);
      this.weirdosChestBorderColor.dL(0.5F);
      this.silverfishPathSolver.reset();
      this.ticTacToeSolver.reset();
      this.tictactoeIndicatorColor.setColor(1086849279);
      this.boulderSolver.reset();
      this.boulderSolverIndicatorColor.setColor(1086849279);
      this.boulderSolverButtons.setValue(false);
      this.creeperRoom.creeperLineColor.setColor(-1);
      this.creeperRoom.creeperLineWidth.setValue(3.0);
      this.creeperRoom.doCreeperRoom.setValue(false);
      this.creeperRoom.mode = net.badlion.clientcommon.mods.misc.skyblockaddons.mods.l.b.BOTH;
      this.blazeRoomSolver.reset();
      this.iceFillSolver.reset();
      this.terminalSolver.reset();
      this.terminalSolverIndicatorColor.setColor(-1056899073);
      this.terminalSolverArrowPuzzleTextColor.setColor(-65536);
      this.terminalSolverArrowPuzzleCancelMisclicks.setTrue();
      this.experimentationTableSolver.aUM();
      this.enableExperimentationSolver.setValue(false);
      this.experimentationSolverColor.setColor(-1043857153);
      this.dungeonRoutesRoomWhitelist.clear();
      this.dungeonRoutesRoomBlacklist.clear();
      this.jungleAxeTreecapitatorIndicator.setValue(false);
      this.profileEnabledChallenges.clear();
      this.profileUnlockedItems.clear();
      this.jungleAxeAOEIndicatorColor.setColor(-2147418128);
      this.activateAuctionHouse.reset();
      this.removeDungeonEntranceWaypoint.reset();
      this.dungeonSecretPartySupport.setValue(true);
      this.activatePlayerViewer.reset();
      this.useCustomEnchantColors.setValue(false);
      this.customDungeonWaypointColors.setValue(false);
      this.showItemPriceInfo.setValue(false);
      this.itemStackPriceMode = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K.a.KEYBIND;
      this.showItemStackPrice.reset();
      this.customDungeonWaypointColorList.clear();
      this.defaultEnchantColor.setColor(-11184641);
      this.globalMaxColor.b(this.defaultEnchantColor.Ay());
      this.globalColor.b(this.defaultEnchantColor.Ay());
      this.makeBackpackInventoriesColored.setValue(false);
      this.betterBatphone.setValue(false);
      this.lockInventorySlotsKey = Xv.a.KEY_O;
      this.repartyKey = Xv.a.KEY_UNKNOWN;
      this.repartyKeybinding = new gm();
      this.showBaseStatBoost.setValue(false);
      this.showBaseStatBoostColorByRarity.setValue(false);
      this.showItemDungeonFloor.setValue(false);
      this.showRarityUpgraded.setValue(false);
      this.showSwordKills.setValue(false);
      this.showExpertiseKills.setValue(false);
      this.actionsUntilNextLevel.setValue(false);
      this.skillPercentageInsteadOfXP.setValue(false);
      this.showSkillXPGained.setValue(false);
      this.stopBonzoStaffSounds.setValue(false);
      this.healingCircleOverlay.setValue(false);
      this.showDungeonRoomName.setValue(false);
      this.dungeonSecretDisplayHideClaimedFairysouls.setValue(false);
      this.dungeonSecretDisplayBetterFit.setValue(false);
      this.dungeonSecretDisplayHighlightWholeCrypt.setValue(false);
      this.criticalDungeonTeammates.setValue(false);
      this.dungeonTeamNameHighlight.setValue(false);
      this.showDungeonMilestoneDisplay.setValue(false);
      this.showDungeonCollectedEssencesDisplay.setValue(false);
      this.showScathaCounterHud.setValue(false);
      this.scathaCounterCooldown.setValue(true);
      this.scathaCounterSinceLastPet.setValue(true);
      this.scathaCounterSinceLastScatha.setValue(true);
      this.scathaCounterTimeFarming.setValue(true);
      this.scathaCounterScathaStreak.setValue(true);
      this.scathaCounterTimeAndWall.setValue(true);
      this.scathaCounterSpawnsTable.setValue(true);
      this.scathaCounterPetsCounter.setValue(true);
      this.showEssenceHud.setValue(false);
      this.showEssenceHudColor.setColor(-1);
      this.essenceHudIslandSpecific.setValue(true);
      this.showWitherEssenceInHud.setValue(true);
      this.showSpiderEssenceInHud.setValue(true);
      this.showUndeadEssenceInHud.setValue(true);
      this.showDragonEssenceInHud.setValue(true);
      this.showGoldEssenceInHud.setValue(true);
      this.showDiamondEssenceInHud.setValue(true);
      this.showIceEssenceInHud.setValue(true);
      this.showCrimsonEssenceInHud.setValue(true);
      this.showDungeonDeathCounter.setValue(false);
      this.showDungeonSecretDisplay.setValue(false);
      this.showDungeonsHealerCooldownDisplay.setValue(false);
      this.showBuildersWandOverlay.setValue(false);
      this.showRockPetCounter.setValue(false);
      this.showDolphinPetCounter.setValue(false);
      this.showDragonTracker.setValue(false);
      this.showDragonTrackerNestOnly.setValue(false);
      this.dragonTrackerColorByRarity.setValue(true);
      this.showBaseStatBoostColor = WY.RED;
      this.showExpertiseKillsColor = WY.RED;
      this.showItemDungeonFloorColor = WY.RED;
      this.showSwordKillsColor = WY.RED;
      this.showRarityUpgradedColor = WY.LIGHT_PURPLE;
      this.damageFormat = ais.a.ROUNDED;
      this.damageFormatDecimalPoint.setValue(2.0);
      this.healingCircleOverlayColor.setColor(-1);
      this.dungeonMapBorderColor.setColor(-1);
      this.collectedEssencesDisplayColor.setColor(-1);
      this.dungeonDeathCounterColor.setColor(-1);
      this.dungeonMilestoneColor.setColor(-12910787);
      this.dungeonMilestoneValueColor.setColor(-256);
      this.dungeonSecretsColor.setColor(-1);
      this.showBuildersWandOverlayColor.setColor(Integer.MAX_VALUE);
      this.showBuildersRulerOverlay.setValue(false);
      this.showBuildersRulerOverlayColor.setColor(2130771712);
      this.showBuildersRulerOverlayColor.d(aCN.a.STATIC);
      this.showBuildersRulerOverlayRemoveColor.setColor(2147418112);
      this.showBuildersRulerOverlayRemoveColor.d(aCN.a.STATIC);
      this.dragonTrackerColor.setColor(-1);
      this.healersHudHeaderColor.setColor(-1);
      this.healersHudNamesColor.setColor(-1);
      this.healersHudCooldownColor.setColor(-3726080);
      this.healersHudReviveReadyColor.setColor(-16711936);
      this.auctionHouse.setValue(false);
      this.playerViewer.setValue(false);
      this.puzzlerSolver.setValue(false);
      this.puzzlerSolverColor.setColor(-16711936);
      this.activateKey = Xv.a.KEY_I;
      this.dungeonProfitCalculatorType = net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v.a.LOWEST_BIN;
      this.autoAcceptRepartyInvites.setValue(false);
      this.realLividTracker.setValue(false);
      this.lividTrackerOverwriteColor.setValue(false);
      this.lividTrackerOverwriteColorColor.setColor(-16711936);
      this.lividHealthDisplay.setValue(false);
      this.lividHealthDisplayOnlyInBossRoom.setValue(false);
      this.dungeonSecretWaypointsHideLever.setValue(false);
      this.dungeonSecretWaypointsBeacon.setValue(false);
      this.dungeonSecretWaypointsOutLines.setValue(false);
      this.dungeonSecretWaypointsHideEntrance.setValue(false);
      this.dungeonSecretWaypointsHideSuperboom.setValue(false);
      this.dungeonSecretWaypointsOpacity.setValue(0.5);
      this.dungeonSecretDisplayFairysouls.setValue(true);
      this.dungeonSecretDisplayBeam.setValue(true);
      this.dungeonSecretDisplayBeamThroughWalls.setValue(true);
      this.dungeonSecretDisplayName.setValue(true);
      this.radiusShowcase.setValue(false);
      this.radiusShowcaseColor.setColor(1090473293);
      this.skyMallBuffWarning.setValue(false);
      this.showDwarvenMinesWaypoints.setValue(false);
      this.enableGemstoneWaypoints.setValue(false);
      this.showKuudraDropshipAlert.setValue(false);
      this.showKuudraSupplyWaypoints.setValue(true);
      this.showKuudraSupplyPiles.setValue(true);
      this.kuudraCleanVisuals.setValue(false);
      this.kuudraFreshToolsVisual.setValue(true);
      this.showKuudraPearlMarkers.setValue(true);
      this.showKuudraHp.setValue(true);
      this.gemstonesWaypointText.setColor(-16727809);
      this.gemstonesWaypointBackground.setColor(1744830464);
      this.showTreasureChestHelper.setValue(false);
      this.treasureChestReplaceParticles.setValue(false);
      this.dwarvenMinesWaypointsBadlionFont.setValue(false);
      this.dwarvenMinesWaypointBackground.setColor(1744830464);
      this.dwarvenMinesWaypointBackground.setEnabled(true);
      this.dwarvenMinesWaypointBackground.d(aCN.a.STATIC);
      this.dwarvenMinesWaypointText.setColor(-16727809);
      this.dwarvenMinesWaypointToggle.reset();
      this.dwarvenMinesWaypointsDynamicColor.setValue(true);
      this.dwarvenMinesWaypointsDistanceColor.setColor(-16727809);
      this.dwarvenMinesWaypointsTextShadow.setValue(true);
      this.dwarvenMinesWaypointsFocusOnAim.setValue(true);
      this.showAutomatonParts.setValue(false);
      this.showAutomatonPartsMessage.setValue(true);
      this.automatonPartsDisplay.reset();
      this.prehistoricEggDisplay.reset();
      this.showPrehistoricEggSteps.setValue(false);
      this.prehistoricDynamicColor.setValue(true);
      this.prehistoricTextColor.setColor(-1);
      this.miningPassDisplay.reset();
      this.showMiningPass.setValue(false);
      this.dynamicMiningPassColor.setValue(true);
      this.miningPassColor.setColor(-1);
      this.digitalMiningPassFormat.setValue(true);
      this.enableBreadCrumbs.setValue(false);
      this.enableFerocityIndicator.setValue(false);
      this.enableFerocityEnderman.setValue(false);
      this.enableFerocityDamageBoost.setValue(false);
      this.enableFerocityDecimal.setValue(false);
      this.enableBreadCrumbsOnlyDwarvenMines.setValue(false);
      this.enableBreadCrumbsOnlyCrystalHollows.setValue(false);
      this.breadCrumbsLine.setValue(false);
      this.breadCrumbsLineColor.setColor(-1427749597);
      this.breadCrumbsSize.setValue(0.2);
      this.breadCrumbsLineThickness.setValue(2.0);
      this.breadCrumbsDistance.setValue(5.0);
      this.breadCrumbsDuration.setValue(30.0);
      this.breadCrumbsColor.setColor(-1427749597);
      this.showDwarvenMinesMap.setValue(false);
      this.dwarvenMinesMapColor.setColor(-65536);
      this.wormSpawnWarning.setValue(false);
      this.showMiningBoostAlert.setValue(false);
      this.minesOfDivanMetalDetectorHelper.setValue(false);
      this.minesOfDivanAllToolsAlert.setValue(false);
      this.metalDetectorDisplay.reset();
      this.showGemstoneBuffs.setValue(true);
      this.showPowerScrollBuffs.setValue(true);
      this.alwaysShowItemBuffs.setValue(false);
      this.showGemstoneOrPowerScrollKeybind.reset();
      this.showAbilityCooldownTimer.setValue(false);
      this.abilityCooldownItem.setValue(true);
      this.abilityCooldownDynamicColor.setValue(true);
      this.abilityCooldownColor.setColor(-1);
      this.abilityCooldownTimer.reset();
      this.invincibilityTimer.reset();
      this.hideCooldownMessages.setValue(false);
      this.partyFinderInfo.setValue(true);
      this.partyShowPlayers.setValue(true);
      this.mythologicalRitualRedParticles.setValue(false);
      this.mythologicalRitualAnnounceMythosLoot.setValue(false);
      this.mythologicalRitualShowBurrowInChat.setValue(false);
      this.mythologicalRitualPingNearbyParticles.setValue(false);
      this.mythologicalRitualShowWaypoints.setValue(false);
      this.mythologicalRitualShowGuess.setValue(false);
      this.mythologicalRitualGuessWarp.reset();
      this.mythologicalRitualGiaShield.setValue(false);
      this.mythologicalRitualSoundVolume.setValue(-10.0F);
      this.dungeonBlockColors.setValue(false);
      this.cracakedStoneBrickColor.setColor(-16711681);
      this.batColor.setColor(-16711936);
      this.chestColor.setColor(-16711936);
      this.trappedChestColor.setColor(-59392);
      this.tripwireColor.setColor(-59392);
      this.dispenserColor.setColor(-59392);
      this.crystalHollowsWaypoints.reset();
      this.showCrystalHollowsWaypoints.setValue(false);
      this.showCrystalHollowsMap.setValue(false);
      this.showCrystalHollowsWaypointOnMap.setValue(false);
      this.automaticallyAddWaypoints.setValue(true);
      this.pickonimbusDurabilityDisplay.reset();
      this.showPickonimbusDurability.setValue(true);
      this.showPickonimbusDurabilityBar.setValue(true);
      this.showPickonimbusDurabilityDisplay.setValue(false);
      this.showPickonimbusDurabilityDisplayWhenHeld.setValue(false);
      this.dungeonTimers.reset();
      this.kuudraTimers.reset();
      this.enableDungeonTimers.setValue(false);
      this.dungeonTimersNewBestMessage.setValue(true);
      this.dungeonTimersShowStats.setValue(false);
      this.selectedTimer = akI.BLOOD_OPEN;
      this.enableKuudraTimers.setValue(false);
      this.dungeonScoreCalculator.reset();
      this.bingoMod.reset();
      this.enableDungeonScoreCalculator.setValue(false);
      this.scoreCalculatorRenderMode = aqK.b.FULL;
      this.send270ScoreAlert.setValue(false);
      this.send300ScoreAlert.setValue(false);
      this.send270ScoreChat.setValue(false);
      this.send300ScoreChat.setValue(false);
      this.enableChumBucketHiderShowBucket.setValue(false);
      this.enableChumBucketHider.setValue(false);
      this.enableChumBucketHiderShowWhenLooking.setValue(false);
      this.send270ScoreChatMessage = "270 Score!";
      this.send300ScoreChatMessage = "300 Score!";
      this.dungeonScoreCalculatorColor = new aCN(WY.AQUA.getModColor().Ay());
      this.enableItemsUi.setValue(true);
      this.itemsAndRecipeUiKeybinding.reset();
      this.itemUiDisplayType = nJ.PAGINATION;
      this.itemsUiDisplayCosmetics.setValue(false);
      this.enhancedMinionMenu.setValue(false);
      this.bingoHelper.setValue(false);
      this.bingoHelperShowOnlyInBingo.setValue(false);
      this.crimsonIsleMap.reset();
      this.enableCrimsonIsleMap.setValue(false);
      this.crimsonMapMarkerColor = new aCN(WY.DARK_RED.getModColor().Ay());
      this.crimsonMapMarkerScale.setValue(1.0);
      this.waypointLength.setValue(1.0);
      this.alertFirePillar.setValue(false);
      this.firePillarRedScreen.setValue(false);
      this.firePillarHighlight.setValue(false);
      this.firePillarHighlightColor.setColor(-855703552);
      this.alertFirePit.setValue(false);
      this.firePitRedScreen.setValue(false);
      this.firePitHighlight.setValue(false);
      this.firePitHighlightColor.setColor(-855703552);
      this.hideFishingRods.setValue(false);
      this.enableFishTracker.setValue(false);
      this.playFishNotificationSound.setValue(true);
      this.fishTrackerMarker = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b.EXCLAMATION_MARK;
      this.jerrySpawnAlert.setValue(false);
      this.jerrySpawnTracker.setValue(false);
      this.jerrySpawnCooldown.setValue(false);
      this.jerryBoxCooldownTimer.reset();
      this.jerryBoxTracker.reset();
      this.hidePlayersNearFishingBob.setValue(false);
      this.hidePlayersNearFishingBobRadius.setValue(5.0);
      this.showGyroOverlay.setValue(true);
      this.gyroOverlayColor.setColor(-872349952);
      this.showEtherwarpOverlay.setValue(false);
      this.enableSendChatLocation.setValue(false);
      this.enableAddOwnChatLocation.setValue(true);
      this.enableChatLocationWaypoints.setValue(false);
      this.enableDisableEndermanTeleportation.setValue(false);
      this.etherwarpOverlayAllowed.setColor(-872349952);
      this.etherwarpOverlayAllowed.setColor(-872349952);
      this.etherwarpOverlayDenied.setColor(-855703552);
      this.highlightGlowingMushrooms.setValue(false);
      this.highlightEnderNodes.setValue(false);
      this.crimsonMinibossRespawnNotif.setValue(false);
      this.glowingMushroomColor.setColor(-16711936);
      this.endNodeColor.setColor(1996553984);
      this.showM3GuardianHp.setValue(false);
      this.showM7DragonHp.setValue(false);
      this.m7p5DragonBoxes.setValue(false);
      this.m7ptDragonNearAlert.setValue(false);
      this.m7p5DragonCountdown.setValue(false);
      this.m7p5DragonAlert.setValue(false);
      this.m7p5RelicWaypoints.setValue(false);
      this.m7p5DimensionalSlash.setValue(false);
      this.disableRandomBossbarsF7.setValue(true);
      this.showDungeon3FireFreezeTimer.setValue(false);
      this.showDungeon4BearSpawnTimer.setValue(false);
      this.gemstoneMiningProfitUseNpcPrice.setValue(false);
      this.showGemstoneMiningProfit.setValue(false);
      this.showPowderMiningTracker.setValue(true);
      this.gemstoneMiningProfitKeyColor = WY.GOLD;
      this.gemstoneMiningProfitValueColor = WY.WHITE;
      this.showTerminalWaypoints.setValue(false);
      this.terminalWaypointsColor.setColor(-16711936);
      this.inventoryButtonsEnabled.setValue(false);
      this.inventoryButtonCommands.clear();
      this.inventoryButtonItems.clear();
      this.allPagesMenu.setValue(false);
      this.openPagesMenu.reset();
      this.trackGemstoneMine.setValue(false);
      this.gemstoneMineTracker.reset();
      this.guiSearch.setValue(true);
      this.guiSearchColor.setColor(-1711341568);
      this.guiSearchColor.d(aCN.a.STATIC);
      asv.baQ();
      this.enableFishBobTimer.setFalse();
      this.showFishBobTimerOnBob.setTrue();
      this.showFishBobTimerHUD.setTrue();
      this.fishBobPrefixColor.setColor(-1);
      this.fishBobTimerTextColor.setColor(-1);
      this.showFishBobTimerHudPrefix.setTrue();
      this.fishingRodCastTimer.reset();
      this.showFallenStarTimer.setValue(false);
      this.showFallenStarTimerInOtherGames.setValue(false);
      this.showFallenStarTimerColor.d(aCN.a.STATIC);
      this.showFallenStarTimerColor.setColor(-1);
      this.fallenStarTimer.reset();
      this.shareItemInfo.setValue(true);
      this.enableSlayerTimer.setValue(false);
      this.enableSlayerTimerHUD.setValue(true);
      this.sendSlayerTimerMessages.setValue(false);
      this.slayerTimerTitleColor = WY.DARK_AQUA;
      this.slayerTimerPrefixColor = WY.AQUA;
      this.slayerTimerStatColor = WY.GRAY;
      this.slayerTimer.reset();
      this.warpTabComplete.setValue(true);
      this.enableStatsCommands.setValue(true);
      this.locationShareShareSlayers.setValue(true);
      this.locationShareShareVanquishers.setValue(true);
      this.locationShareShareInquisitors.setValue(true);
      this.locationShareAlertOnInquis.setValue(true);
      this.blockZapperBuilderRulerTimer.setValue(true);
      this.showTerminalCompletionCounts.setValue(false);
      this.dojoMasteryHelper.setValue(false);
      this.dojoMasteryHelperGreen.setValue(true);
      this.dojoDisciplineHelper.setValue(false);
      this.dojoTenacityHelper.setValue(false);
      this.dojoControlHelper.setValue(false);
      this.dojoControlHelperPingAccounting.setValue(true);
      this.dojoControlHelperHighlightHover.setValue(false);
      this.dojoSwiftnessHelper.setValue(false);
      this.showDenRainTimer.setValue(false);
      this.showDenThunderTimer.setValue(false);
      this.showDenRainTimerBackground.setValue(true);
      this.showDenRainTimerOnlyInDen.setValue(false);
      this.easyVisitorBzGrabEnabled.setValue(false);
      this.showPotionOverlay.setValue(false);
      this.showPotionOverlayBackground.setValue(true);
      this.potionOverlayRomanNumerals.setValue(false);
      this.potionOverlayShowDisabled.setValue(false);
      this.warningWhenPotionsEnding.setValue(false);
      this.showHostageWaypoints.setValue(false);
      this.customStorageOverlay.setValue(false);
      this.storageMenuAnimationsEnabled.setValue(true);
      this.storageMenuHeight.setValue(1);
      this.storageMenuChestsPerRow.setValue(1);
      this.storageMenuStyle.setValue(0);
      this.storageOverlayTheme.setValue(0);
      this.storageOverlayAutofocusInputbox.setValue(false);
      this.storageOverlayLockedSlots.setValue(0);
      this.calcInSigns.setValue(true);
      this.toxicRainSlimeRecolor.setValue(false);
      this.middleClickSkyblockGuis.setValue(false);
      this.betterBzAhSearch.setValue(false);
      this.mirrorVerseSolverEnabled.setValue(true);
      this.twoPlayerEnigmaPuzzleEnabled.setValue(true);
      this.riftOrbHelper.setValue(false);
      this.enableRiftTimerBar.setValue(false);
      this.enableRiftTimerText.setValue(false);
      this.hideExperienceBarInRift.setValue(false);
      this.mushroomCollectHelperEnabled.setValue(true);
      this.riftTerminalHelper.setValue(true);
      this.riftEnigmaSoulWaypoints.setValue(false);
      this.riftDeadCatWaypoints.setValue(false);
      this.riftButtonsHelper.setValue(true);
      this.hideHealthBarInRift.setValue(true);
      this.hideVanillaHealthBarInRift.setValue(false);
      this.riftOdonataHighlight.setValue(true);
      this.riftRuneTreeSolver.setValue(true);
      this.riftLeechSafe.setValue(true);
      this.enableCropMilestoneTracker.setValue(false);
      this.enableExpTracker.setValue(false);
      this.enableSkymartCopperValues.setValue(false);
      this.enableVisitorCopperValues.setValue(false);
      this.cropMilestoneTracker.reset();
      this.skillExpTracker.reset();
      this.resetCropMilestoneTracker.reset();
      this.showRiftMap.setValue(false);
      this.secretRoutesEnabled.setValue(false);
      this.defaultSecretRoutesEnabled.setValue(true);
      this.secretRoutesNamesAtStart.setValue(false);
      this.secretRoutesNameColor.setColor(-65536);
      this.secretRoutesDisableHelpText.setValue(false);
      this.secretRoutesPathType = amm.PARTICLES;
      this.secretRoutesDisableSuperboom.setValue(false);
      this.secretRoutesDisableBlock.setValue(false);
      this.secretRoutesDisableLever.setValue(false);
      this.secretRoutesDisableEtherwarp.setValue(false);
      this.secretRoutesDisableSecret.setValue(false);
      this.secretRoutesDisableMisc.setValue(false);
      this.secretRoutesAllowPearling.setValue(false);
      this.secretRoutesDisablePearls.setValue(false);
      this.dungeonSecretDisplay.setValue(false);
      this.enableLobbyDay.setValue(false);
      this.lobbyDay.reset();
      this.invinciblilityHud.setValue(false);
      this.invinciblilityHudPheonixPetOnlyWhenEquipped.setValue(true);
      this.invinciblilityHudHideWhenReady.setValue(false);
      this.smallPlayersEnabled.setValue(false);
      this.smallPlayersSelfEnabled.setValue(true);
      this.smallPlayersSelfScale.setValue(0.5F);
      this.smallPlayersOthersEnabled.setValue(true);
      this.smallPlayersNoNpcs.setValue(true);
      this.smallPlayersOthersScale.setValue(0.5F);
      this.fossilExcavatorSolverEnabled.setValue(true);
      this.showWatcherDoneAlert.setValue(true);
      this.glacialMineshaftCorpseLocations.setValue(true);
      this.mouseLock.setFalse();
      this.mouseLockScatha.setFalse();
      this.mouseLockWarningColor.setColor(-65536);
      this.mouseLockWarningColor.setEnabled(false);
      this.mouseLockMod.reset();
      this.hideExCoops.setFalse();
      this.showBinItemPrices.setTrue();
      this.showCurrentLowestBin.setTrue();
      this.showLowestBinAvg.setTrue();
      this.showAhAvg.setTrue();
      this.showAhCleanAvg.setTrue();
      this.showCleanAhSalesPerDay.setTrue();
      this.showNetworthValue.setTrue();
      this.showEstimatedPrice.setTrue();
      this.showBazaarInstaSell.setTrue();
      this.showBazaarInstaBuy.setTrue();
      this.showDungeonizationPrice.setTrue();
      this.showNpcSell.setTrue();
      this.showChocolateUpgradeHighlight.setTrue();
      this.enableWardrobeKeybinds.setFalse();
      this.showItemTimestamp.setFalse();
      this.showItemAgeKeybind.reset();
      this.toggleMouseLockKeybind.reset();
      this.refreshSettingsPage();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.NONE);
      YQ var5 = var4.b(LC.b("Auctions / Bazaar"), gP.xt);
      var5.a(
            new alo(LC.b("Bazaar"), "sba_bazaar", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Bazaar Helper"), this.enableBazaarHelper),
                  new Zh(LC.b("Bazaar Suggestions"), this.enableBazaarSuggestions),
                  new Zh(LC.b("Better Bazaar And Auctions Search"), this.betterBzAhSearch).ff("betterBzAhSearch")
               ),
            new alo(new Zh(LC.b("Show Item Price Info"), this.showItemPriceInfo, this.refreshSettings), "sba_item_price", this::refreshSettingsPage)
               .b(
                  this.showItemPriceInfo.isTrue(),
                  new Ze<>(
                     LC.b("Show Stack Price For Items"),
                     this.itemStackPriceMode,
                     net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K.a.values(),
                     var1x -> {
                        if (this.itemStackPriceMode != var1x) {
                           this.itemStackPriceMode = var1x;
                           this.refreshSettingsPage();
                        }
                     }
                  ),
                  new alo(LC.b("Customize Shown Prices"), "sba_item_price_toggles", this::refreshSettingsPage)
                     .b(
                        new Zh(LC.b("Current Lowest BIN"), this.showCurrentLowestBin),
                        new Zh(LC.b("Lowest BIN Average"), this.showLowestBinAvg),
                        new Zh(LC.b("AH Average"), this.showAhAvg),
                        new Zh(LC.b("Clean Lowest BIN Average"), this.showCleanLowestBin),
                        new Zh(LC.b("AH Clean Average"), this.showAhCleanAvg),
                        new Zh(LC.b("AH Sales"), this.showAhSalesPerDay),
                        new Zh(LC.b("Clean AH Sales"), this.showCleanAhSalesPerDay),
                        new Zh(LC.b("Networth Value"), this.showNetworthValue),
                        new Zh(LC.b("Estimated Price"), this.showEstimatedPrice),
                        new Zh(LC.b("Bazaar Insta-Sell"), this.showBazaarInstaSell),
                        new Zh(LC.b("Bazaar Insta-Buy"), this.showBazaarInstaBuy),
                        new Zh(LC.b("Dungenization Price"), this.showDungeonizationPrice),
                        new Zh(LC.b("NPC Sell Price"), this.showNpcSell)
                     )
               )
               .b(
                  this.showItemPriceInfo.isTrue() && this.itemStackPriceMode == net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K.a.KEYBIND,
                  new Zp(LC.b("Show Stack Price - Keybind"), this.showItemStackPrice)
               )
         )
         .a(this.a(aiO.AUCTIONS_BAZZAR));
      YN[] var6 = this.a(aiO.AUCTIONS_BAZZAR_OTHER);
      if (var6.length > 0) {
         var5.a(new alo(LC.b("Other"), (MutableBoolean)null, null).b(var6));
      }

      YQ var7 = var4.b(LC.b("Combat"), gP.xu);
      var7.a(
            new alo(new Zh(LC.b("Show Sword Kills"), this.showSwordKills, this.refreshSettings), "sba_combat_swordkills", this::refreshSettingsPage)
               .b(this.showSwordKills.isTrue(), new Zi(LC.b("Show Sword Kills - Color"), this.showSwordKillsColor, var1x -> this.showSwordKillsColor = var1x)),
            new alo(LC.b("Skeleton Helmet"), "sba_combat_skeleton_helmet", this::refreshSettingsPage)
               .b(new Zh(LC.b("Hide Skeleton Helmet Bones"), this.hideBones), new Zh(LC.b("Skeleton Helmet Bones Bar"), this.skeletonHelmetBar)),
            new alo(new Zh(LC.b("Ferocity Indicator"), this.enableFerocityIndicator, this.refreshSettings), "sba_combat_ferocity", this::refreshSettingsPage)
               .b(
                  this.enableFerocityIndicator.isTrue(),
                  new Zh(LC.b("Ferocity Number For Endermen"), this.enableFerocityEnderman),
                  new Zh(LC.b("Show Decimal Points For Ferocity"), this.enableFerocityDecimal),
                  new Zh(LC.b("Show Ferocity Hit Boost"), this.enableFerocityDamageBoost)
               ),
            new alo(new Zh(LC.b("Format Damage"), this.formatDamage, this.refreshSettings), "sba_combat_dmgformat", this::refreshSettingsPage)
               .b(
                  this.formatDamage.isTrue(),
                  new Ze<>(LC.b("Damage Format"), this.damageFormat, ais.a.supportedValues(), var1x -> this.damageFormat = var1x, var0 -> var0.name)
               ),
            new alo(LC.b("Toxic Arrow Poison"), "sba_combat_toxicarrowpoison", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Turn Bow Green When Using Toxic Arrow Poison"), this.turnBowGreenToxicArrowPoison),
                  new Zh(LC.b("Toxic Arrow Poison HUD Element"), this.toxicArrowPoisonHud)
               )
               .b(
                  this.toxicArrowPoisonHud.isTrue(),
                  new Ze<>(
                     LC.b("Toxic Arrow Poison HUD Render Mode"),
                     this.toxicArrowPoisonMode,
                     net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ax.a.values(),
                     var1x -> this.toxicArrowPoisonMode = var1x,
                     net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ax.a::getPrettyName
                  )
               ),
            new alo(
                  new Zh(LC.b("Invincibility HUD"), this.invinciblilityHud, var1x -> this.refreshSettingsPage()),
                  "sba_combat_invincibilityhud",
                  this::refreshSettingsPage
               )
               .b(
                  this.invinciblilityHud.isTrue(),
                  new Zh(LC.b("Hide Ready Abilities"), this.invinciblilityHudHideWhenReady),
                  new Zh(LC.b("Show Phoenix Pet Only When Equipped"), this.invinciblilityHudPheonixPetOnlyWhenEquipped)
               )
         )
         .a(this.a(aiO.COMBAT))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Stop Bow Charge From Resetting"), this.stopBowChargeReset),
                  new Zh(LC.b("Hide Non Crits"), this.hideNonCrits),
                  !db.getInstance().fr().is1_14AndUp()
                     ? new Zh(LC.b("Disable Enderman Teleportation"), this.enableDisableEndermanTeleportation).ff("enableDisableEndermanTeleportation")
                     : null,
                  new Zh(LC.b("Toxic Rain Slime Highlight"), this.toxicRainSlimeRecolor)
               )
               .b(this.a(aiO.COMBAT_OTHER))
         );
      YQ var8 = var4.b(LC.b("Dungeons"), gP.xw);
      alo var9;
      var8.a(
            new alo(new Zh(LC.b("Real Livid Tracker"), this.realLividTracker, this.refreshSettings), "sba_dungeons_livid", this::refreshSettingsPage)
               .b(
                  this.realLividTracker.isTrue(),
                  new alo(
                        new Zh(LC.b("Custom Color"), this.lividTrackerOverwriteColor, this.refreshSettings),
                        "sba_dungeons_livid_customcolor",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.lividTrackerOverwriteColor.isTrue(),
                        new Zj(LC.b("Real Livid Tracker - Custom Color - Color"), this.lividTrackerOverwriteColorColor)
                     ),
                  new Zh(LC.b("Livid Health Display"), this.lividHealthDisplay),
                  new Zh(LC.b("Livid Health Display - Only In Boss Room"), this.lividHealthDisplayOnlyInBossRoom)
               ),
            new alo(LC.b("Party Utilities"), "sba_dungeons_party", this::refreshSettingsPage)
               .b(
                  new alo(LC.b("Reparty"), "sba_dungeons_party_reparty", this::refreshSettingsPage)
                     .b(new Zp(LC.b("Reparty Keybind"), this.repartyKeybinding), new Zh(LC.b("Auto Accept Reparty Invites"), this.autoAcceptRepartyInvites)),
                  new Zh(LC.b("Party Member Stats"), this.dungeonPartyMembersStats),
                  new Zh(LC.b("Party Finder Info"), this.partyFinderInfo, this.refreshSettings),
                  new Zh(LC.b("Party Player Count"), this.partyShowPlayers)
               ),
            new alo(LC.b("Teammate Utilities"), "sba_dungeons_team", this::refreshSettingsPage)
               .b(db.getInstance().fr() == aBS.v1_8, new Zh(LC.b("Glowing Dungeon Teammates"), this.glowingDungeonTeammates))
               .b(
                  new Zh(LC.b("Critical Dungeon Teammates"), this.criticalDungeonTeammates),
                  new Zh(LC.b("Teammate Name Highlight"), this.dungeonTeamNameHighlight).ff("dungeonTeamNameHighlight")
               ),
            new alo(
                  new Zh(LC.b("Show Item Dungeon Floor"), this.showItemDungeonFloor, this.refreshSettings),
                  "sba_dungeons_itemdngfloor",
                  this::refreshSettingsPage
               )
               .b(
                  this.showItemDungeonFloor.isTrue(),
                  new Zi(LC.b("Show Item Dungeon Floor - Color"), this.showItemDungeonFloorColor, var1x -> this.showItemDungeonFloorColor = var1x)
               ),
            new alo(
                  new Zh(LC.b("Highlight Trash Dungeon Items in Trade Menus"), this.highlightTrashDungeonsLootInTrade, this.refreshSettings),
                  "sba_dungeons_trashitems",
                  this::refreshSettingsPage
               )
               .b(
                  this.highlightTrashDungeonsLootInTrade.isTrue(),
                  new Zj(LC.b("Highlight Trash Dunegeon Items Color"), this.highlightTrashDungeonsLootColor).aoK().ff("highlightTrashDungeonsLootColor")
               ),
            new alo(
                  new Zh(LC.b("Healing Circle Overlay"), this.healingCircleOverlay, this.refreshSettings),
                  "sba_dungeons_healingcircle",
                  this::refreshSettingsPage
               )
               .b(this.healingCircleOverlay.isTrue(), new Zj(LC.b("Healing Circle Overlay - Color"), this.healingCircleOverlayColor).aoK()),
            new alo(
                  new Zh(LC.b("Milestone Display"), this.showDungeonMilestoneDisplay, this.refreshSettings),
                  "sba_dungeons_milestone",
                  this::refreshSettingsPage
               )
               .b(
                  this.showDungeonMilestoneDisplay.isTrue(),
                  new Zj(LC.b("Milestone Color"), this.dungeonMilestoneColor),
                  new Zj(LC.b("Milestone Value Color"), this.dungeonMilestoneValueColor).aoK()
               ),
            new alo(
                  new Zh(LC.b("Blessing Display"), this.enableDungeonBlessingDisplay, this.refreshSettings),
                  "sba_dungeons_blessings",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableDungeonBlessingDisplay.isTrue(),
                  new alo(LC.b("General"), (MutableBoolean)null, null)
                     .b(
                        new Zh(LC.b("Show Title"), this.showBlessingDisplayTitle, this.refreshSettings),
                        new Zh(LC.b("Show Levels As Roman Numerals"), this.showBlessingLevelsRoman)
                     ),
                  new alo(LC.b("Colors"), (MutableBoolean)null, null)
                     .b(
                        this.showBlessingDisplayTitle.isTrue(),
                        new Zi(LC.b("Title"), this.blessingDisplayTitleColor, var1x -> this.blessingDisplayTitleColor = var1x)
                     )
                     .b(
                        new Zi(LC.b("Blessing Name"), this.blessingNameColor, var1x -> this.blessingNameColor = var1x),
                        new Zi(LC.b("Blessing Level"), this.blessingLevelColor, var1x -> this.blessingLevelColor = var1x)
                     ),
                  new alo(LC.b("Enabled Blessings"), (MutableBoolean)null, null)
                     .a(
                        this.enableDungeonBlessingDisplay.isTrue(),
                        "",
                        new FC(
                           this, var2 - (db.getInstance().fu().hl() == nd.CENTER ? 20 : 16), new ArrayList<>(this.blessingDisplay.aXJ().values()), null, null
                        )
                     )
               ),
            new alo(
                  new Zh(LC.b("Collected Essences Display"), this.showDungeonCollectedEssencesDisplay, this.refreshSettings),
                  "sba_dungeons_essences",
                  this::refreshSettingsPage
               )
               .b(this.showDungeonCollectedEssencesDisplay.isTrue(), new Zj(LC.b("Collected Essences Display - Color"), this.collectedEssencesDisplayColor)),
            new alo(new Zh(LC.b("Death Counter"), this.showDungeonDeathCounter, this.refreshSettings), "sba_dungeons_deaths", this::refreshSettingsPage)
               .b(this.showDungeonDeathCounter.isTrue(), new Zj(LC.b("Dungeon Death Counter - Color"), this.dungeonDeathCounterColor)),
            var9 = new alo(new Zh(LC.b("Block Colors"), this.dungeonBlockColors, var1x -> {
                  if (asw.isInDungeon()) {
                     db.minecraft.Vg();
                  }

                  this.refreshSettingsPage();
               }), "sba_dungeons_blockcolors", this::refreshSettingsPage)
               .b(
                  this.dungeonBlockColors.isTrue(),
                  new alo(LC.b("Block Colors - Blocks"), (MutableBoolean)null, null)
                     .b(
                        new Zj(LC.b("Cracked Stone Bricks"), this.cracakedStoneBrickColor).aoK(),
                        new Zj(LC.b("Chests"), this.chestColor).aoK(),
                        new Zj(LC.b("Trapped Chests"), this.trappedChestColor).aoK(),
                        new Zj(LC.b("Bats"), this.batColor).aoK(),
                        new Zj(LC.b("Tripwires"), this.tripwireColor).aoK(),
                        new Zj(LC.b("Dispensers"), this.dispenserColor).aoK()
                     )
               ),
            new alo(new Zh(LC.b("Timers"), this.enableDungeonTimers, this.refreshSettings), "sba_dungeons_timers", this::refreshSettingsPage)
               .b(
                  this.enableDungeonTimers.isTrue(),
                  new Zh(LC.b("Notify When New Best"), this.dungeonTimersNewBestMessage),
                  new alo(
                        new Zh(LC.b("Show Timer Stats"), this.dungeonTimersShowStats, this.refreshSettings),
                        "sba_dungeons_timers_stats",
                        this::refreshSettingsPage
                     )
                     .b(this.dungeonTimersShowStats.isTrue(), new Ze<>(LC.b("Select Timer"), this.selectedTimer, akI.values(), var1x -> {
                        if (this.selectedTimer != var1x) {
                           this.selectedTimer = var1x;
                        }
                     }, var0 -> {
                        String var1x = "";
                        if (var0.name().startsWith("F")) {
                           var1x = var0.name().split("_")[0] + " ";
                        }

                        return var1x + var0.getName();
                     }))
               ),
            new alo(LC.b("Score Calculator"), "sba_dungeons_calcs", this::refreshSettingsPage)
               .b(
                  new alo(
                        new Zh(
                           LC.b("Score Calculator HUD"),
                           LC.b("Estimates what your final dungeon score will be. Note that this feature does not guarantee the score it predicts."),
                           this.enableDungeonScoreCalculator,
                           this.refreshSettings
                        ),
                        "sba_dungeons_calcs_score",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.enableDungeonScoreCalculator.isTrue(),
                        new Zj(LC.b("Color"), this.dungeonScoreCalculatorColor),
                        new Ze<>(LC.b("Display Mode"), this.scoreCalculatorRenderMode, aqK.b.values(), var1x -> {
                           if (this.scoreCalculatorRenderMode != var1x) {
                              this.scoreCalculatorRenderMode = var1x;
                           }
                        })
                     ),
                  new Zh(LC.b("270 Score Alert"), this.send270ScoreAlert),
                  new Zh(LC.b("300 Score Alert"), this.send300ScoreAlert),
                  new alo(
                        new Zh(LC.b("Send 270 Score Chat Message"), this.send270ScoreChat, this.refreshSettings),
                        "sba_dungeons_timers_stats",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.send270ScoreChat.isTrue(),
                        new Zr(LC.b("270 Message"), this.send270ScoreChatMessage, var1x -> this.send270ScoreChatMessage = var1x)
                     ),
                  new alo(
                        new Zh(LC.b("Send 300 Score Chat Message"), this.send300ScoreChat, this.refreshSettings),
                        "sba_dungeons_timers_stats",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.send300ScoreChat.isTrue(),
                        new Zr(LC.b("Dungeon Score Calculator - 300 Message"), this.send300ScoreChatMessage, var1x -> this.send300ScoreChatMessage = var1x)
                     )
               ),
            new alo(new Zh(LC.b("Terminal Waypoints"), this.showTerminalWaypoints, this.refreshSettings), "sba_dungeons_waypoints", this::refreshSettingsPage)
               .b(this.showTerminalWaypoints.isTrue(), new Zj(LC.b("Waypoint Color"), this.terminalWaypointsColor)),
            new alo(new Zh(LC.b("Blood Camp Assist"), this.enableBloodCampAssist, this.refreshSettings), "sba_dungeons_bca", this::refreshSettingsPage)
               .b(
                  this.enableBloodCampAssist.isTrue(),
                  new Zh(LC.b("Draw Ping Box"), this.bloodCampAssistShowPingBox),
                  new Zh(LC.b("Draw Line"), this.bloodCampAssistShowLine)
               ),
            new alo(LC.b("Dungeon Floor Utilities"), "sba_dungeons_floors", this::refreshSettingsPage)
               .b(
                  new alo(LC.b("M3/F3"), "sba_dungeons_m3f3", this::refreshSettingsPage)
                     .b(new Zh(LC.b("Guardian HP"), this.showM3GuardianHp), new Zh(LC.b("Fire Freeze Timer"), this.showDungeon3FireFreezeTimer)),
                  new Zh(LC.b("M4/F4 Spirit Bear Spawn Timer"), this.showDungeon4BearSpawnTimer),
                  new Zh(LC.b("Hide Random 'Ender Dragon' / 'Wither' Bossbars In F7/M7"), this.disableRandomBossbarsF7),
                  this.m7P5Stuff.G(this::refreshSettingsPage)
               )
         )
         .a(this.a(aiO.DUNGEONS))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Disable Mort And Dungeon Boss Messages"), this.disableDungeonsNPCMessages),
                  new Zh(LC.b("Show Terminal Completion Counts"), this.showTerminalCompletionCounts),
                  new Zh(LC.b("Terracotta Respawn Timer"), this.enableTerracorraRespawnTimer),
                  new Zh(LC.b("Watcher Finished Spawning Mobs Alert"), this.showWatcherDoneAlert)
               )
               .b(this.a(aiO.DUNGEONS_OTHER))
         );
      if (this.dungeonBlockColors.isTrue()) {
         var9.c(LC.b("Refresh Colors"), LC.b("Press to refresh block colors in the game."), () -> db.minecraft.Vg());
      }

      YQ var10 = var4.b(LC.b("Dungeon Map"), gP.xw);
      this.mapSettings.a(var10, this);
      YQ var11 = var4.b(LC.b("Enchants"), gP.xx);
      var11.a(this.customEnchantColorSettings.D(this::refreshSettingsPage).toArray(new YN[0]));
      var11.a(this.a(aiO.ENCHANTS));
      var11.a(
         new alo(LC.b("Other"), (MutableBoolean)null, null)
            .b(
               new Zh(LC.b("Replace Roman Numerals"), this.replaceRomanNumerals),
               new Zh(LC.b("Show Item Anvil Uses"), this.showAnvilUses),
               new Zh(LC.b("Hide Grey Enchants"), this.hideGreyEnchants),
               new Zh(LC.b("Organize Long Enchantment Lists"), this.organizeEnchantments)
            )
            .b(this.a(aiO.ENCHANTS_OTHER))
      );
      YQ var12 = var4.b(LC.b("Events"), gP.xL);
      aBS var13 = db.getInstance().fr();
      var12.a(
            new alo(LC.b("Mythological Ritual"), "sba_events_mythrit", this::refreshSettingsPage)
               .b(var13 == aBS.v1_8 || var13 == aBS.v1_12, new Zh(LC.b("Red Particles"), this.mythologicalRitualRedParticles))
               .b(
                  new alo(
                        new Zh(
                           LC.b("Show Waypoints"), LC.b("Will only show up when Diana is elected"), this.mythologicalRitualShowWaypoints, this.refreshSettings
                        ),
                        "sba_events_mythritwp",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.mythologicalRitualShowWaypoints.isTrue(),
                        new Zh(LC.b("Sync Inquisitor Waypoints Through BLC Party"), this.locationShareShareInquisitors, this.refreshSettings)
                     )
                     .b(
                        this.mythologicalRitualShowWaypoints.isTrue() && this.locationShareShareInquisitors.isTrue(),
                        new Zh(LC.b("Alert When An Inquisitor Is Synced Through BLC Party"), this.locationShareAlertOnInquis)
                     ),
                  new Zh(LC.b("Show Guess"), this.mythologicalRitualShowGuess, this.refreshSettings)
               )
               .b(this.mythologicalRitualShowGuess.isTrue(), new Zp("Warp To Nearest Warp To Guess", this.mythologicalRitualGuessWarp))
               .b(
                  new Zh(LC.b("Announce Mythos Loot"), this.mythologicalRitualAnnounceMythosLoot),
                  new Zh(LC.b("Show Burrow In Chat"), LC.b("Will only show up when Diana is elected"), this.mythologicalRitualShowBurrowInChat),
                  new Zh(LC.b("Ping Nearby Particles"), LC.b("Will only show up when Diana is elected"), this.mythologicalRitualPingNearbyParticles),
                  new Zh(LC.b("Show Gaia Construct's Shield"), this.mythologicalRitualGiaShield),
                  new Zl(
                     LC.b("Sound Volume"),
                     (var1x, var2x) -> this.mythologicalRitualSoundVolume.setValue(var2x - 20.0F),
                     this.mythologicalRitualSoundVolume.floatValue() + 20.0F,
                     1.0F,
                     50.0F,
                     1.0F
                  )
               ),
            new alo(LC.b("Jerry Mayor"), "sba_events_jerry", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Jerry Spawn Alert"), this.jerrySpawnAlert),
                  new Zh(LC.b("Jerry Spawn Tracker"), LC.b("Will only show up when Jerry is elected"), this.jerrySpawnTracker),
                  new Zh(LC.b("Jerry Spawn Cooldown"), LC.b("Will only show up when Jerry is elected"), this.jerrySpawnCooldown)
               )
         )
         .a(this.a(aiO.EVENTS))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(
                     LC.b("Show Best Chocolate Factory Upgrade"),
                     LC.b("Shows a green highlight on the most optimal Chocolate Factory upgrade in the menu"),
                     this.showChocolateUpgradeHighlight
                  )
               )
               .b(this.a(aiO.EVENTS_OTHER))
         );
      YQ var14 = var4.b(LC.b("Fairy Souls"), gP.xz);
      alo var15 = new alo(new Zh(LC.b("Fairy Soul Waypoints"), this.findFairySouls, this.refreshSettings), "sba_fairysouls_wp", this::refreshSettingsPage)
         .b(
            this.findFairySouls.isTrue(),
            new Zh(LC.b("Render Waypoint Beam"), this.renderFairySoulBeam),
            new Zj(LC.b("Waypoint Color"), this.fairySoulWaypointColor).aoK(),
            new Zp(LC.b("Toggle Waypoints Keybind"), this.fairySoulWaypointKeybinding)
         )
         .b(
            this.findFairySouls.isTrue(),
            LC.b("Reset Obtained Fairy Souls"),
            () -> {
               qk var1x = new qk(
                  LC.b("Reset Fairy Souls"),
                  LC.b("Are you sure you want to reset all your obtained fairy soul waypoints for the profile {0}?", bhA.getProfileName()),
                  LC.b("Yes"),
                  LC.b("No"),
                  var1xx -> {
                     if (var1xx) {
                        this.fairySoulWaypoints.aTP();
                        this.fairySoulWaypoints.save();
                     }
                  }
               );
               db.getInstance().fI().a(var1x, true);
            }
         );
      var14.a(var15);

      for (asw var17 : this.fairySoulWaypoints.aTQ().keySet()) {
         At.a var18 = () -> {
            this.fairySoulWaypoints.e(var17);
            this.fairySoulWaypoints.save();
            this.refreshSettingsPage();
         };
         var15.c(LC.b("Reset Obtained Fairy Souls in {0}", var17.getScoreboardName()), var18);
      }

      YQ var39 = var4.b(LC.b("Fishing"), gP.xA);
      var39.a(
            new alo(new Zh(LC.b("Fishing Utilities"), this.fishingUtilitiesDisplay.aUe(), this.refreshSettings), "sba_fishing_utils", this::refreshSettingsPage)
               .b(
                  this.fishingUtilitiesDisplay.aUe().isTrue(),
                  new Zs(LC.b("Background"), this.fishingUtilitiesDisplay.getGraphicModeSettings().jg()),
                  new Zs(LC.b("Border"), this.fishingUtilitiesDisplay.getGraphicModeSettings().jh())
               ),
            new alo(new Zh(LC.b("Bait List"), this.enableBaitList, var1x -> {
               this.refreshSettingsPage();
               if (this.enableBaitList.isTrue()) {
                  bhw.aEo();
               }
            }), "sba_fishing_baitlist", this::refreshSettingsPage).b(this.enableBaitList.isTrue(), new Zj(LC.b("Color"), this.baitListColor)),
            new alo(new Zh(LC.b("Show Expertise Kills"), this.showExpertiseKills, this.refreshSettings), "sba_fishing_expertisekc", this::refreshSettingsPage)
               .b(
                  this.showExpertiseKills.isTrue(),
                  new Zi(LC.b("Show Expertise Kills - Color"), this.showExpertiseKillsColor, var1x -> this.showExpertiseKillsColor = var1x)
               ),
            new alo(
                  new Zh(
                     LC.b("Enable Fish Tracker"),
                     LC.b("Attempts to track the fish movement and notify you when a fish is on your hook."),
                     this.enableFishTracker,
                     this.refreshSettings
                  ),
                  "sba_fishing_tracker",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableFishTracker.isTrue(),
                  new Zh(LC.b("Play Sounds"), this.playFishNotificationSound),
                  new Ze<>(
                     LC.b("Marker Type"),
                     this.fishTrackerMarker,
                     net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b.values(),
                     var1x -> this.fishTrackerMarker = var1x,
                     net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b::getName
                  )
               ),
            new alo(
                  new Zh(LC.b("Hide Players Near Fishing Bobber"), this.hidePlayersNearFishingBob, this.refreshSettings).ff("hidePlayersNearFishingBob"),
                  "sba_fishing_hidenearbob",
                  this::refreshSettingsPage
               )
               .b(
                  this.hidePlayersNearFishingBob.isTrue(),
                  new Zl(LC.b("Hide Players Near Fishing Bobber Radius"), this.hidePlayersNearFishingBobRadius, 1.0F, 10.0F, 1.0F)
                     .ff("hidePlayersNearFishingBobRadius")
               ),
            new alo(
                  new Zh(LC.b("Rod Cast Timer"), this.enableFishBobTimer, this.refreshSettings).ff("enableFishBobTimer"),
                  "sba_fishing_bobtimer",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableFishBobTimer.isTrue(),
                  new Zj(LC.b("Timer Color"), this.fishBobTimerTextColor),
                  new Zh(LC.b("Show Timer On Bob"), this.showFishBobTimerOnBob),
                  new alo(new Zh(LC.b("Show Timer HUD"), this.showFishBobTimerHUD, this.refreshSettings), "sba_fishing_bobtimerhud", this::refreshSettingsPage)
                     .b(this.showFishBobTimerHUD.isTrue(), new Zh(LC.b("Show HUD prefix"), this.showFishBobTimerHudPrefix, var1x -> this.refreshSettingsPage()))
                     .b(this.showFishBobTimerHUD.isTrue() && this.showFishBobTimerHudPrefix.isTrue(), new Zj(LC.b("HUD Prefix Color"), this.fishBobPrefixColor))
                     .b(
                        this.showFishBobTimerHUD.isTrue(),
                        new Zj(LC.b("HUD Background Color"), this.fishingRodCastTimer.getGraphicModeSettings().jg()).eA(true),
                        new Zj(LC.b("HUD Border Color"), this.fishingRodCastTimer.getGraphicModeSettings().jh()).eA(true)
                     )
               ),
            new alo(
                  new Zh(LC.b("Chum Bucket Hider"), this.enableChumBucketHider, this.refreshSettings).ff("enableChumBucketHider"),
                  "sba_fishing_chumbucket",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableChumBucketHider.isTrue(),
                  new Zh(LC.b("Hide Only Chum Bucket Text"), this.enableChumBucketHiderShowBucket).ff("enableChumBucketHiderShowBucket"),
                  new Zh(LC.b("Show Chum Bucket When Looking At It"), this.enableChumBucketHiderShowWhenLooking).ff("enableChumBucketHiderShowBucket")
               )
         )
         .a(this.a(aiO.FISHING))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Fishing Sound Indicator"), this.fishingSoundIndicator),
                  new Zh(LC.b("Legendary Sea Creature Warning"), this.legendarySeaCreatureWarning),
                  new Zh(LC.b("Hide Fishing Rods"), LC.b("Hide other players' fishing bobbers and lines when you are fishing"), this.hideFishingRods)
               )
               .b(this.a(aiO.FISHING_OTHER))
         );
      YQ var40 = var4.b(LC.b("HUD"), gP.xB);
      var40.a(this.a(aiO.HUD_START));
      var40.a(
            new alo(new Zh(LC.b("Fancy Warp Menu"), this.fancyWarpMenu, this.refreshSettingsPageCallback()), "sba_hud_fancywarp", this::refreshSettingsPage)
               .b(this.fancyWarpMenu.isTrue(), new Zh(LC.b("Fancy Warp Menu - Warp Twice"), this.fancyWarpMenuDoubleWarp)),
            new alo(
                  new Zh(LC.b("Dark Auction Timer"), this.showDarkAuctionTimer, this.refreshSettingsPageCallback()),
                  "sba_hud_darkauction",
                  this::refreshSettingsPage
               )
               .b(
                  this.showDarkAuctionTimer.isTrue(),
                  new Zh(LC.b("Dark Auction Timer in Other Games"), this.showDarkAuctionTimerInOtherGames),
                  new Zj(LC.b("Dark Auction Timer - Color"), this.darkAuctionTimerColor)
               ),
            new alo(
                  new Zh(LC.b("Farming Contest Timer"), this.showJacobContestTimer, this.refreshSettingsPageCallback()),
                  "sba_hud_farmingcontest",
                  this::refreshSettingsPage
               )
               .b(
                  this.showJacobContestTimer.isTrue(),
                  new Zh(LC.b("Jacob's Farming Contest Timer in Other Games"), this.showJacobContestTimerInOtherGames),
                  new Zj(LC.b("Jacob's Farming Contest - Color"), this.jacobsContestTimerColor)
               ),
            new alo(LC.b("Status Bars"), "sba_hud_bars", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Hide Food & Armor Bar"), this.hideFoodAndArmorBars),
                  new Zh(LC.b("Hide Vanilla Health Bar"), this.hideVanillaHealthBar),
                  new alo(new Zh(LC.b("Mana Bar"), this.showManaBar, this.refreshSettingsPageCallback()), "sba_hud_bars_mana", this::refreshSettingsPage)
                     .b(this.showManaBar.isTrue(), new Zi(LC.b("Bar Color"), this.manaBarColor, var1x -> this.manaBarColor = var1x)),
                  new alo(
                        new Zh(LC.b("Mana Number"), this.showManaText, this.refreshSettingsPageCallback()),
                        "sba_hud_bars_mananumber",
                        this::refreshSettingsPage
                     )
                     .b(this.showManaText.isTrue(), new Zi(LC.b("Number Color"), this.manaTextBarColor, var1x -> this.manaTextBarColor = var1x)),
                  new alo(new Zh(LC.b("Health Bar"), this.showHealthBar, this.refreshSettingsPageCallback()), "sba_hud_bars_health", this::refreshSettingsPage)
                     .b(
                        this.showHealthBar.isTrue(),
                        new Zi(LC.b("Bar Color"), this.healthBarColor, var1x -> this.healthBarColor = var1x),
                        new Zh(LC.b("Change Health Bar Color for Wither & Poison"), this.changeBarColorForPotions),
                        new Zh(LC.b("Change Health Bar Color for Absorption"), this.changeBarColorForAbsorption)
                     ),
                  new alo(
                        new Zh(LC.b("Health Number"), this.showHealthText, this.refreshSettingsPageCallback()),
                        "sba_hud_bars_healthnumber",
                        this::refreshSettingsPage
                     )
                     .b(this.showHealthText.isTrue(), new Zi(LC.b("Number Color"), this.healthTextBarColor, var1x -> this.healthTextBarColor = var1x)),
                  new alo(
                        new Zh(LC.b("Defence Number"), this.showDefenceText, this.refreshSettingsPageCallback()),
                        "sba_hud_bars_defence",
                        this::refreshSettingsPage
                     )
                     .b(this.showDefenceText.isTrue(), new Zi(LC.b("Number Color"), this.defenceTextBarColor, var1x -> this.defenceTextBarColor = var1x)),
                  new alo(
                        new Zh(LC.b("Defence Percentage"), this.showDefencePercentage, this.refreshSettingsPageCallback()),
                        "sba_hud_bars_defencepct",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.showDefencePercentage.isTrue(),
                        new Zi(LC.b("Percentage Color"), this.defencePercentageBarColor, var1x -> this.defencePercentageBarColor = var1x)
                     ),
                  new alo(
                        new Zh(LC.b("Show Health Updates"), this.showHealthUpdates, this.refreshSettingsPageCallback()),
                        "sba_hud_bars_healthupdate",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.showHealthUpdates.isTrue(),
                        new Zi(LC.b("Health Update Color"), this.healthUpdatesBarColor, var1x -> this.healthUpdatesBarColor = var1x)
                     ),
                  new alo(
                        new Zh(LC.b("Speed Percentage"), this.showSpeedPercentage, this.refreshSettingsPageCallback()),
                        "sba_hud_bars_speed",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.showSpeedPercentage.isTrue(),
                        new Zi(LC.b("Percentage Color"), this.speedPercentageBarColor, var1x -> this.speedPercentageBarColor = var1x)
                     )
               ),
            new alo(
                  new Zh(LC.b("Booster Cookie Timer"), this.showBoosterCookieTimer, this.refreshSettingsPageCallback()),
                  "sba_hud_boostercookie",
                  this::refreshSettingsPage
               )
               .b(
                  this.showBoosterCookieTimer.isTrue(),
                  new Zh(LC.b("Booster Cookie Timer - Minimal Time"), this.boosterCookieTimeLimit, this.refreshSettingsPageCallback())
               )
               .b(
                  this.showBoosterCookieTimer.isTrue() && this.boosterCookieTimeLimit.isTrue(),
                  new Zl(
                     LC.b("Booster Cookie Timer - Hours Left To Show Timer"),
                     (var1x, var2x) -> this.hoursLeftToShowCookieTimer.setValue((int)var2x),
                     this.hoursLeftToShowCookieTimer.floatValue(),
                     1.0F,
                     336.0F,
                     1.0F
                  )
               )
               .b(this.showBoosterCookieTimer.isTrue(), new Zj(LC.b("Booster Cookie Timer - Color"), this.boosterCookieTimerColor)),
            new alo(new Zh(LC.b("Pet Display"), this.enablePetDisplay, var1x -> this.refreshSettingsPage()), "sba_hud_petdisplay", this::refreshSettingsPage)
               .b(
                  this.enablePetDisplay.isTrue(),
                  new Ze<>(
                     LC.b("Pet Display Type"),
                     this.petDisplayType,
                     net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aa.a.values(),
                     var1x -> this.petDisplayType = var1x,
                     net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aa.a::getDisplayName
                  )
               ),
            new alo(new Zh(LC.b("Show Power Orb Status"), this.showPowerOrbStatus, this.refreshSettings), "sba_hud_powerorb", this::refreshSettingsPage)
               .b(this.showPowerOrbStatus.isTrue(), new Zh(LC.b("Detailed Mode"), this.powerOrbDetailedMode)),
            new alo(LC.b("Builders Wand / Ruler"), "sba_hud_wandruler", this::refreshSettingsPage)
               .b(
                  new alo(new Zh(LC.b("Builders Wand Overlay"), this.showBuildersWandOverlay), "sba_hud_builderwand", this::refreshSettingsPage)
                     .b(this.showBuildersWandOverlay.isTrue(), new Zj(LC.b("Overlay Color"), this.showBuildersWandOverlayColor)),
                  new alo(new Zh(LC.b("Ruler Overlay"), this.showBuildersRulerOverlay), "sba_hud_builderruler", this::refreshSettingsPage)
                     .b(
                        this.showBuildersRulerOverlay.isTrue(),
                        new Zj(LC.b("Build Color"), this.showBuildersRulerOverlayColor).ff("showBuildersRulerOverlayColor"),
                        new Zj(LC.b("Remove Color"), this.showBuildersRulerOverlayRemoveColor).ff("showBuildersRulerOverlayRemoveColor")
                     )
               ),
            new alo(new Zh(LC.b("Wither Impact Timer"), this.showWitherImpactTimer, this.refreshSettings), "sba_hud_witherimpact", this::refreshSettingsPage)
               .b(
                  this.showWitherImpactTimer.isTrue(),
                  new Ze<>(
                     LC.b("Timer Display Mode"), this.witherImpactDisplayMode, net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aH.a.values(), var1x -> {
                        if (this.witherImpactDisplayMode != var1x) {
                           this.witherImpactDisplayMode = var1x;
                        }
                     }
                  ),
                  new Zh(LC.b("Hide When Ready"), this.witherImpactHideWhenReady),
                  new Zh(LC.b("Show 1 Decimal Place"), this.witherImpact1Dp)
               ),
            new alo(
                  new Zh(LC.b("Prehistoric Egg Blocks Walked"), this.showPrehistoricEggSteps, this.refreshSettingsPageCallback()),
                  "sba_hud_preheggs",
                  this::refreshSettingsPage
               )
               .b(
                  this.showPrehistoricEggSteps.isTrue(),
                  new Zh(LC.b("Rarity Color"), this.prehistoricDynamicColor),
                  new Zj(LC.b("Color"), this.prehistoricTextColor)
               ),
            new alo(new Zh(LC.b("Bingo Helper"), this.bingoHelper, var1x -> {
                  this.refreshSettings.update(var1x);
                  this.bingoMod.aVz();
               }), "sba_hud_bingohelper", this::refreshSettingsPage)
               .b(this.bingoHelper.isTrue(), new Zh(LC.b("Show Only In Bingo Profile"), this.bingoHelperShowOnlyInBingo)),
            new alo(
                  new Zh(LC.b("Fallen Star Cult Meeting Timer"), this.showFallenStarTimer, this.refreshSettingsPageCallback()),
                  "sba_hud_fallenstar",
                  this::refreshSettingsPage
               )
               .b(
                  this.showFallenStarTimer.isTrue(),
                  new Zh(LC.b("Show Timer In Other Games"), this.showFallenStarTimerInOtherGames),
                  new Zj(LC.b("Timer Color"), this.showFallenStarTimerColor)
               ),
            new alo(
                  new Zh(LC.b("Potion Overlay"), this.showPotionOverlay, this.refreshSettingsPageCallback()),
                  "sba_hud_potionoverlay",
                  this::refreshSettingsPage
               )
               .b(
                  this.showPotionOverlay.isTrue(),
                  new Zh(LC.b("Show Background"), this.showPotionOverlayBackground),
                  new Zh(LC.b("Show As Roman Numerals"), this.potionOverlayRomanNumerals),
                  new Zh(LC.b("Show Disabled Potions"), this.potionOverlayShowDisabled)
               ),
            new alo(
                  new Zh(LC.b("Show Current Lobby Day"), this.enableLobbyDay, this.refreshSettingsPageCallback()),
                  "sba_hud_lobby_day",
                  this::refreshSettingsPage
               )
               .b(this.enableLobbyDay.isTrue(), new Zh(LC.b("Show Current Lobby Day ONLY when under day 30"), this.lobbyDay.showLobbyDayUnder30)),
            new alo(new Zh(LC.b("Essence HUD Element"), this.showEssenceHud, this.refreshSettings), "sba_hud_essence", this::refreshSettingsPage)
               .b(
                  this.showEssenceHud.isTrue(),
                  new Zj(LC.b("Text Color"), this.showEssenceHudColor),
                  new Zh(LC.b("Show Essence Based On Island"), this.essenceHudIslandSpecific, this.refreshSettings)
               )
               .b(
                  this.showEssenceHud.isTrue() && this.essenceHudIslandSpecific.isFalse(),
                  new Zh(LC.b("Show Wither Essence"), this.showWitherEssenceInHud),
                  new Zh(LC.b("Show Spider Essence"), this.showSpiderEssenceInHud),
                  new Zh(LC.b("Show Undead Essence"), this.showUndeadEssenceInHud),
                  new Zh(LC.b("Show Dragon Essence"), this.showDragonEssenceInHud),
                  new Zh(LC.b("Show Gold Essence"), this.showGoldEssenceInHud),
                  new Zh(LC.b("Show Diamond Essence"), this.showDiamondEssenceInHud),
                  new Zh(LC.b("Show Ice Essence"), this.showIceEssenceInHud),
                  new Zh(LC.b("Show Crimson Essence"), this.showCrimsonEssenceInHud)
               )
         )
         .a(this.a(aiO.HUD))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Badlion Font"), this.fancyFont),
                  new Zh(LC.b("Warning When Potions About To End"), this.warningWhenPotionsEnding),
                  new Zh(LC.b("Legion Player Counter"), this.showLegionCounter),
                  new Zh(LC.b("Item Pickup Log"), this.itemPickupLog),
                  new Zh(LC.b("Show Ticker Charges"), this.showTickerChargesDisplay),
                  new Zh(LC.b("Rock Pet Counter"), this.showRockPetCounter),
                  new Zh(LC.b("Dolphin Pet Counter"), this.showDolphinPetCounter),
                  new Zh(LC.b("Hide Pet Health Bar"), this.hidePetHealthBar)
               )
               .b(this.a(aiO.HUD_OTHER))
         );
      YQ var41 = var4.b(LC.b("Items / Inventory"), gP.xC);
      var41.a(
            new alo(
                  new Zh(
                        LC.b("Item Search"),
                        LC.b("Searches for items by name {0}lore: Searches items by lore", "\n"),
                        this.guiSearch,
                        this.refreshSettingsPageCallback()
                     )
                     .ff("guiSearch"),
                  "sba_itemsinv_itemsearch",
                  this::refreshSettingsPage
               )
               .b(this.guiSearch.isTrue(), new Zj(LC.b("Highlight Color"), this.guiSearchColor).ff("guiSearchColor").aoK()),
            new alo(
                  new Zh(LC.b("Backpack Preview"), LC.b("Shows the contents in your backpacks."), this.showBackpackPreview, this.refreshSettingsPageCallback()),
                  "sba_itemsinv_backpackprev",
                  this::refreshSettingsPage
               )
               .b(this.showBackpackPreview.isTrue(), new Zh(LC.b("Show Only By Pressing Shift"), this.showBackpackPreviewShift)),
            new alo(
                  new Zh(LC.b("Item Rarity Showcase"), this.itemRarityShowcase, this.refreshSettingsPageCallback()),
                  "sba_itemsinv_itemrarity",
                  this::refreshSettingsPage
               )
               .b(this.itemRarityShowcase.isTrue(), new Zh(LC.b("Rounded Edges"), this.itemRarityShowcaseRounded)),
            new alo(
                  new Zh(LC.b("Hotbar Drop Confirmation"), this.dropConfirmation, this.refreshSettingsPageCallback()),
                  "sba_itemsinv_dropconfirm",
                  this::refreshSettingsPage
               )
               .b(this.dropConfirmation.isTrue(), new Zh(LC.b("Activate In Other Games"), this.dropConfirmationInOtherGames)),
            new alo(
                  new Zh(LC.b("Inventory Slot Locking"), this.lockInventorySlots, this.refreshSettingsPageCallback()),
                  "sba_itemsinv_slotlock",
                  this::refreshSettingsPage
               )
               .b(this.lockInventorySlots.isTrue(), new Zp(LC.b("Locking Keybind"), this.lockInventorySlotKeybinding)),
            new alo(new Zh(LC.b("Inventory Slot Binding"), this.bindInventorySlots, this.refreshSettings), "sba_itemsinv_slotbind", this::refreshSettingsPage)
               .b(this.bindInventorySlots.isTrue(), new Zp(LC.b("Binding Keybind (held)"), this.bindInventorySlotKeybinding)),
            new alo(
                  new Zh(LC.b("Show Item Base Stat Boost"), this.showBaseStatBoost, this.refreshSettings),
                  "sba_itemsinv_basestatboost",
                  this::refreshSettingsPage
               )
               .b(
                  this.showBaseStatBoost.isTrue(),
                  new Zi(LC.b("Color"), this.showBaseStatBoostColor, var1x -> this.showBaseStatBoostColor = var1x),
                  new Zh(LC.b("Color Base Stat Boost By Rarity"), this.showBaseStatBoostColorByRarity)
               ),
            new alo(
                  new Zh(LC.b("Show If Item Is Recombobulated"), this.showRarityUpgraded, this.refreshSettingsPageCallback()),
                  "sba_itemsinv_recombob",
                  this::refreshSettingsPage
               )
               .b(this.showRarityUpgraded.isTrue(), new Zi(LC.b("Color"), this.showRarityUpgradedColor, var1x -> this.showRarityUpgradedColor = var1x)),
            new alo(LC.b("Gemstone / Power Scroll Buffs"), "sba_itemsinv_gemscrollbuff", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Show Gemstone Buffs"), this.showGemstoneBuffs, this.refreshSettings),
                  new Zh(LC.b("Show Power Scroll Buffs"), this.showPowerScrollBuffs, this.refreshSettings)
               ),
            new alo(
                  new Zh(LC.b("Ability Cooldown Timer"), this.showAbilityCooldownTimer, this.refreshSettings),
                  "sba_itemsinv_abilitycooldown",
                  this::refreshSettingsPage
               )
               .b(
                  this.showAbilityCooldownTimer.isTrue(),
                  new Zh(LC.b("Show Item"), this.abilityCooldownItem),
                  new alo(
                        new Zh(LC.b("Dynamic Color"), this.abilityCooldownDynamicColor, this.refreshSettings),
                        "sba_itemsinv_abilitycooldown_dynamic_color",
                        this::refreshSettingsPage
                     )
                     .b(this.abilityCooldownDynamicColor.isFalse(), new Zj(LC.b("Static Timer Color"), this.abilityCooldownColor)),
                  new Zs(LC.b("Background"), this.abilityCooldownTimer.getGraphicModeSettings().jg()),
                  new Zs(LC.b("Border"), this.abilityCooldownTimer.getGraphicModeSettings().jh()),
                  new Zh(LC.b("Hide Cooldown Messages"), this.hideCooldownMessages)
               ),
            new alo(new Zh(LC.b("Items/Recipe UI"), this.enableItemsUi), "sba_itemsinv_itemsrecipeui", this::refreshSettingsPage)
               .b(
                  this.enableItemsUi.isTrue(),
                  new Zp(LC.b("Toggle Keybind"), this.itemsAndRecipeUiKeybinding),
                  new Ze<>(LC.b("Display Type"), this.itemUiDisplayType, nJ.values(), var1x -> {
                     if (this.itemUiDisplayType != var1x) {
                        this.itemUiDisplayType = var1x;
                     }
                  }, nJ::getName),
                  new Zh(LC.b("Render Item Cosmetics"), this.itemsUiDisplayCosmetics)
               ),
            new alo(
                  new Zh(LC.b("Etherwarp Overlay"), this.showEtherwarpOverlay, this.refreshSettingsPageCallback()),
                  "sba_itemsinv_etherwarp",
                  this::refreshSettingsPage
               )
               .b(
                  this.showEtherwarpOverlay.isTrue(),
                  new Zj(LC.b("Allowed Color"), this.etherwarpOverlayAllowed),
                  new Zj(LC.b("Denied Color"), this.etherwarpOverlayDenied)
               ),
            new alo(
                  new Zh(LC.b("Gyrokinetic Wand Overlay"), this.showGyroOverlay, this.refreshSettingsPageCallback()),
                  "sba_itemsinv_gyrokinwand",
                  this::refreshSettingsPage
               )
               .b(this.showGyroOverlay.isTrue(), new Zj(LC.b("Overlay Color"), this.gyroOverlayColor)),
            new alo(
                  new Zh(LC.b("Inventory Buttons"), this.inventoryButtonsEnabled, this.refreshSettingsPageCallback()),
                  "sba_itemsinv_buttons",
                  this::refreshSettingsPage
               )
               .b(
                  this.inventoryButtonsEnabled.isTrue(),
                  LC.b("Edit Inventory Buttons"),
                  () -> db.getInstance().fI().d(new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.P(true), true)
               ),
            new alo(
                  new Zh(LC.b("Chest Value"), LC.b("Shows how much all items are worth in the open chest"), this.enableChestWorth, this.refreshSettings),
                  "sba_itemsinv_chestvalue",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableChestWorth.isTrue(),
                  new Ze<>(
                     LC.b("Show Value In What Gui's"), this.enableChestWorthWhere, aro.b.values(), var1x -> this.enableChestWorthWhere = var1x, aro.b::getText
                  )
               )
         )
         .a(this.a(aiO.ITEMS_INVENTORY))
         .a(
            new alo(new Zh(LC.b("Show Item TimeStamp"), this.showItemTimestamp, this.refreshSettings), "sba_item_timestamp", this::refreshSettingsPage)
               .b(this.showItemTimestamp.isTrue(), new Zp(LC.b("Show Item Age"), this.showItemAgeKeybind)),
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Storage Overlay"), LC.b("Custom overlay for the storage menu"), this.customStorageOverlay).ff("customStorageOverlay"),
                  new Zh(LC.b("Make Backpack Inventories Colored"), this.makeBackpackInventoriesColored),
                  new Zh(LC.b("Show Personal Compactor Preview"), this.showPersonalCompactorPreview),
                  new Zh(LC.b("Don't Reset Cursor Between Inventories"), this.dontResetCursorInventory),
                  new Zh(LC.b("Choose Crafting Patterns"), this.craftingPatterns),
                  new Zh(LC.b("Enhanced Minion Menu"), this.enhancedMinionMenu),
                  new Zh(LC.b("Cake Bag Preview"), this.cakeBagPreview),
                  new Zh(
                     LC.b("Share Item Info In Chat"),
                     LC.b(
                        "Allows you to type [item] in chat, and other users on BLC can hover over this message to view the name & lore of your currently held item."
                     ),
                     this.shareItemInfo
                  ),
                  new Zh(
                     LC.b("Block Zapper / Builders Ruler Fatigue Timer"),
                     LC.b("When its fatigued just go to hub then wait for it to no longer be!"),
                     this.blockZapperBuilderRulerTimer
                  )
               )
               .b(
                  db.getInstance().fr() == aBS.v1_8,
                  new Zh(LC.b("Prevent Selling/Dropping Rare Items"), this.preventDropSellRareItems),
                  new Zh(LC.b("Show Glowing Items On Island"), this.showGlowingItemsOnIsland),
                  new Zh(
                     LC.b("Glowing Dropped Items"),
                     this.glowingDroppedItems,
                     var1x -> {
                        this.glowingDroppedItems.setValue(var1x.getValue());
                        if (var1x.getValue() && WF.aic()) {
                           qk var2x = new qk(
                              LC.b("Fast Render Notice"),
                              LC.b(
                                 "This feature does not work with fast render enabled.{0}In order to use this feature, disable fast render by going to Options > Video Settings > Performance.",
                                 "\n\n"
                              ),
                              LC.b("Okay"),
                              null,
                              null
                           );
                           db.getInstance().fI().a(var2x, true);
                        }
                     }
                  )
               )
               .b(this.a(aiO.ITEMS_INVENTORY_OTHER))
         );
      YQ var19 = var4.b(LC.b("Mining"), gP.xD);
      var19.a(
            new alo(
                  new Zh(
                     LC.b("Crystal Hollows Mouse Lock"),
                     LC.b("Locks your in-game mouse so that it does not move anymore to make tunnel mining easier in the Crystal Hollows."),
                     this.mouseLockScatha,
                     this.refreshSettings
                  ),
                  "sba_mining_mouse_lock",
                  this::refreshSettingsPage
               )
               .b(
                  this.mouseLockScatha.isTrue(),
                  new Zp(LC.b("Toggle Mouse Lock"), this.toggleMouseLockKeybind),
                  new Zs(
                     LC.b("Mouse Lock Warning Text"),
                     LC.b("Shows a warning if you have mouse lock enabled. This can be moved & resized just like other mods."),
                     this.mouseLockWarningColor
                  )
               ),
            new alo(
                  new Zh(LC.b("Mining Islands Scoreboard"), this.dwarvenMinesScoreboard.aXV(), this.refreshSettingsPageCallback()),
                  "sba_mining_dwarvenMinesScoreboard",
                  this::refreshSettingsPage
               )
               .b(
                  this.dwarvenMinesScoreboard.aXV().isTrue(),
                  new Ze<>(LC.b("Drill Fuel Display"), this.dwarvenMinesScoreboard.aXW(), DwarvenMinesScoreboard.DrillDisplayMode.values(), var1x -> {
                     if (this.aDb().aXW() != var1x) {
                        this.aDb().b(var1x);
                     }
                  }, DwarvenMinesScoreboard.DrillDisplayMode::getName),
                  new Ze<>(
                     LC.b("Commission Progress Display"), this.dwarvenMinesScoreboard.aXX(), DwarvenMinesScoreboard.ProgressDisplayType.values(), var1x -> {
                        if (this.aDb().aXX() != var1x) {
                           this.aDb().b(var1x);
                        }
                     }, DwarvenMinesScoreboard.ProgressDisplayType::getName
                  ),
                  new Zs(LC.b("Background"), this.dwarvenMinesScoreboard.getGraphicModeSettings().jg()),
                  new Zs(LC.b("Border"), this.dwarvenMinesScoreboard.getGraphicModeSettings().jh()),
                  new Zh(LC.b("Show Commissions"), this.dwarvenMinesScoreboard.showCommissions),
                  new Zh(LC.b("Show Drill"), this.dwarvenMinesScoreboard.showDrill),
                  new Zh(LC.b("Show Forges"), this.dwarvenMinesScoreboard.showForges),
                  new Zh(LC.b("Show Event"), this.dwarvenMinesScoreboard.showEvent),
                  new Zh(LC.b("Show Powders"), this.dwarvenMinesScoreboard.showPowders)
               ),
            new alo(
                  new Zh(LC.b("Minion Buff Crystal Radius Showcase"), this.radiusShowcase, this.refreshSettingsPageCallback()),
                  "sba_mining_radiusShowcase",
                  this::refreshSettingsPage
               )
               .b(this.radiusShowcase.isTrue(), new Zj(LC.b("Color"), this.radiusShowcaseColor).aoK()),
            new alo(LC.b("Waypoints"), "sba_mining_waypoints", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Dwarven Mines"), this.showDwarvenMinesWaypoints, this.refreshSettings),
                  new alo(
                        new Zh(LC.b("Crystal Hollows"), this.showCrystalHollowsWaypoints, this.refreshSettings),
                        "sba_mining_waypoints_ch",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.showCrystalHollowsWaypoints.isTrue(),
                        new Zh(LC.b("Add Waypoints Automatically"), this.automaticallyAddWaypoints),
                        new Zh(LC.b("Show Waypoints On Map"), this.showCrystalHollowsWaypointOnMap),
                        new alo(
                              new Zh(LC.b("Gemstone Waypoints"), this.enableGemstoneWaypoints, this.refreshSettings),
                              "sba_mining_waypoints_chgems",
                              this::refreshSettingsPage
                           )
                           .b(
                              this.enableGemstoneWaypoints.isTrue(),
                              new Zj(LC.b("Waypoint Background Color"), this.gemstonesWaypointBackground),
                              new Zj(LC.b("Waypoint Text Color"), this.gemstonesWaypointText)
                           )
                     ),
                  new alo(LC.b("Global Settings"), "sba_mining_waypoints_global", this::refreshSettingsPage)
                     .b(
                        this.showCrystalHollowsWaypoints.isTrue() || this.showDwarvenMinesWaypoints.isTrue(),
                        new Zj(LC.b("Waypoint Background Color"), this.dwarvenMinesWaypointBackground),
                        new Zj(LC.b("Waypoint Text Color"), this.dwarvenMinesWaypointText),
                        new alo(
                              new Zh(LC.b("Dynamic Waypoint Color"), this.dwarvenMinesWaypointsDynamicColor, this.refreshSettingsPageCallback()),
                              "sba_mining_waypoints_global_dynamiccolor",
                              this::refreshSettingsPage
                           )
                           .b(
                              this.dwarvenMinesWaypointsDynamicColor.isFalse(),
                              new Zj(LC.b("Waypoint Distance Color"), this.dwarvenMinesWaypointsDistanceColor)
                           ),
                        new Zh(LC.b("Waypoint Focus On Aim"), this.dwarvenMinesWaypointsFocusOnAim),
                        new Zp(LC.b("Waypoint Toggle Keybind"), this.dwarvenMinesWaypointToggle)
                     )
               ),
            new alo(
                  new Zh(
                     LC.b("Automaton Parts Showcase"),
                     LC.b("Displays Automaton parts held in inventory after first interaction with {0} in the Precursor City", "Professor Robot"),
                     this.showAutomatonParts,
                     this.refreshSettings
                  ),
                  "sba_mining_automaton",
                  this::refreshSettingsPage
               )
               .b(this.showAutomatonParts.isTrue(), new Zh(LC.b("Automaton Parts - Message When In Inventory"), this.showAutomatonPartsMessage))
               .b(
                  this.showAutomatonParts.isTrue(),
                  LC.b("Reset Automaton Data"),
                  () -> {
                     qk var0 = new qk(
                        LC.b("Reset Automaton Data"),
                        LC.b("Are you sure you want to reset all your automaton parts data for the profile {0}?", bhA.getProfileName()),
                        LC.b("Yes"),
                        LC.b("No"),
                        var0x -> {
                           if (var0x) {
                              aoE.aRT().aRR().w(DwarvenMinesData.aOW());
                           }
                        }
                     );
                     db.getInstance().fI().a(var0, true);
                  }
               ),
            new alo(
                  new Zh(LC.b("Mining Duration Pass Showcase"), this.showMiningPass, this.refreshSettings),
                  "sba_mining_durationpass",
                  this::refreshSettingsPage
               )
               .b(
                  this.showMiningPass.isTrue(),
                  new alo(
                        new Zh(LC.b("Dynamic Color"), this.dynamicMiningPassColor, this.refreshSettings), "sba_mining_durationpass", this::refreshSettingsPage
                     )
                     .b(this.dynamicMiningPassColor.isFalse(), new Zj(LC.b("Mining Duration Pass - Color"), this.miningPassColor)),
                  new Zh(LC.b("Digital Format"), this.digitalMiningPassFormat)
               ),
            new alo(LC.b("Minimaps"), "sba_mining_minimaps", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Crystal Hollows Map"), this.showCrystalHollowsMap),
                  new alo(
                        new Zh(LC.b("Dwarven Mines Map"), this.showDwarvenMinesMap, this.refreshSettings),
                        "sba_mining_minimaps_dwarf",
                        this::refreshSettingsPage
                     )
                     .b(this.showDwarvenMinesMap.isTrue(), new Zj(LC.b("Marker Color"), this.dwarvenMinesMapColor).aoK())
               ),
            new alo(LC.b("Mines Of Divan"), "sba_mining_divan", this::refreshSettingsPage)
               .b(new Zh(LC.b("Metal Detector Helper"), this.minesOfDivanMetalDetectorHelper), new Zh(LC.b("All Tools Alert"), this.minesOfDivanAllToolsAlert)),
            new alo(
                  new Zh(LC.b("Treasure Chest Helper"), this.showTreasureChestHelper, this.refreshSettings),
                  "sba_mining_treasurechest",
                  this::refreshSettingsPage
               )
               .b(this.showTreasureChestHelper.isTrue(), new Zh(LC.b("Replace Particles"), this.treasureChestReplaceParticles)),
            new alo(
                  new Zh(LC.b("Pickonimbus Durability Display"), this.showPickonimbusDurability, this.refreshSettings),
                  "sba_mining_pickonimbus",
                  this::refreshSettingsPage
               )
               .b(
                  this.showPickonimbusDurability.isTrue(),
                  new Zh(LC.b("Show Durability Bar"), this.showPickonimbusDurabilityBar),
                  new Zh(LC.b("Show Display"), this.showPickonimbusDurabilityDisplay),
                  new Zh(LC.b("Show Display Only When Held"), this.showPickonimbusDurabilityDisplayWhenHeld)
               ),
            new alo(LC.b("Mining Trackers"), "sba_mining_trackers", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Gemstone Mine Tracker"), this.trackGemstoneMine).ff("trackGemstoneMine"),
                  new Zh(LC.b("Show Powder Mining Tracker"), this.showPowderMiningTracker),
                  new alo(
                        new Zh(LC.b("Gemstone Mining Profit Display"), this.showGemstoneMiningProfit, this.refreshSettingsPageCallback()),
                        "sba_mining_trackers_profit",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.showGemstoneMiningProfit.isTrue(),
                        new Zh(LC.b("Use NPC Sell Price"), this.gemstoneMiningProfitUseNpcPrice),
                        new Zi(LC.b("Key Color"), this.gemstoneMiningProfitKeyColor, var1x -> {
                           this.gemstoneMiningProfitKeyColor = var1x;
                           this.gemstoneMiningProfit.aPb();
                        }),
                        new Zi(LC.b("Value Color"), this.gemstoneMiningProfitValueColor, var1x -> {
                           this.gemstoneMiningProfitValueColor = var1x;
                           this.gemstoneMiningProfit.aPb();
                        })
                     )
               ),
            new alo(new Zh(LC.b("Scatha Tracker"), this.showScathaCounterHud, this.refreshSettings), "sba_mining_scathas", this::refreshSettingsPage)
               .b(
                  this.showScathaCounterHud.isTrue(),
                  new Zh(LC.b("Show Cooldown"), this.scathaCounterCooldown),
                  new Zh(LC.b("Show Since Last Pet"), this.scathaCounterSinceLastPet),
                  new Zh(LC.b("Show Since Last Scatha"), this.scathaCounterSinceLastScatha),
                  new Zh(LC.b("Show Time Farming"), this.scathaCounterTimeFarming),
                  new Zh(LC.b("Show Scatha Streak"), this.scathaCounterScathaStreak),
                  new Zh(LC.b("Show Lobby Time & Progress To Wall"), this.scathaCounterTimeAndWall),
                  new Zh(LC.b("Show Spawns Table"), this.scathaCounterSpawnsTable),
                  new Zh(LC.b("Show Pet Drops"), this.scathaCounterPetsCounter)
               )
         )
         .a(this.a(aiO.MINING))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Only Mine Ores in the Deep Caverns"), this.onlyMineOresDeepCavern),
                  new Zh(LC.b("Only Mine Valuables in the Nether"), this.onlyMineValuablesNether),
                  new Zh(LC.b("Disable SkyblockAddons Mining Messages"), this.disableSBAMiningMessages),
                  new Zh(LC.b("Sky Mall Buff Alert"), this.skyMallBuffWarning),
                  new Zh(LC.b("Worm Spawn Warning"), this.wormSpawnWarning),
                  new Zh(LC.b("Show Mining Boost Alert"), this.showMiningBoostAlert),
                  new Zh(LC.b("Titanium Spawn Alert"), this.enableTitaniumAlert),
                  new Zh(LC.b("Fossil Excavator Solver"), this.fossilExcavatorSolverEnabled),
                  new Zh(LC.b("Glacial Mineshaft Corpse Waypoints"), this.glacialMineshaftCorpseLocations)
               )
               .b(this.a(aiO.MINING_OTHER))
         );
      YQ var20 = var4.b(LC.b("Other"), gP.xE);
      var20.a("Skyblock Challenges", () -> db.getInstance().fI().l(nG.class));
      var20.a(
            new alo(new Zh(LC.b("Small Players"), this.smallPlayersEnabled, this.refreshSettings), "sba_other_smallplayers", this::refreshSettingsPage)
               .b(this.smallPlayersEnabled.isTrue(), new Zh(LC.b("Change Self Size"), this.smallPlayersSelfEnabled, this.refreshSettings))
               .b(
                  this.smallPlayersEnabled.isTrue() && this.smallPlayersSelfEnabled.isTrue(),
                  new Zl(LC.b("Self Size"), this.smallPlayersSelfScale, 0.1F, 1.0F, 0.1F)
               )
               .b(this.smallPlayersEnabled.isTrue(), new Zh(LC.b("Change Others Size"), this.smallPlayersOthersEnabled, this.refreshSettings))
               .b(
                  this.smallPlayersEnabled.isTrue() && this.smallPlayersOthersEnabled.isTrue(),
                  new Zl(LC.b("Others Size"), this.smallPlayersOthersScale, 0.1F, 1.0F, 0.1F),
                  new Zh(LC.b("Don't Make NPCs Small"), this.smallPlayersNoNpcs)
               ),
            new alo(
                  new Zh(LC.b("Show Birch Park Rainmaker Timer"), this.showBirchParkRainmakerTimer, this.refreshSettings),
                  "sba_other_rainmaker",
                  this::refreshSettingsPage
               )
               .b(this.showBirchParkRainmakerTimer.isTrue(), new Zj(LC.b("Show Birch Park Rainmaker Timer - Color"), this.birchParkRainmakerTimerColor)),
            new alo(new Zh(LC.b("Combat Timer Display"), this.showCombatTimerDisplay, this.refreshSettings), "sba_other_combattimer", this::refreshSettingsPage)
               .b(this.showCombatTimerDisplay.isTrue(), new Zj(LC.b("Color"), this.combatTimerDisplayColor)),
            new alo(
                  new Zh(LC.b("Highlight Glowing Mushrooms"), this.highlightGlowingMushrooms, this.refreshSettingsPageCallback()),
                  "sba_other_glowingmushroom",
                  this::refreshSettingsPage
               )
               .b(this.highlightGlowingMushrooms.isTrue(), new Zj(LC.b("Mushroom Color"), this.glowingMushroomColor)),
            new alo(LC.b("Spider's Den Rain/Thunder Timers"), "sba_other_rainthunder", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Spider's Den Thunder Timer"), this.showDenThunderTimer, this.refreshSettingsPageCallback()),
                  new Zh(LC.b("Spider's Den Rain Timer"), this.showDenRainTimer, this.refreshSettingsPageCallback())
               )
               .b(
                  this.showDenRainTimer.isTrue() || this.showDenThunderTimer.isTrue(),
                  new Zh(LC.b("Spider's Den Rain/Thunder Timer Background"), this.showDenRainTimerBackground),
                  new Zh(LC.b("Spider's Den Rain/Thunder Timer Only In Den"), this.showDenRainTimerOnlyInDen)
               ),
            new alo(LC.b("BLC Party Sync"), "sba_other_blcparty", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Sync Slayer Waypoints Through BLC Party"), this.locationShareShareSlayers),
                  new Zh(LC.b("Sync Vanquisher Waypoints Through BLC Party"), this.locationShareShareVanquishers)
               )
         )
         .a(this.a(aiO.OTHER))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Disable Teleport Pad Messages"), this.disableTeleportPadMessages),
                  new Zh(LC.b("Enchants & Reforges"), this.showEnchantmentsReforges),
                  new Zh(LC.b("Disable Night Vision Potion Blinking"), this.avoidBlinkingNightVision),
                  new Zh(LC.b("No Arrows Left Alert"), this.noArrowsLeftAlert),
                  new Zh(LC.b("Show Broken Dragon Fragments"), this.showBrokenFragments),
                  new Zh(LC.b("Middle Click Skyblock GUIs"), this.middleClickSkyblockGuis),
                  new Zh(LC.b("Calculator In Signs"), this.calcInSigns)
               )
               .b(this.a(aiO.OTHER_OTHER))
         );
      YQ var21 = var4.b(LC.b("Player Stats"), gP.xF);
      var21.a(
            new alo(
                  new Zh(LC.b("Player Viewer"), this.playerViewer, this.refreshSettingsPageCallback()),
                  "sba_playerstats_playerviewer",
                  this::refreshSettingsPage
               )
               .b(this.playerViewer.isTrue(), new Zp(LC.b("Open Player Viewer"), this.activatePlayerViewer)),
            new alo(LC.b("Stats Showcase"), "sba_playerstats_statsshowcase", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Enable Stats Showcase"), this.skyblockStatsDisplay.ban()),
                  new Ze<>(LC.b("Display Option"), this.skyblockStatsDisplay.bap(), asf.a.values(), this.skyblockStatsDisplay::b, asf.a::getNiceName),
                  new alo(
                        new Zh(LC.b("Dungeon Stats"), this.dungeonStatsDisplay.bai(), this.refreshSettingsPageCallback()),
                        "sba_playerstats_statsshowcase_dungeons",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.dungeonStatsDisplay.bai().isTrue(),
                        new alo(
                              new Zh(
                                 LC.b("Separate Dungeon Stats"),
                                 LC.b("If enabled, the dungeon stats will be separated into a new HUD on the screen."),
                                 this.dungeonStatsDisplay.baj(),
                                 this.refreshSettingsPageCallback()
                              ),
                              "sba_playerstats_statsshowcase_dungeons_seperate",
                              this::refreshSettingsPage
                           )
                           .b(
                              this.dungeonStatsDisplay.baj().isTrue(),
                              new Zs(LC.b("Stats Showcase - Dungeon Stats Background"), this.dungeonStatsDisplay.getGraphicModeSettings().jg()),
                              new Zs(LC.b("Stats Showcase - Dungeon Stats Border"), this.dungeonStatsDisplay.getGraphicModeSettings().jh())
                           )
                     ),
                  new Zh(
                     LC.b("Update Dynamically"),
                     LC.b("When enabled, the stats display will dynamically update based on your location or what you're doing."),
                     this.skyblockStatsDisplay.bao()
                  ),
                  new Zh(
                     LC.b("Session Only"),
                     LC.b("When disabled, stats will always show total. Otherwise it updates appropriately to your progress in your sessions."),
                     this.skyblockStatsDisplay.baq(),
                     this.refreshSettingsPageCallback()
                  ),
                  new alo(
                        new Zh(LC.b("Split Display"), this.skyblockStatsDisplay.bar(), this.refreshSettings),
                        "sba_playerstats_statsshowcase_split",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.skyblockStatsDisplay.bar().isTrue(),
                        new Zs(LC.b("Background"), this.skyblockStatsDisplay.getGraphicModeSettings().jg()),
                        new Zs(LC.b("Border"), this.skyblockStatsDisplay.getGraphicModeSettings().jh())
                     )
               )
               .c(
                  LC.b("Reset Session Data"),
                  () -> {
                     qk var0 = new qk(
                        LC.b("Reset Session Data"),
                        LC.b("Are you sure you want to reset your current session data? No total stats will be lost."),
                        LC.b("Yes"),
                        LC.b("No"),
                        var0x -> {
                           if (var0x) {
                              asf.aRT().aRS();
                           }
                        }
                     );
                     db.getInstance().fI().a(var0, true);
                  }
               )
         )
         .a(this.a(aiO.PLAYER_STATS))
         .a(new alo(LC.b("Other"), (MutableBoolean)null, null).b(new Zh(LC.b("Stats Commands"), this.enableStatsCommands)).b(this.a(aiO.PLAYER_STATS_OTHER)));
      YQ var22 = var4.b(LC.b("Profit Calculator"), gP.xG);
      var22.a(
            new alo(
                  new Zh(LC.b("Enable Dungeon Profit Calculator"), this.enableDungeonProfitCalculator, this.refreshSettings),
                  "sba_profitcalc_dungeon",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableDungeonProfitCalculator.isTrue(),
                  new Ze<>(
                     LC.b("Dungeon Profit Calculator - Calculate By"),
                     this.dungeonProfitCalculatorType,
                     net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v.a.values(),
                     var1x -> this.dungeonProfitCalculatorType = var1x,
                     net.badlion.clientcommon.mods.misc.skyblockaddons.mods.v.a::getName
                  )
               )
         )
         .a(this.a(aiO.PROFIT_CALC))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(new Zh(LC.b("Highlight Unopened Chests At Croesus"), this.highlightUnopenedCroesusChests))
               .b(this.a(aiO.PROFIT_CALC_OTHER))
         );
      YQ var23 = var4.b(LC.b("QoL"), gP.xH);
      if (db.getInstance().fr().is1_8()) {
         var23.a(
            new alo(new Zh(LC.b("Update Crop Hitboxes To 1.12"), this.updatedCropHitboxes, var1x -> {
                  this.refreshSettings.update(var1x);
                  if (var1x.isFalse()) {
                     this.updatedCropHitboxesInOtherGames.setValue(false);
                  }
               }).ff("updatedCropHitboxes"), "sba_qol_crophitbox", this::refreshSettingsPage)
               .b(
                  this.updatedCropHitboxes.isTrue(),
                  new Zh(LC.b("Update Crop Hitboxes To 1.12 In Other Games"), this.updatedCropHitboxesInOtherGames).ff("updatedCropHitboxesInOtherGames")
               )
         );
      }

      var23.a(
            new alo(LC.b("Entity Hider"), "sba_qol_playerhider", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Hide Players Near NPCs"), this.hidePlayersNearNPCs),
                  new alo(
                        new Zh(LC.b("Hide Far Entities In Lobby"), this.hidePlayersInLobby, this.refreshSettingsPageCallback()),
                        "sba_qol_playerhider_farentities",
                        this::refreshSettingsPage
                     )
                     .b(this.hidePlayersInLobby.isTrue(), new Zl(LC.b("Hide Close Players In Lobby"), this.hiddenPlayerRadius, 0.0F, 7.0F, 0.5F))
               ),
            new alo(LC.b("Jungle Axe / Treecapitator"), "sba_qol_axes", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Jungle Axe Cooldown"), this.jungleAxeCooldown),
                  new alo(
                        new Zh(LC.b("Jungle Axe/Treecapitator Overlay"), this.jungleAxeTreecapitatorIndicator, this.refreshSettingsPageCallback()),
                        "sba_qol_axes_overlay",
                        this::refreshSettingsPage
                     )
                     .b(this.jungleAxeTreecapitatorIndicator.isTrue(), new Zj(LC.b("Overlay Color"), this.jungleAxeAOEIndicatorColor).aoK())
               ),
            new alo(LC.b("Warnings"), "sba_qol_warnings", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Full Inventory Warning"), this.alertInventoryFull),
                  new alo(LC.b("Minion Warnings"), "sba_qol_warnings_minion", this::refreshSettingsPage)
                     .b(
                        this.alertsColor.isEnabled(),
                        new Zh(LC.b("\"Minion Cannot Reach\" Warning"), this.alertStoppedMinions),
                        new Zh(LC.b("Full Minion Warning"), this.alertFullMinions),
                        new Zj(LC.b("Minion Warnings Color"), this.minionWarningsColor).aoK(),
                        new Zh(LC.b("Disable Minion Location Warning"), this.disableMinionLocationWarning)
                     ),
                  new alo(
                        new Zj(LC.b("Warnings Color"), this.alertsColor).aoK().K(var1x -> this.refreshSettingsPage()),
                        "sba_qol_warnings_warningscolor",
                        this::refreshSettingsPage
                     )
                     .b(this.alertsColor.isEnabled(), new Zl(LC.b("Warning Duration"), this.warningCooldown, 0.0F, 100.0F, 1.0F))
               ),
            new alo(LC.b("Sounds Muting"), "sba_qol_sounds", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Fish Hat"), this.muteFishHat),
                  new Zh(LC.b("Stereo Pants"), this.muteStereoPants),
                  new Zh(LC.b("Bonzo Staff Sounds"), this.stopBonzoStaffSounds)
               ),
            new alo(new Zh(LC.b("Breadcrumbs"), this.enableBreadCrumbs, this.refreshSettingsPageCallback()), "sba_qol_breadcrumbs", this::refreshSettingsPage)
               .b(
                  this.enableBreadCrumbs.isTrue(),
                  new Zh(LC.b("Only In The Dwarven Mines"), this.enableBreadCrumbsOnlyDwarvenMines),
                  new Zh(LC.b("Only In The Crystal Hollows"), this.enableBreadCrumbsOnlyCrystalHollows),
                  new alo(
                        new Zh(LC.b("Draw Line Between Breadcrumbs"), this.breadCrumbsLine, this.refreshSettingsPageCallback()),
                        "sba_qol_breadcrumbs_line",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.breadCrumbsLine.isTrue(),
                        new Zl(LC.b("Line Thickness"), this.breadCrumbsLineThickness, 1.0F, 10.0F, 1.0F),
                        new Zj(LC.b("Line Color"), this.breadCrumbsLineColor)
                     ),
                  new Zl(LC.b("Size"), this.breadCrumbsSize, 0.1F, 1.0F, 0.1F),
                  new Zl(LC.b("Distance Between Breadcrumbs"), this.breadCrumbsDistance, 1.0F, 100.0F, 1.0F),
                  new Zl(LC.b("Duration"), this.breadCrumbsDuration, 5.0F, 90.0F, 5.0F),
                  new Zj(LC.b("Color"), this.breadCrumbsColor)
               ),
            new alo(
                  new Zh(LC.b("Send Location In Chat"), this.enableSendChatLocation, this.refreshSettingsPageCallback()).ff("enableSendChatLocation"),
                  "sba_qol_locationchat",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableSendChatLocation.isTrue(),
                  new Zh(LC.b("Always Show Temporary Chat Location Waypoints"), this.enableChatLocationWaypoints),
                  new Zh(LC.b("Add Own Chat Location"), this.enableAddOwnChatLocation),
                  new Zl(LC.b("Chat Location Waypoints Duration"), this.waypointLength, 1.0F, 10.0F),
                  new Zp(LC.b("Temporary Chat Location Waypoints"), this.chatLocationTemporaryWaypoint),
                  new Zp(LC.b("Send Location In Chat Keybind"), this.sendChatLocation),
                  new Zr(LC.b("Send Location Command"), LC.b("Set a command to send current location in chat"), this.sendChatLocationCommand, null)
                     .P(var1x -> this.sendChatLocationCommand = var1x.replace("/", ""))
               )
         )
         .a(this.a(aiO.QOL))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(
                     LC.b("Enable Wardrobe Hotbar Hotkey Swapping"),
                     LC.b("Allows you to swap between outfits in wardrobe using your hotbar hotkeys."),
                     this.enableWardrobeKeybinds
                  ),
                  new Zh(LC.b("Hide Ex-Coop Members From Collections"), this.hideExCoops),
                  new Zh(LC.b("Compact Tab List"), this.compactTabList),
                  new Zh(LC.b("Avoid Breaking Stems"), this.avoidBreakingStems),
                  new Zh(LC.b("Only Break Logs In The Park"), this.onlyBreakLogsPark),
                  new Zh(LC.b("Show Item Cooldowns"), this.showItemCooldowns),
                  new Zh(LC.b("Disable Ember Rod On Island"), this.disableEmberRod),
                  new Zh(LC.b("Ignore Item Frame Clicks"), this.ignoreItemFrameClicks),
                  new Zh(LC.b("Disable Magical Soup Messages"), this.disableMagicalSoupMessages),
                  new Zh(LC.b("Hide Other Player's Presents"), this.hideOtherPlayersPresents, var0 -> {
                     if (var0.isFalse()) {
                        anS.aQP();
                     }
                  }),
                  new Zh(LC.b("Open Presents Easier"), this.easierPresentOpening),
                  new Zh(LC.b("Prevent Walking After Death"), this.preventMovementOnDeath),
                  new Zh(LC.b("Enable Ad Blocker"), this.enableAdBlock),
                  new Zh(LC.b("Tab Complete Warps"), this.warpTabComplete).ff("warpTabComplete")
               )
               .b(this.a(aiO.QOL_OTHER))
         );
      YQ var24 = var4.b(LC.b("Secrets Guide"), gP.xv);
      var24.a(
         new alo(
               new Zh(LC.b("Secret Display"), this.showDungeonSecretDisplay, this.refreshSettingsPageCallback()),
               "sba_secretsguide_display",
               this::refreshSettingsPage
            )
            .b(this.showDungeonSecretDisplay.isTrue(), new Zj(LC.b("Color"), this.dungeonSecretsColor))
      );
      if (db.minecraft.UP() != null) {
         alo var25;
         var24.a(var25 = new alo(new Zh(LC.b("Secret Routes"), this.secretRoutesEnabled, var1x -> {
            this.refreshSettings.update(var1x);
            Nt.aAP.dn(var1x.booleanValue());
         }), this.biC, this::refreshSettingsPage));
         if (this.secretRoutesEnabled.isTrue()) {
            var25.hC(LC.b("Do /route help inside a dungeon for more info on how to record a route"));
            var25.b(
               new Zh(LC.b("Enable Default Routes (Provided By FlameOfWar & HIHIE)"), this.defaultSecretRoutesEnabled),
               new Zh(LC.b("Show Route Name At Starting Location"), this.secretRoutesNamesAtStart, this.refreshSettings)
            );
            if (this.secretRoutesNamesAtStart.isTrue()) {
               var25.b(new Zj(LC.b("Color Of Route Name"), this.secretRoutesNameColor));
            }

            var25.b(
               new Zh(LC.b("Disable Interaction Text"), this.secretRoutesDisableHelpText),
               new Ze<>(LC.b("Path Display Type"), this.secretRoutesPathType, amm.values(), var1x -> this.secretRoutesPathType = var1x, amm::getDisplayName),
               new Zh(LC.b("Allow Pearling In Routes"), LC.b("Only Enable If You Know The Pearling Tech"), this.secretRoutesAllowPearling)
            );
            var25.b(
               new Zh(LC.b("Disable Superboom Locations"), this.secretRoutesDisableSuperboom),
               new Zh(LC.b("Disable Block Break Locations"), this.secretRoutesDisableBlock),
               new Zh(LC.b("Disable Lever Locations"), this.secretRoutesDisableLever),
               new Zh(LC.b("Disable Etherwarp Locations"), this.secretRoutesDisableEtherwarp),
               new Zh(LC.b("Disable Secret Locations"), this.secretRoutesDisableSecret),
               new Zh(LC.b("Disable Misc Locations (Eg Mushroom)"), this.secretRoutesDisableMisc),
               new Zh(LC.b("Disable Pearl Locations"), this.secretRoutesDisablePearls)
            );
         }
      }

      alo var42;
      var24.a(
         new alo(
               new Zh(LC.b("Secret Waypoints"), this.dungeonSecretDisplay, this.refreshSettingsPageCallback()),
               "sba_secretsguide_waypoints",
               this::refreshSettingsPage
            )
            .b(
               this.dungeonSecretDisplay.isTrue(),
               new alo(
                     new Zh(LC.b("Show Waypoint"), this.dungeonSecretDisplayBeam, this.refreshSettingsPageCallback()),
                     "sba_secretsguide_waypoints_wp",
                     this::refreshSettingsPage
                  )
                  .b(
                     this.dungeonSecretDisplayBeam.isTrue(),
                     new alo(
                           new Zh(LC.b("Show Name"), this.dungeonSecretDisplayName, this.refreshSettingsPageCallback()),
                           "sba_secretsguide_waypoints_wp_names",
                           this::refreshSettingsPage
                        )
                        .b(
                           this.dungeonSecretDisplayName.isTrue(),
                           new Zj(LC.b("Text Color"), this.dungeonSecretTextColor).aoK(),
                           new Zs(LC.b("Background Color"), this.dungeonSecretBGColor).aoK()
                        ),
                     new Zh(LC.b("Show Through Walls"), this.dungeonSecretDisplayBeamThroughWalls),
                     new Zh(LC.b("Hide Beacon"), this.dungeonSecretWaypointsBeacon),
                     new Zh(LC.b("Show Outline"), this.dungeonSecretWaypointsOutLines),
                     new Zl(LC.b("Waypoint Opacity"), this.dungeonSecretWaypointsOpacity, 0.0F, 1.0F, 0.1F)
                  ),
               new Zh(LC.b("Show Fairy Souls"), this.dungeonSecretDisplayFairysouls),
               new Zh(LC.b("Hide Obtained Fairy Souls"), this.dungeonSecretDisplayHideClaimedFairysouls),
               new Zh(LC.b("Better Block Fit"), this.dungeonSecretDisplayBetterFit),
               new Zh(LC.b("Highlight Whole Crypt"), this.dungeonSecretDisplayHighlightWholeCrypt),
               new Zh(LC.b("Hide Lever Waypoints"), this.dungeonSecretWaypointsHideLever),
               new Zh(LC.b("Hide Entrance Waypoints"), this.dungeonSecretWaypointsHideEntrance),
               new Zh(LC.b("Hide Superboom Waypoints"), this.dungeonSecretWaypointsHideSuperboom),
               new Zp(LC.b("Remove Secret Guide Waypoint Key"), this.removeDungeonEntranceWaypoint),
               new Zh(LC.b("Secret Guide Integrate Badlion Parties"), this.dungeonSecretPartySupport),
               new Zh(LC.b("Show Dungeon Room Name"), this.showDungeonRoomName),
               var42 = new alo(
                  new Zh(LC.b("Custom Waypoint Colors"), this.customDungeonWaypointColors, this.refreshSettingsPageCallback()),
                  "sba_secretsguide_waypoints_customcolor",
                  this::refreshSettingsPage
               )
            )
      );
      if (this.dungeonSecretDisplay.getValue() && this.customDungeonWaypointColors.isTrue()) {
         String var26 = LC.b("Add Waypoint Color");
         String var27 = LC.b("Add All Waypoints");
         if (!this.customDungeonWaypointColorList.isEmpty()) {
            Collections.sort(this.customDungeonWaypointColorList, (var0, var1x) -> Integer.compare(var1x.secretNumber, var0.secretNumber));
         }

         if (db.getInstance().fu().hl() != nd.CENTER) {
            var42.L(
               new zt()
                  .bT("mod-options-sba-enchant")
                  .h(var2 - 20.0F, 50.0F, var2 - 20.0F, 200.0F)
                  .d(
                     new zu[]{
                        ((AO)new AO(var26).bT("mod-options-sba-enchant-button"))
                           .f(
                              () -> {
                                 this.customDungeonWaypointColorList
                                    .add(
                                       new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.d(
                                          this.customDungeonWaypointColorList.size() + 1, net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.c.ENTRANCE
                                       )
                                    );
                                 this.refreshSettingsPage();
                              }
                           ),
                        ((AO)new AO(var27).bT("mod-options-sba-enchant-button")).f(this::aCT)
                     }
                  )
            );
         } else {
            var42.c(
               var26,
               () -> {
                  this.customDungeonWaypointColorList
                     .add(
                        new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.d(1, net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.c.ENTRANCE)
                     );
                  this.refreshSettingsPage();
               }
            );
            var42.c(var27, this::aCT);
         }

         var42.L(
            new FC(
               this,
               var2,
               Lists.reverse(this.customDungeonWaypointColorList),
               var1x -> {
                  if (var1x instanceof net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.d) {
                     this.customDungeonWaypointColorList.remove(var1x);
                  }
               },
               (var1x, var2x) -> {
                  ArrayList var3x = new ArrayList();
                  if (!(var1x instanceof net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.d)) {
                     return var3x;
                  } else {
                     net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.d var4x = (net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.d)var1x;
                     var3x.add(
                        new zt()
                           .bT("mod-list-options-option-sub-option-anchor")
                           .h(var2x - 20.0F, 30.0F, var2x - 20.0F, 300.0F)
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Waypoint Number")).bT("mod-list-options-option-sub-option-label"),
                                 new Dz<>(String.valueOf(var4x.secretNumber), new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"}, var2xx -> {
                                    var4x.gq(Integer.parseInt(var2xx));
                                    this.refreshSettingsPage();
                                 }).bT("mod-list-options-option-sub-option-dropdown")
                              }
                           )
                     );
                     var3x.add(
                        new zt()
                           .bT("mod-list-options-option-sub-option-anchor")
                           .h(var2x - 20.0F, 30.0F, var2x - 20.0F, 300.0F)
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Color")).bT("mod-list-options-option-sub-option-label"),
                                 new Ar((Function<Boolean, Boolean>)(var1xx -> {
                                    var4x.color.setEnabled(var1xx);
                                    return var1xx;
                                 }), var4x.color.isEnabled()).bT("mod-list-options-option-sub-option-color-checkbox"),
                                 new AY(var4x.color).bT("mod-list-options-option-sub-option-color-picker")
                              }
                           )
                     );
                     return var3x;
                  }
               }
            )
         );
      }

      var24.a(this.a(aiO.SECRETS));
      YN[] var43 = this.a(aiO.SECRETS_OTHER);
      if (var43.length > 0) {
         var24.a(new alo(LC.b("Other"), (MutableBoolean)null, null).b(var43));
      }

      YQ var44 = var4.b(LC.b("Skills"), gP.xI);
      var44.a(
            new alo(new Zh(LC.b("XP Globes"), this.showExpGlobes, this.refreshSettingsPageCallback()), "sba_skills_globes", this::refreshSettingsPage)
               .b(
                  this.showExpGlobes.isTrue(),
                  new Zj(LC.b("Inner Color"), this.expGlobeInnerColor),
                  new Zj(LC.b("XP Color"), this.expGlobeExpColor),
                  new Zj(LC.b("Border Color"), this.expGlobeBorderColor)
               ),
            new alo(new Zh(LC.b("Skill Bar"), this.showSkillBar, this.refreshSettingsPageCallback()), "sba_skills_bar", this::refreshSettingsPage)
               .b(this.showSkillBar.isTrue(), new Zi(LC.b("Color"), this.skillBarColor, var1x -> this.skillBarColor = var1x)),
            new alo(new Zh(LC.b("Skill XP Tracker"), this.enableExpTracker), (MutableBoolean)null, null),
            new alo(
                  new Zh(LC.b("Skill Hotbar Progress Display"), this.showCollectionProgress, this.refreshSettingsPageCallback()),
                  "sba_skills_progress",
                  this::refreshSettingsPage
               )
               .b(
                  this.showCollectionProgress.isTrue(),
                  new Zi(LC.b("Color"), this.skillTextBarColor, var1x -> this.skillTextBarColor = var1x),
                  new Zh(LC.b("Show Actions Until Next Level"), this.actionsUntilNextLevel),
                  new Zh(LC.b("Percentage Mode"), this.skillPercentageInsteadOfXP),
                  new Zh(LC.b("Show Skill XP Gained"), this.showSkillXPGained)
               )
         )
         .a(this.a(aiO.SKILLS));
      YN[] var28 = this.a(aiO.SKILLS_OTHER);
      if (var28.length > 0) {
         var44.a(new alo(LC.b("Other"), (MutableBoolean)null, null).b(var28));
      }

      YQ var29 = var4.b(LC.b("Slayer"), gP.xJ);
      var29.a(
            new alo(
                  new Zh(LC.b("Slayer Armor Progress Indicator"), this.slayerIndicator, this.refreshSettings),
                  "sba_slayer_armorprogress",
                  this::refreshSettingsPage
               )
               .b(this.slayerIndicator.isTrue(), new Zj(LC.b("Color"), this.slayerIndicatorBarColor)),
            new alo(LC.b("Slayer Trackers"), "sba_slayer_trackers", this::refreshSettingsPage)
               .L(
                  new FC(
                     this,
                     var2 - (db.getInstance().fu().hl() == nd.CENTER ? 16 : 12),
                     Arrays.asList(
                        this.revenantSlayerTracker.aSt(),
                        this.tarantulaSlayerTracker.aSt(),
                        this.svenSlayerTracker.aSt(),
                        this.voidgloomSlayerTracker.aSt(),
                        this.demonlordSlayerTracker.aSt()
                     ),
                     null,
                     (var1x, var2x) -> {
                        if (!(var1x instanceof aoX.a)) {
                           return Collections.emptyList();
                        } else {
                           aoX.a var3x = (aoX.a)var1x;
                           ArrayList var4x = new ArrayList();
                           var4x.add(new FF(var2x, var3x.aSu(), var3x.aSv(), var2xx -> {
                              var3x.b(var2xx);
                              var3x.aSw();
                              var3x.aSx();
                              this.refreshSettingsPage();
                           }));
                           YO var5x = new YO(this, var2x);
                           var3x.a(var5x, var2x, false);

                           for (Map var7x : var5x.r(this).values()) {
                              for (Entry var9x : var7x.entrySet()) {
                                 var4x.add(var9x.getKey());
                              }
                           }

                           return var4x;
                        }
                     }
                  )
               ),
            new alo(LC.b("Voidgloom"), "sba_slayer_voidgloom", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Voidgloom Beacon Alert"), this.alertVoidgloomBeacon),
                  new Zh(LC.b("Voidgloom Beacon Red Screen"), this.voidgloomBeaconRedScreen),
                  new Zh(LC.b("Voidgloom Beacon Highlight"), this.voidgloomBeaconHighlight),
                  new Zj(LC.b("Voidgloom Beacon Highlight Color"), this.voidgloomBeaconColor),
                  new Zh(LC.b("Voidgloom Beacon Beam"), this.voidgloomBeaconBeam),
                  new Ze<>(
                     LC.b("Voidgloom Beacon Beam Mode"),
                     this.voidgloomBeaconBeamMode,
                     axJ.b.values(),
                     var1x -> this.voidgloomBeaconBeamMode = var1x,
                     Enum::name
                  ),
                  new Zh(LC.b("Voidgloom Skull Alert"), this.alertVoidgloomSkull),
                  new Zh(LC.b("Voidgloom Beacon Timer"), this.voidgloomBeaconTimer),
                  new Zh(LC.b("Voidgloom Skull Highlight"), this.voidgloomSkullHighlight),
                  new Zj(LC.b("Voidgloom Skull Highlight Color"), this.voidgloomSkullColor),
                  new Zh(LC.b("Voidgloom Info"), this.showVoidgloomInfo),
                  new Zh(LC.b("Voidgloom Laser Phase Timer"), this.showVoidgloomLazerTimer)
               ),
            new alo(LC.b("Minibosses"), "sba_slayer_miniboss", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Slayer Miniboss Highlight"), this.slayerMinibossHighlight),
                  new Zh(LC.b("Slayer Miniboss Spawn Alert"), this.slayerMinibossSpawnAlert),
                  new Zh(LC.b("Slayer Miniboss Spawn Ping"), this.slayerMinibossSpawnPing),
                  new Zh(LC.b("Slayer Area Miniboss Highlight"), this.slayerAreaMinibossHighlight),
                  new Zh(LC.b("Disable Slayer Miniboss Stuff When Boss Spawned"), this.slayerMinibossDisableWhenBoss)
               ),
            new alo(new Zh(LC.b("Slayer Boss Timer"), this.enableSlayerTimer, this.refreshSettings), "sba_slayer_bosstimer", this::refreshSettingsPage)
               .b(
                  this.enableSlayerTimer.isTrue(),
                  new Zh(LC.b("Slayer Boss Timer - HUD"), this.enableSlayerTimerHUD),
                  new Zh(LC.b("Slayer Boss Timer - Info In Chat After Task"), this.sendSlayerTimerMessages),
                  new Zi(LC.b("Slayer Boss Timer - Title Color"), this.slayerTimerTitleColor, var1x -> this.slayerTimerTitleColor = var1x),
                  new Zi(LC.b("Slayer Boss Timer - Prefix Color"), this.slayerTimerPrefixColor, var1x -> this.slayerTimerPrefixColor = var1x),
                  new Zi(LC.b("Slayer Boss Timer - Statistic Color"), this.slayerTimerStatColor, var1x -> this.slayerTimerStatColor = var1x),
                  new Zj(LC.b("Slayer Boss Timer - Background Color"), this.slayerTimer.getGraphicModeSettings().jg()).eA(true),
                  new Zj(LC.b("Slayer Boss Timer - Border Color"), this.slayerTimer.getGraphicModeSettings().jh()).eA(true)
               )
         )
         .a(this.a(aiO.SLAYER))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Better Batphone"), this.betterBatphone),
                  new Zh(LC.b("Slayer Boss Approach Alert"), this.bossApproachAlert),
                  new Zh(LC.b("Color Blaze Slayer"), this.colorBlazeSlayer),
                  new Zh(LC.b("Soulflow Showcase"), this.enableSoulflowShowcase)
               )
               .b(this.a(aiO.SLAYER_OTHER))
         );
      YQ var30 = var4.b(LC.b("Solvers"), gP.xK);
      var30.a(
         new alo(
               new Zh(LC.b("Experimentation Table Solver"), this.enableExperimentationSolver, this.refreshSettingsPageCallback()),
               "sba_solvers_exptable",
               this::refreshSettingsPage
            )
            .b(this.enableExperimentationSolver.isTrue(), new Zj(LC.b("Color"), this.experimentationSolverColor)),
         new alo(
               new Zh(LC.b("Enable Blaze Room Solver"), this.enableBlazeSolver, this.refreshSettingsPageCallback()),
               "sba_solvers_blazeroom",
               this::refreshSettingsPage
            )
            .b(
               this.enableBlazeSolver.isTrue(),
               new Ze<>(LC.b("Solver Mode"), this.blazeSolverMode, arL.a.values(), var1x -> this.blazeSolverMode = var1x, Enum::name),
               new Zj(LC.b("First Blaze Highlight Color"), this.blazeLargeTextColor).aoK(),
               new alo(
                     new Zh(LC.b("Simple Mode"), this.blazeSolverSimpleMode, this.refreshSettingsPageCallback()),
                     "sba_solvers_blazeroom_simple",
                     this::refreshSettingsPage
                  )
                  .b(
                     this.blazeSolverSimpleMode.isFalse(),
                     new Zj(LC.b("Second Blaze Highlight Color"), this.blazeSmallTextColor),
                     new Zh(LC.b("Draw Line Between Blazes"), this.blazeSolverRenderLine)
                  )
            ),
         new alo(new Zh(LC.b("Puzzler Solver"), this.puzzlerSolver, this.refreshSettings), "sba_solvers_puzzler", this::refreshSettingsPage)
            .b(this.puzzlerSolver.isTrue(), new Zj(LC.b("Puzzler Solver Color"), this.puzzlerSolverColor).aoK()),
         new alo(
               new Zh(LC.b("Trivia Asker Solver"), this.enableTriviaAskerSolver, this.refreshSettingsPageCallback()),
               "sba_solvers_trivia",
               this::refreshSettingsPage
            )
            .b(
               this.enableTriviaAskerSolver.isTrue(),
               new Zi(LC.b("Trivia Asker Solver - Chat Highlight"), this.triviaChatHighlightColor, var1x -> this.triviaChatHighlightColor = var1x),
               new Zi(LC.b("Trivia Asker Solver - Hologram Highlight"), this.triviaHoloHighlightColor, var1x -> this.triviaHoloHighlightColor = var1x)
            ),
         new alo(
               new Zh(LC.b("Weirdos Riddle Solver"), this.enableWeirdosRiddleSolver, this.refreshSettingsPageCallback()),
               "sba_solvers_weirdos",
               this::refreshSettingsPage
            )
            .b(this.enableWeirdosRiddleSolver.isTrue(), new Zj(LC.b("Chest Color"), this.weirdosChestBorderColor).aoK()),
         new alo(new Zh(LC.b("Enable Silverfish Path Solver"), this.enableSilverfishPathSolver), (MutableBoolean)null, null),
         new alo(
               new Zh(LC.b("TicTacToe Solver"), this.enableTicTacToeSolver, this.refreshSettingsPageCallback()),
               "sba_solvers_tictactoe",
               this::refreshSettingsPage
            )
            .b(this.enableTicTacToeSolver.isTrue(), new Zj(LC.b("Color"), this.tictactoeIndicatorColor).aoK()),
         new alo(
               new Zh(LC.b("Dungeon Teleport Pad Solver"), this.enableTeleportPadSolver, this.refreshSettingsPageCallback()),
               "sba_solvers_tppad",
               this::refreshSettingsPage
            )
            .b(
               this.enableTeleportPadSolver.isTrue(),
               new Zj(LC.b("Outline"), this.teleportPadSolverOutlineColor).aoK(),
               new Zj(LC.b("Correct Teleporter"), this.teleportPadSolverCorrectColor).aoK()
            ),
         new alo(
               new Zh(LC.b("Water Board Solver"), this.enableWaterRoomSolver, this.refreshSettingsPageCallback()),
               "sba_solvers_waterboard",
               this::refreshSettingsPage
            )
            .b(
               this.enableWaterRoomSolver.isTrue(),
               new Zh(LC.b("Water Board Solver - Render Lever"), this.waterPuzzleRenderLever),
               new Zh(LC.b("Water Board Solver - Advanced (1 Flow) Mode"), this.enableWaterRoomAdvancedSolver)
            )
      );
      this.creeperRoom.a(var30);
      var30.a(
            new alo(
                  new Zh(LC.b("Ice Fill Solver"), this.enableIceFillSolver, this.refreshSettingsPageCallback()),
                  "sba_solvers_icefill",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableIceFillSolver.isTrue(),
                  new Zj(LC.b("Color"), this.iceFillSolverColor),
                  new Zl(LC.b("Line Width"), this.iceFillSolverLineWidth, 1.0F, 10.0F)
               ),
            new alo(
                  new Zh(LC.b("Terminal Solvers"), this.enableTerminalSolver, this.refreshSettingsPageCallback()),
                  "sba_solvers_terminal",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableTerminalSolver.isTrue(),
                  new Zh(LC.b("Hide Tooltip"), this.terminalSolverHideTooltip),
                  new Zj(LC.b("Color"), this.terminalSolverIndicatorColor),
                  new Zj(LC.b("Arrow Puzzle Text Color"), this.terminalSolverArrowPuzzleTextColor),
                  new Zh(LC.b("Arrow Puzzle Cancel Mis-Clicks"), LC.b("Hold control to overwrite!"), this.terminalSolverArrowPuzzleCancelMisclicks)
               ),
            new alo(
                  new Zh(LC.b("Boulder Solver"), this.enableBoulderSolver, this.refreshSettingsPageCallback()),
                  "sba_solvers_boulder",
                  this::refreshSettingsPage
               )
               .b(
                  this.enableBoulderSolver.isTrue(),
                  new Zj(LC.b("Color"), this.boulderSolverIndicatorColor),
                  new Zh(LC.b("Buttons"), this.boulderSolverButtons)
               )
         )
         .a(this.a(aiO.SOLVERS));
      YN[] var31 = this.a(aiO.SOLVERS_OTHER);
      if (var31.length > 0) {
         var30.a(new alo(LC.b("Other"), (MutableBoolean)null, null).b(var31));
      }

      YQ var32 = var4.b(LC.b("The End"), gP.xy);
      var32.a(
            new alo(
                  new Zh(LC.b("Change Ender Chest Color"), this.greenEnderChests, this.refreshSettingsPageCallback()),
                  "sba_end_echest",
                  this::refreshSettingsPage
               )
               .b(this.greenEnderChests.isTrue(), new Zj(LC.b("Color"), this.changeEnderchestColor).aoK()),
            new alo(LC.b("Zealot Utilities"), "sba_end_zealot", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Special Zealot Alert"), this.alertSpecialZealot),
                  new Zh(LC.b("Summoning Eye Alert"), this.alertSummoningEye),
                  new alo(
                        new Zh(LC.b("Change Zealot Color"), this.changeZealotColor, this.refreshSettingsPageCallback()),
                        "sba_end_zealot_color",
                        this::refreshSettingsPage
                     )
                     .b(this.changeZealotColor.isTrue(), new Zj(LC.b("Change Zealot Color - Color"), this.changeZealotColorColor, false).aoK()),
                  new alo(
                        new Zh(LC.b("Zealot Counter"), this.zealotCounter, this.refreshSettingsPageCallback()),
                        "sba_end_zealot_counter",
                        this::refreshSettingsPage
                     )
                     .b(this.zealotCounter.isTrue(), new Zh(LC.b("Nest Only"), this.zealotCounterNestOnly), new Zj(LC.b("Color"), this.zealotCounterModColor)),
                  new alo(
                        new Zh(LC.b("Total Zealot Counter"), this.showTotalZealotCount, this.refreshSettingsPageCallback()),
                        "sba_end_zealot_totalcounter",
                        this::refreshSettingsPage
                     )
                     .b(this.showTotalZealotCount.isTrue(), new Zj(LC.b("Color"), this.totalZealotCountColor)),
                  new alo(
                        new Zh(LC.b("Summoning Eye Counter"), this.showSummoningEyeCount, this.refreshSettingsPageCallback()),
                        "sba_end_zealot_summoneyecount",
                        this::refreshSettingsPage
                     )
                     .b(this.showSummoningEyeCount.isTrue(), new Zj(LC.b("Color"), this.summoningEyeCountColor)),
                  new alo(
                        new Zh(LC.b("Average Zealots Per Eye Counter"), this.showShowAverageZealotsPerEye, this.refreshSettingsPageCallback()),
                        "sba_end_zealot_avgzealoteyes",
                        this::refreshSettingsPage
                     )
                     .b(this.showShowAverageZealotsPerEye.isTrue(), new Zj(LC.b("Color"), this.showAverageZealotsPerEyeColor))
               )
               .b(
                  this.zealotCounter.getValue()
                     || this.showTotalZealotCount.getValue()
                     || this.showSummoningEyeCount.getValue()
                     || this.showShowAverageZealotsPerEye.getValue(),
                  new Zh(LC.b("Zealot Counters - End Only"), this.zealotCounterEndOnly).ff("zealotCounterEndOnly")
               )
               .c(LC.b("Reset Zealot Counter"), () -> {
                  qk var0 = new qk(
                     LC.b("Reset Zealot Counter"), LC.b("Are you sure you want to reset your zealot counter?"), LC.b("Yes"), LC.b("No"), var0x -> {
                        if (var0x) {
                           PersistentValuesManager.a var1x = bhq.aFe();
                           var1x.aFg();
                           bhq.save();
                        }
                     }
                  );
                  db.getInstance().fI().a(var0, true);
               }),
            new alo(
                  new Zh(LC.b("Endstone Protector Display"), this.showEndstoneProtectorDisplay, this.refreshSettingsPageCallback()),
                  "sba_end_endstoneprotect",
                  this::refreshSettingsPage
               )
               .b(this.showEndstoneProtectorDisplay.getValue(), new Zj(LC.b("Color"), this.endstoneProtectorDisplayColor)),
            new alo(new Zh(LC.b("Dragon Tracker Display"), this.showDragonTracker, this.refreshSettings), "sba_end_dragontracker", this::refreshSettingsPage)
               .b(
                  this.showDragonTracker.getValue(),
                  new Zh(LC.b("Nest Only"), this.showDragonTrackerNestOnly),
                  new Zh(LC.b("Color By Rarity"), this.dragonTrackerColorByRarity),
                  new Zj(LC.b("Color"), this.dragonTrackerColor)
               ),
            new alo(
                  new Zh(LC.b("Highlight Ender Nodes"), this.highlightEnderNodes, this.refreshSettingsPageCallback()),
                  "sba_end_endnodes",
                  this::refreshSettingsPage
               )
               .b(this.highlightEnderNodes.getValue(), new Zj(LC.b("Color"), this.endNodeColor).aoK())
         )
         .a(this.a(aiO.END));
      YN[] var33 = this.a(aiO.END_OTHER);
      if (var33.length > 0) {
         var30.a(new alo(LC.b("Other"), (MutableBoolean)null, null).b(var33));
      }

      YQ var34 = var4.b(LC.b("Crimson Isle"), gP.xN);
      var34.a(
            new alo(new Zh(LC.b("Crimson Isle Map"), this.enableCrimsonIsleMap, this.refreshSettings), "sba_crimsonisle_map", this::refreshSettingsPage)
               .b(
                  this.enableCrimsonIsleMap.isTrue(),
                  new Zj(LC.b("Marker Color"), this.crimsonMapMarkerColor).aoK(),
                  new Zl(LC.b("Marker Scale"), this.crimsonMapMarkerScale, 0.5F, 2.5F, 0.1F)
               ),
            new alo(LC.b("Blaze Slayer"), "sba_crimsonisle_blazeslayer", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Alert Fire Pillar"), this.alertFirePillar),
                  new Zh(LC.b("Fire Pillar Red Screen"), this.firePillarRedScreen),
                  new alo(
                        new Zh(LC.b("Highlight Fire Pillar"), this.firePillarHighlight, this.refreshSettings),
                        "sba_crimsonisle_blazeslayer_pillarhighlight",
                        this::refreshSettingsPage
                     )
                     .b(this.firePillarHighlight.isTrue(), new Zj(LC.b("Color"), this.firePillarHighlightColor)),
                  new Zh(LC.b("Alert Fire Pit"), this.alertFirePit),
                  new Zh(LC.b("Fire Pit Red Screen"), this.firePitRedScreen),
                  new alo(
                        new Zh(LC.b("Highlight Fire Pit"), this.firePitHighlight, this.refreshSettings),
                        "sba_crimsonisle_blazeslayer_firepithighlight",
                        this::refreshSettingsPage
                     )
                     .b(this.firePitHighlight.isTrue(), new Zj(LC.b("Color"), this.firePitHighlightColor))
               ),
            new alo(LC.b("Dojo Utilities"), "sba_crimsonisle_dojo", this::refreshSettingsPage)
               .b(
                  new alo(
                        new Zh(LC.b("Dojo Mastery Helper"), this.dojoMasteryHelper, this.refreshSettings),
                        "sba_crimsonisle_dojo_mastery",
                        this::refreshSettingsPage
                     )
                     .b(this.dojoMasteryHelper.isTrue(), new Zh(LC.b("Green When Low Time (ping accounted)"), this.dojoMasteryHelperGreen)),
                  new Zh(LC.b("Dojo Discipline Helper"), this.dojoDisciplineHelper),
                  new Zh(LC.b("Dojo Tenacity Helper"), this.dojoTenacityHelper),
                  new alo(
                        new Zh(LC.b("Dojo Control Helper"), this.dojoControlHelper, this.refreshSettings),
                        "sba_crimsonisle_dojo_control",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.dojoControlHelper.isTrue(),
                        new Zh(LC.b("Account For Ping"), this.dojoControlHelperPingAccounting),
                        new Zh(LC.b("Highlight On Hover"), this.dojoControlHelperHighlightHover)
                     ),
                  new Zh(LC.b("Dojo Swiftness Helper"), this.dojoSwiftnessHelper)
               ),
            new alo(
                  new Zh(LC.b("Corruption Totem Expiration Timer"), this.corruptionTotemTimerEnabled, this.refreshSettings),
                  "sba_crimsonisle_corruptiontotem",
                  this::refreshSettingsPage
               )
               .b(this.corruptionTotemTimerEnabled.isTrue(), new Zl(LC.b("Seconds Left Before Alert"), this.totemTimeLeftForAlert, 5.0F, 30.0F, 1.0F))
         )
         .a(this.a(aiO.CRIMSON_ISLE))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Show Hostage Waypoints"), this.showHostageWaypoints),
                  new Zh(LC.b("Magma Boss Warning"), this.alertMagmaBoss, this.refreshSettingsPageCallback()),
                  new Zh(LC.b("Crimson Isle Miniboss Respawn Alert"), this.crimsonMinibossRespawnNotif)
               )
               .b(this.a(aiO.CRIMSON_ISLE_OTHER))
         );
      YQ var35 = var4.b(LC.b("Kuudra"), gP.xO);
      var35.a(
            new alo("Waypoints", "sba_kuudra_waypoints", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Kuudra Supply Waypoints"), this.showKuudraSupplyWaypoints),
                  new Zh(LC.b("Kuudra Supply Piles"), this.showKuudraSupplyPiles),
                  new Zh(LC.b("Kuudra Pearl Markers"), this.showKuudraPearlMarkers)
               )
         )
         .a(this.a(aiO.KUUDRA))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Kuudra HP"), this.showKuudraHp),
                  new Zh(LC.b("Kuudra Dropship Alert"), this.showKuudraDropshipAlert),
                  new Zh(LC.b("Kuudra Splits"), this.enableKuudraTimers),
                  new Zh(LC.b("Kuudra Clean Visuals"), this.kuudraCleanVisuals),
                  new Zh(LC.b("Kuudra Fresh Tools Visuals"), this.kuudraFreshToolsVisual)
               )
               .b(this.a(aiO.KUUDRA_OTHER))
         );
      YQ var36 = var4.b(LC.b("Rift"), gP.xP);
      var36.a(
            new alo(new Zh(LC.b("Rift Map"), this.showRiftMap, this.refreshSettings).ff("showRiftMap"), "sba_rift_map", this::refreshSettingsPage)
               .b(
                  this.showRiftMap.isTrue(),
                  new Zj(LC.b("Marker Color"), this.riftMapMarkerColor).aoK(),
                  new Zl(LC.b("Marker Scale"), this.riftMapMarkerScale, 0.5F, 2.5F, 0.1F)
               ),
            new alo(LC.b("Rift HUDs"), "sba_rift_huds", this::refreshSettingsPage)
               .b(
                  new alo(
                        new Zh(LC.b("Rift Timer Bar"), this.enableRiftTimerBar, this.refreshSettings).ff("enableRiftTimerBar"),
                        "sba_rift_timer_bar",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.enableRiftTimerBar.isTrue(),
                        new Zi(LC.b("Color"), this.riftTimerBarColor, var1x -> this.riftTimerBarColor = var1x).ff("riftTimerBarColor")
                     ),
                  new alo(
                        new Zh(LC.b("Rift Timer Text"), this.enableRiftTimerText, this.refreshSettings).ff("enableRiftTimerText"),
                        "sba_rift_timer_text",
                        this::refreshSettingsPage
                     )
                     .b(
                        this.enableRiftTimerText.isTrue(),
                        new Zi(LC.b("Rift Timer Text - Color"), this.riftTimerTextColor, var1x -> this.riftTimerTextColor = var1x).ff("riftTimerTextColor")
                     ),
                  new Zh(LC.b("Hide Experience Bar In Rift"), this.hideExperienceBarInRift).ff("hideExperienceBarInRift"),
                  new Zh(LC.b("Hide (Custom) Health Bar In Rift"), LC.b("Bar Will Still Show In Vampire Slayer"), this.hideHealthBarInRift)
                     .ff("hideHealthBarInRift"),
                  new Zh(LC.b("Hide (Vanilla) Health Bar In Rift"), LC.b("Bar Will Still Show In Vampire Slayer"), this.hideVanillaHealthBarInRift)
                     .ff("hideVanillaHealthBarInRift")
               ),
            new alo(LC.b("Solvers"), "sba_rift_solvers", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Mirrorverse"), this.mirrorVerseSolverEnabled),
                  new Zh(LC.b("Two Player Enigma Puzzle"), this.twoPlayerEnigmaPuzzleEnabled),
                  new Zh(LC.b("Rune Tree"), this.riftRuneTreeSolver),
                  this.riftWizardman4InARow.B(this::refreshSettingsPage)
               ),
            new alo(LC.b("Helpers"), "sba_rift_helpers", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Mushroom Collect"), this.mushroomCollectHelperEnabled),
                  new Zh(LC.b("Rift Kloon Terminal"), this.riftTerminalHelper),
                  new Zh(LC.b("Rift 56 Buttons"), this.riftButtonsHelper)
               ),
            new alo(LC.b("Waypoints"), "sba_rift_waypoints", this::refreshSettingsPage)
               .b(new Zh(LC.b("Enigma Soul"), this.riftEnigmaSoulWaypoints), new Zh(LC.b("Dead Cat"), this.riftDeadCatWaypoints)),
            new alo(LC.b("Highlights"), "sba_rift_highlights", this::refreshSettingsPage)
               .b(
                  new Zh(LC.b("Orb Center"), this.riftOrbHelper),
                  new Zh(LC.b("Odonata"), this.riftOdonataHighlight),
                  new Zh(LC.b("Leech Boss Safe Location"), this.riftLeechSafe)
               )
         )
         .a(this.a(aiO.RIFT));
      YN[] var37 = this.a(aiO.RIFT_OTHER);
      if (var37.length > 0) {
         var30.a(new alo(LC.b("Other"), (MutableBoolean)null, null).b(var37));
      }

      YQ var38 = var4.b(LC.b("Farming"), gP.xQ);
      var38.a(
            new alo(
                  new Zh(LC.b("Crop Milestone Tracker"), this.enableCropMilestoneTracker, this.refreshSettings).ff("enableCropMilestoneTracker"),
                  "sba_farming_cropmilestone",
                  this::refreshSettingsPage
               )
               .b(this.enableCropMilestoneTracker.isTrue(), new Zp(LC.b("Reset Tracker Keybind"), this.resetCropMilestoneTracker)),
            new alo(
                  new Zh(
                     LC.b("Mouse Lock"),
                     LC.b("Locks your in-game mouse so that it does not move anymore to make farming easier."),
                     this.mouseLock,
                     this.refreshSettings
                  ),
                  "sba_farming_mouse_lock",
                  this::refreshSettingsPage
               )
               .b(
                  this.mouseLock.isTrue(),
                  new Zp(LC.b("Toggle Mouse Lock"), this.toggleMouseLockKeybind),
                  new Zs(
                     LC.b("Mouse Lock Warning Text"),
                     LC.b("Shows a warning if you have mouse lock enabled. This can be moved & resized just like other mods."),
                     this.mouseLockWarningColor
                  )
               )
         )
         .a(this.a(aiO.FARMING))
         .a(
            new alo(LC.b("Other"), (MutableBoolean)null, null)
               .b(
                  new Zh(LC.b("Easy Visitor BZ Grab"), this.easyVisitorBzGrabEnabled),
                  new Zh(LC.b("Skymart Copper Values"), this.enableSkymartCopperValues),
                  new Zh(LC.b("Visitor Copper Values"), this.enableVisitorCopperValues)
               )
               .b(this.a(aiO.FARMING_OTHER))
         );
      return var3.r(this);
   }

   private YN<?, ?>[] a(aiO var1) {
      return this.biB
         .computeIfAbsent(var1, var0 -> new ArrayList<>())
         .stream()
         .flatMap(var1x -> var1x.D(this::refreshSettingsPage).stream())
         .collect(Collectors.toList())
         .toArray(new YN[0]);
   }

   @Override
   public void onEvent(Event var1, aiG.a var2) {
      Class var3 = var1.getClass();
      if (this.registeredEvents.contains(var3)) {
         for (aiP var5 : this.biA) {
            var5.b(var2, var1, var3);
         }
      }

      super.onEvent(var1, var2);
   }

   @Override
   public void onEvent(Event var1) {
      if (asw.isOnSkyblock() && var1 instanceof fR) {
         amc.b((fR)var1);
      }

      if (var1 instanceof fu) {
         amc.B(((fu)var1).kw());
      }

      if (var1 instanceof fT) {
         this.deadCatWaypoints.KO();
         this.enigmaSoulWaypoints.KO();
         amc.KO();
         if (asw.isInDungeon()) {
            if (this.enableBlazeSolver.isTrue()) {
               this.blazeRoomSolver.tick();
            }

            if (this.enableSilverfishPathSolver.getValue()) {
               this.silverfishPathSolver.run();
            }

            if (this.enableTicTacToeSolver.getValue()) {
               this.ticTacToeSolver.run();
            }

            if (this.enableWaterRoomSolver.getValue()) {
               this.waterRoomSolver.run();
            }

            if (this.enableIceFillSolver.isTrue()) {
               this.iceFillSolver.aZt();
            }

            if (this.enableBoulderSolver.isTrue()) {
               this.boulderSolver.aZB();
            }
         }

         if (this.gemstoneWaypoints.isEnabled()) {
            this.gemstoneWaypoints.KO();
         }
      }

      if (var1 instanceof fY) {
         float var2 = db.minecraft.UR().ake();
         this.deadCatWaypoints.cZ(var2);
         this.enigmaSoulWaypoints.cZ(var2);
         bij.cZ(var2);
         amc.cZ(var2);
         if (asw.isInDungeon()) {
            if (this.enableSilverfishPathSolver.getValue()) {
               this.silverfishPathSolver.render();
            }

            if (this.enableWeirdosRiddleSolver.isTrue()) {
               this.weirdosRiddleSolver.aVd();
            }

            if (this.enableBlazeSolver.isTrue()) {
               this.blazeRoomSolver.cM(var2);
            }

            if (this.enableTicTacToeSolver.isTrue()) {
               this.ticTacToeSolver.render();
            }

            if (this.enableWaterRoomSolver.isTrue()) {
               this.waterRoomSolver.cM(var2);
            }

            if (this.enableIceFillSolver.isTrue()) {
               this.iceFillSolver.render();
            }

            if (this.enableBoulderSolver.isTrue()) {
               this.boulderSolver.aZC();
            }

            if (this.enableTerminalSolver.isTrue()) {
               this.terminalSolver.cM(var2);
            }

            if (this.dungeonSecretDisplay.isTrue()) {
               this.dungeonSecretWaypoints.render();
            }
         }

         if (this.findFairySouls.isTrue()) {
            this.fairySoulWaypoints.render();
         }

         if (this.enableGemstoneWaypoints.isTrue()) {
            this.gemstoneWaypoints.render();
         }

         if (this.showDwarvenMinesWaypoints.isTrue()) {
            this.dwarvenMinesWaypoints.render();
         }
      }

      if (var1 instanceof fC) {
         this.alertsColor.awq();
         this.minionWarningsColor.awq();
         this.magmaBossTimerColor.awq();
         this.darkAuctionTimerColor.awq();
         this.jacobsContestTimerColor.awq();
         this.fairySoulWaypointColor.awq();
         this.radiusShowcaseColor.awq();
         this.slayerIndicatorBarColor.awq();
         this.zealotCounterModColor.awq();
         this.totalZealotCountColor.awq();
         this.summoningEyeCountColor.awq();
         this.showAverageZealotsPerEyeColor.awq();
         this.birchParkRainmakerTimerColor.awq();
         this.combatTimerDisplayColor.awq();
         this.endstoneProtectorDisplayColor.awq();
         this.baitListColor.awq();
         this.changeZealotColorColor.awq();
         this.changeEnderchestColor.awq();
         this.healingCircleOverlayColor.awq();
         this.dungeonMapBorderColor.awq();
         this.collectedEssencesDisplayColor.awq();
         this.dungeonDeathCounterColor.awq();
         this.dungeonMilestoneColor.awq();
         this.dungeonMilestoneValueColor.awq();
         this.dungeonSecretsColor.awq();
         this.showBuildersWandOverlayColor.awq();
         this.showBuildersRulerOverlayColor.awq();
         this.showBuildersRulerOverlayRemoveColor.awq();
         this.dragonTrackerColor.awq();
         this.voidgloomBeaconColor.awq();
         this.voidgloomSkullColor.awq();
         this.expGlobeInnerColor.awq();
         this.expGlobeExpColor.awq();
         this.expGlobeBorderColor.awq();
         this.healersHudHeaderColor.awq();
         this.healersHudNamesColor.awq();
         this.healersHudCooldownColor.awq();
         this.healersHudReviveReadyColor.awq();
         this.boosterCookieTimerColor.awq();
         this.blazeLargeTextColor.awq();
         this.blazeSmallTextColor.awq();
         this.weirdosChestBorderColor.awq();
         this.tictactoeIndicatorColor.awq();
         this.teleportPadSolverOutlineColor.awq();
         this.teleportPadSolverCorrectColor.awq();
         this.waterPathColor.awq();
         this.iceFillSolverColor.awq();
         this.boulderSolverIndicatorColor.awq();
         this.terminalSolverIndicatorColor.awq();
         this.terminalSolverArrowPuzzleTextColor.awq();
         this.experimentationSolverColor.awq();
         this.dwarvenMinesMapColor.awq();
         this.puzzlerSolverColor.awq();
         if (this.dwarvenMinesWaypointBackground.isEnabled()) {
            this.dwarvenMinesWaypointBackground.awq();
         }

         this.dungeonSecretTextColor.awq();
         this.dungeonSecretBGColor.awq();
         this.dwarvenMinesWaypointText.awq();
         this.dwarvenMinesWaypointsDistanceColor.awq();
         this.prehistoricTextColor.awq();
         this.miningPassColor.awq();
         this.breadCrumbsLineColor.awq();
         this.breadCrumbsColor.awq();
         this.abilityCooldownColor.awq();
         this.jungleAxeAOEIndicatorColor.awq();
         this.globalColor.awq();
         this.globalMaxColor.awq();
         this.defaultEnchantColor.awq();
         this.dungeonScoreCalculatorColor.awq();
         this.crimsonMapMarkerColor.awq();
         this.firePillarHighlightColor.awq();
         this.firePitHighlightColor.awq();
         this.fishBobTimerTextColor.awq();
         this.guiSearchColor.awq();
         if (this.aDe()) {
            this.cracakedStoneBrickColor.awq();
            this.batColor.awq();
            this.chestColor.awq();
            this.trappedChestColor.awq();
            this.tripwireColor.awq();
            this.dispenserColor.awq();
         }

         this.showFallenStarTimerColor.awq();
      }

      if (var1 instanceof fI) {
         db.getInstance().getActiveModProfile().getShowPing().e(var1);
      }

      if (var1 instanceof fq) {
         db.getInstance().getActiveModProfile().getShowPing().e(var1);
         biw++;
         if (biw % 20 == 0) {
            this.aDb().aQk();
         }

         if (biw % 5 == 0) {
            asw.updateLocation();
            asr.update();
            aKv var7 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
            aKv.b var3 = var7.bEb();
            if (var3 != null && (this.biG == null || this.biG.equals(var3))) {
               anS.aQP();
               this.biG = var3;
            }

            if (this.hideOtherPlayersPresents.isTrue()) {
               anS.aQQ();
            }

            this.totemOfCorruptionTimer.aZq();
         } else if (biw > 20) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.H.aGE().aGF();
            biw = 1;
         }
      }

      if (var1 instanceof eO && this.isEnabled()) {
         eO var8 = (eO)var1;
         if (asw.isInDungeon() && var8.kE() != null) {
            this.aCR().jc(WY.getTextWithoutFormattingCodes(var8.kE().ajo()));
         }

         String var11 = WY.getTextWithoutFormattingCodes(((eO)var1).kE().ajo());
         if (asw.getCurrentLocation() == asw.KUUDRAS_HOLLOW) {
            this.kuudraTimers.jc(var11);
         }

         this.fairySoulWaypoints.A(((eO)var1).kE());
         this.dwarvenMinesScoreboard.hB(var11);
         this.deadCatWaypoints.in(var11);
         this.enigmaSoulWaypoints.in(var11);
         if (this.autoAcceptRepartyInvites.isTrue() && asw.isOnSkyblock()) {
            long var4 = System.currentTimeMillis();
            if (this.biD != null && this.biE < var4 - 20000L) {
               this.biD = null;
            }

            Matcher var6 = bgR.matcher(var11);
            if (var6.matches()) {
               this.biD = var6.group(1);
               this.biE = var4;
            } else if (this.biD != null) {
               var6 = aVw.matcher(var11);
               if (var6.matches() && this.biD.equals(var6.group(1))) {
                  db.minecraft.UP().dP("/party accept " + this.biD);
                  this.biD = null;
               }
            }
         }

         if (this.enableWeirdosRiddleSolver.isTrue() && asw.isInDungeon() && var11.startsWith("[NPC] ")) {
            this.weirdosRiddleSolver.A(((eO)var1).kE());
         }

         if (this.disableDungeonsNPCMessages.isTrue() && asw.isInDungeon()) {
            if (var11.startsWith("[NPC] ")) {
               String[] var13 = var11.split(" ");
               if (var13.length > 1 && var13[1].endsWith(":")) {
                  String var5 = var13[1].replace(":", "");
                  if (var5.equalsIgnoreCase("Mort")) {
                     var1.setCancelled(true);
                  }
               }
            } else if (var11.startsWith("[BOSS] ")) {
               var1.setCancelled(true);
            }
         }

         if (this.enableTriviaAskerSolver.isTrue()) {
            this.triviaAskerSolver.A(((eO)var1).kE());
         }

         if (this.showAutomatonParts.isTrue()) {
            this.automatonPartsDisplay.jF(var11);
         }

         if (this.showAbilityCooldownTimer.isTrue()) {
            this.abilityCooldownTimer.e((eO)var1);
         }

         if (this.crimsonMinibossRespawnNotif.isTrue()) {
            Matcher var14 = bgT.matcher(var11);
            if (var14.matches()) {
               int var15 = biy;
               String var17 = net.badlion.clientcommon.util.ad.mt(var14.group("boss"));
               db.jp
                  .b(
                     () -> {
                        if (var15 == biy && !this.crimsonMinibossRespawnNotif.isFalse()) {
                           db.getInstance()
                              .fJ()
                              .a(
                                 new aHI()
                                    .lM(LC.b("Miniboss about to respawn"))
                                    .lN(LC.b("The {0} is going to respawn in 10s!", var17))
                                    .hw(true)
                                    .a(aHH.a.INFO)
                                    .byS()
                              );
                        }
                     },
                     110000L
                  );
            }
         }

         if (!var1.isCancelled() && this.adBlock.iI(var11)) {
            var1.setCancelled(true);
         }
      }

      if (var1 instanceof fo) {
         fo var9 = (fo)var1;
         if (var9.kw().lb()) {
            this.dungeonTimers.aXz();
            biy++;
            bix = System.currentTimeMillis();
            bhu.reset();
            this.waterRoomSolver.aZQ();
            amc.aMq();
            this.blazeRoomSolver.reset();
            this.iceFillSolver.reset();
            apt var12 = oE.tx();
            if (var12 != null) {
               oE.a(null);
               db.minecraft.UP().dP("/warp " + var12.getWarpName());
            }

            asy.baS().clear();
            if (this.trackGemstoneMine.isTrue()) {
               this.gemstoneMineTracker.aYe();
            }

            if (this.biH) {
               this.biH = false;
               db.jp
                  .b(
                     () -> db.getInstance()
                        .fI()
                        .a(
                           new qk(
                              LC.b("Something is broken!"),
                              LC.b(
                                 "A developer made a mistake and some skyblock features failed to load!{0}Please make a bug report with the button at the bottom of the launcher!",
                                 "\n"
                              ),
                              LC.b("Confirm"),
                              null,
                              null
                           ),
                           true
                        ),
                     1000L
                  );
            }
         }
      }

      if (var1 instanceof eV) {
         eV var10 = (eV)var1;
         if (asw.isInDungeon() && this.enableBlazeSolver.isTrue() && var10.kw().WQ()) {
            this.blazeRoomSolver.aZs();
         }
      }

      if (var1 instanceof eX) {
         asy.baS().remove(((eX)var1).kw().WI());
         if (asw.isInDungeon() && this.enableBlazeSolver.isTrue() && ((eX)var1).kw().WQ()) {
            this.blazeRoomSolver.aZs();
         }
      }

      if (this.creeperRoom.doCreeperRoom.isTrue()) {
         this.creeperRoom.onEvent(var1);
      }

      super.onEvent(var1);
   }

   public void M(List<Yq> var1) {
      var1.add(this.darkAuctionTimer);
      var1.add(this.jacobsContestTimer);
      var1.add(this.skeletonHelmetCounter);
      var1.add(this.healthBar);
      var1.add(this.riftTimeBar);
      var1.add(this.riftTimeTextBar);
      var1.add(this.manaBar);
      var1.add(this.skillBar);
      var1.add(this.manaTextBar);
      var1.add(this.healthTextBar);
      var1.add(this.defenceTextBar);
      var1.add(this.defencePercentageBar);
      var1.add(this.healthUpdatesBar);
      var1.add(this.speedPercentageBar);
      var1.add(this.skillTextBar);
      var1.add(this.itemPickupLogBar);
      var1.add(this.slayerIndicatorBar);
      var1.add(this.zealotCounterMod);
      var1.add(this.powerOrbStatus);
      var1.add(this.totalZealotCount);
      var1.add(this.summoningEyeCount);
      var1.add(this.showAverageZealotsPerEye);
      var1.add(this.tickerChargesDisplay);
      var1.add(this.birchParkRainmakerTimer);
      var1.add(this.denRainTimer);
      var1.add(this.combatTimerDisplay);
      var1.add(this.endstoneProtectorDisplay);
      var1.add(this.baitList);
      var1.add(this.adBlock);
      var1.add(this.breadCrumbs);
      var1.add(this.ferocityIndicator);
      var1.add(this.heartOfTheMountainShowcase);
      var1.add(this.petDisplay);
      var1.add(this.skymartCopperValues);
      var1.add(this.bazaarHelper);
      var1.add(this.dungeonProfitCalculator);
      var1.add(this.bazaarSuggestions);
      var1.add(this.dungeonMap);
      var1.add(this.dungeonMapTwo);
      var1.add(this.dungeonRoomName);
      var1.add(this.dungeonCollectedEssencesDisplay);
      var1.add(this.essenceDisplay);
      var1.add(this.scathaDisplay);
      var1.add(this.dungeonDeathCounter);
      var1.add(this.dungeonMilestoneDisplay);
      var1.add(this.dungeonSecrets);
      var1.add(this.revenantSlayerTracker);
      var1.add(this.tarantulaSlayerTracker);
      var1.add(this.svenSlayerTracker);
      var1.add(this.voidgloomSlayerTracker);
      var1.add(this.demonlordSlayerTracker);
      var1.add(this.witherImpactTimer);
      var1.add(this.legionCounter);
      var1.add(this.dragonTrackerDisplay);
      var1.add(this.rockPetDisplay);
      var1.add(this.dolphinPetCounter);
      var1.add(this.triviaAskerSolver);
      var1.add(this.teleportPadSolver);
      var1.add(this.expGlobes);
      var1.add(this.cookieBuffTimer);
      var1.add(this.weirdosRiddleSolver);
      var1.add(this.waterRoomSolver);
      var1.add(this.experimentationTableSolver);
      var1.add(this.fairySoulWaypoints);
      var1.add(this.gemstoneWaypoints);
      var1.add(this.terminalSolver);
      var1.add(this.lividHealthDisplayMod);
      var1.add(this.skyblockStatsDisplay);
      var1.add(this.fishingUtilitiesDisplay);
      var1.add(this.dungeonStatsDisplay);
      var1.add(this.dungeonSecretWaypoints);
      var1.add(this.dwarvenMinesScoreboard);
      var1.add(this.drillFuelBar);
      var1.add(this.soulflowShowcase);
      var1.add(this.voidgloomInfo);
      var1.add(this.voidgloomNukeTimer);
      var1.add(this.dwarvenMinesWaypoints);
      var1.add(this.automatonPartsDisplay);
      var1.add(this.prehistoricEggDisplay);
      var1.add(this.miningPassDisplay);
      var1.add(this.dwarvenMinesMap);
      var1.add(this.crystalHollowsMap);
      var1.add(this.metalDetectorDisplay);
      var1.add(this.treasureChestHelper);
      var1.add(this.abilityCooldownTimer);
      var1.add(this.invincibilityTimer);
      var1.add(this.pickonimbusDurabilityDisplay);
      var1.add(this.dungeonTimers);
      var1.add(this.kuudraTimers);
      var1.add(this.dungeonScoreCalculator);
      var1.add(this.enhancedMinionMenuDisplay);
      var1.add(this.bingoMod);
      var1.add(this.crimsonIsleMap);
      var1.add(this.jerryBoxCooldownTimer);
      var1.add(this.jerryBoxTracker);
      var1.add(this.gemstoneMineTracker);
      var1.add(this.dropshipAlert);
      var1.add(this.glowingMushroomHighlight);
      var1.add(this.endNodeHighlight);
      var1.add(this.mobHealthDisplay);
      var1.add(this.gemstoneMiningProfit);
      var1.add(this.powderMiningTracker);
      var1.add(this.terminalWaypoints);
      var1.add(this.chatLocation);
      var1.add(this.disableEndermanTeleportation);
      var1.add(this.fallenStarTimer);
      var1.add(this.slayerTimer);
      var1.add(this.potionEffectsDisplay);
      var1.add(this.fishingRodCastTimer);
      var1.add(this.cropMilestoneTracker);
      var1.add(this.skillExpTracker);
      var1.add(this.riftMap);
      var1.add(this.lobbyDay);
      var1.add(this.mouseLockMod);
      var1.add(this.toxicArrowPoisonCounter);
      var1.add(this.totemOfCorruptionTimer);
      var1.add(this.blessingDisplay);
      var1.add(this.chestWorth);
   }

   public boolean r(UI var1) {
      if (var1.WL() && var1.WM()) {
         boolean var2 = this.hideNonCrits.getValue() || this.formatDamage.getValue();
         if (var2) {
            String var3 = WY.getTextWithoutFormattingCodes(var1.WN());
            String var4 = var1.WN().replace("§r", "");
            Matcher var5 = bgO.matcher(var3);
            boolean var6 = var3.startsWith("✧");
            if (this.hideNonCrits.isTrue() && !var6 && bgS.matcher(var3).matches()) {
               return false;
            }

            if (!var5.matches()) {
               return true;
            }

            if (this.formatDamage.isTrue()) {
               String var7 = var5.group("damage");
               var7 = var7.replace(",", "");
               StringBuilder var8 = new StringBuilder();
               if (this.damageFormat == ais.a.TRUNCATED) {
                  try {
                     var3 = net.badlion.clientcommon.util.bv.aL(Long.parseLong(var7));
                  } catch (NumberFormatException var17) {
                     LOGGER.error("Failed to parse damage", var17);
                     return true;
                  }
               } else if (this.damageFormat == ais.a.ROUNDED) {
                  try {
                     var3 = net.badlion.clientcommon.util.bv.aK(Long.parseLong(var7));
                  } catch (NumberFormatException var16) {
                     LOGGER.error("Failed to parse damage", var16);
                     return true;
                  }
               } else {
                  long var9;
                  try {
                     var9 = Integer.parseInt(var7);
                  } catch (NumberFormatException var15) {
                     LOGGER.error("Failed to parse damage", var15);
                     return true;
                  }

                  double var11 = Math.pow(10.0, Math.floor(Math.log10(var9) - 1.0));
                  double var13 = Math.floor((var9 + var11 / 2.0) / var11) * var11;
                  var3 = "" + (long)var13;
               }

               if (!var6) {
                  var8.append("§7").append(var3);
               } else {
                  char[] var20 = var3.toCharArray();
                  var8.append("✧");

                  for (int var10 = 0; var10 < var20.length; var10++) {
                     if (var10 == 1) {
                        var8.append("§e");
                     } else if (var10 == 2) {
                        var8.append("§6");
                     } else if (var10 > 0) {
                        var8.append("§c");
                     }

                     var8.append(var20[var10]);
                  }

                  var8.append("§r✧");
               }

               var1.dO(var8.append("§r").toString());
               return true;
            }
         }
      }

      return true;
   }

   public void aCw() {
      aKv var1 = db.iS;
      if (var1.bEf() != null && var1.bEe() != null) {
         UP var2 = db.minecraft.UP();
         if (var2 != null) {
            String var3 = WY.getTextWithoutFormattingCodes(var2.getName());
            if (var1.bEe().equals(var3)) {
               int var4 = 1;
               db.jp.a(() -> {
                  if (asw.isOnSkyblock()) {
                     db.minecraft.UP().dP("/party disband");
                  }
               }, 500L * var4++);

               for (String var6 : var1.bEf()) {
                  if (!var6.equals(db.minecraft.UP().getName())) {
                     db.jp.a(() -> {
                        if (asw.isOnSkyblock()) {
                           db.minecraft.UP().dP("/party invite " + var6);
                        }
                     }, 500L * var4++);
                  }
               }
            } else {
               db.getInstance()
                  .fJ()
                  .a(new aHI().lM(LC.b("You are not the party leader!")).lN(LC.b("Only the party leader can reparty!")).hw(true).a(aHH.a.WARNING).byS());
            }
         }
      } else {
         db.getInstance()
            .fJ()
            .a(new aHI().lM(LC.b("You are not in a party!")).lN(LC.b("Reparty only works if you are in a party!")).hw(true).a(aHH.a.WARNING).byS());
      }
   }

   public arN aCx() {
      return this.boulderSolver;
   }

   public boolean aCy() {
      return this.glowingDroppedItems.isTrue() && !WF.aic();
   }

   public apL aCz() {
      return this.bazaarHelper;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aa aCA() {
      return this.petDisplay;
   }

   public amH aCB() {
      return this.skymartCopperValues;
   }

   public boolean aCC() {
      return this.isEnabled() && this.preventDropSellRareItems.isTrue();
   }

   public boolean aCD() {
      return aqG.aWR() ? false : this.isEnabled() && this.lockInventorySlots.isTrue();
   }

   public boolean aCE() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.storageOverlayLockedSlots.getValue() == 2 ? false : this.isEnabled() && this.lockInventorySlots.isTrue();
   }

   public boolean aCF() {
      return this.isEnabled() && this.bindInventorySlots.isTrue();
   }

   public gm aCG() {
      return this.lockInventorySlotKeybinding;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.f aCH() {
      return this.birchParkRainmakerTimer;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.s aCI() {
      return this.dungeonMap;
   }

   public ali aCJ() {
      return this.mapSettings;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aq aCK() {
      return this.terminalSolver;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x aCL() {
      return this.dungeonSecretWaypoints;
   }

   public arP aCM() {
      return this.experimentationTableSolver;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.q aCN() {
      return this.dungeonCollectedEssencesDisplay;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.F aCO() {
      return this.essenceDisplay;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.ag aCP() {
      return this.scathaDisplay;
   }

   public arU aCQ() {
      return this.teleportPadSolver;
   }

   public aqL aCR() {
      return this.dungeonTimers;
   }

   public apX aCS() {
      return this.kuudraTimers;
   }

   private void aCT() {
      qk var1 = new qk(
         LC.b("Add All Waypoints"),
         LC.b("Are you sure you want add all the waypoints?"),
         LC.b("Yes"),
         LC.b("No"),
         var1x -> {
            if (var1x) {
               for (int var2 = 1; var2 <= 10; var2++) {
                  if (!this.fc(var2)) {
                     this.customDungeonWaypointColorList
                        .add(
                           new net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.d(
                              var2, net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.c.ENTRANCE
                           )
                        );
                  }
               }

               this.refreshSettingsPage();
            }
         }
      );
      db.getInstance().fI().a(var1, true);
   }

   private boolean fc(int var1) {
      for (net.badlion.clientcommon.mods.misc.skyblockaddons.mods.x.d var3 : this.customDungeonWaypointColorList) {
         if (var3.secretNumber == var1) {
            return true;
         }
      }

      return false;
   }

   public boolean aCU() {
      return !db.getInstance().fr().is1_8() ? false : this.fishingSoundIndicator.isTrue() || this.playFishNotificationSound.isTrue();
   }

   public aCN aCV() {
      return this.globalColor;
   }

   public aCN aCW() {
      return this.globalMaxColor;
   }

   public FairySoulWaypoints aCX() {
      return this.fairySoulWaypoints;
   }

   public asf aCY() {
      return this.skyblockStatsDisplay;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.N aCZ() {
      return this.fishingUtilitiesDisplay;
   }

   public asd aDa() {
      return this.dungeonStatsDisplay;
   }

   public DwarvenMinesScoreboard aDb() {
      return this.dwarvenMinesScoreboard;
   }

   public apx aDc() {
      return this.drillFuelBar;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.a aDd() {
      return this.automatonPartsDisplay;
   }

   public boolean aDe() {
      return this.isEnabled() && this.dungeonBlockColors.isTrue() && asw.isInDungeon();
   }

   public boolean aDf() {
      return this.isEnabled() && this.colorBlazeSlayer.isTrue();
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.f aDg() {
      return this.crystalHollowsWaypoints;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.t aDh() {
      return this.pickonimbusDurabilityDisplay;
   }

   public aqK aDi() {
      return this.dungeonScoreCalculator;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.k aDj() {
      return this.cookieBuffTimer;
   }

   public arF aDk() {
      return this.revenantSlayerTracker;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.p aDl() {
      return this.dragonTrackerDisplay;
   }

   public arS aDm() {
      return this.iceFillSolver;
   }

   public arV aDn() {
      return this.waterRoomSolver;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.n aDo() {
      return this.gemstoneMineTracker;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.af aDp() {
      return this.rockPetDisplay;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.i aDq() {
      return this.chumBucketHider;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.h aDr() {
      return this.chatLocation;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aJ aDs() {
      return this.zealotCounterMod;
   }

   public static Xk aDt() {
      if (bgU == null) {
         bgU = db.minecraft.Vr().T(7, 77, 34);
      }

      return bgU;
   }

   public arG aDu() {
      return this.slayerTimer;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.mods.M aDv() {
      return this.ferocityIndicator;
   }

   public asc aDw() {
      return this.denRainTimer;
   }

   public ard aDx() {
      return this.cropMilestoneTracker;
   }

   public static boolean aDy() {
      ais var0 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var0.isEnabled() && var0.disableRandomBossbarsF7.isTrue() && asw.isInDungeon();
   }

   public static boolean aDz() {
      return false;
   }

   @Override
   public Set<String> getToggledCategories() {
      if (this.toggledCategories == null) {
         this.toggledCategories = new HashSet<>();
         this.toggledCategories.add(LC.b("Slayer"));
         this.toggledCategories.add(LC.b("Skilling"));
         this.toggledCategories.add(LC.b("The End & Nether"));
         this.toggledCategories.add(LC.b("Combat"));
         this.toggledCategories.add(LC.b("General"));
         this.toggledCategories.add(LC.b("Modify Enchantment Colors"));
         this.toggledCategories.add(LC.b("HUD"));
         this.toggledCategories.add(LC.b("Dungeons"));
         this.toggledCategories.add(LC.b("Minions"));
      }

      return this.toggledCategories;
   }

   public Set<Integer> aDA() {
      return asw.isInTheRift() ? this.lockedSlotsRift : this.lockedSlots;
   }

   public Map<Integer, Integer> aDB() {
      return asw.isInTheRift() ? this.boundSlotsRift : this.boundSlots;
   }

   public apE aDC() {
      return this.skillTextBar;
   }

   public aro aDD() {
      return this.chestWorth;
   }

   public static boolean s(UI var0) {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (!asw.isOnSkyblock() || !var1.isEnabled() || var1.smallPlayersEnabled.isFalse()) {
         return false;
      } else if (var0.lb()) {
         return var1.smallPlayersSelfEnabled.isTrue();
      } else {
         return !var0.Wz() || !var1.smallPlayersNoNpcs.isFalse() && j((UP)var0) ? false : var1.smallPlayersOthersEnabled.isTrue();
      }
   }

   public static float t(UI var0) {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (var0.lb()) {
         return var1.smallPlayersSelfScale.getValue();
      } else {
         return var0.Wz() ? var1.smallPlayersOthersScale.getValue() : 1.0F;
      }
   }

   private static boolean j(UP var0) {
      return var0.YW() == null ? false : var0.YW().agl() == Wz.a.NEVER;
   }

   public static enum a {
      ROUNDED(LC.cW("3 Sig Figs")),
      COMMAS(LC.cW("With Commas")),
      TRUNCATED(LC.cW("2 Decimal Places"));

      private final String name;

      private a(String var3) {
         this.name = var3;
      }

      public static ais.a[] supportedValues() {
         return new ais.a[]{ROUNDED, TRUNCATED};
      }
   }
}
