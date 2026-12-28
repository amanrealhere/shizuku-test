package mu;

import bv.InterfaceC1210f;
import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: renamed from: mu.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7324h extends AbstractSet implements Set, InterfaceC1210f {
    /* JADX INFO: renamed from: e */
    public abstract int mo15652e();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return mo15652e();
    }
}
