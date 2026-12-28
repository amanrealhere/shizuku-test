package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001a\u0010\u001c\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001a\u0010\u001f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\"\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001a\u0010%\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001a\u0010(\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006¨\u0006)"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SemanticClassSampling;", "Landroid/os/Parcelable;", "", "a", "I", "getBoardingpass", "()I", "boardingpass", "b", "getCoupon", "coupon", "c", TextConst.METHOD_GET_EVENT, "event", "d", "getFood", "food", "e", "getGame", "game", "f", "getMedia", "media", "s", "getMembership", "membership", "H", "getOthers", "others", "L", "getPlace", "place", "M", "getShopping", "shopping", "Q", "getSocial", "social", "X", "getTransport", "transport", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SemanticClassSampling implements Parcelable {
    public static final Parcelable.Creator<SemanticClassSampling> CREATOR = new Creator();

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @InterfaceC0241b("others")
    private final int others;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @InterfaceC0241b("place")
    private final int place;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @InterfaceC0241b("shopping")
    private final int shopping;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @InterfaceC0241b("social")
    private final int social;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @InterfaceC0241b("transport")
    private final int transport;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("boardingpass")
    private final int boardingpass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("coupon")
    private final int coupon;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("event")
    private final int event;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("food")
    private final int food;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @InterfaceC0241b("game")
    private final int game;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @InterfaceC0241b("media")
    private final int media;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @InterfaceC0241b("membership")
    private final int membership;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<SemanticClassSampling> {
        @Override // android.os.Parcelable.Creator
        public final SemanticClassSampling createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new SemanticClassSampling(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final SemanticClassSampling[] newArray(int i11) {
            return new SemanticClassSampling[i11];
        }
    }

    public SemanticClassSampling(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21, int i22, int i23) {
        this.boardingpass = i11;
        this.coupon = i12;
        this.event = i13;
        this.food = i14;
        this.game = i15;
        this.media = i16;
        this.membership = i17;
        this.others = i18;
        this.place = i19;
        this.shopping = i21;
        this.social = i22;
        this.transport = i23;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SemanticClassSampling)) {
            return false;
        }
        SemanticClassSampling semanticClassSampling = (SemanticClassSampling) obj;
        return this.boardingpass == semanticClassSampling.boardingpass && this.coupon == semanticClassSampling.coupon && this.event == semanticClassSampling.event && this.food == semanticClassSampling.food && this.game == semanticClassSampling.game && this.media == semanticClassSampling.media && this.membership == semanticClassSampling.membership && this.others == semanticClassSampling.others && this.place == semanticClassSampling.place && this.shopping == semanticClassSampling.shopping && this.social == semanticClassSampling.social && this.transport == semanticClassSampling.transport;
    }

    public final int hashCode() {
        return Integer.hashCode(this.transport) + AbstractC2834b.m8485b(this.social, AbstractC2834b.m8485b(this.shopping, AbstractC2834b.m8485b(this.place, AbstractC2834b.m8485b(this.others, AbstractC2834b.m8485b(this.membership, AbstractC2834b.m8485b(this.media, AbstractC2834b.m8485b(this.game, AbstractC2834b.m8485b(this.food, AbstractC2834b.m8485b(this.event, AbstractC2834b.m8485b(this.coupon, Integer.hashCode(this.boardingpass) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        int i11 = this.boardingpass;
        int i12 = this.coupon;
        int i13 = this.event;
        int i14 = this.food;
        int i15 = this.game;
        int i16 = this.media;
        int i17 = this.membership;
        int i18 = this.others;
        int i19 = this.place;
        int i21 = this.shopping;
        int i22 = this.social;
        int i23 = this.transport;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("SemanticClassSampling(boardingpass=", ", coupon=", ", event=", i11, i12);
        AbstractC6317a.m14178v(sbM8502s, i13, ", food=", i14, ", game=");
        AbstractC6317a.m14178v(sbM8502s, i15, ", media=", i16, ", membership=");
        AbstractC6317a.m14178v(sbM8502s, i17, ", others=", i18, ", place=");
        AbstractC6317a.m14178v(sbM8502s, i19, ", shopping=", i21, ", social=");
        sbM8502s.append(i22);
        sbM8502s.append(", transport=");
        sbM8502s.append(i23);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeInt(this.boardingpass);
        dest.writeInt(this.coupon);
        dest.writeInt(this.event);
        dest.writeInt(this.food);
        dest.writeInt(this.game);
        dest.writeInt(this.media);
        dest.writeInt(this.membership);
        dest.writeInt(this.others);
        dest.writeInt(this.place);
        dest.writeInt(this.shopping);
        dest.writeInt(this.social);
        dest.writeInt(this.transport);
    }
}
