package p190ha;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.Locale;
import p168g5.C5069p;

/* JADX INFO: renamed from: ha.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5367b implements Parcelable {
    public static final Parcelable.Creator<C5367b> CREATOR = new C5069p(14);

    /* JADX INFO: renamed from: H */
    public Integer f24854H;

    /* JADX INFO: renamed from: M */
    public String f24856M;

    /* JADX INFO: renamed from: V1 */
    public CharSequence f24858V1;

    /* JADX INFO: renamed from: Z */
    public Locale f24861Z;

    /* JADX INFO: renamed from: a */
    public int f24862a;

    /* JADX INFO: renamed from: b */
    public Integer f24863b;

    /* JADX INFO: renamed from: c */
    public Integer f24864c;

    /* JADX INFO: renamed from: d */
    public Integer f24865d;

    /* JADX INFO: renamed from: e */
    public Integer f24866e;

    /* JADX INFO: renamed from: f */
    public Integer f24867f;

    /* JADX INFO: renamed from: h2 */
    public CharSequence f24868h2;

    /* JADX INFO: renamed from: i2 */
    public int f24869i2;

    /* JADX INFO: renamed from: j2 */
    public int f24870j2;

    /* JADX INFO: renamed from: k2 */
    public Integer f24871k2;

    /* JADX INFO: renamed from: m2 */
    public Integer f24873m2;

    /* JADX INFO: renamed from: n2 */
    public Integer f24874n2;

    /* JADX INFO: renamed from: o2 */
    public Integer f24875o2;

    /* JADX INFO: renamed from: p2 */
    public Integer f24876p2;

    /* JADX INFO: renamed from: q2 */
    public Integer f24877q2;

    /* JADX INFO: renamed from: r2 */
    public Integer f24878r2;

    /* JADX INFO: renamed from: s */
    public Integer f24879s;

    /* JADX INFO: renamed from: s2 */
    public Integer f24880s2;

    /* JADX INFO: renamed from: t2 */
    public Integer f24881t2;

    /* JADX INFO: renamed from: u2 */
    public Integer f24882u2;

    /* JADX INFO: renamed from: v2 */
    public Boolean f24883v2;

    /* JADX INFO: renamed from: w2 */
    public Integer f24884w2;

    /* JADX INFO: renamed from: L */
    public int f24855L = ScoverState.TYPE_NFC_SMART_COVER;

    /* JADX INFO: renamed from: Q */
    public int f24857Q = -2;

    /* JADX INFO: renamed from: X */
    public int f24859X = -2;

    /* JADX INFO: renamed from: Y */
    public int f24860Y = -2;

    /* JADX INFO: renamed from: l2 */
    public Boolean f24872l2 = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f24862a);
        parcel.writeSerializable(this.f24863b);
        parcel.writeSerializable(this.f24864c);
        parcel.writeSerializable(this.f24865d);
        parcel.writeSerializable(this.f24866e);
        parcel.writeSerializable(this.f24867f);
        parcel.writeSerializable(this.f24879s);
        parcel.writeSerializable(this.f24854H);
        parcel.writeInt(this.f24855L);
        parcel.writeString(this.f24856M);
        parcel.writeInt(this.f24857Q);
        parcel.writeInt(this.f24859X);
        parcel.writeInt(this.f24860Y);
        CharSequence charSequence = this.f24858V1;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = this.f24868h2;
        parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
        parcel.writeInt(this.f24869i2);
        parcel.writeSerializable(this.f24871k2);
        parcel.writeSerializable(this.f24873m2);
        parcel.writeSerializable(this.f24874n2);
        parcel.writeSerializable(this.f24875o2);
        parcel.writeSerializable(this.f24876p2);
        parcel.writeSerializable(this.f24877q2);
        parcel.writeSerializable(this.f24878r2);
        parcel.writeSerializable(this.f24882u2);
        parcel.writeSerializable(this.f24880s2);
        parcel.writeSerializable(this.f24881t2);
        parcel.writeSerializable(this.f24872l2);
        parcel.writeSerializable(this.f24861Z);
        parcel.writeSerializable(this.f24883v2);
        parcel.writeSerializable(this.f24884w2);
    }
}
