package p031b8;

import java.util.List;
import p576y7.AbstractC12280e;
import p576y7.C12281f;
import p576y7.C12285j;
import p576y7.C12289n;

/* JADX INFO: renamed from: b8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1078a extends AbstractC1084g {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f4836c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1078a(int i11, List list) {
        super(0, list);
        this.f4836c = i11;
    }

    @Override // p031b8.InterfaceC1083f
    /* JADX INFO: renamed from: u0 */
    public final AbstractC12280e mo2684u0() {
        switch (this.f4836c) {
            case 0:
                return new C12281f(0, (List) this.f4851b);
            case 1:
                return new C12285j(0, (List) this.f4851b);
            case 2:
                return new C12281f(1, (List) this.f4851b);
            case 3:
                return new C12285j(1, (List) this.f4851b);
            case 4:
                return new C12285j(2, (List) this.f4851b);
            case 5:
                return new C12289n((List) this.f4851b);
            default:
                return new C12281f(2, (List) this.f4851b);
        }
    }
}
