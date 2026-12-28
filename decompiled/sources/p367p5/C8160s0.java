package p367p5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p318n7.C7495a;

/* JADX INFO: renamed from: p5.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8160s0 implements Parcelable {
    public static final Parcelable.Creator<C8160s0> CREATOR = new C7495a(18);

    /* JADX INFO: renamed from: a */
    public int f34512a;

    /* JADX INFO: renamed from: b */
    public int f34513b;

    /* JADX INFO: renamed from: c */
    public int[] f34514c;

    /* JADX INFO: renamed from: d */
    public boolean f34515d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f34512a + ", mGapDir=" + this.f34513b + ", mHasUnwantedGapAfter=" + this.f34515d + ", mGapPerSpan=" + Arrays.toString(this.f34514c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f34512a);
        parcel.writeInt(this.f34513b);
        parcel.writeInt(this.f34515d ? 1 : 0);
        int[] iArr = this.f34514c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f34514c);
        }
    }
}
