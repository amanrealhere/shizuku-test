package p578y9;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.xg */
/* JADX INFO: loaded from: classes.dex */
public final class C12725xg extends AbstractC5365a {
    public static final Parcelable.Creator<C12725xg> CREATOR = new C12317b3(10);

    /* JADX INFO: renamed from: a */
    public final String f47156a;

    /* JADX INFO: renamed from: b */
    public final Rect f47157b;

    /* JADX INFO: renamed from: c */
    public final List f47158c;

    /* JADX INFO: renamed from: d */
    public final float f47159d;

    /* JADX INFO: renamed from: e */
    public final float f47160e;

    public C12725xg(String str, Rect rect, ArrayList arrayList, float f11, float f12) {
        this.f47156a = str;
        this.f47157b = rect;
        this.f47158c = arrayList;
        this.f47159d = f11;
        this.f47160e = f12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f47156a, 1);
        AbstractC11178m1.m20477a(parcel, 2, this.f47157b, i11);
        AbstractC11178m1.m20481e(parcel, this.f47158c, 3);
        AbstractC11178m1.m20484h(parcel, 4, 4);
        parcel.writeFloat(this.f47159d);
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeFloat(this.f47160e);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
