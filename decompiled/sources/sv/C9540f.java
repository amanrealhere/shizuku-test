package sv;

import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7338u;
import p489uw.C10470c;
import p545x9.AbstractC11699d9;

/* JADX INFO: renamed from: sv.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9540f implements InterfaceC9542h {
    @Override // sv.InterfaceC9542h
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return C7338u.f30920a;
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: n */
    public final /* bridge */ boolean mo13018n(C10470c c10470c) {
        return AbstractC11699d9.m20980b(this, c10470c);
    }

    public final String toString() {
        return "EMPTY";
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: u */
    public final InterfaceC9536b mo13019u(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        return null;
    }
}
