package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p010a9.C0181f;

/* JADX INFO: renamed from: androidx.fragment.app.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0449h1 implements Parcelable {
    public static final Parcelable.Creator<C0449h1> CREATOR = new C0181f(10);

    /* JADX INFO: renamed from: H */
    public ArrayList f1908H;

    /* JADX INFO: renamed from: a */
    public ArrayList f1909a;

    /* JADX INFO: renamed from: b */
    public ArrayList f1910b;

    /* JADX INFO: renamed from: c */
    public C0423b[] f1911c;

    /* JADX INFO: renamed from: d */
    public int f1912d;

    /* JADX INFO: renamed from: e */
    public String f1913e;

    /* JADX INFO: renamed from: f */
    public ArrayList f1914f;

    /* JADX INFO: renamed from: s */
    public ArrayList f1915s;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStringList(this.f1909a);
        parcel.writeStringList(this.f1910b);
        parcel.writeTypedArray(this.f1911c, i11);
        parcel.writeInt(this.f1912d);
        parcel.writeString(this.f1913e);
        parcel.writeStringList(this.f1914f);
        parcel.writeTypedList(this.f1915s);
        parcel.writeTypedList(this.f1908H);
    }
}
