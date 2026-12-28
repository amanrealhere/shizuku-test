package p302m4;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p131ey.InterfaceC4387j;
import p233j4.InterfaceC6057g;

/* JADX INFO: renamed from: m4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7151c implements InterfaceC6057g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC6057g f30435a;

    public C7151c(InterfaceC6057g interfaceC6057g) {
        this.f30435a = interfaceC6057g;
    }

    @Override // p233j4.InterfaceC6057g
    /* JADX INFO: renamed from: a */
    public final Object mo13861a(Function2 function2, Continuation continuation) {
        return this.f30435a.mo13861a(new C7150b(function2, null, 0), continuation);
    }

    @Override // p233j4.InterfaceC6057g
    public final InterfaceC4387j getData() {
        return this.f30435a.getData();
    }
}
