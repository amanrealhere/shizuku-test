package androidx.dynamicanimation.animation;

import android.util.AndroidRuntimeException;
import java.util.ArrayList;
import p163g0.C4946c;
import p271kx.C6455o;
import p315n4.C7472c;
import p315n4.C7473d;
import p315n4.C7474e;
import p315n4.InterfaceC7470a;
import p315n4.InterfaceC7475f;
import p522w9.AbstractC11042eg;

/* JADX INFO: loaded from: classes.dex */
public abstract class DynamicAnimation implements InterfaceC7470a {

    /* JADX INFO: renamed from: m */
    public static final C7473d f1754m = new C7473d(1);

    /* JADX INFO: renamed from: n */
    public static final C7473d f1755n = new C7473d(2);

    /* JADX INFO: renamed from: o */
    public static final C7473d f1756o = new C7473d(3);

    /* JADX INFO: renamed from: p */
    public static final C7473d f1757p = new C7473d(4);

    /* JADX INFO: renamed from: q */
    public static final C7473d f1758q = new C7473d(5);

    /* JADX INFO: renamed from: r */
    public static final C7473d f1759r = new C7473d(6);

    /* JADX INFO: renamed from: s */
    public static final C7473d f1760s = new C7473d(7);

    /* JADX INFO: renamed from: t */
    public static final C7473d f1761t = new C7473d(0);

    /* JADX INFO: renamed from: a */
    public float f1762a;

    /* JADX INFO: renamed from: b */
    public float f1763b;

    /* JADX INFO: renamed from: c */
    public boolean f1764c;

    /* JADX INFO: renamed from: d */
    public final Object f1765d;

    /* JADX INFO: renamed from: e */
    public final AbstractC11042eg f1766e;

    /* JADX INFO: renamed from: f */
    public boolean f1767f;

    /* JADX INFO: renamed from: g */
    public float f1768g;

    /* JADX INFO: renamed from: h */
    public float f1769h;

    /* JADX INFO: renamed from: i */
    public long f1770i;

    /* JADX INFO: renamed from: j */
    public float f1771j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f1772k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f1773l;

    public interface OnAnimationUpdateListener {
        /* JADX INFO: renamed from: e */
        void mo464e(DynamicAnimation dynamicAnimation, float f11, float f12);
    }

    public DynamicAnimation(C4946c c4946c) {
        this.f1762a = 0.0f;
        this.f1763b = Float.MAX_VALUE;
        this.f1764c = false;
        this.f1767f = false;
        this.f1768g = Float.MAX_VALUE;
        this.f1769h = -3.4028235E38f;
        this.f1770i = 0L;
        this.f1772k = new ArrayList();
        this.f1773l = new ArrayList();
        this.f1765d = null;
        this.f1766e = new C7474e(c4946c);
        this.f1771j = 1.0f;
    }

    /* JADX INFO: renamed from: e */
    public static C7472c m1233e() {
        ThreadLocal threadLocal = C7472c.f31269i;
        if (threadLocal.get() == null) {
            threadLocal.set(new C7472c(new C6455o(14)));
        }
        return (C7472c) threadLocal.get();
    }

    /* JADX INFO: renamed from: a */
    public final void m1234a(InterfaceC7475f interfaceC7475f) {
        ArrayList arrayList = this.f1772k;
        if (arrayList.contains(interfaceC7475f)) {
            return;
        }
        arrayList.add(interfaceC7475f);
    }

    /* JADX INFO: renamed from: b */
    public final void m1235b(OnAnimationUpdateListener onAnimationUpdateListener) {
        if (this.f1767f) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList arrayList = this.f1773l;
        if (arrayList.contains(onAnimationUpdateListener)) {
            return;
        }
        arrayList.add(onAnimationUpdateListener);
    }

    /* JADX INFO: renamed from: c */
    public void mo1236c() {
        if (!m1233e().m16000a()) {
            throw new AndroidRuntimeException("Animations may only be canceled from the same thread as the animation handler");
        }
        if (this.f1767f) {
            m1237d(true);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1237d(boolean z9) {
        ArrayList arrayList;
        int i11 = 0;
        this.f1767f = false;
        C7472c c7472cM1233e = m1233e();
        c7472cM1233e.f31270a.remove(this);
        ArrayList arrayList2 = c7472cM1233e.f31271b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            c7472cM1233e.f31275f = true;
        }
        this.f1770i = 0L;
        this.f1764c = false;
        while (true) {
            arrayList = this.f1772k;
            if (i11 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i11) != null) {
                ((InterfaceC7475f) arrayList.get(i11)).mo471a(this.f1763b, z9);
            }
            i11++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1238f(float f11) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f1771j = f11;
    }

    /* JADX INFO: renamed from: g */
    public final void m1239g(float f11) {
        ArrayList arrayList;
        this.f1766e.mo7269b(this.f1765d, f11);
        int i11 = 0;
        while (true) {
            arrayList = this.f1773l;
            if (i11 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i11) != null) {
                ((OnAnimationUpdateListener) arrayList.get(i11)).mo464e(this, this.f1763b, this.f1762a);
            }
            i11++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1240h(float f11) {
        this.f1763b = f11;
        this.f1764c = true;
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo1241i(long j11);

    public DynamicAnimation(Object obj, AbstractC11042eg abstractC11042eg) {
        this.f1762a = 0.0f;
        this.f1763b = Float.MAX_VALUE;
        this.f1764c = false;
        this.f1767f = false;
        this.f1768g = Float.MAX_VALUE;
        this.f1769h = -3.4028235E38f;
        this.f1770i = 0L;
        this.f1772k = new ArrayList();
        this.f1773l = new ArrayList();
        this.f1765d = obj;
        this.f1766e = abstractC11042eg;
        if (abstractC11042eg != f1758q && abstractC11042eg != f1759r && abstractC11042eg != f1760s) {
            if (abstractC11042eg == f1761t) {
                this.f1771j = 0.00390625f;
                return;
            } else if (abstractC11042eg != f1756o && abstractC11042eg != f1757p) {
                this.f1771j = 1.0f;
                return;
            } else {
                this.f1771j = 0.002f;
                return;
            }
        }
        this.f1771j = 0.1f;
    }
}
