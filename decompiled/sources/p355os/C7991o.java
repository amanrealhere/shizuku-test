package p355os;

import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p077ct.AbstractC3561v;

/* JADX INFO: renamed from: os.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C7991o extends AbstractC3561v implements InterfaceC7989m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7991o(Map values) {
        super(values);
        AbstractC6405j.m14278f(values, "values");
    }

    public final String toString() {
        return "Headers " + entries();
    }
}
