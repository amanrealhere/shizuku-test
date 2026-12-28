package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.ih */
/* JADX INFO: loaded from: classes.dex */
public final class C11118ih extends AbstractC5365a {
    public static final Parcelable.Creator<C11118ih> CREATOR = new C10949a(22);

    /* JADX INFO: renamed from: a */
    public final String f43933a;

    /* JADX INFO: renamed from: b */
    public final String f43934b;

    /* JADX INFO: renamed from: c */
    public final String f43935c;

    /* JADX INFO: renamed from: d */
    public final String f43936d;

    /* JADX INFO: renamed from: e */
    public final String f43937e;

    /* JADX INFO: renamed from: f */
    public final String f43938f;

    /* JADX INFO: renamed from: s */
    public final String f43939s;

    public C11118ih(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f43933a = str;
        this.f43934b = str2;
        this.f43935c = str3;
        this.f43936d = str4;
        this.f43937e = str5;
        this.f43938f = str6;
        this.f43939s = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f43933a, 1);
        AbstractC11178m1.m20478b(parcel, this.f43934b, 2);
        AbstractC11178m1.m20478b(parcel, this.f43935c, 3);
        AbstractC11178m1.m20478b(parcel, this.f43936d, 4);
        AbstractC11178m1.m20478b(parcel, this.f43937e, 5);
        AbstractC11178m1.m20478b(parcel, this.f43938f, 6);
        AbstractC11178m1.m20478b(parcel, this.f43939s, 7);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
