package p080d1;

import af.C0254l;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.C0056t;
import p023b0.C0960d;
import p450t0.C9629d;
import p492v0.C10629d;

/* JADX INFO: renamed from: d1.x */
/* JADX INFO: loaded from: classes.dex */
public final class C3718x {

    /* JADX INFO: renamed from: a */
    public final AbstractC6406k f19889a;

    /* JADX INFO: renamed from: c */
    public boolean f19891c;

    /* JADX INFO: renamed from: g */
    public C0254l f19895g;

    /* JADX INFO: renamed from: h */
    public C3717w f19896h;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f19890b = new AtomicReference(null);

    /* JADX INFO: renamed from: d */
    public final C0056t f19892d = new C0056t(4, this);

    /* JADX INFO: renamed from: e */
    public final C0960d f19893e = new C0960d(9, this);

    /* JADX INFO: renamed from: f */
    public final C10629d f19894f = new C10629d(new C3717w[16]);

    /* JADX INFO: renamed from: i */
    public long f19897i = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public C3718x(Function1 function1) {
        this.f19889a = (AbstractC6406k) function1;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m11003a(C3718x c3718x) {
        boolean z9;
        Set set;
        Set set2;
        synchronized (c3718x.f19894f) {
            z9 = c3718x.f19891c;
        }
        if (z9) {
            return false;
        }
        boolean z11 = false;
        while (true) {
            AtomicReference atomicReference = c3718x.f19890b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C9629d.m18779t("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                if (atomicReference.compareAndSet(obj, obj2)) {
                    set = set2;
                    break;
                }
            }
            if (set == null) {
                return z11;
            }
            synchronized (c3718x.f19894f) {
                C10629d c10629d = c3718x.f19894f;
                int i11 = c10629d.f42457c;
                if (i11 > 0) {
                    Object[] objArr = c10629d.f42455a;
                    int i12 = 0;
                    do {
                        z11 = ((C3717w) objArr[i12]).m10999b(set) || z11;
                        i12++;
                    } while (i12 < i11);
                }
            }
        }
    }
}
