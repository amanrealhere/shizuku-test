package p039c;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0555p;
import androidx.lifecycle.LifecycleOwner;
import androidx.room.C0648i0;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7328k;

/* JADX INFO: renamed from: c.z */
/* JADX INFO: loaded from: classes.dex */
public final class C1264z {

    /* JADX INFO: renamed from: a */
    public final Runnable f5247a;

    /* JADX INFO: renamed from: c */
    public AbstractC1258t f5249c;

    /* JADX INFO: renamed from: e */
    public OnBackInvokedDispatcher f5251e;

    /* JADX INFO: renamed from: f */
    public boolean f5252f;

    /* JADX INFO: renamed from: g */
    public boolean f5253g;

    /* JADX INFO: renamed from: b */
    public final C7328k f5248b = new C7328k();

    /* JADX INFO: renamed from: d */
    public final C1261w f5250d = new C1261w(new C1259u(this, 0), new C1259u(this, 1), new C1260v(this, 0), new C1260v(this, 1));

    public C1264z(Runnable runnable) {
        this.f5247a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final void m2988a(LifecycleOwner lifecycleOwner, AbstractC1258t onBackPressedCallback) {
        AbstractC6405j.m14278f(onBackPressedCallback, "onBackPressedCallback");
        AbstractC0557q lifecycle = lifecycleOwner.getLifecycle();
        if (((C0573y) lifecycle).f2218d == EnumC0555p.DESTROYED) {
            return;
        }
        onBackPressedCallback.f5231b.add(new C1262x(this, lifecycle, onBackPressedCallback));
        m2992e();
        onBackPressedCallback.f5232c = new C0648i0(0, this, C1264z.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 19);
    }

    /* JADX INFO: renamed from: b */
    public final void m2989b() {
        Object objPrevious;
        AbstractC1258t abstractC1258t = this.f5249c;
        if (abstractC1258t == null) {
            C7328k c7328k = this.f5248b;
            ListIterator<E> listIterator = c7328k.listIterator(c7328k.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((AbstractC1258t) objPrevious).f5230a);
            abstractC1258t = (AbstractC1258t) objPrevious;
        }
        this.f5249c = null;
        if (abstractC1258t != null) {
            abstractC1258t.mo1446a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2990c() {
        Object objPrevious;
        AbstractC1258t abstractC1258t = this.f5249c;
        if (abstractC1258t == null) {
            C7328k c7328k = this.f5248b;
            ListIterator listIterator = c7328k.listIterator(c7328k.mo15650e());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((AbstractC1258t) objPrevious).f5230a);
            abstractC1258t = (AbstractC1258t) objPrevious;
        }
        this.f5249c = null;
        if (abstractC1258t != null) {
            abstractC1258t.mo1447b();
        } else {
            this.f5247a.run();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2991d(boolean z9) {
        C1261w c1261w;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f5251e;
        if (onBackInvokedDispatcher == null || (c1261w = this.f5250d) == null) {
            return;
        }
        if (z9 && !this.f5252f) {
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, c1261w);
            this.f5252f = true;
        } else {
            if (z9 || !this.f5252f) {
                return;
            }
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(c1261w);
            this.f5252f = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2992e() {
        boolean z9 = this.f5253g;
        boolean z11 = false;
        C7328k c7328k = this.f5248b;
        if (c7328k == null || !c7328k.isEmpty()) {
            Iterator it = c7328k.iterator();
            while (it.hasNext()) {
                if (((AbstractC1258t) it.next()).f5230a) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f5253g = z11;
        if (z11 != z9) {
            m2991d(z11);
        }
    }
}
