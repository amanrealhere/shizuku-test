package p180h0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p363p0.C8080f;
import p450t0.InterfaceC9679t0;

/* JADX INFO: renamed from: h0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5211k extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f24311b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC9679t0 f24312c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5211k(InterfaceC9679t0 interfaceC9679t0, int i11) {
        super(0);
        this.f24311b = i11;
        this.f24312c = interfaceC9679t0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24311b) {
            case 0:
                return new C5206f((Function1) this.f24312c.getValue());
            case 1:
                return (C5209i) ((Function0) this.f24312c.getValue()).invoke();
            default:
                return (C8080f) this.f24312c.getValue();
        }
    }
}
