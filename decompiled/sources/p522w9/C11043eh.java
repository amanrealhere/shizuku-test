package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.eh */
/* JADX INFO: loaded from: classes.dex */
public final class C11043eh extends AbstractC5365a {
    public static final Parcelable.Creator<C11043eh> CREATOR = new C10949a(18);

    /* JADX INFO: renamed from: a */
    public final C11118ih f43813a;

    /* JADX INFO: renamed from: b */
    public final String f43814b;

    /* JADX INFO: renamed from: c */
    public final String f43815c;

    /* JADX INFO: renamed from: d */
    public final C11137jh[] f43816d;

    /* JADX INFO: renamed from: e */
    public final C11081gh[] f43817e;

    /* JADX INFO: renamed from: f */
    public final String[] f43818f;

    /* JADX INFO: renamed from: s */
    public final C10986bh[] f43819s;

    public C11043eh(C11118ih c11118ih, String str, String str2, C11137jh[] c11137jhArr, C11081gh[] c11081ghArr, String[] strArr, C10986bh[] c10986bhArr) {
        this.f43813a = c11118ih;
        this.f43814b = str;
        this.f43815c = str2;
        this.f43816d = c11137jhArr;
        this.f43817e = c11081ghArr;
        this.f43818f = strArr;
        this.f43819s = c10986bhArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20477a(parcel, 1, this.f43813a, i11);
        AbstractC11178m1.m20478b(parcel, this.f43814b, 2);
        AbstractC11178m1.m20478b(parcel, this.f43815c, 3);
        AbstractC11178m1.m20480d(parcel, 4, this.f43816d, i11);
        AbstractC11178m1.m20480d(parcel, 5, this.f43817e, i11);
        AbstractC11178m1.m20479c(parcel, 6, this.f43818f);
        AbstractC11178m1.m20480d(parcel, 7, this.f43819s, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
