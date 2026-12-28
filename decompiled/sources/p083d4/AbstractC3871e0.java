package p083d4;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import java.util.WeakHashMap;
import nu.C7657g;
import p191hb.C5374f;

/* JADX INFO: renamed from: d4.e0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3871e0 {

    /* JADX INFO: renamed from: a */
    public int f20440a;

    /* JADX INFO: renamed from: b */
    public int f20441b;

    /* JADX INFO: renamed from: c */
    public int f20442c;

    /* JADX INFO: renamed from: d */
    public Object f20443d;

    public AbstractC3871e0() {
        if (C5374f.f24901b == null) {
            C5374f.f24901b = new C5374f(14);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m11258a(int i11) {
        if (i11 < this.f20442c) {
            return ((ByteBuffer) this.f20443d).getShort(this.f20441b + i11);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public void m11259b() {
        if (((C7657g) this.f20443d).f32088H != this.f20442c) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo11243c(View view);

    /* JADX INFO: renamed from: d */
    public abstract void mo11244d(View view, Object obj);

    /* JADX INFO: renamed from: e */
    public void m11260e() {
        while (true) {
            int i11 = this.f20440a;
            C7657g c7657g = (C7657g) this.f20443d;
            if (i11 >= c7657g.f32099f || c7657g.f32096c[i11] >= 0) {
                return;
            } else {
                this.f20440a = i11 + 1;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m11261f(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f20441b) {
            mo11244d(view, obj);
            return;
        }
        C3861b c3861b = null;
        if (Build.VERSION.SDK_INT >= this.f20441b) {
            tag = mo11243c(view);
        } else {
            tag = view.getTag(this.f20440a);
            if (!((Class) this.f20443d).isInstance(tag)) {
                tag = null;
            }
        }
        if (mo11245g(tag, obj)) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            View.AccessibilityDelegate accessibilityDelegateM11301a = AbstractC3892l0.m11301a(view);
            if (accessibilityDelegateM11301a != null) {
                c3861b = accessibilityDelegateM11301a instanceof C3858a ? ((C3858a) accessibilityDelegateM11301a).f20421a : new C3861b(accessibilityDelegateM11301a);
            }
            if (c3861b == null) {
                c3861b = new C3861b();
            }
            AbstractC3898n0.m11322h(view, c3861b);
            view.setTag(this.f20440a, obj);
            AbstractC3898n0.m11318d(view, this.f20442c);
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo11245g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.f20440a < ((C7657g) this.f20443d).f32099f;
    }

    public void remove() {
        C7657g c7657g = (C7657g) this.f20443d;
        m11259b();
        if (this.f20441b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        c7657g.m16187c();
        c7657g.m16196l(this.f20441b);
        this.f20441b = -1;
        this.f20442c = c7657g.f32088H;
    }
}
