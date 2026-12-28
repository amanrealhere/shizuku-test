package p183h3;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import p167g4.AbstractC5050c;
import p167g4.C5049b;

/* JADX INFO: renamed from: h3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5304h extends AbstractC5050c {
    public static final Parcelable.Creator<C5304h> CREATOR = new C5049b(1);

    /* JADX INFO: renamed from: c */
    public SparseArray f24570c;

    public C5304h(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i11 = parcel.readInt();
        int[] iArr = new int[i11];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        this.f24570c = new SparseArray(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            this.f24570c.append(iArr[i12], parcelableArray[i12]);
        }
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        SparseArray sparseArray = this.f24570c;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i12 = 0; i12 < size; i12++) {
            iArr[i12] = this.f24570c.keyAt(i12);
            parcelableArr[i12] = (Parcelable) this.f24570c.valueAt(i12);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i11);
    }
}
