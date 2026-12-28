package p433rx;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10473f;
import p566xx.C12163m;

/* JADX INFO: renamed from: rx.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9257h {

    /* JADX INFO: renamed from: a */
    public final C10473f f38190a;

    /* JADX INFO: renamed from: b */
    public final C12163m f38191b;

    /* JADX INFO: renamed from: c */
    public final Collection f38192c;

    /* JADX INFO: renamed from: d */
    public final Function1 f38193d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9254e[] f38194e;

    public C9257h(C10473f c10473f, C12163m c12163m, Collection collection, Function1 function1, InterfaceC9254e... interfaceC9254eArr) {
        this.f38190a = c10473f;
        this.f38191b = c12163m;
        this.f38192c = collection;
        this.f38193d = function1;
        this.f38194e = interfaceC9254eArr;
    }

    public /* synthetic */ C9257h(C10473f c10473f, InterfaceC9254e[] interfaceC9254eArr) {
        this(c10473f, interfaceC9254eArr, C9256g.f38183b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9257h(C10473f name, InterfaceC9254e[] interfaceC9254eArr, Function1 function1) {
        this(name, null, null, function1, (InterfaceC9254e[]) Arrays.copyOf(interfaceC9254eArr, interfaceC9254eArr.length));
        AbstractC6405j.m14278f(name, "name");
    }

    public /* synthetic */ C9257h(Collection collection, InterfaceC9254e[] interfaceC9254eArr) {
        this(collection, interfaceC9254eArr, C9256g.f38185d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9257h(Collection nameList, InterfaceC9254e[] interfaceC9254eArr, Function1 function1) {
        this(null, null, nameList, function1, (InterfaceC9254e[]) Arrays.copyOf(interfaceC9254eArr, interfaceC9254eArr.length));
        AbstractC6405j.m14278f(nameList, "nameList");
    }
}
