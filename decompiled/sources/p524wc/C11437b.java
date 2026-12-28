package p524wc;

import p476uc.InterfaceC10371f;
import p476uc.InterfaceC10372g;

/* JADX INFO: renamed from: wc.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C11437b implements InterfaceC10371f {

    /* JADX INFO: renamed from: b */
    public static final C11437b f44342b = new C11437b(0);

    /* JADX INFO: renamed from: c */
    public static final C11437b f44343c = new C11437b(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44344a;

    public /* synthetic */ C11437b(int i11) {
        this.f44344a = i11;
    }

    @Override // p476uc.InterfaceC10366a
    /* JADX INFO: renamed from: a */
    public final void mo17302a(Object obj, Object obj2) {
        switch (this.f44344a) {
            case 0:
                C11438c c11438c = C11439d.f44346e;
                ((InterfaceC10372g) obj2).mo19417c((String) obj);
                break;
            default:
                C11438c c11438c2 = C11439d.f44346e;
                ((InterfaceC10372g) obj2).mo19418d(((Boolean) obj).booleanValue());
                break;
        }
    }
}
