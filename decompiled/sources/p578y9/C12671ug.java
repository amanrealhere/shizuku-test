package p578y9;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.ug */
/* JADX INFO: loaded from: classes.dex */
public final class C12671ug extends AbstractC5365a {
    public static final Parcelable.Creator<C12671ug> CREATOR = new C12317b3(7);

    /* JADX INFO: renamed from: a */
    public final String f47088a;

    /* JADX INFO: renamed from: b */
    public final Rect f47089b;

    /* JADX INFO: renamed from: c */
    public final List f47090c;

    /* JADX INFO: renamed from: d */
    public final String f47091d;

    /* JADX INFO: renamed from: e */
    public final List f47092e;

    /* JADX INFO: renamed from: f */
    public final float f47093f;

    /* JADX INFO: renamed from: s */
    public final float f47094s;

    public C12671ug(float f11, float f12, Rect rect, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.f47088a = str;
        this.f47089b = rect;
        this.f47090c = arrayList;
        this.f47091d = str2;
        this.f47092e = arrayList2;
        this.f47093f = f11;
        this.f47094s = f12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f47088a, 1);
        AbstractC11178m1.m20477a(parcel, 2, this.f47089b, i11);
        AbstractC11178m1.m20481e(parcel, this.f47090c, 3);
        AbstractC11178m1.m20478b(parcel, this.f47091d, 4);
        AbstractC11178m1.m20481e(parcel, this.f47092e, 5);
        AbstractC11178m1.m20484h(parcel, 6, 4);
        parcel.writeFloat(this.f47093f);
        AbstractC11178m1.m20484h(parcel, 7, 4);
        parcel.writeFloat(this.f47094s);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
