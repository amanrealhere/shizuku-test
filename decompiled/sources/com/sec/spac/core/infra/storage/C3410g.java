package com.sec.spac.core.infra.storage;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C3410g {

    /* JADX INFO: renamed from: a */
    public final String f19086a;

    /* JADX INFO: renamed from: b */
    public final String f19087b;

    public C3410g(String str, String str2) {
        this.f19086a = str;
        this.f19087b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3410g)) {
            return false;
        }
        C3410g c3410g = (C3410g) obj;
        return AbstractC6405j.m14274b(this.f19086a, c3410g.f19086a) && AbstractC6405j.m14274b(this.f19087b, c3410g.f19087b);
    }

    public final int hashCode() {
        int iHashCode = this.f19086a.hashCode() * 31;
        String str = this.f19087b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return AbstractC2834b.m8494k("StoreConfig(storeName=", this.f19086a, ", legacySharedPreferencesName=", this.f19087b, ")");
    }
}
