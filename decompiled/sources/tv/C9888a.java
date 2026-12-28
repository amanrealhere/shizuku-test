package tv;

import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p251jx.C6227t;
import p432rv.InterfaceC9196f;
import p489uw.C10473f;

/* JADX INFO: renamed from: tv.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9888a implements InterfaceC9889b, InterfaceC9891d {

    /* JADX INFO: renamed from: b */
    public static final C9888a f40551b = new C9888a(0);

    /* JADX INFO: renamed from: c */
    public static final C9888a f40552c = new C9888a(1);

    /* JADX INFO: renamed from: d */
    public static final C9888a f40553d = new C9888a(2);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40554a;

    public /* synthetic */ C9888a(int i11) {
        this.f40554a = i11;
    }

    @Override // tv.InterfaceC9889b
    /* JADX INFO: renamed from: a */
    public Collection mo17869a(InterfaceC9196f interfaceC9196f) {
        return C7339v.f30921a;
    }

    @Override // tv.InterfaceC9891d
    /* JADX INFO: renamed from: b */
    public boolean mo17870b(InterfaceC9196f classDescriptor, C6227t c6227t) {
        switch (this.f40554a) {
            case 1:
                AbstractC6405j.m14278f(classDescriptor, "classDescriptor");
                return true;
            default:
                AbstractC6405j.m14278f(classDescriptor, "classDescriptor");
                return !c6227t.getAnnotations().mo13018n(AbstractC9892e.f40555a);
        }
    }

    @Override // tv.InterfaceC9889b
    /* JADX INFO: renamed from: c */
    public Collection mo17871c(InterfaceC9196f interfaceC9196f) {
        return C7339v.f30921a;
    }

    @Override // tv.InterfaceC9889b
    /* JADX INFO: renamed from: d */
    public Collection mo17872d(C10473f name, InterfaceC9196f classDescriptor) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(classDescriptor, "classDescriptor");
        return C7339v.f30921a;
    }

    @Override // tv.InterfaceC9889b
    /* JADX INFO: renamed from: e */
    public Collection mo17873e(InterfaceC9196f classDescriptor) {
        AbstractC6405j.m14278f(classDescriptor, "classDescriptor");
        return C7339v.f30921a;
    }
}
