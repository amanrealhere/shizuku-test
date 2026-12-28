package p259k9;

import ca.C1610h;
import com.google.android.gms.common.api.Status;
import p238j9.C6118b;
import p238j9.C6120d;
import p474u9.AbstractC10228p8;

/* JADX INFO: renamed from: k9.h */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC6335h extends AbstractBinderC6329b {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f27957i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1610h f27958j;

    public /* synthetic */ BinderC6335h(int i11, C1610h c1610h) {
        this.f27957i = i11;
        this.f27958j = c1610h;
    }

    @Override // p259k9.AbstractBinderC6329b, p259k9.InterfaceC6333f
    /* JADX INFO: renamed from: a */
    public void mo14186a(Status status, C6120d c6120d) {
        switch (this.f27957i) {
            case 1:
                AbstractC10228p8.m19492a(status, c6120d, this.f27958j);
                break;
            default:
                super.mo14186a(status, c6120d);
                break;
        }
    }

    @Override // p259k9.AbstractBinderC6329b, p259k9.InterfaceC6333f
    /* JADX INFO: renamed from: e */
    public void mo14187e(Status status, C6118b c6118b) {
        switch (this.f27957i) {
            case 0:
                AbstractC10228p8.m19492a(status, c6118b, this.f27958j);
                break;
            default:
                super.mo14187e(status, c6118b);
                break;
        }
    }
}
