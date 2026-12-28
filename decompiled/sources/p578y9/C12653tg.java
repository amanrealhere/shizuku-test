package p578y9;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.tg */
/* JADX INFO: loaded from: classes.dex */
public final class C12653tg extends AbstractC5365a {
    public static final Parcelable.Creator<C12653tg> CREATOR = new C12317b3(6);

    /* JADX INFO: renamed from: a */
    public final String f47066a;

    /* JADX INFO: renamed from: b */
    public final Rect f47067b;

    /* JADX INFO: renamed from: c */
    public final List f47068c;

    /* JADX INFO: renamed from: d */
    public final String f47069d;

    /* JADX INFO: renamed from: e */
    public final float f47070e;

    /* JADX INFO: renamed from: f */
    public final float f47071f;

    /* JADX INFO: renamed from: s */
    public final List f47072s;

    public C12653tg(float f11, float f12, Rect rect, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.f47066a = str;
        this.f47067b = rect;
        this.f47068c = arrayList;
        this.f47069d = str2;
        this.f47070e = f11;
        this.f47071f = f12;
        this.f47072s = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f47066a, 1);
        AbstractC11178m1.m20477a(parcel, 2, this.f47067b, i11);
        AbstractC11178m1.m20481e(parcel, this.f47068c, 3);
        AbstractC11178m1.m20478b(parcel, this.f47069d, 4);
        AbstractC11178m1.m20484h(parcel, 5, 4);
        parcel.writeFloat(this.f47070e);
        AbstractC11178m1.m20484h(parcel, 6, 4);
        parcel.writeFloat(this.f47071f);
        AbstractC11178m1.m20481e(parcel, this.f47072s, 7);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
