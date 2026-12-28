package p259k9;

import android.os.Parcel;
import ca.C1610h;
import ca.ExecutorC1614l;
import com.google.android.gms.common.api.Status;
import p005a4.RunnableC0089a;
import p115e8.C4206c;
import p143f9.C4675h;
import p238j9.C6122f;
import p419r9.AbstractBinderC8925b;
import p419r9.AbstractC8926c;
import p474u9.AbstractC10228p8;

/* JADX INFO: renamed from: k9.c */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC6330c extends AbstractBinderC8925b {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f27954i = 1;

    /* JADX INFO: renamed from: j */
    public final Object f27955j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC6330c(C1610h c1610h) {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 0);
        this.f27955j = c1610h;
    }

    @Override // p419r9.AbstractBinderC8925b
    /* JADX INFO: renamed from: H */
    public final boolean mo2721H(int i11, Parcel parcel, Parcel parcel2) {
        switch (this.f27954i) {
            case 0:
                if (i11 != 1) {
                    return false;
                }
                C6122f c6122f = (C6122f) AbstractC8926c.m18193a(parcel, C6122f.CREATOR);
                AbstractC8926c.m18194b(parcel);
                C4206c c4206c = new C4206c(19, c6122f);
                C4675h c4675h = (C4675h) this.f27955j;
                c4675h.getClass();
                ((ExecutorC1614l) c4675h.f22888a).execute(new RunnableC0089a(12, c4675h, c4206c));
                return true;
            default:
                if (i11 != 1) {
                    return false;
                }
                Status status = (Status) AbstractC8926c.m18193a(parcel, Status.CREATOR);
                AbstractC8926c.m18194b(parcel);
                AbstractC10228p8.m19492a(status, Boolean.TRUE, (C1610h) this.f27955j);
                return true;
        }
    }

    public BinderC6330c(C4675h c4675h) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener", 0);
        this.f27955j = c4675h;
    }
}
