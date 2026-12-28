package p367p5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p318n7.C7495a;

/* JADX INFO: renamed from: p5.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8162t0 implements Parcelable {
    public static final Parcelable.Creator<C8162t0> CREATOR = new C7495a(19);

    /* JADX INFO: renamed from: H */
    public boolean f34517H;

    /* JADX INFO: renamed from: L */
    public boolean f34518L;

    /* JADX INFO: renamed from: M */
    public boolean f34519M;

    /* JADX INFO: renamed from: a */
    public int f34520a;

    /* JADX INFO: renamed from: b */
    public int f34521b;

    /* JADX INFO: renamed from: c */
    public int f34522c;

    /* JADX INFO: renamed from: d */
    public int[] f34523d;

    /* JADX INFO: renamed from: e */
    public int f34524e;

    /* JADX INFO: renamed from: f */
    public int[] f34525f;

    /* JADX INFO: renamed from: s */
    public ArrayList f34526s;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f34520a);
        parcel.writeInt(this.f34521b);
        parcel.writeInt(this.f34522c);
        if (this.f34522c > 0) {
            parcel.writeIntArray(this.f34523d);
        }
        parcel.writeInt(this.f34524e);
        if (this.f34524e > 0) {
            parcel.writeIntArray(this.f34525f);
        }
        parcel.writeInt(this.f34517H ? 1 : 0);
        parcel.writeInt(this.f34518L ? 1 : 0);
        parcel.writeInt(this.f34519M ? 1 : 0);
        parcel.writeList(this.f34526s);
    }
}
