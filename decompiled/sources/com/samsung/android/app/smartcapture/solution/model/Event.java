package com.samsung.android.app.smartcapture.solution.model;

import ad.InterfaceC0241b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.EventParameter;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;
import p409qy.InterfaceC8732b;
import p434ry.C9325p1;
import py.InterfaceC8354g;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/Event;", "Lcom/samsung/android/app/smartcapture/solution/model/StructuredData;", "", "a", "Ljava/lang/String;", "getRawData", "()Ljava/lang/String;", "rawData", "b", "c", "name", "location", "d", "e", EventParameter.FIELD_START_DATE, EventParameter.FIELD_END_DATE, "f", "getProvider", "provider", "g", "rRule", "Companion", "$serializer", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC7702g
public final /* data */ class Event implements StructuredData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("RawData")
    private final String rawData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("Name")
    private final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("Location")
    private final String location;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("StartDate")
    private final String startDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @InterfaceC0241b("EndDate")
    private final String endDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @InterfaceC0241b("Provider")
    private final String provider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @InterfaceC0241b("RRule")
    private final String rRule;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/Event$Companion;", "", "<init>", "()V", "Lny/a;", "Lcom/samsung/android/app/smartcapture/solution/model/Event;", "serializer", "()Lny/a;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        public final InterfaceC7696a serializer() {
            return Event$$serializer.f16676a;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Event(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if ((i11 & 1) == 0) {
            this.rawData = null;
        } else {
            this.rawData = str;
        }
        if ((i11 & 2) == 0) {
            this.name = "";
        } else {
            this.name = str2;
        }
        if ((i11 & 4) == 0) {
            this.location = null;
        } else {
            this.location = str3;
        }
        if ((i11 & 8) == 0) {
            this.startDate = "";
        } else {
            this.startDate = str4;
        }
        if ((i11 & 16) == 0) {
            this.endDate = null;
        } else {
            this.endDate = str5;
        }
        if ((i11 & 32) == 0) {
            this.provider = null;
        } else {
            this.provider = str6;
        }
        if ((i11 & 64) == 0) {
            this.rRule = null;
        } else {
            this.rRule = str7;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m7878f(Event event, InterfaceC8732b interfaceC8732b, InterfaceC8354g interfaceC8354g) {
        if (interfaceC8732b.mo17903v(interfaceC8354g) || event.rawData != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 0, C9325p1.f38324a, event.rawData);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || !AbstractC6405j.m14274b(event.name, "")) {
            interfaceC8732b.mo17893B(interfaceC8354g, 1, event.name);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || event.location != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 2, C9325p1.f38324a, event.location);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || !AbstractC6405j.m14274b(event.startDate, "")) {
            interfaceC8732b.mo17893B(interfaceC8354g, 3, event.startDate);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || event.endDate != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 4, C9325p1.f38324a, event.endDate);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || event.provider != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 5, C9325p1.f38324a, event.provider);
        }
        if (!interfaceC8732b.mo17903v(interfaceC8354g) && event.rRule == null) {
            return;
        }
        interfaceC8732b.mo17900s(interfaceC8354g, 6, C9325p1.f38324a, event.rRule);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRRule() {
        return this.rRule;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Event)) {
            return false;
        }
        Event event = (Event) obj;
        return AbstractC6405j.m14274b(this.rawData, event.rawData) && AbstractC6405j.m14274b(this.name, event.name) && AbstractC6405j.m14274b(this.location, event.location) && AbstractC6405j.m14274b(this.startDate, event.startDate) && AbstractC6405j.m14274b(this.endDate, event.endDate) && AbstractC6405j.m14274b(this.provider, event.provider) && AbstractC6405j.m14274b(this.rRule, event.rRule);
    }

    public final int hashCode() {
        String str = this.rawData;
        int iM14159c = AbstractC6317a.m14159c((str == null ? 0 : str.hashCode()) * 31, 31, this.name);
        String str2 = this.location;
        int iM14159c2 = AbstractC6317a.m14159c((iM14159c + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.startDate);
        String str3 = this.endDate;
        int iHashCode = (iM14159c2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.provider;
        int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rRule;
        return iHashCode2 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.rawData;
        String str2 = this.name;
        String str3 = this.location;
        String str4 = this.startDate;
        String str5 = this.endDate;
        String str6 = this.provider;
        String str7 = this.rRule;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("Event(rawData=", str, ", name=", str2, ", location=");
        AbstractC0073a.m146B(sbM17555p, str3, ", startDate=", str4, ", endDate=");
        AbstractC0073a.m146B(sbM17555p, str5, ", provider=", str6, ", rRule=");
        return AbstractC0073a.m167s(sbM17555p, str7, ")");
    }

    public Event(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.rawData = str;
        this.name = str2;
        this.location = str3;
        this.startDate = str4;
        this.endDate = str5;
        this.provider = str6;
        this.rRule = str7;
    }

    public Event() {
        this(null, "", null, "", null, null, null);
    }
}
