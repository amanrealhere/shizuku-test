package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.gh */
/* JADX INFO: loaded from: classes.dex */
public final class C11081gh extends AbstractC5365a {
    public static final Parcelable.Creator<C11081gh> CREATOR = new C10949a(20);

    /* JADX INFO: renamed from: a */
    public final int f43877a;

    /* JADX INFO: renamed from: b */
    public final String f43878b;

    /* JADX INFO: renamed from: c */
    public final String f43879c;

    /* JADX INFO: renamed from: d */
    public final String f43880d;

    public C11081gh(int i11, String str, String str2, String str3) {
        this.f43877a = i11;
        this.f43878b = str;
        this.f43879c = str2;
        this.f43880d = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f43877a);
        AbstractC11178m1.m20478b(parcel, this.f43878b, 2);
        AbstractC11178m1.m20478b(parcel, this.f43879c, 3);
        AbstractC11178m1.m20478b(parcel, this.f43880d, 4);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
