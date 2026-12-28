package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.kh */
/* JADX INFO: loaded from: classes.dex */
public final class C11156kh extends AbstractC5365a {
    public static final Parcelable.Creator<C11156kh> CREATOR = new C10949a(24);

    /* JADX INFO: renamed from: a */
    public final String f43984a;

    /* JADX INFO: renamed from: b */
    public final String f43985b;

    public C11156kh(String str, String str2) {
        this.f43984a = str;
        this.f43985b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f43984a, 1);
        AbstractC11178m1.m20478b(parcel, this.f43985b, 2);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
