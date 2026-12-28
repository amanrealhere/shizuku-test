package p251jx;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.reflect.KProperty;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p489uw.C10470c;
import p522w9.AbstractC11190md;
import p545x9.AbstractC11699d9;
import sv.InterfaceC9536b;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: jx.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6208a implements InterfaceC9542h {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ KProperty[] f27559b = {AbstractC6416u.f28156a.mo14292g(new C6410o(C6208a.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a */
    public final C6449i f27560a;

    public C6208a(InterfaceC6456p storageManager, Function0 function0) {
        AbstractC6405j.m14278f(storageManager, "storageManager");
        this.f27560a = new C6449i((C6452l) storageManager, function0);
    }

    @Override // sv.InterfaceC9542h
    public boolean isEmpty() {
        return ((List) AbstractC11190md.m20489a(this.f27560a, f27559b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ((List) AbstractC11190md.m20489a(this.f27560a, f27559b[0])).iterator();
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: n */
    public final /* bridge */ boolean mo13018n(C10470c c10470c) {
        return AbstractC11699d9.m20980b(this, c10470c);
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: u */
    public final /* bridge */ InterfaceC9536b mo13019u(C10470c c10470c) {
        return AbstractC11699d9.m20979a(this, c10470c);
    }
}
