package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.f5 */
/* JADX INFO: loaded from: classes.dex */
public final class C11050f5 extends AbstractC5365a {
    public static final Parcelable.Creator<C11050f5> CREATOR = new C10949a(12);

    /* JADX INFO: renamed from: a */
    public String f43825a;

    /* JADX INFO: renamed from: b */
    public String f43826b;

    /* JADX INFO: renamed from: c */
    public String f43827c;

    /* JADX INFO: renamed from: d */
    public String f43828d;

    /* JADX INFO: renamed from: e */
    public String f43829e;

    /* JADX INFO: renamed from: f */
    public C11030e4 f43830f;

    /* JADX INFO: renamed from: s */
    public C11030e4 f43831s;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f43825a, 2);
        AbstractC11178m1.m20478b(parcel, this.f43826b, 3);
        AbstractC11178m1.m20478b(parcel, this.f43827c, 4);
        AbstractC11178m1.m20478b(parcel, this.f43828d, 5);
        AbstractC11178m1.m20478b(parcel, this.f43829e, 6);
        AbstractC11178m1.m20477a(parcel, 7, this.f43830f, i11);
        AbstractC11178m1.m20477a(parcel, 8, this.f43831s, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
