package net.badlion.client;

/**
 * Explicit local development profile support for Wing.
 *
 * When the JVM is started with -Dwing.offline=true, the reconstructed client
 * skips the Badlion launcher's native unlock handshake so the local client can
 * be developed and tested without a live Badlion launcher session. This is not
 * an online authentication path and does not produce or validate credentials.
 */
public final class WingOfflineRuntime {
    private WingOfflineRuntime() {
    }

    public static boolean unlock(Wrapper wrapper, String token) {
        if (Boolean.getBoolean("wing.offline")) {
            System.err.println("[Wing] Offline development profile active: skipping Badlion launcher unlock");
            return true;
        }
        return wrapper.Unlock(token);
    }
}
