package p203hy;

import cy.C3583d;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;

/* JADX INFO: renamed from: hy.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5518c implements CoroutineScope {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25364a = 1;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f25365b;

    public C5518c(CoroutineContext coroutineContext) {
        this.f25365b = coroutineContext;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        switch (this.f25364a) {
            case 0:
                return this.f25365b;
            default:
                return (C3583d) this.f25365b;
        }
    }

    public String toString() {
        switch (this.f25364a) {
            case 0:
                return "CoroutineScope(coroutineContext=" + this.f25365b + ')';
            default:
                return super.toString();
        }
    }

    public C5518c() {
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.f25365b = AbstractC5528m.f25392a;
    }
}
