package mq;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: mq.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7294c implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30851a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7295d f30852b;

    public /* synthetic */ C7294c(C7295d c7295d, int i11) {
        this.f30851a = i11;
        this.f30852b = c7295d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z9;
        boolean z11;
        int i11 = this.f30851a;
        C7295d c7295d = this.f30852b;
        switch (i11) {
            case 0:
                synchronized (c7295d.f30855l) {
                    if (c7295d.f30856m.get()) {
                        z9 = false;
                    } else {
                        c7295d.f30859p++;
                        z9 = true;
                    }
                }
                return Boolean.valueOf(z9);
            default:
                synchronized (c7295d.f30855l) {
                    try {
                        int i12 = c7295d.f30859p;
                        if (i12 > 0) {
                            c7295d.f30859p = i12 - 1;
                        }
                        if (c7295d.f30859p == 0) {
                            z11 = true;
                            c7295d.f30856m.set(true);
                        } else {
                            z11 = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (z11) {
                    c7295d.m15616W(false);
                }
                return Unit.f28134a;
        }
    }
}
