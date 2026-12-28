package p233j4;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: j4.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C6056f1 implements InterfaceC8701e {

    /* JADX INFO: renamed from: a */
    public final C6056f1 f27029a;

    /* JADX INFO: renamed from: b */
    public final C6093y f27030b;

    public C6056f1(C6056f1 c6056f1, C6093y c6093y) {
        this.f27029a = c6056f1;
        this.f27030b = c6093y;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final /* bridge */ CoroutineContext mo2088F(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21365b(this, interfaceC8702f);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final /* bridge */ InterfaceC8701e mo2090U(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21364a(this, interfaceC8702f);
    }

    /* JADX INFO: renamed from: b */
    public final void m13860b(C6093y c6093y) {
        if (this.f27030b == c6093y) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        C6056f1 c6056f1 = this.f27029a;
        if (c6056f1 != null) {
            c6056f1.m13860b(c6093y);
        }
    }

    @Override // p405qu.InterfaceC8701e
    public final InterfaceC8702f getKey() {
        return C6053e1.f27023a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final /* bridge */ CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }
}
