package ac;

import java.util.Map;

/* JADX INFO: renamed from: ac.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0233s extends AbstractC0223i {

    /* JADX INFO: renamed from: d */
    public final transient C0236v f705d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f706e;

    /* JADX INFO: renamed from: f */
    public final transient int f707f;

    public C0233s(C0236v c0236v, Object[] objArr, int i11) {
        this.f705d = c0236v;
        this.f706e = objArr;
        this.f707f = i11;
    }

    @Override // ac.AbstractC0217c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f705d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: f */
    public final int mo507f(int i11, Object[] objArr) {
        return mo506e().mo507f(i11, objArr);
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: l */
    public final boolean mo511l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f707f;
    }

    @Override // ac.AbstractC0223i
    /* JADX INFO: renamed from: t */
    public final AbstractC0220f mo552t() {
        return new C0232r(this);
    }

    @Override // ac.AbstractC0223i
    /* JADX INFO: renamed from: v */
    public final AbstractC0239y iterator() {
        return mo506e().listIterator(0);
    }
}
