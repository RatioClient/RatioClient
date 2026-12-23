package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;

public interface dh {
   @Deprecated
   YC getModProfileManager();

   @aBP
   Yl getActiveModProfile();

   void setBacServers(List<aBK> var1);

   String getAvailableProfiles(String var1);

   String refreshProfile(String var1, String var2);

   String loginProfile(String var1, String var2, String var3);

   String saveProfile(String var1, String var2, String var3, String var4, String var5);

   String deleteProfile(String var1, String var2);

   String disableCosmetic(String var1);

   String enableCosmetic(String var1);

   String disableCosmeticBulk(String var1);

   String enableCosmeticsBulk(String var1);

   String getAvailableCosmetics(String var1);

   String checkCosmeticsBulk(String var1);

   String getStoreItems();

   String updateCosmetic(String var1);

   boolean Unlock(String var1);

   void verifyLogin(String var1);

   String chatChangeColor(String var1);

   String chatGetPendingMessages();

   String chatSendMessage(String var1);

   String chatModifyMessage(String var1);

   String chatFetchMessage(String var1);

   String chatSelectChannels(String var1);

   String chatMuteUser(String var1);

   String friendsGetPendingUpdates();

   String friendsList(String var1);

   String friendsCheck(String var1);

   String friendsSettingsUpdate(String var1);

   String friendsStateChange(String var1);

   String getBACServers();

   List<aBK> getBacServers();

   String getWebPermissions();

   String getMenu();

   void sendClientToServerComparisonHash(String var1, int var2);

   void sendServerToClientComparisonHash(String var1, int var2);

   int doesServerHaveBACEnabled(String var1, int var2);

   String isServerBACEnabled(String var1, int var2);

   String sendInitialHeartbeat(String var1, int var2, String var3);

   boolean submitHash(String var1, String var2);

   String uploadImage(String var1);

   void updateConnectionStatus(String var1);

   void sendClientAnalytics(String var1);

   String getLevelHeadBulk(String var1);

   String getHypixelData(String var1);

   String getPendingSpotifyUpdate();

   String spotifyRequest(String var1);

   boolean hasPerm(String var1);

   void sortMods();

   List<String> getPermissions();

   String getBadlionUsername();

   UUID getBadlionUUID();

   String getBadlionPath();

   aBL getBuildType();

   void checkResourcePacks();

   String getCurrentConnection();

   boolean shouldDisplayResourcePackWarning();

   void setDisplayedResourcePackWarning(boolean var1);

   boolean hasDisplayedResourcePackWarning();

   void hideResourcePackWarning();

   boolean isOneShotStat(Xl var1);

   ArrayList oneShotStatFormattedStringList(Xl var1);

   String minecraftVersionString();

   void openRealmsMenu();

   String playCosmetic(String var1);

   String sendPlayerUpdate(String var1);

   String getPendingPlayerUpdate();

   int initMumble();

   int updateMumbleContext(String var1, String var2);

   int updateMumblePosition(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18
   );

   String getBlcVersion();

   String getCurrentPremiumConnection();

   void setCurrentPremiumConnection(String var1);

   String getCurrentIp();

   void setCurrentIp(String var1);

   String getConnectingHostname();

   void setConnectingHostname(String var1);

   boolean isPremium();

   void setPremium(boolean var1);

   String contactOnlineResourcePacks(String var1);

   int getShaderIndex();

   void setShaderIndex(int var1);

   void loadShader(WJ var1);

   String createOrUpdateModProfile(String var1);

   String getModProfiles(String var1);

   String browseModProfiles(String var1);

   String trackModProfileDownload(String var1);

   String openFileSelector(int var1);

   String getSkins(String var1);

   dm getGlData();

   String setCursor(String var1);

   void crashData(String var1);

   boolean hasLoadedSettings();

   String copyImage(String var1);

   String loginMicrosoftProfile();

   void cancelLoginMicrosoftProfile();

   void closeLoginPopup(boolean var1);

   String searchDataPacks(String var1);

   String incrementPackStat(String var1);

   String sendStreamsMessage(String var1);

   String getStreamsMessage();

   void suggestCommand(String var1);

   ByteBuffer[] loadResource(ByteBuffer var1, AVIFInfo var2);

   void deleteResource(ByteBuffer var1);

   String getVersionName();

   aKx getHypixelApiLoader();

   void handleFullScreen();
}
