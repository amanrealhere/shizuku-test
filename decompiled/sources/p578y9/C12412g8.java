package p578y9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.g8 */
/* JADX INFO: loaded from: classes.dex */
public final class C12412g8 extends AbstractC5365a {
    public static final Parcelable.Creator<C12412g8> CREATOR = new C12317b3(1);

    /* JADX INFO: renamed from: H */
    public final int f46697H;

    /* JADX INFO: renamed from: L */
    public final boolean f46698L;

    /* JADX INFO: renamed from: M */
    public final int f46699M;

    /* JADX INFO: renamed from: Q */
    public final int f46700Q;

    /* JADX INFO: renamed from: a */
    public final C12722xd[] f46701a;

    /* JADX INFO: renamed from: b */
    public final C12298a2 f46702b;

    /* JADX INFO: renamed from: c */
    public final C12298a2 f46703c;

    /* JADX INFO: renamed from: d */
    public final C12298a2 f46704d;

    /* JADX INFO: renamed from: e */
    public final String f46705e;

    /* JADX INFO: renamed from: f */
    public final float f46706f;

    /* JADX INFO: renamed from: s */
    public final String f46707s;

    public C12412g8(C12722xd[] c12722xdArr, C12298a2 c12298a2, C12298a2 c12298a3, C12298a2 c12298a4, String str, float f11, String str2, int i11, boolean z9, int i12, int i13) {
        this.f46701a = c12722xdArr;
        this.f46702b = c12298a2;
        this.f46703c = c12298a3;
        this.f46704d = c12298a4;
        this.f46705e = str;
        this.f46706f = f11;
        this.f46707s = str2;
        this.f46697H = i11;
        this.f46698L = z9;
        this.f46699M = i12;
        this.f46700Q = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20480d(parcel, 2, this.f46701a, i11);
        AbstractC11178m1.m20477a(parcel, 3, this.f46702b, i11);
        AbstractC11178m1.m20477a(parcel, 4, this.f46703c, i11);
        AbstractC11178m1.m20477a(parcel, 5, this.f46704d, i11);
        AbstractC11178m1.m20478b(parcel, this.f46705e, 6);
        AbstractC11178m1.m20484h(parcel, 7, 4);
        parcel.writeFloat(this.f46706f);
        AbstractC11178m1.m20478b(parcel, this.f46707s, 8);
        AbstractC11178m1.m20484h(parcel, 9, 4);
        parcel.writeInt(this.f46697H);
        AbstractC11178m1.m20484h(parcel, 10, 4);
        parcel.writeInt(this.f46698L ? 1 : 0);
        AbstractC11178m1.m20484h(parcel, 11, 4);
        parcel.writeInt(this.f46699M);
        AbstractC11178m1.m20484h(parcel, 12, 4);
        parcel.writeInt(this.f46700Q);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
