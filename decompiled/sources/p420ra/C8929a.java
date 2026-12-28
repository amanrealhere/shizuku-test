package p420ra;

import android.os.Parcel;
import android.os.Parcelable;
import p167g4.AbstractC5050c;
import p167g4.C5049b;

/* JADX INFO: renamed from: ra.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8929a extends AbstractC5050c {
    public static final Parcelable.Creator<C8929a> CREATOR = new C5049b(9);

    /* JADX INFO: renamed from: c */
    public boolean f37133c;

    public C8929a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f37133c = parcel.readInt() == 1;
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f37133c ? 1 : 0);
    }
}
