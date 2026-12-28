package p191hb;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p081d2.ViewOnAttachStateChangeListenerC3802u;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p522w9.AbstractC11197n1;
import p546xa.C12009w0;
import p546xa.C12010x;
import p546xa.ViewTreeObserverOnPreDrawListenerC12008w;

/* JADX INFO: renamed from: hb.l */
/* JADX INFO: loaded from: classes.dex */
public final class C5380l {

    /* JADX INFO: renamed from: a */
    public Object f24952a = new C5379k();

    /* JADX INFO: renamed from: b */
    public Object f24953b = new C5379k();

    /* JADX INFO: renamed from: c */
    public Object f24954c = new C5379k();

    /* JADX INFO: renamed from: d */
    public Object f24955d = new C5379k();

    /* JADX INFO: renamed from: e */
    public Object f24956e = new C5369a(0.0f);

    /* JADX INFO: renamed from: f */
    public Object f24957f = new C5369a(0.0f);

    /* JADX INFO: renamed from: g */
    public Object f24958g = new C5369a(0.0f);

    /* JADX INFO: renamed from: h */
    public Object f24959h = new C5369a(0.0f);

    /* JADX INFO: renamed from: i */
    public Object f24960i;

    /* JADX INFO: renamed from: j */
    public Object f24961j;

    /* JADX INFO: renamed from: k */
    public Object f24962k;

    /* JADX INFO: renamed from: l */
    public Object f24963l;

    public C5380l() {
        int i11 = 0;
        this.f24960i = new C5374f(i11);
        this.f24961j = new C5374f(i11);
        this.f24962k = new C5374f(i11);
        this.f24963l = new C5374f(i11);
    }

    /* JADX INFO: renamed from: c */
    public static void m12888c(View view, C12010x c12010x) {
        if (c12010x.f45780b != null && AbstractC6405j.m14274b(view.getClipBounds(), c12010x.f45780b)) {
            view.setClipBounds(c12010x.f45779a);
        }
        c12010x.f45780b = null;
    }

    /* JADX INFO: renamed from: a */
    public C5381m m12889a() {
        C5381m c5381m = new C5381m();
        c5381m.f24964a = (AbstractC11197n1) this.f24952a;
        c5381m.f24965b = (AbstractC11197n1) this.f24953b;
        c5381m.f24966c = (AbstractC11197n1) this.f24954c;
        c5381m.f24967d = (AbstractC11197n1) this.f24955d;
        c5381m.f24968e = (InterfaceC5372d) this.f24956e;
        c5381m.f24969f = (InterfaceC5372d) this.f24957f;
        c5381m.f24970g = (InterfaceC5372d) this.f24958g;
        c5381m.f24971h = (InterfaceC5372d) this.f24959h;
        c5381m.f24972i = (C5374f) this.f24960i;
        c5381m.f24973j = (C5374f) this.f24961j;
        c5381m.f24974k = (C5374f) this.f24962k;
        c5381m.f24975l = (C5374f) this.f24963l;
        return c5381m;
    }

    /* JADX INFO: renamed from: b */
    public void m12890b() {
        ViewOnAttachStateChangeListenerC3802u viewOnAttachStateChangeListenerC3802u = (ViewOnAttachStateChangeListenerC3802u) this.f24963l;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f24954c;
        for (View view : AbstractC7332o.m15762v0(linkedHashMap.keySet())) {
            C12010x c12010x = (C12010x) linkedHashMap.remove(view);
            if (c12010x != null) {
                view.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC3802u);
                m12888c(view, c12010x);
            }
        }
        ((C12009w0) this.f24952a).removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC3802u);
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f24961j;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener((ViewTreeObserverOnPreDrawListenerC12008w) this.f24962k);
            }
        }
        this.f24961j = null;
    }

    /* JADX INFO: renamed from: d */
    public void m12891d(Function1 function1) {
        Iterator it = ((LinkedHashMap) this.f24954c).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            View view = (View) entry.getKey();
            C12010x c12010x = (C12010x) entry.getValue();
            if (!((Boolean) function1.invoke(view)).booleanValue()) {
                it.remove();
                view.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC3802u) this.f24963l);
                m12888c(view, c12010x);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m12892e() {
        Rect rect;
        Matrix matrix = (Matrix) this.f24958g;
        Matrix matrix2 = (Matrix) this.f24957f;
        Matrix matrix3 = (Matrix) this.f24956e;
        Matrix matrix4 = (Matrix) this.f24955d;
        RectF rectF = (RectF) this.f24959h;
        C12009w0 c12009w0 = (C12009w0) this.f24952a;
        Rect rect2 = (Rect) this.f24960i;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f24954c;
        if (linkedHashMap.isEmpty() || !c12009w0.isAttachedToWindow()) {
            return;
        }
        View view = c12009w0;
        while (true) {
            float f11 = 0.0f;
            if (view == null) {
                matrix4.reset();
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                AbstractC3892l0.m11303c(c12009w0, matrix4);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    View view2 = (View) entry.getKey();
                    C12010x c12010x = (C12010x) entry.getValue();
                    if (view2.isAttachedToWindow() && view2.getRootView() == c12009w0.getRootView()) {
                        Rect clipBounds = view2.getClipBounds();
                        Rect rect3 = c12010x.f45780b;
                        if (rect3 == null || !AbstractC6405j.m14274b(clipBounds, rect3)) {
                            c12010x.f45779a = clipBounds;
                        }
                        matrix3.reset();
                        AbstractC3892l0.m11303c(view2, matrix3);
                        if (matrix3.invert(matrix2)) {
                            matrix.setConcat(matrix2, matrix4);
                            rectF.set(f11, f11, c12009w0.getWidth(), c12009w0.getHeight());
                            matrix.mapRect(rectF);
                            rect2.set((int) Math.ceil(rectF.left), (int) Math.ceil(rectF.top), (int) Math.floor(rectF.right), (int) Math.floor(rectF.bottom));
                            if (rect2.isEmpty() || ((rect = c12010x.f45779a) != null && (!rect2.intersect(rect)))) {
                                rect2.setEmpty();
                            }
                            if (!AbstractC6405j.m14274b(clipBounds, rect2)) {
                                view2.setClipBounds(rect2);
                            }
                            Rect rect4 = c12010x.f45780b;
                            if (rect4 == null) {
                                rect4 = new Rect();
                                c12010x.f45780b = rect4;
                            }
                            rect4.set(rect2);
                            f11 = 0.0f;
                        }
                    }
                }
                return;
            }
            if (view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    m12888c((View) entry2.getKey(), (C12010x) entry2.getValue());
                }
                return;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
    }
}
