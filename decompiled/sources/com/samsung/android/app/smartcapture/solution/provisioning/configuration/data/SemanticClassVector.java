package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import mu.C7339v;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\n\u0010\u0007R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0005\u001a\u0004\b\r\u0010\u0007R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0005\u001a\u0004\b\u0010\u0010\u0007R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0005\u001a\u0004\b\u0013\u0010\u0007R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0005\u001a\u0004\b\u0016\u0010\u0007R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0005\u001a\u0004\b\u0019\u0010\u0007R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0005\u001a\u0004\b\u001c\u0010\u0007R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0005\u001a\u0004\b\u001f\u0010\u0007R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0005\u001a\u0004\b\"\u0010\u0007R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0005\u001a\u0004\b%\u0010\u0007R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0005\u001a\u0004\b(\u0010\u0007¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SemanticClassVector;", "Landroid/os/Parcelable;", "", "", "a", "Ljava/util/List;", "getBoardingpass", "()Ljava/util/List;", "boardingpass", "b", "getCoupon", "coupon", "c", TextConst.METHOD_GET_EVENT, "event", "d", "getFood", "food", "e", "getGame", "game", "f", "getMedia", "media", "s", "getMembership", "membership", "H", "getOthers", "others", "L", "getPlace", "place", "M", "getShopping", "shopping", "Q", "getSocial", "social", "X", "getTransport", "transport", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SemanticClassVector implements Parcelable {
    public static final Parcelable.Creator<SemanticClassVector> CREATOR = new Creator();

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @InterfaceC0241b("others")
    private final List<Float> others;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @InterfaceC0241b("place")
    private final List<Float> place;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @InterfaceC0241b("shopping")
    private final List<Float> shopping;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @InterfaceC0241b("social")
    private final List<Float> social;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @InterfaceC0241b("transport")
    private final List<Float> transport;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("boardingpass")
    private final List<Float> boardingpass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("coupon")
    private final List<Float> coupon;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("event")
    private final List<Float> event;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("food")
    private final List<Float> food;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @InterfaceC0241b("game")
    private final List<Float> game;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @InterfaceC0241b("media")
    private final List<Float> media;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @InterfaceC0241b("membership")
    private final List<Float> membership;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<SemanticClassVector> {
        @Override // android.os.Parcelable.Creator
        public final SemanticClassVector createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(Float.valueOf(parcel.readFloat()));
            }
            int i13 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i13);
            for (int i14 = 0; i14 != i13; i14++) {
                arrayList2.add(Float.valueOf(parcel.readFloat()));
            }
            int i15 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList3.add(Float.valueOf(parcel.readFloat()));
            }
            int i17 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i17);
            for (int i18 = 0; i18 != i17; i18++) {
                arrayList4.add(Float.valueOf(parcel.readFloat()));
            }
            int i19 = parcel.readInt();
            ArrayList arrayList5 = new ArrayList(i19);
            for (int i21 = 0; i21 != i19; i21++) {
                arrayList5.add(Float.valueOf(parcel.readFloat()));
            }
            int i22 = parcel.readInt();
            ArrayList arrayList6 = new ArrayList(i22);
            for (int i23 = 0; i23 != i22; i23++) {
                arrayList6.add(Float.valueOf(parcel.readFloat()));
            }
            int i24 = parcel.readInt();
            ArrayList arrayList7 = new ArrayList(i24);
            for (int i25 = 0; i25 != i24; i25++) {
                arrayList7.add(Float.valueOf(parcel.readFloat()));
            }
            int i26 = parcel.readInt();
            ArrayList arrayList8 = new ArrayList(i26);
            for (int i27 = 0; i27 != i26; i27++) {
                arrayList8.add(Float.valueOf(parcel.readFloat()));
            }
            int i28 = parcel.readInt();
            ArrayList arrayList9 = new ArrayList(i28);
            for (int i29 = 0; i29 != i28; i29++) {
                arrayList9.add(Float.valueOf(parcel.readFloat()));
            }
            int i31 = parcel.readInt();
            ArrayList arrayList10 = new ArrayList(i31);
            for (int i32 = 0; i32 != i31; i32++) {
                arrayList10.add(Float.valueOf(parcel.readFloat()));
            }
            int i33 = parcel.readInt();
            ArrayList arrayList11 = new ArrayList(i33);
            for (int i34 = 0; i34 != i33; i34++) {
                arrayList11.add(Float.valueOf(parcel.readFloat()));
            }
            int i35 = parcel.readInt();
            ArrayList arrayList12 = new ArrayList(i35);
            for (int i36 = 0; i36 != i35; i36++) {
                arrayList12.add(Float.valueOf(parcel.readFloat()));
            }
            return new SemanticClassVector(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8, arrayList9, arrayList10, arrayList11, arrayList12);
        }

        @Override // android.os.Parcelable.Creator
        public final SemanticClassVector[] newArray(int i11) {
            return new SemanticClassVector[i11];
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16913a;

        static {
            int[] iArr = new int[Classification.values().length];
            try {
                iArr[Classification.BOARDING_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Classification.COUPON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Classification.EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Classification.PLACE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Classification.MEMBERSHIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Classification.SHOPPING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Classification.MEDIA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Classification.TRANSPORT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f16913a = iArr;
        }
    }

    public SemanticClassVector(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8, ArrayList arrayList9, ArrayList arrayList10, ArrayList arrayList11, ArrayList arrayList12) {
        this.boardingpass = arrayList;
        this.coupon = arrayList2;
        this.event = arrayList3;
        this.food = arrayList4;
        this.game = arrayList5;
        this.media = arrayList6;
        this.membership = arrayList7;
        this.others = arrayList8;
        this.place = arrayList9;
        this.shopping = arrayList10;
        this.social = arrayList11;
        this.transport = arrayList12;
    }

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap m8006a() {
        Collection collection;
        EnumEntries<Classification> enumEntriesM7871a = Classification.m7871a();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(enumEntriesM7871a, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Classification classification : enumEntriesM7871a) {
            String key = classification.getKey();
            switch (WhenMappings.f16913a[classification.ordinal()]) {
                case 1:
                    collection = this.boardingpass;
                    break;
                case 2:
                    collection = this.coupon;
                    break;
                case 3:
                    collection = this.event;
                    break;
                case 4:
                    collection = this.place;
                    break;
                case 5:
                    collection = this.membership;
                    break;
                case 6:
                    collection = this.shopping;
                    break;
                case 7:
                    collection = this.media;
                    break;
                case 8:
                    collection = this.transport;
                    break;
                default:
                    collection = C7339v.f30921a;
                    break;
            }
            linkedHashMap.put(key, collection);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!((List) entry.getValue()).isEmpty()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMapM15646m = AbstractC7313b0.m15646m(linkedHashMap2);
        linkedHashMapM15646m.put("Others", this.others);
        return linkedHashMapM15646m;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SemanticClassVector)) {
            return false;
        }
        SemanticClassVector semanticClassVector = (SemanticClassVector) obj;
        return AbstractC6405j.m14274b(this.boardingpass, semanticClassVector.boardingpass) && AbstractC6405j.m14274b(this.coupon, semanticClassVector.coupon) && AbstractC6405j.m14274b(this.event, semanticClassVector.event) && AbstractC6405j.m14274b(this.food, semanticClassVector.food) && AbstractC6405j.m14274b(this.game, semanticClassVector.game) && AbstractC6405j.m14274b(this.media, semanticClassVector.media) && AbstractC6405j.m14274b(this.membership, semanticClassVector.membership) && AbstractC6405j.m14274b(this.others, semanticClassVector.others) && AbstractC6405j.m14274b(this.place, semanticClassVector.place) && AbstractC6405j.m14274b(this.shopping, semanticClassVector.shopping) && AbstractC6405j.m14274b(this.social, semanticClassVector.social) && AbstractC6405j.m14274b(this.transport, semanticClassVector.transport);
    }

    public final int hashCode() {
        return this.transport.hashCode() + AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b(this.boardingpass.hashCode() * 31, 31, this.coupon), 31, this.event), 31, this.food), 31, this.game), 31, this.media), 31, this.membership), 31, this.others), 31, this.place), 31, this.shopping), 31, this.social);
    }

    public final String toString() {
        return "SemanticClassVector(boardingpass=" + this.boardingpass + ", coupon=" + this.coupon + ", event=" + this.event + ", food=" + this.food + ", game=" + this.game + ", media=" + this.media + ", membership=" + this.membership + ", others=" + this.others + ", place=" + this.place + ", shopping=" + this.shopping + ", social=" + this.social + ", transport=" + this.transport + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        Iterator itM17558s = AbstractC8471a.m17558s(dest, this.boardingpass);
        while (itM17558s.hasNext()) {
            dest.writeFloat(((Number) itM17558s.next()).floatValue());
        }
        Iterator itM17558s2 = AbstractC8471a.m17558s(dest, this.coupon);
        while (itM17558s2.hasNext()) {
            dest.writeFloat(((Number) itM17558s2.next()).floatValue());
        }
        Iterator itM17558s3 = AbstractC8471a.m17558s(dest, this.event);
        while (itM17558s3.hasNext()) {
            dest.writeFloat(((Number) itM17558s3.next()).floatValue());
        }
        Iterator itM17558s4 = AbstractC8471a.m17558s(dest, this.food);
        while (itM17558s4.hasNext()) {
            dest.writeFloat(((Number) itM17558s4.next()).floatValue());
        }
        Iterator itM17558s5 = AbstractC8471a.m17558s(dest, this.game);
        while (itM17558s5.hasNext()) {
            dest.writeFloat(((Number) itM17558s5.next()).floatValue());
        }
        Iterator itM17558s6 = AbstractC8471a.m17558s(dest, this.media);
        while (itM17558s6.hasNext()) {
            dest.writeFloat(((Number) itM17558s6.next()).floatValue());
        }
        Iterator itM17558s7 = AbstractC8471a.m17558s(dest, this.membership);
        while (itM17558s7.hasNext()) {
            dest.writeFloat(((Number) itM17558s7.next()).floatValue());
        }
        Iterator itM17558s8 = AbstractC8471a.m17558s(dest, this.others);
        while (itM17558s8.hasNext()) {
            dest.writeFloat(((Number) itM17558s8.next()).floatValue());
        }
        Iterator itM17558s9 = AbstractC8471a.m17558s(dest, this.place);
        while (itM17558s9.hasNext()) {
            dest.writeFloat(((Number) itM17558s9.next()).floatValue());
        }
        Iterator itM17558s10 = AbstractC8471a.m17558s(dest, this.shopping);
        while (itM17558s10.hasNext()) {
            dest.writeFloat(((Number) itM17558s10.next()).floatValue());
        }
        Iterator itM17558s11 = AbstractC8471a.m17558s(dest, this.social);
        while (itM17558s11.hasNext()) {
            dest.writeFloat(((Number) itM17558s11.next()).floatValue());
        }
        Iterator itM17558s12 = AbstractC8471a.m17558s(dest, this.transport);
        while (itM17558s12.hasNext()) {
            dest.writeFloat(((Number) itM17558s12.next()).floatValue());
        }
    }
}
