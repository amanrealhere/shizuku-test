package p578y9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.xd */
/* JADX INFO: loaded from: classes.dex */
public final class C12722xd extends AbstractC5365a {
    public static final Parcelable.Creator<C12722xd> CREATOR = new C12317b3(4);

    /* JADX INFO: renamed from: a */
    public final C12414ga[] f47149a;

    /* JADX INFO: renamed from: b */
    public final C12298a2 f47150b;

    /* JADX INFO: renamed from: c */
    public final C12298a2 f47151c;

    /* JADX INFO: renamed from: d */
    public final String f47152d;

    /* JADX INFO: renamed from: e */
    public final float f47153e;

    /* JADX INFO: renamed from: f */
    public final String f47154f;

    /* JADX INFO: renamed from: s */
    public final boolean f47155s;

    public C12722xd(C12414ga[] c12414gaArr, C12298a2 c12298a2, C12298a2 c12298a3, String str, float f11, String str2, boolean z9) {
        this.f47149a = c12414gaArr;
        this.f47150b = c12298a2;
        this.f47151c = c12298a3;
        this.f47152d = str;
        this.f47153e = f11;
        this.f47154f = str2;
        this.f47155s = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20480d(parcel, 2, this.f47149a, i11);
        AbstractC11178m1.m20477a(parcel, 3, this.f47150b, i11);
        AbstractC11178m1.m20477a(parcel, 4, this.f47151c, i11);
        AbstractC11178m1.m20478b(parcel, this.f47152d, 5);
        AbstractC11178m1.m20484h(parcel, 6, 4);
        parcel.writeFloat(this.f47153e);
        AbstractC11178m1.m20478b(parcel, this.f47154f, 7);
        AbstractC11178m1.m20484h(parcel, 8, 4);
        parcel.writeInt(this.f47155s ? 1 : 0);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
