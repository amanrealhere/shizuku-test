package p601z0;

import java.util.Iterator;
import mu.AbstractC7326i;
import p002a1.C0007b;
import p516w0.InterfaceC10893b;
import p534wx.C11560h;
import p570y0.C12190c;

/* JADX INFO: renamed from: z0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12961b extends AbstractC7326i implements InterfaceC10893b {

    /* JADX INFO: renamed from: d */
    public static final C12961b f47946d;

    /* JADX INFO: renamed from: a */
    public final Object f47947a;

    /* JADX INFO: renamed from: b */
    public final Object f47948b;

    /* JADX INFO: renamed from: c */
    public final C12190c f47949c;

    static {
        C0007b c0007b = C0007b.f31a;
        f47946d = new C12961b(c0007b, c0007b, C12190c.f46162c);
    }

    public C12961b(Object obj, Object obj2, C12190c c12190c) {
        this.f47947a = obj;
        this.f47948b = obj2;
        this.f47949c = c12190c;
    }

    @Override // mu.AbstractC7310a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f47949c.containsKey(obj);
    }

    @Override // mu.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public final int mo13558e() {
        C12190c c12190c = this.f47949c;
        c12190c.getClass();
        return c12190c.f46164b;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C11560h(this.f47947a, this.f47949c);
    }
}
