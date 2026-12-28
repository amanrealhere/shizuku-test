package p533ww;

import kotlin.jvm.functions.Function0;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p432rv.InterfaceC9196f;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: ww.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C11535g implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44587a;

    /* JADX INFO: renamed from: b */
    public final C11539k f44588b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8039i f44589c;

    public /* synthetic */ C11535g(C11539k c11539k, AbstractC8039i abstractC8039i, int i11) {
        this.f44587a = i11;
        this.f44588b = c11539k;
        this.f44589c = abstractC8039i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f44587a) {
            case 0:
                C11539k c11539k = this.f44588b;
                InterfaceC11531c interfaceC11531cM20791p = c11539k.m20791p();
                InterfaceC9196f interfaceC9196fM17089j = this.f44589c.m17089j(AbstractC8046p.f34031C);
                if (interfaceC9196fM17089j != null) {
                    String strMo20738a = interfaceC11531cM20791p.mo20738a(interfaceC9196fM17089j, c11539k);
                    return AbstractC12165o.m21666U(strMo20738a, "Collection", strMo20738a);
                }
                AbstractC8039i.m17075a(35);
                throw null;
            default:
                C11539k c11539k2 = this.f44588b;
                String strMo20738a2 = c11539k2.m20791p().mo20738a(this.f44589c.m17090k("Array"), c11539k2);
                return AbstractC12165o.m21666U(strMo20738a2, "Array", strMo20738a2);
        }
    }
}
