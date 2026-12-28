package p546xa;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p491v.RunnableC10523f1;

/* JADX INFO: renamed from: xa.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C11984k implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45598a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12000s f45599b;

    public /* synthetic */ C11984k(C12000s c12000s, int i11) {
        this.f45598a = i11;
        this.f45599b = c12000s;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f45598a) {
            case 0:
                C12006v.m21430p(this.f45599b, false);
                break;
            case 1:
                C12006v.m21430p(this.f45599b, true);
                break;
            case 2:
                C12006v.m21430p(this.f45599b, true);
                break;
            case 3:
                this.f45599b.m21415g(false);
                break;
            default:
                C12000s c12000s = this.f45599b;
                c12000s.f45681o = true;
                C11990n c11990n = c12000s.f45674h;
                if (c11990n != null) {
                    c11990n.f45611g = true;
                    c12000s.m21412c(c11990n);
                }
                c12000s.f45667a.post(new RunnableC10523f1(6, c12000s));
                break;
        }
        return Unit.f28134a;
    }

    public /* synthetic */ C11984k(C12006v c12006v, C12000s c12000s, int i11) {
        this.f45598a = i11;
        this.f45599b = c12000s;
    }
}
