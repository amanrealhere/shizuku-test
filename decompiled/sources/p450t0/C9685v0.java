package p450t0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: t0.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9685v0 implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40005a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f40005a) {
            case 0:
                return new C9688w0(parcel.readFloat());
            case 1:
                return new C9691x0(parcel.readInt());
            default:
                return new C9694y0(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f40005a) {
            case 0:
                return new C9688w0[i11];
            case 1:
                return new C9691x0[i11];
            default:
                return new C9694y0[i11];
        }
    }
}
