package p135f1;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: f1.j */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4517j extends InterfaceC4519l {
    @Override // p135f1.InterfaceC4519l
    /* JADX INFO: renamed from: b */
    default Object mo11930b(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p135f1.InterfaceC4519l
    /* JADX INFO: renamed from: c */
    default boolean mo11931c(Function1 function1) {
        return ((Boolean) function1.invoke(this)).booleanValue();
    }
}
