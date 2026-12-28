package com.sec.spac.core.infra.storage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C3409f {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f19084a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet f19085b = new LinkedHashSet();

    /* JADX INFO: renamed from: a */
    public final void m10388a(String str) {
        this.f19084a.remove(str);
        this.f19085b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m10389b(String str, long j11) {
        this.f19085b.remove(str);
        this.f19084a.put(str, new C3419p(j11));
    }

    /* JADX INFO: renamed from: c */
    public final void m10390c(String str, String str2) {
        if (str2 == null) {
            m10388a(str);
            return;
        }
        this.f19085b.remove(str);
        this.f19084a.put(str, new C3420q(str2));
    }

    /* JADX INFO: renamed from: d */
    public final void m10391d(String str, boolean z9) {
        this.f19085b.remove(str);
        this.f19084a.put(str, new C3418o(z9));
    }
}
