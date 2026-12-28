package p081d2;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p017ui.focus.C0298a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p255k1.AbstractC6258e;
import p255k1.C6255b;
import p274l1.C6519d;
import p299m1.AbstractC7044d0;
import p451t1.C9700a;
import p466u1.C9995a;
import p466u1.C9996b;
import p578y9.AbstractC12475k0;
import p578y9.AbstractC12493l0;

/* JADX INFO: renamed from: d2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3766l extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20075b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3790r f20076c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3766l(C3790r c3790r, int i11) {
        super(1);
        this.f20075b = i11;
        this.f20076c = c3790r;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C6255b c6255b;
        switch (this.f20075b) {
            case 0:
                int i11 = ((C9700a) obj).f40028a;
                C3790r c3790r = this.f20076c;
                boolean zRequestFocusFromTouch = true;
                if (i11 == 1) {
                    zRequestFocusFromTouch = c3790r.isInTouchMode();
                } else if (i11 != 2) {
                    zRequestFocusFromTouch = false;
                } else if (c3790r.isInTouchMode()) {
                    zRequestFocusFromTouch = c3790r.requestFocusFromTouch();
                }
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 1:
                KeyEvent keyEvent = ((C9996b) obj).f40905a;
                long jM22005a = AbstractC12493l0.m22005a(keyEvent.getKeyCode());
                if (C9995a.m19278a(jM22005a, C9995a.f40897h)) {
                    c6255b = new C6255b(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (C9995a.m19278a(jM22005a, C9995a.f40895f)) {
                    c6255b = new C6255b(4);
                } else if (C9995a.m19278a(jM22005a, C9995a.f40894e)) {
                    c6255b = new C6255b(3);
                } else {
                    if (C9995a.m19278a(jM22005a, C9995a.f40892c) ? true : C9995a.m19278a(jM22005a, C9995a.f40900k)) {
                        c6255b = new C6255b(5);
                    } else {
                        if (C9995a.m19278a(jM22005a, C9995a.f40893d) ? true : C9995a.m19278a(jM22005a, C9995a.f40901l)) {
                            c6255b = new C6255b(6);
                        } else {
                            if (C9995a.m19278a(jM22005a, C9995a.f40896g) ? true : C9995a.m19278a(jM22005a, C9995a.f40898i) ? true : C9995a.m19278a(jM22005a, C9995a.f40902m)) {
                                c6255b = new C6255b(7);
                            } else {
                                c6255b = C9995a.m19278a(jM22005a, C9995a.f40891b) ? true : C9995a.m19278a(jM22005a, C9995a.f40899j) ? new C6255b(8) : null;
                            }
                        }
                    }
                }
                if (c6255b != null) {
                    int i12 = c6255b.f27702a;
                    if (AbstractC12475k0.m21991a(keyEvent) == 2) {
                        C3790r c3790r2 = this.f20076c;
                        C6519d c6519dM11140r = c3790r2.m11140r();
                        Boolean boolM779c = ((C0298a) c3790r2.getFocusOwner()).m779c(i12, c6519dM11140r, new C3770m(c6255b, 5));
                        if (boolM779c != null ? boolM779c.booleanValue() : true) {
                            return Boolean.TRUE;
                        }
                        if (!(i12 == 1 || i12 == 2)) {
                            return Boolean.FALSE;
                        }
                        Integer numM14087I = AbstractC6258e.m14087I(i12);
                        if (numM14087I == null) {
                            throw new IllegalStateException("Invalid focus direction");
                        }
                        int iIntValue = numM14087I.intValue();
                        Rect rectM15278r = c6519dM11140r != null ? AbstractC7044d0.m15278r(c6519dM11140r) : null;
                        if (rectM15278r == null) {
                            throw new IllegalStateException("Invalid rect");
                        }
                        View viewFindNextFocus = c3790r2;
                        while (true) {
                            if (viewFindNextFocus != null) {
                                FocusFinder focusFinder = FocusFinder.getInstance();
                                View rootView = c3790r2.getRootView();
                                AbstractC6405j.m14276d(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                                viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, iIntValue);
                                if (viewFindNextFocus != null) {
                                    if (!viewFindNextFocus.equals(c3790r2)) {
                                        ViewParent parent = viewFindNextFocus.getParent();
                                        while (true) {
                                            if (parent != null) {
                                                if (parent != c3790r2) {
                                                    parent = parent.getParent();
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                viewFindNextFocus = null;
                            }
                        }
                        if (AbstractC6405j.m14274b(viewFindNextFocus, c3790r2)) {
                            viewFindNextFocus = null;
                        }
                        if ((viewFindNextFocus == null || !AbstractC6258e.m14082D(viewFindNextFocus, Integer.valueOf(iIntValue), rectM15278r)) && ((C0298a) c3790r2.getFocusOwner()).m777a(i12, false, false)) {
                            Boolean boolM779c2 = ((C0298a) c3790r2.getFocusOwner()).m779c(i12, null, new C3770m(c6255b, 4));
                            return Boolean.valueOf(boolM779c2 != null ? boolM779c2.booleanValue() : true);
                        }
                        return Boolean.TRUE;
                    }
                }
                return Boolean.FALSE;
            default:
                Function0 function0 = (Function0) obj;
                C3790r c3790r3 = this.f20076c;
                Handler handler = c3790r3.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = c3790r3.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC3786q(0, function0));
                    }
                }
                return Unit.f28134a;
        }
    }
}
