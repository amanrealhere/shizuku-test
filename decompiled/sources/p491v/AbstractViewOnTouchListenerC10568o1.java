package p491v;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.widget.ViewOnTouchListenerC0309d;
import p464u.InterfaceC9935a0;

/* JADX INFO: renamed from: v.o1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC10568o1 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: H */
    public int f42247H;

    /* JADX INFO: renamed from: L */
    public final int[] f42248L = new int[2];

    /* JADX INFO: renamed from: a */
    public final float f42249a;

    /* JADX INFO: renamed from: b */
    public final int f42250b;

    /* JADX INFO: renamed from: c */
    public final int f42251c;

    /* JADX INFO: renamed from: d */
    public final View f42252d;

    /* JADX INFO: renamed from: e */
    public RunnableC10563n1 f42253e;

    /* JADX INFO: renamed from: f */
    public RunnableC10563n1 f42254f;

    /* JADX INFO: renamed from: s */
    public boolean f42255s;

    public AbstractViewOnTouchListenerC10568o1(View view) {
        this.f42252d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f42249a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f42250b = tapTimeout;
        this.f42251c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m19854a() {
        RunnableC10563n1 runnableC10563n1 = this.f42254f;
        View view = this.f42252d;
        if (runnableC10563n1 != null) {
            view.removeCallbacks(runnableC10563n1);
        }
        RunnableC10563n1 runnableC10563n2 = this.f42253e;
        if (runnableC10563n2 != null) {
            view.removeCallbacks(runnableC10563n2);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC9935a0 mo19192b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo19193c();

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x0158  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z9;
        InterfaceC9935a0 interfaceC9935a0Mo19192b;
        C10553l1 c10553l1Mo19191i;
        boolean z11;
        boolean z12;
        View childAt;
        ViewOnTouchListenerC0309d viewOnTouchListenerC0309d;
        int actionMasked;
        boolean z13;
        boolean z14 = this.f42255s;
        View view2 = this.f42252d;
        if (z14) {
            InterfaceC9935a0 interfaceC9935a0Mo19192b2 = mo19192b();
            if (interfaceC9935a0Mo19192b2 == null || !interfaceC9935a0Mo19192b2.isShowing() || (c10553l1Mo19191i = interfaceC9935a0Mo19192b2.mo19191i()) == null || !c10553l1Mo19191i.isShown()) {
                interfaceC9935a0Mo19192b = mo19192b();
                if (interfaceC9935a0Mo19192b != null && interfaceC9935a0Mo19192b.isShowing()) {
                    interfaceC9935a0Mo19192b.dismiss();
                }
                z9 = false;
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f42248L;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                c10553l1Mo19191i.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                int i11 = this.f42247H;
                int actionMasked2 = motionEventObtainNoHistory.getActionMasked();
                if (actionMasked2 == 1) {
                    z11 = false;
                } else if (actionMasked2 != 2) {
                    if (actionMasked2 != 3) {
                        z12 = false;
                        z11 = true;
                    } else {
                        z11 = false;
                        z12 = false;
                    }
                    if (z11 || z12) {
                        c10553l1Mo19191i.f42158m2 = false;
                        c10553l1Mo19191i.setPressed(false);
                        c10553l1Mo19191i.drawableStateChanged();
                        childAt = c10553l1Mo19191i.getChildAt(c10553l1Mo19191i.f42152f - c10553l1Mo19191i.getFirstVisiblePosition());
                        if (childAt != null) {
                            childAt.setPressed(false);
                        }
                    }
                    if (z11) {
                        if (c10553l1Mo19191i.f42159n2 == null) {
                            c10553l1Mo19191i.f42159n2 = new ViewOnTouchListenerC0309d(c10553l1Mo19191i);
                        }
                        ViewOnTouchListenerC0309d viewOnTouchListenerC0309d2 = c10553l1Mo19191i.f42159n2;
                        boolean z15 = viewOnTouchListenerC0309d2.f1530h2;
                        viewOnTouchListenerC0309d2.f1530h2 = true;
                        viewOnTouchListenerC0309d2.onTouch(c10553l1Mo19191i, motionEventObtainNoHistory);
                    } else {
                        viewOnTouchListenerC0309d = c10553l1Mo19191i.f42159n2;
                        if (viewOnTouchListenerC0309d != null) {
                            if (viewOnTouchListenerC0309d.f1530h2) {
                                viewOnTouchListenerC0309d.m858d();
                            }
                            viewOnTouchListenerC0309d.f1530h2 = false;
                        }
                    }
                    motionEventObtainNoHistory.recycle();
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 1 || actionMasked == 3) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    if (z11 || !z13) {
                        interfaceC9935a0Mo19192b = mo19192b();
                        if (interfaceC9935a0Mo19192b != null) {
                            interfaceC9935a0Mo19192b.dismiss();
                        }
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                } else {
                    z11 = true;
                }
                int iFindPointerIndex = motionEventObtainNoHistory.findPointerIndex(i11);
                if (iFindPointerIndex < 0) {
                    z11 = false;
                    z12 = false;
                } else {
                    int x2 = (int) motionEventObtainNoHistory.getX(iFindPointerIndex);
                    int y6 = (int) motionEventObtainNoHistory.getY(iFindPointerIndex);
                    int iPointToPosition = c10553l1Mo19191i.pointToPosition(x2, y6);
                    if (iPointToPosition == -1) {
                        z12 = true;
                    } else {
                        View childAt2 = c10553l1Mo19191i.getChildAt(iPointToPosition - c10553l1Mo19191i.getFirstVisiblePosition());
                        c10553l1Mo19191i.m19834d(childAt2, iPointToPosition, x2, y6);
                        if (actionMasked2 == 1) {
                            c10553l1Mo19191i.performItemClick(childAt2, iPointToPosition, c10553l1Mo19191i.getItemIdAtPosition(iPointToPosition));
                        }
                        z12 = false;
                        z11 = true;
                    }
                }
                if (z11) {
                    c10553l1Mo19191i.f42158m2 = false;
                    c10553l1Mo19191i.setPressed(false);
                    c10553l1Mo19191i.drawableStateChanged();
                    childAt = c10553l1Mo19191i.getChildAt(c10553l1Mo19191i.f42152f - c10553l1Mo19191i.getFirstVisiblePosition());
                    if (childAt != null) {
                        childAt.setPressed(false);
                    }
                } else {
                    c10553l1Mo19191i.f42158m2 = false;
                    c10553l1Mo19191i.setPressed(false);
                    c10553l1Mo19191i.drawableStateChanged();
                    childAt = c10553l1Mo19191i.getChildAt(c10553l1Mo19191i.f42152f - c10553l1Mo19191i.getFirstVisiblePosition());
                    if (childAt != null) {
                        childAt.setPressed(false);
                    }
                }
                if (z11) {
                    if (c10553l1Mo19191i.f42159n2 == null) {
                        c10553l1Mo19191i.f42159n2 = new ViewOnTouchListenerC0309d(c10553l1Mo19191i);
                    }
                    ViewOnTouchListenerC0309d viewOnTouchListenerC0309d3 = c10553l1Mo19191i.f42159n2;
                    boolean z16 = viewOnTouchListenerC0309d3.f1530h2;
                    viewOnTouchListenerC0309d3.f1530h2 = true;
                    viewOnTouchListenerC0309d3.onTouch(c10553l1Mo19191i, motionEventObtainNoHistory);
                } else {
                    viewOnTouchListenerC0309d = c10553l1Mo19191i.f42159n2;
                    if (viewOnTouchListenerC0309d != null) {
                        if (viewOnTouchListenerC0309d.f1530h2) {
                            viewOnTouchListenerC0309d.m858d();
                        }
                        viewOnTouchListenerC0309d.f1530h2 = false;
                    }
                }
                motionEventObtainNoHistory.recycle();
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 1) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if (z11) {
                    interfaceC9935a0Mo19192b = mo19192b();
                    if (interfaceC9935a0Mo19192b != null) {
                        interfaceC9935a0Mo19192b.dismiss();
                    }
                    z9 = false;
                } else {
                    interfaceC9935a0Mo19192b = mo19192b();
                    if (interfaceC9935a0Mo19192b != null) {
                        interfaceC9935a0Mo19192b.dismiss();
                    }
                    z9 = false;
                }
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked3 = motionEvent.getActionMasked();
                if (actionMasked3 == 0) {
                    this.f42247H = motionEvent.getPointerId(0);
                    if (this.f42253e == null) {
                        this.f42253e = new RunnableC10563n1(this, 0);
                    }
                    view2.postDelayed(this.f42253e, this.f42250b);
                    if (this.f42254f == null) {
                        this.f42254f = new RunnableC10563n1(this, 1);
                    }
                    view2.postDelayed(this.f42254f, this.f42251c);
                } else if (actionMasked3 == 1) {
                    m19854a();
                } else if (actionMasked3 == 2) {
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f42247H);
                    if (iFindPointerIndex2 >= 0) {
                        float x5 = motionEvent.getX(iFindPointerIndex2);
                        float y11 = motionEvent.getY(iFindPointerIndex2);
                        float f11 = this.f42249a;
                        float f12 = -f11;
                        if (x5 < f12 || y11 < f12 || x5 >= (view2.getRight() - view2.getLeft()) + f11 || y11 >= (view2.getBottom() - view2.getTop()) + f11) {
                            m19854a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (mo19193c()) {
                                z9 = true;
                            }
                        }
                    }
                } else if (actionMasked3 == 3) {
                    m19854a();
                }
                z9 = false;
            } else {
                z9 = false;
            }
            if (z9) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f42255s = z9;
        return z9 || z14;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f42255s = false;
        this.f42247H = -1;
        RunnableC10563n1 runnableC10563n1 = this.f42253e;
        if (runnableC10563n1 != null) {
            this.f42252d.removeCallbacks(runnableC10563n1);
        }
    }
}
