package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.jh */
/* JADX INFO: loaded from: classes.dex */
public final class C11137jh extends AbstractC5365a {
    public static final Parcelable.Creator<C11137jh> CREATOR = new C10949a(23);

    /* JADX INFO: renamed from: a */
    public final int f43964a;

    /* JADX INFO: renamed from: b */
    public final String f43965b;

    public C11137jh(int i11, String str) {
        this.f43964a = i11;
        this.f43965b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f43964a);
        AbstractC11178m1.m20478b(parcel, this.f43965b, 2);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
