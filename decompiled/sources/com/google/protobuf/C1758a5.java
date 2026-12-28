package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.a5 */
/* JADX INFO: loaded from: classes.dex */
public class C1758a5 extends C1795d5 {

    /* JADX INFO: renamed from: h */
    public static final C1758a5 f7415h = new C1758a5(0);

    /* JADX INFO: renamed from: d */
    public final Map f7416d;

    /* JADX INFO: renamed from: e */
    public final Map f7417e;

    /* JADX INFO: renamed from: f */
    public final Map f7418f;

    /* JADX INFO: renamed from: g */
    public final Map f7419g;

    public C1758a5() {
        this.f7416d = new HashMap();
        this.f7417e = new HashMap();
        this.f7418f = new HashMap();
        this.f7419g = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    public final void m3910b(C1868j6 c1868j6) {
        C2058z4 c2058z4;
        Map map;
        Map map2;
        EnumC2022w4 enumC2022w4 = c1868j6.f7675f;
        if (enumC2022w4 == EnumC2022w4.IMMUTABLE || enumC2022w4 == EnumC2022w4.MUTABLE) {
            C1878k4 c1878k4M4164b = c1868j6.m4164b();
            AbstractC1777c abstractC1777c = c1868j6.f7672c;
            if (c1878k4M4164b.m4203o() != EnumC1854i4.MESSAGE) {
                c2058z4 = new C2058z4(c1868j6.m4164b(), null);
            } else {
                if (abstractC1777c == null) {
                    throw new IllegalStateException("Registered message-type extension had null default instance: " + c1868j6.m4164b().f7735e);
                }
                c2058z4 = new C2058z4(c1868j6.m4164b(), abstractC1777c);
            }
            EnumC2022w4 enumC2022w5 = c1868j6.f7675f;
            C1878k4 c1878k4 = c2058z4.f8349a;
            if (!c1878k4.f7734d.m4687U()) {
                throw new IllegalArgumentException("ExtensionRegistry.add() was given a FieldDescriptor for a regular (non-extension) field.");
            }
            int i11 = AbstractC2034x4.f8242a[enumC2022w5.ordinal()];
            if (i11 == 1) {
                map = this.f7416d;
                map2 = this.f7418f;
            } else {
                if (i11 != 2) {
                    return;
                }
                map = this.f7417e;
                map2 = this.f7419g;
            }
            map.put(c1878k4.f7735e, c2058z4);
            map2.put(new C2046y4(c1878k4.f7728M, c1878k4.f7734d.f8154e), c2058z4);
            if (c1878k4.f7728M.m3908q().f8075e && c1878k4.m4207s() == EnumC1866j4.MESSAGE && c1878k4.m4210v() && c1878k4.m4202n() == c1878k4.m4206r()) {
                map.put(c1878k4.m4206r().f7411e, c2058z4);
            }
        }
    }

    public C1758a5(int i11) {
        super(C1795d5.f7507c);
        Map map = Collections.EMPTY_MAP;
        this.f7416d = map;
        this.f7417e = map;
        this.f7418f = map;
        this.f7419g = map;
    }
}
