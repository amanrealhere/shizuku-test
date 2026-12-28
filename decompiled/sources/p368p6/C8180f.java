package p368p6;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p167g4.AbstractC5050c;
import p167g4.C5049b;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: p6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8180f extends AbstractC5050c {
    public static final Parcelable.Creator<C8180f> CREATOR = new C5049b(7);

    /* JADX INFO: renamed from: c */
    public int f34557c;

    /* JADX INFO: renamed from: d */
    public Parcelable f34558d;

    public C8180f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        classLoader = classLoader == null ? C8180f.class.getClassLoader() : classLoader;
        this.f34557c = parcel.readInt();
        this.f34558d = parcel.readParcelable(classLoader);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" position=");
        return AbstractC6317a.m14169m(sb2, this.f34557c, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f34557c);
        parcel.writeParcelable(this.f34558d, i11);
    }
}
