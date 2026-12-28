package p360ox;

import java.util.ArrayList;
import p295lx.AbstractC7007p0;

/* JADX INFO: renamed from: ox.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8059a extends ArrayList implements InterfaceC8065g {
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof AbstractC7007p0) {
            return super.contains((AbstractC7007p0) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof AbstractC7007p0) {
            return super.indexOf((AbstractC7007p0) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof AbstractC7007p0) {
            return super.lastIndexOf((AbstractC7007p0) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof AbstractC7007p0) {
            return super.remove((AbstractC7007p0) obj);
        }
        return false;
    }
}
