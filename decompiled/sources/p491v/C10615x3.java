package p491v;

import android.os.Parcel;
import android.os.Parcelable;
import p167g4.AbstractC5050c;
import p167g4.C5049b;

/* JADX INFO: renamed from: v.x3 */
/* JADX INFO: loaded from: classes.dex */
public final class C10615x3 extends AbstractC5050c {
    public static final Parcelable.Creator<C10615x3> CREATOR = new C5049b(10);

    /* JADX INFO: renamed from: c */
    public int f42367c;

    /* JADX INFO: renamed from: d */
    public boolean f42368d;

    public C10615x3(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f42367c = parcel.readInt();
        this.f42368d = parcel.readInt() != 0;
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f42367c);
        parcel.writeInt(this.f42368d ? 1 : 0);
    }
}
