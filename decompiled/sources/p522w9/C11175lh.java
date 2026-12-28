package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.lh */
/* JADX INFO: loaded from: classes.dex */
public final class C11175lh extends AbstractC5365a {
    public static final Parcelable.Creator<C11175lh> CREATOR = new C10949a(25);

    /* JADX INFO: renamed from: a */
    public final String f44002a;

    /* JADX INFO: renamed from: b */
    public final String f44003b;

    public C11175lh(String str, String str2) {
        this.f44002a = str;
        this.f44003b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f44002a, 1);
        AbstractC11178m1.m20478b(parcel, this.f44003b, 2);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
