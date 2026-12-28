package p050cb;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.fragment.app.C0468m0;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.C0204p;
import p012ab.ViewOnClickListenerC0202n;
import p012ab.ViewOnTouchListenerC0203o;
import p090db.C3987b;

/* JADX INFO: renamed from: cb.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1618c extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnTouchListenerC0203o f6555a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0468m0 f6556b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewOnClickListenerC0202n f6557c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0204p f6558d;

    public C1618c(ViewOnTouchListenerC0203o viewOnTouchListenerC0203o, C0468m0 c0468m0, ViewOnClickListenerC0202n viewOnClickListenerC0202n, C0204p c0204p) {
        this.f6555a = viewOnTouchListenerC0203o;
        this.f6556b = c0468m0;
        this.f6557c = viewOnClickListenerC0202n;
        this.f6558d = c0204p;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e2) {
        AbstractC6405j.m14278f(e2, "e");
        ImageView imageView = (ImageView) this.f6556b.f1981c;
        this.f6555a.onTouch(imageView, e2);
        C3987b.f20750a.m11434a(imageView, 1);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e2) {
        AbstractC6405j.m14278f(e2, "e");
        this.f6558d.accept(Unit.f28134a);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e2) {
        AbstractC6405j.m14278f(e2, "e");
        this.f6557c.onClick((ImageView) this.f6556b.f1981c);
        return true;
    }
}
