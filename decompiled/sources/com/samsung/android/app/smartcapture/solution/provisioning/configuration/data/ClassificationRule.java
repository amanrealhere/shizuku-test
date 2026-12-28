package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\b\u0010\u0015R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001c\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010&\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0013\u0010%R\u001c\u0010+\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u000b\u0010*R\u001c\u00101\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001c\u00107\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001c\u0010=\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006>"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ClassificationRule;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "b", "j", "version", "c", "d", "language", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/BoardingPassRule;", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/BoardingPassRule;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/BoardingPassRule;", "boardingPass", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/CouponRule;", "e", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/CouponRule;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/CouponRule;", "coupon", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/MembershipRule;", "f", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/MembershipRule;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/MembershipRule;", "membership", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ShoppingRule;", "s", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ShoppingRule;", "h", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ShoppingRule;", "shopping", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/LocationRule;", "H", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/LocationRule;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/LocationRule;", "location", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EventRule;", "L", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EventRule;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EventRule;", "event", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ReservationRule;", "M", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ReservationRule;", "g", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/ReservationRule;", "reservation", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/TransportRule;", "Q", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/TransportRule;", "i", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/TransportRule;", "transport", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityResource;", "X", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityResource;", "getEntityResource", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityResource;", "entityResource", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ClassificationRule implements Parcelable {
    public static final Parcelable.Creator<ClassificationRule> CREATOR = new Creator();

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @InterfaceC0241b("location")
    private final LocationRule location;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @InterfaceC0241b("event")
    private final EventRule event;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @InterfaceC0241b("reservation")
    private final ReservationRule reservation;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @InterfaceC0241b("transport")
    private final TransportRule transport;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @InterfaceC0241b("entityResource")
    private final EntityResource entityResource;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("id")
    private final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("version")
    private final String version;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("language")
    private final String language;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("boardingPass")
    private final BoardingPassRule boardingPass;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @InterfaceC0241b("coupon")
    private final CouponRule coupon;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @InterfaceC0241b("membership")
    private final MembershipRule membership;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @InterfaceC0241b("shopping")
    private final ShoppingRule shopping;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<ClassificationRule> {
        @Override // android.os.Parcelable.Creator
        public final ClassificationRule createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new ClassificationRule(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : BoardingPassRule.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : CouponRule.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : MembershipRule.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ShoppingRule.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : LocationRule.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : EventRule.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ReservationRule.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : TransportRule.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? EntityResource.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final ClassificationRule[] newArray(int i11) {
            return new ClassificationRule[i11];
        }
    }

    public ClassificationRule(String id2, String version, String language, BoardingPassRule boardingPassRule, CouponRule couponRule, MembershipRule membershipRule, ShoppingRule shoppingRule, LocationRule locationRule, EventRule eventRule, ReservationRule reservationRule, TransportRule transportRule, EntityResource entityResource) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(version, "version");
        AbstractC6405j.m14278f(language, "language");
        this.id = id2;
        this.version = version;
        this.language = language;
        this.boardingPass = boardingPassRule;
        this.coupon = couponRule;
        this.membership = membershipRule;
        this.shopping = shoppingRule;
        this.location = locationRule;
        this.event = eventRule;
        this.reservation = reservationRule;
        this.transport = transportRule;
        this.entityResource = entityResource;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final BoardingPassRule getBoardingPass() {
        return this.boardingPass;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CouponRule getCoupon() {
        return this.coupon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EventRule getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final LocationRule getLocation() {
        return this.location;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassificationRule)) {
            return false;
        }
        ClassificationRule classificationRule = (ClassificationRule) obj;
        return AbstractC6405j.m14274b(this.id, classificationRule.id) && AbstractC6405j.m14274b(this.version, classificationRule.version) && AbstractC6405j.m14274b(this.language, classificationRule.language) && AbstractC6405j.m14274b(this.boardingPass, classificationRule.boardingPass) && AbstractC6405j.m14274b(this.coupon, classificationRule.coupon) && AbstractC6405j.m14274b(this.membership, classificationRule.membership) && AbstractC6405j.m14274b(this.shopping, classificationRule.shopping) && AbstractC6405j.m14274b(this.location, classificationRule.location) && AbstractC6405j.m14274b(this.event, classificationRule.event) && AbstractC6405j.m14274b(this.reservation, classificationRule.reservation) && AbstractC6405j.m14274b(this.transport, classificationRule.transport) && AbstractC6405j.m14274b(this.entityResource, classificationRule.entityResource);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final MembershipRule getMembership() {
        return this.membership;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ReservationRule getReservation() {
        return this.reservation;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ShoppingRule getShopping() {
        return this.shopping;
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.id.hashCode() * 31, 31, this.version), 31, this.language);
        BoardingPassRule boardingPassRule = this.boardingPass;
        int iHashCode = (iM14159c + (boardingPassRule == null ? 0 : boardingPassRule.hashCode())) * 31;
        CouponRule couponRule = this.coupon;
        int iHashCode2 = (iHashCode + (couponRule == null ? 0 : couponRule.hashCode())) * 31;
        MembershipRule membershipRule = this.membership;
        int iHashCode3 = (iHashCode2 + (membershipRule == null ? 0 : membershipRule.hashCode())) * 31;
        ShoppingRule shoppingRule = this.shopping;
        int iHashCode4 = (iHashCode3 + (shoppingRule == null ? 0 : shoppingRule.hashCode())) * 31;
        LocationRule locationRule = this.location;
        int iHashCode5 = (iHashCode4 + (locationRule == null ? 0 : locationRule.hashCode())) * 31;
        EventRule eventRule = this.event;
        int iHashCode6 = (iHashCode5 + (eventRule == null ? 0 : eventRule.hashCode())) * 31;
        ReservationRule reservationRule = this.reservation;
        int iHashCode7 = (iHashCode6 + (reservationRule == null ? 0 : reservationRule.hashCode())) * 31;
        TransportRule transportRule = this.transport;
        int iHashCode8 = (iHashCode7 + (transportRule == null ? 0 : transportRule.hashCode())) * 31;
        EntityResource entityResource = this.entityResource;
        return iHashCode8 + (entityResource != null ? entityResource.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final TransportRule getTransport() {
        return this.transport;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.version;
        String str3 = this.language;
        BoardingPassRule boardingPassRule = this.boardingPass;
        CouponRule couponRule = this.coupon;
        MembershipRule membershipRule = this.membership;
        ShoppingRule shoppingRule = this.shopping;
        LocationRule locationRule = this.location;
        EventRule eventRule = this.event;
        ReservationRule reservationRule = this.reservation;
        TransportRule transportRule = this.transport;
        EntityResource entityResource = this.entityResource;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("ClassificationRule(id=", str, ", version=", str2, ", language=");
        sbM17555p.append(str3);
        sbM17555p.append(", boardingPass=");
        sbM17555p.append(boardingPassRule);
        sbM17555p.append(", coupon=");
        sbM17555p.append(couponRule);
        sbM17555p.append(", membership=");
        sbM17555p.append(membershipRule);
        sbM17555p.append(", shopping=");
        sbM17555p.append(shoppingRule);
        sbM17555p.append(", location=");
        sbM17555p.append(locationRule);
        sbM17555p.append(", event=");
        sbM17555p.append(eventRule);
        sbM17555p.append(", reservation=");
        sbM17555p.append(reservationRule);
        sbM17555p.append(", transport=");
        sbM17555p.append(transportRule);
        sbM17555p.append(", entityResource=");
        sbM17555p.append(entityResource);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.version);
        dest.writeString(this.language);
        BoardingPassRule boardingPassRule = this.boardingPass;
        if (boardingPassRule == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            boardingPassRule.writeToParcel(dest, i11);
        }
        CouponRule couponRule = this.coupon;
        if (couponRule == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            couponRule.writeToParcel(dest, i11);
        }
        MembershipRule membershipRule = this.membership;
        if (membershipRule == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            membershipRule.writeToParcel(dest, i11);
        }
        ShoppingRule shoppingRule = this.shopping;
        if (shoppingRule == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            shoppingRule.writeToParcel(dest, i11);
        }
        LocationRule locationRule = this.location;
        if (locationRule == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            locationRule.writeToParcel(dest, i11);
        }
        EventRule eventRule = this.event;
        if (eventRule == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            eventRule.writeToParcel(dest, i11);
        }
        ReservationRule reservationRule = this.reservation;
        if (reservationRule == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            reservationRule.writeToParcel(dest, i11);
        }
        TransportRule transportRule = this.transport;
        if (transportRule == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            transportRule.writeToParcel(dest, i11);
        }
        EntityResource entityResource = this.entityResource;
        if (entityResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            entityResource.writeToParcel(dest, i11);
        }
    }
}
