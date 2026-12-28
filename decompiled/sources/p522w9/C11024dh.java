package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.dh */
/* JADX INFO: loaded from: classes.dex */
public final class C11024dh extends AbstractC5365a {
    public static final Parcelable.Creator<C11024dh> CREATOR = new C10949a(17);

    /* JADX INFO: renamed from: a */
    public final String f43788a;

    /* JADX INFO: renamed from: b */
    public final String f43789b;

    /* JADX INFO: renamed from: c */
    public final String f43790c;

    /* JADX INFO: renamed from: d */
    public final String f43791d;

    /* JADX INFO: renamed from: e */
    public final String f43792e;

    /* JADX INFO: renamed from: f */
    public final C11005ch f43793f;

    /* JADX INFO: renamed from: s */
    public final C11005ch f43794s;

    public C11024dh(String str, String str2, String str3, String str4, String str5, C11005ch c11005ch, C11005ch c11005ch2) {
        this.f43788a = str;
        this.f43789b = str2;
        this.f43790c = str3;
        this.f43791d = str4;
        this.f43792e = str5;
        this.f43793f = c11005ch;
        this.f43794s = c11005ch2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f43788a, 1);
        AbstractC11178m1.m20478b(parcel, this.f43789b, 2);
        AbstractC11178m1.m20478b(parcel, this.f43790c, 3);
        AbstractC11178m1.m20478b(parcel, this.f43791d, 4);
        AbstractC11178m1.m20478b(parcel, this.f43792e, 5);
        AbstractC11178m1.m20477a(parcel, 6, this.f43793f, i11);
        AbstractC11178m1.m20477a(parcel, 7, this.f43794s, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
