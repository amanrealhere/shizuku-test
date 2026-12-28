package p259k9;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p238j9.C6118b;
import p238j9.C6120d;
import p419r9.AbstractBinderC8925b;
import p419r9.AbstractC8926c;

/* JADX INFO: renamed from: k9.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC6329b extends AbstractBinderC8925b implements InterfaceC6333f {
    public AbstractBinderC6329b() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", 0);
    }

    @Override // p419r9.AbstractBinderC8925b
    /* JADX INFO: renamed from: H */
    public final boolean mo2721H(int i11, Parcel parcel, Parcel parcel2) {
        if (i11 == 1) {
            Status status = (Status) AbstractC8926c.m18193a(parcel, Status.CREATOR);
            C6118b c6118b = (C6118b) AbstractC8926c.m18193a(parcel, C6118b.CREATOR);
            AbstractC8926c.m18194b(parcel);
            mo14187e(status, c6118b);
            return true;
        }
        if (i11 == 2) {
            Status status2 = (Status) AbstractC8926c.m18193a(parcel, Status.CREATOR);
            C6120d c6120d = (C6120d) AbstractC8926c.m18193a(parcel, C6120d.CREATOR);
            AbstractC8926c.m18194b(parcel);
            mo14186a(status2, c6120d);
            return true;
        }
        if (i11 == 3) {
            AbstractC8926c.m18194b(parcel);
            throw new UnsupportedOperationException();
        }
        if (i11 != 4) {
            return false;
        }
        AbstractC8926c.m18194b(parcel);
        throw new UnsupportedOperationException();
    }

    @Override // p259k9.InterfaceC6333f
    /* JADX INFO: renamed from: a */
    public void mo14186a(Status status, C6120d c6120d) {
        throw new UnsupportedOperationException();
    }

    @Override // p259k9.InterfaceC6333f
    /* JADX INFO: renamed from: e */
    public void mo14187e(Status status, C6118b c6118b) {
        throw new UnsupportedOperationException();
    }
}
