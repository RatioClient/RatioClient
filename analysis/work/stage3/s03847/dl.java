/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.a.do
 *  net.badlion.a.aBN
 *  net.badlion.a.dm
 *  net.badlion.a.dp
 *  net.badlion.a.dq
 *  net.badlion.a.dr
 */
package net.badlion.a;
import mc.*;

import java.util.Map;
import net.badlion.a._do;
import net.badlion.a.aBN;
import net.badlion.a.dm;
import net.badlion.a.dp;
import net.badlion.a.dq;
import net.badlion.a.dr;

@aBN
public class dl {
    private final dp performance;
    private final dr settings;
    private final _do mods;
    private final dq serverData;
    private Map<String, Long> memoryData;
    private dm glData;

    public dl(dp dp2, dr dr2, _do do_, dq dq2) {
        this.performance = dp2;
        this.settings = dr2;
        this.mods = do_;
        this.serverData = dq2;
    }

    public void a(dm dm2) {
        this.glData = dm2;
    }

    public void c(Map<String, Long> map) {
        this.memoryData = map;
    }
}
