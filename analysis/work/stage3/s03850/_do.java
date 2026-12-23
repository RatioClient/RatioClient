/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.a.Yq
 *  net.badlion.a.aBN
 *  net.badlion.a.atO
 *  net.badlion.a.auV
 *  net.badlion.a.db
 */
package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.Yq;
import net.badlion.a.aBN;
import net.badlion.a.atO;
import net.badlion.a.auV;
import net.badlion.a.db;

@aBN
public class _do {
    private static final Set<String> IGNORED_MODS = new HashSet<String>();
    private Map<String, Boolean> mods = new HashMap<String, Boolean>();

    public _do() {
        for (Yq yq : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (IGNORED_MODS.contains(yq.getName()) || yq instanceof atO || yq instanceof auV) continue;
            this.mods.put(yq.getName(), yq.isEnabled());
        }
    }

    static {
        IGNORED_MODS.add("Notifications");
    }
}
