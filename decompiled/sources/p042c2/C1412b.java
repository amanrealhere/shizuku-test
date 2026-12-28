package p042c2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p025b2.InterfaceC0983c;
import p135f1.InterfaceC4517j;

/* JADX INFO: renamed from: c2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1412b extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5695b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1416c f5696c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1412b(C1416c c1416c, int i11) {
        super(0);
        this.f5695b = i11;
        this.f5696c = c1416c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5695b) {
            case 0:
                this.f5696c.m3103x0();
                break;
            default:
                C1416c c1416c = this.f5696c;
                InterfaceC4517j interfaceC4517j = c1416c.f5698Z;
                AbstractC6405j.m14276d(interfaceC4517j, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((InterfaceC0983c) interfaceC4517j).mo2534e(c1416c);
                break;
        }
        return Unit.f28134a;
    }
}
