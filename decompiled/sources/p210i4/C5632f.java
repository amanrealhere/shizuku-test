package p210i4;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import p168g5.C5069p;

/* JADX INFO: renamed from: i4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C5632f extends AbstractC5628b implements Parcelable, Serializable {
    public static final Parcelable.Creator<C5632f> CREATOR = new C5069p(15);

    /* JADX INFO: renamed from: b */
    public int f25692b;

    public C5632f(int i11) {
        this.f25692b = i11;
    }

    /* JADX INFO: renamed from: d */
    public final void m13151d(int i11) throws Throwable {
        if (i11 != this.f25692b) {
            this.f25692b = i11;
            synchronized (this) {
                try {
                    C5633g c5633g = this.f25690a;
                    if (c5633g == null) {
                        return;
                    }
                    c5633g.m13153b(this, 0);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f25692b);
    }
}
