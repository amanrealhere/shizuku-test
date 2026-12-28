package p395qg;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p450t0.InterfaceC9679t0;

/* JADX INFO: renamed from: qg.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8572a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36199a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC9679t0 f36200b;

    public /* synthetic */ C8572a(InterfaceC9679t0 interfaceC9679t0, int i11) {
        this.f36199a = i11;
        this.f36200b = interfaceC9679t0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f36199a;
        InterfaceC9679t0 interfaceC9679t0 = this.f36200b;
        switch (i11) {
            case 0:
                interfaceC9679t0.setValue(Boolean.TRUE);
                break;
            case 1:
                interfaceC9679t0.setValue(null);
                break;
            case 2:
                interfaceC9679t0.setValue(null);
                break;
            case 3:
                interfaceC9679t0.setValue(Boolean.FALSE);
                break;
            case 4:
                interfaceC9679t0.setValue(Boolean.TRUE);
                break;
            default:
                interfaceC9679t0.setValue(Boolean.FALSE);
                break;
        }
        return Unit.f28134a;
    }
}
