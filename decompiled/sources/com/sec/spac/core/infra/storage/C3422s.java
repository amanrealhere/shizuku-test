package com.sec.spac.core.infra.storage;

import ad.InterfaceC0241b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.s */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\b\u0010\rR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011¨\u0006\u0013"}, m14256d2 = {"Lcom/sec/spac/core/infra/storage/s;", "", "", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "type", "b", "c", "stringValue", "", "Ljava/lang/Long;", "()Ljava/lang/Long;", "longValue", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "booleanValue", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
final /* data */ class C3422s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("t")
    private final String type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("s")
    private final String stringValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("l")
    private final Long longValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("b")
    private final Boolean booleanValue;

    public C3422s(String str, String str2, Long l11, Boolean bool, int i11) {
        str2 = (i11 & 2) != 0 ? null : str2;
        l11 = (i11 & 4) != 0 ? null : l11;
        bool = (i11 & 8) != 0 ? null : bool;
        this.type = str;
        this.stringValue = str2;
        this.longValue = l11;
        this.booleanValue = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getBooleanValue() {
        return this.booleanValue;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getLongValue() {
        return this.longValue;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getStringValue() {
        return this.stringValue;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3422s)) {
            return false;
        }
        C3422s c3422s = (C3422s) obj;
        return AbstractC6405j.m14274b(this.type, c3422s.type) && AbstractC6405j.m14274b(this.stringValue, c3422s.stringValue) && AbstractC6405j.m14274b(this.longValue, c3422s.longValue) && AbstractC6405j.m14274b(this.booleanValue, c3422s.booleanValue);
    }

    public final int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.stringValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l11 = this.longValue;
        int iHashCode3 = (iHashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Boolean bool = this.booleanValue;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.stringValue;
        Long l11 = this.longValue;
        Boolean bool = this.booleanValue;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("SettingsEntryWire(type=", str, ", stringValue=", str2, ", longValue=");
        sbM17555p.append(l11);
        sbM17555p.append(", booleanValue=");
        sbM17555p.append(bool);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
