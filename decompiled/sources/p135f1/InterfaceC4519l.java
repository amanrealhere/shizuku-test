package p135f1;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: f1.l */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4519l {
    /* JADX INFO: renamed from: b */
    Object mo11930b(Object obj, Function2 function2);

    /* JADX INFO: renamed from: c */
    boolean mo11931c(Function1 function1);

    /* JADX INFO: renamed from: d */
    default InterfaceC4519l mo11932d(InterfaceC4519l interfaceC4519l) {
        return interfaceC4519l == C4516i.f22167a ? this : new C4513f(this, interfaceC4519l);
    }
}
