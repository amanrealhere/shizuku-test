package p167g4;

import android.os.Parcel;
import android.os.Parcelable;
import la.C6665c;
import lb.C6692y;
import p183h3.C5304h;
import p217ib.C5672c;
import p260ka.C6339a;
import p367p5.C8134f0;
import p368p6.C8180f;
import p416r6.C8912r;
import p420ra.C8929a;
import p491v.C10615x3;

/* JADX INFO: renamed from: g4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5049b implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23776a;

    public /* synthetic */ C5049b(int i11) {
        this.f23776a = i11;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f23776a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC5050c.f23777b;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C5304h(parcel, classLoader);
            case 2:
                return new C5672c(parcel, classLoader);
            case 3:
                return new C6339a(parcel, classLoader);
            case 4:
                return new C6665c(parcel, classLoader);
            case 5:
                return new C6692y(parcel, classLoader);
            case 6:
                return new C8134f0(parcel, classLoader);
            case 7:
                return new C8180f(parcel, classLoader);
            case 8:
                C8912r c8912r = new C8912r(parcel, classLoader);
                c8912r.f37103a = parcel.readInt();
                c8912r.f37104b = parcel.readInt();
                c8912r.f37105c = parcel.readParcelable(classLoader);
                return c8912r;
            case 9:
                return new C8929a(parcel, classLoader);
            default:
                return new C10615x3(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f23776a) {
            case 0:
                return new AbstractC5050c[i11];
            case 1:
                return new C5304h[i11];
            case 2:
                return new C5672c[i11];
            case 3:
                return new C6339a[i11];
            case 4:
                return new C6665c[i11];
            case 5:
                return new C6692y[i11];
            case 6:
                return new C8134f0[i11];
            case 7:
                return new C8180f[i11];
            case 8:
                return new C8912r[i11];
            case 9:
                return new C8929a[i11];
            default:
                return new C10615x3[i11];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f23776a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC5050c.f23777b;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C5304h(parcel, null);
            case 2:
                return new C5672c(parcel, null);
            case 3:
                return new C6339a(parcel, null);
            case 4:
                return new C6665c(parcel, null);
            case 5:
                return new C6692y(parcel, null);
            case 6:
                return new C8134f0(parcel, null);
            case 7:
                return new C8180f(parcel, null);
            case 8:
                C8912r c8912r = new C8912r(parcel, null);
                c8912r.f37103a = parcel.readInt();
                c8912r.f37104b = parcel.readInt();
                c8912r.f37105c = parcel.readParcelable(null);
                return c8912r;
            case 9:
                return new C8929a(parcel, null);
            default:
                return new C10615x3(parcel, null);
        }
    }
}
