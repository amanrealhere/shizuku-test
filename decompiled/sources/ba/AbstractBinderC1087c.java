package ba;

import android.os.Parcel;
import p005a4.RunnableC0089a;
import p143f9.BinderC4692y;
import p419r9.AbstractBinderC8925b;
import p419r9.AbstractC8926c;

/* JADX INFO: renamed from: ba.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1087c extends AbstractBinderC8925b {
    @Override // p419r9.AbstractBinderC8925b
    /* JADX INFO: renamed from: H */
    public final boolean mo2721H(int i11, Parcel parcel, Parcel parcel2) {
        switch (i11) {
            case 3:
                AbstractC8926c.m18194b(parcel);
                break;
            case 4:
                AbstractC8926c.m18194b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                AbstractC8926c.m18194b(parcel);
                break;
            case 7:
                AbstractC8926c.m18194b(parcel);
                break;
            case 8:
                C1091g c1091g = (C1091g) AbstractC8926c.m18193a(parcel, C1091g.CREATOR);
                AbstractC8926c.m18194b(parcel);
                BinderC4692y binderC4692y = (BinderC4692y) this;
                binderC4692y.f22935j.post(new RunnableC0089a(13, binderC4692y, c1091g, false));
                break;
            case 9:
                AbstractC8926c.m18194b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
