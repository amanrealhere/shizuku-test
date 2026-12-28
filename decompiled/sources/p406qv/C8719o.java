package p406qv;

import kotlin.jvm.internal.AbstractC6405j;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p432rv.InterfaceC9182a0;
import p488uv.AbstractC10426b0;
import p489uw.C10470c;

/* JADX INFO: renamed from: qv.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C8719o extends AbstractC10426b0 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ int f36571H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8719o(InterfaceC9182a0 module, C10470c fqName, int i11) {
        super(module, fqName);
        this.f36571H = i11;
        switch (i11) {
            case 1:
                AbstractC6405j.m14278f(module, "module");
                AbstractC6405j.m14278f(fqName, "fqName");
                super(module, fqName);
                break;
            default:
                break;
        }
    }

    @Override // p432rv.InterfaceC9197f0
    /* JADX INFO: renamed from: O */
    public final /* bridge */ /* synthetic */ InterfaceC4354o mo13477O() {
        switch (this.f36571H) {
            case 0:
                break;
        }
        return C4353n.f21720b;
    }
}
