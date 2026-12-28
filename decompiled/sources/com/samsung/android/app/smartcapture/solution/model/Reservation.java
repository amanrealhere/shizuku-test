package com.samsung.android.app.smartcapture.solution.model;

import ad.InterfaceC0241b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;
import p409qy.InterfaceC8732b;
import p434ry.C9325p1;
import py.InterfaceC8354g;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b!\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002\"!R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/Reservation;", "Lcom/samsung/android/app/smartcapture/solution/model/StructuredData;", "", "a", "Ljava/lang/String;", "getRawData", "()Ljava/lang/String;", "rawData", "b", "d", "name", "c", "from", "h", "to", "e", "g", "start", "f", "end", "code", "getProvider", "provider", "i", "getCategory", "category", "j", ScpmApiContract.Method.GET_STATUS, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, "k", "seatNumber", "l", "reservedItem", "Companion", "$serializer", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC7702g
public final /* data */ class Reservation implements StructuredData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("RawData")
    private final String rawData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("Name")
    private final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("From")
    private final String from;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("To")
    private final String to;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @InterfaceC0241b("Start")
    private final String start;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @InterfaceC0241b("End")
    private final String end;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @InterfaceC0241b("Code")
    private final String code;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @InterfaceC0241b("Provider")
    private final String provider;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @InterfaceC0241b("Category")
    private final String category;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @InterfaceC0241b("Status")
    private final String status;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @InterfaceC0241b("SeatNumber")
    private final String seatNumber;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @InterfaceC0241b("ReservedItem")
    private final String reservedItem;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/Reservation$Companion;", "", "<init>", "()V", "Lny/a;", "Lcom/samsung/android/app/smartcapture/solution/model/Reservation;", "serializer", "()Lny/a;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        public final InterfaceC7696a serializer() {
            return Reservation$$serializer.f16724a;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Reservation(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        if ((i11 & 1) == 0) {
            this.rawData = null;
        } else {
            this.rawData = str;
        }
        if ((i11 & 2) == 0) {
            this.name = null;
        } else {
            this.name = str2;
        }
        if ((i11 & 4) == 0) {
            this.from = null;
        } else {
            this.from = str3;
        }
        if ((i11 & 8) == 0) {
            this.to = null;
        } else {
            this.to = str4;
        }
        if ((i11 & 16) == 0) {
            this.start = null;
        } else {
            this.start = str5;
        }
        if ((i11 & 32) == 0) {
            this.end = null;
        } else {
            this.end = str6;
        }
        if ((i11 & 64) == 0) {
            this.code = null;
        } else {
            this.code = str7;
        }
        if ((i11 & 128) == 0) {
            this.provider = null;
        } else {
            this.provider = str8;
        }
        if ((i11 & 256) == 0) {
            this.category = null;
        } else {
            this.category = str9;
        }
        if ((i11 & 512) == 0) {
            this.status = null;
        } else {
            this.status = str10;
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0) {
            this.seatNumber = null;
        } else {
            this.seatNumber = str11;
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) == 0) {
            this.reservedItem = null;
        } else {
            this.reservedItem = str12;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m7892i(Reservation reservation, InterfaceC8732b interfaceC8732b, InterfaceC8354g interfaceC8354g) {
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.rawData != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 0, C9325p1.f38324a, reservation.rawData);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.name != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 1, C9325p1.f38324a, reservation.name);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.from != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 2, C9325p1.f38324a, reservation.from);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.to != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 3, C9325p1.f38324a, reservation.to);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.start != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 4, C9325p1.f38324a, reservation.start);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.end != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 5, C9325p1.f38324a, reservation.end);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.code != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 6, C9325p1.f38324a, reservation.code);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.provider != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 7, C9325p1.f38324a, reservation.provider);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.category != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 8, C9325p1.f38324a, reservation.category);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.status != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 9, C9325p1.f38324a, reservation.status);
        }
        if (interfaceC8732b.mo17903v(interfaceC8354g) || reservation.seatNumber != null) {
            interfaceC8732b.mo17900s(interfaceC8354g, 10, C9325p1.f38324a, reservation.seatNumber);
        }
        if (!interfaceC8732b.mo17903v(interfaceC8354g) && reservation.reservedItem == null) {
            return;
        }
        interfaceC8732b.mo17900s(interfaceC8354g, 11, C9325p1.f38324a, reservation.reservedItem);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getReservedItem() {
        return this.reservedItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Reservation)) {
            return false;
        }
        Reservation reservation = (Reservation) obj;
        return AbstractC6405j.m14274b(this.rawData, reservation.rawData) && AbstractC6405j.m14274b(this.name, reservation.name) && AbstractC6405j.m14274b(this.from, reservation.from) && AbstractC6405j.m14274b(this.to, reservation.to) && AbstractC6405j.m14274b(this.start, reservation.start) && AbstractC6405j.m14274b(this.end, reservation.end) && AbstractC6405j.m14274b(this.code, reservation.code) && AbstractC6405j.m14274b(this.provider, reservation.provider) && AbstractC6405j.m14274b(this.category, reservation.category) && AbstractC6405j.m14274b(this.status, reservation.status) && AbstractC6405j.m14274b(this.seatNumber, reservation.seatNumber) && AbstractC6405j.m14274b(this.reservedItem, reservation.reservedItem);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSeatNumber() {
        return this.seatNumber;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    public final int hashCode() {
        String str = this.rawData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.from;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.to;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.start;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.end;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.code;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.provider;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.category;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.status;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.seatNumber;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.reservedItem;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        String str = this.rawData;
        String str2 = this.name;
        String str3 = this.from;
        String str4 = this.to;
        String str5 = this.start;
        String str6 = this.end;
        String str7 = this.code;
        String str8 = this.provider;
        String str9 = this.category;
        String str10 = this.status;
        String str11 = this.seatNumber;
        String str12 = this.reservedItem;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("Reservation(rawData=", str, ", name=", str2, ", from=");
        AbstractC0073a.m146B(sbM17555p, str3, ", to=", str4, ", start=");
        AbstractC0073a.m146B(sbM17555p, str5, ", end=", str6, ", code=");
        AbstractC0073a.m146B(sbM17555p, str7, ", provider=", str8, ", category=");
        AbstractC0073a.m146B(sbM17555p, str9, ", status=", str10, ", seatNumber=");
        return AbstractC0073a.m168t(sbM17555p, str11, ", reservedItem=", str12, ")");
    }

    public Reservation(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.rawData = str;
        this.name = str2;
        this.from = str3;
        this.to = str4;
        this.start = str5;
        this.end = str6;
        this.code = str7;
        this.provider = str8;
        this.category = str9;
        this.status = str10;
        this.seatNumber = str11;
        this.reservedItem = str12;
    }

    public Reservation() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
