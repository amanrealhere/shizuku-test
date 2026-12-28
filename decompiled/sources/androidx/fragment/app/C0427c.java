package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p010a9.C0181f;

/* JADX INFO: renamed from: androidx.fragment.app.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0427c implements Parcelable {
    public static final Parcelable.Creator<C0427c> CREATOR = new C0181f(8);

    /* JADX INFO: renamed from: a */
    public final ArrayList f1819a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f1820b;

    public C0427c(Parcel parcel) {
        this.f1819a = parcel.createStringArrayList();
        this.f1820b = parcel.createTypedArrayList(C0423b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStringList(this.f1819a);
        parcel.writeTypedList(this.f1820b);
    }
}
