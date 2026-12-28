package p578y9;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: y9.sg */
/* JADX INFO: loaded from: classes.dex */
public final class C12635sg extends AbstractC5365a {
    public static final Parcelable.Creator<C12635sg> CREATOR = new C12317b3(5);

    /* JADX INFO: renamed from: a */
    public final String f47048a;

    /* JADX INFO: renamed from: b */
    public final Rect f47049b;

    /* JADX INFO: renamed from: c */
    public final List f47050c;

    /* JADX INFO: renamed from: d */
    public final String f47051d;

    /* JADX INFO: renamed from: e */
    public final List f47052e;

    public C12635sg(String str, Rect rect, ArrayList arrayList, String str2, ArrayList arrayList2) {
        this.f47048a = str;
        this.f47049b = rect;
        this.f47050c = arrayList;
        this.f47051d = str2;
        this.f47052e = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20478b(parcel, this.f47048a, 1);
        AbstractC11178m1.m20477a(parcel, 2, this.f47049b, i11);
        AbstractC11178m1.m20481e(parcel, this.f47050c, 3);
        AbstractC11178m1.m20478b(parcel, this.f47051d, 4);
        AbstractC11178m1.m20481e(parcel, this.f47052e, 5);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
