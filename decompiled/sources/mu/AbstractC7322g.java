package mu;

import bv.InterfaceC1207c;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: mu.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7322g extends AbstractList implements List, InterfaceC1207c {
    /* JADX INFO: renamed from: e */
    public abstract int mo15650e();

    /* JADX INFO: renamed from: f */
    public abstract Object mo15651f(int i11);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i11) {
        return mo15651f(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo15650e();
    }
}
