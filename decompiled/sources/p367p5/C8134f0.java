package p367p5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.AbstractC0589d0;
import p167g4.AbstractC5050c;
import p167g4.C5049b;

/* JADX INFO: renamed from: p5.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8134f0 extends AbstractC5050c {
    public static final Parcelable.Creator<C8134f0> CREATOR = new C5049b(6);

    /* JADX INFO: renamed from: c */
    public Parcelable f34399c;

    public C8134f0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f34399c = parcel.readParcelable(classLoader == null ? AbstractC0589d0.class.getClassLoader() : classLoader);
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeParcelable(this.f34399c, 0);
    }
}
