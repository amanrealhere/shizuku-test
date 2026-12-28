package p511vw;

import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: vw.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C10844u extends AbstractList implements RandomAccess, InterfaceC10845v {

    /* JADX INFO: renamed from: b */
    public static final C10824g0 f43169b = new C10824g0(new C10844u());

    /* JADX INFO: renamed from: a */
    public final ArrayList f43170a;

    public C10844u() {
        this.f43170a = new ArrayList();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i11, Object obj) {
        this.f43170a.add(i11, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f43170a.size(), collection);
    }

    @Override // p511vw.InterfaceC10845v
    /* JADX INFO: renamed from: b */
    public final List mo20192b() {
        return Collections.unmodifiableList(this.f43170a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f43170a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // p511vw.InterfaceC10845v
    /* JADX INFO: renamed from: d */
    public final C10824g0 mo20193d() {
        return new C10824g0(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        ArrayList arrayList = this.f43170a;
        Object obj = arrayList.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC10817d) {
            AbstractC10817d abstractC10817d = (AbstractC10817d) obj;
            String strM20167w = abstractC10817d.m20167w();
            if (abstractC10817d.mo20162m()) {
                arrayList.set(i11, strM20167w);
            }
            return strM20167w;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = AbstractC10842s.f43167a;
        try {
            String str = new String(bArr, "UTF-8");
            if (AbstractC10818d0.m20171c(0, bArr.length, bArr) == 0) {
                arrayList.set(i11, str);
            }
            return str;
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("UTF-8 not supported?", e2);
        }
    }

    @Override // p511vw.InterfaceC10845v
    /* JADX INFO: renamed from: i */
    public final void mo20194i(C10846w c10846w) {
        this.f43170a.add(c10846w);
        ((AbstractList) this).modCount++;
    }

    @Override // p511vw.InterfaceC10845v
    /* JADX INFO: renamed from: o */
    public final AbstractC10817d mo20195o(int i11) {
        AbstractC10817d c10846w;
        ArrayList arrayList = this.f43170a;
        Object obj = arrayList.get(i11);
        if (obj instanceof AbstractC10817d) {
            c10846w = (AbstractC10817d) obj;
        } else if (obj instanceof String) {
            try {
                c10846w = new C10846w(((String) obj).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                throw new RuntimeException("UTF-8 not supported?", e2);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            c10846w = new C10846w(bArr2);
        }
        if (c10846w != obj) {
            arrayList.set(i11, c10846w);
        }
        return c10846w;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        Object objRemove = this.f43170a.remove(i11);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof AbstractC10817d) {
            return ((AbstractC10817d) objRemove).m20167w();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = AbstractC10842s.f43167a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("UTF-8 not supported?", e2);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i11, Object obj) {
        Object obj2 = this.f43170a.set(i11, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof AbstractC10817d) {
            return ((AbstractC10817d) obj2).m20167w();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = AbstractC10842s.f43167a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("UTF-8 not supported?", e2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43170a.size();
    }

    public C10844u(InterfaceC10845v interfaceC10845v) {
        this.f43170a = new ArrayList(interfaceC10845v.size());
        addAll(interfaceC10845v);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection collection) {
        if (collection instanceof InterfaceC10845v) {
            collection = ((InterfaceC10845v) collection).mo20192b();
        }
        boolean zAddAll = this.f43170a.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
