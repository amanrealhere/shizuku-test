package la;

import android.os.Parcel;
import android.os.Parcelable;
import p167g4.AbstractC5050c;
import p167g4.C5049b;

/* JADX INFO: renamed from: la.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6665c extends AbstractC5050c {
    public static final Parcelable.Creator<C6665c> CREATOR = new C5049b(4);

    /* JADX INFO: renamed from: c */
    public boolean f29062c;

    public C6665c(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            C6665c.class.getClassLoader();
        }
        this.f29062c = parcel.readInt() == 1;
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f29062c ? 1 : 0);
    }
}
