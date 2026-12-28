package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import p367p5.AbstractC8132e0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.y */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0621y extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f3077a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0621y(RecyclerView recyclerView, Looper looper) {
        super(looper);
        this.f3077a = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x01e9  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i11;
        boolean z9;
        int i12;
        int i13;
        RecyclerView recyclerView = this.f3077a;
        HandlerC0621y handlerC0621y = recyclerView.f2797j5;
        long j11 = recyclerView.f2709K4;
        if (message.what != 0) {
            return;
        }
        if (recyclerView.f2790i2 == null) {
            Log.e("SeslRecyclerView", "No adapter attached; skipping MSG_HOVERSCROLL_MOVE");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        recyclerView.f2703I4 = (jCurrentTimeMillis - recyclerView.f2706J4) / 1000;
        boolean z11 = recyclerView.f2681B4;
        if (!z11 || jCurrentTimeMillis - recyclerView.f2717M4 >= j11) {
            if (!recyclerView.f2716M3 || jCurrentTimeMillis - recyclerView.f2717M4 >= recyclerView.f2713L4) {
                if (z11) {
                    boolean zMo1781G0 = recyclerView.mo1781G0(recyclerView.f2720N4 == 2 ? -1 : 1);
                    recyclerView.f2742U4 = zMo1781G0;
                    if (zMo1781G0) {
                        if (recyclerView.f2814o2 && recyclerView.f2736S4 && recyclerView.f2739T4) {
                            handlerC0621y.sendEmptyMessageDelayed(0, j11);
                            return;
                        }
                        return;
                    }
                }
                if (recyclerView.f2681B4 && !recyclerView.f2726P4) {
                    AbstractC8132e0 abstractC8132e0 = recyclerView.f2764b3;
                    if (abstractC8132e0 != null) {
                        recyclerView.f2730Q4 = 1;
                        abstractC8132e0.mo17261a(1);
                    }
                    recyclerView.f2726P4 = true;
                }
                boolean zMo1735f = recyclerView.f2794j2.mo1735f();
                boolean zMo1733e = recyclerView.f2794j2.mo1733e();
                boolean z12 = recyclerView.f2794j2.m1966I() == 1;
                boolean zM1825m = recyclerView.f2773d4 > 0 ? true : recyclerView.m1825m();
                boolean zM1827n = recyclerView.m1827n();
                int iApplyDimension = (int) (TypedValue.applyDimension(1, RecyclerView.f2669D5, recyclerView.f2811n3.getResources().getDisplayMetrics()) + 0.5f);
                recyclerView.f2696G4 = iApplyDimension;
                long j12 = recyclerView.f2703I4;
                if (j12 > 2 && j12 < 4) {
                    recyclerView.f2696G4 = iApplyDimension + ((int) (((double) iApplyDimension) * 0.1d));
                } else if (j12 >= 4 && j12 < 5) {
                    recyclerView.f2696G4 = iApplyDimension + ((int) (((double) iApplyDimension) * 0.2d));
                } else if (j12 >= 5) {
                    recyclerView.f2696G4 = iApplyDimension + ((int) (((double) iApplyDimension) * 0.3d));
                }
                int i14 = recyclerView.f2720N4;
                if (i14 == 2) {
                    i11 = (zMo1733e && z12) ? recyclerView.f2696G4 : (-1) * recyclerView.f2696G4;
                    if (recyclerView.f2770c5 != i14 && recyclerView.f2766b5) {
                        recyclerView.f2751X3 = null;
                        recyclerView.f2757Z3 = 0;
                        recyclerView.f2754Y3 = recyclerView.f2778e5;
                        recyclerView.f2770c5 = i14;
                        recyclerView.f2766b5 = true;
                    }
                } else {
                    i11 = (zMo1733e && z12) ? recyclerView.f2696G4 * (-1) : recyclerView.f2696G4;
                    if (recyclerView.f2770c5 != i14 && recyclerView.f2766b5) {
                        recyclerView.f2751X3 = null;
                        recyclerView.f2757Z3 = 0;
                        recyclerView.f2754Y3 = recyclerView.f2774d5;
                        recyclerView.f2770c5 = i14;
                        recyclerView.f2766b5 = true;
                    }
                }
                int i15 = i11;
                if (recyclerView.getChildAt(recyclerView.getChildCount() - 1) == null) {
                    return;
                }
                Rect rect = recyclerView.f2842u5;
                if (rect != null && zMo1735f && i15 < 0 && !zM1827n) {
                    recyclerView.m1788K0(0, -(Math.max(rect.top, recyclerView.getPaddingTop()) - recyclerView.getPaddingTop()), false);
                    return;
                }
                if ((i15 < 0 && zM1827n) || (i15 > 0 && zM1825m)) {
                    recyclerView.m1794N0(zMo1733e ? 1 : 2, 1);
                    if (zMo1733e) {
                        i12 = z12 ? -i15 : i15;
                    } else {
                        i12 = 0;
                    }
                    if (recyclerView.m1847y(i12, zMo1735f ? i15 : 0, null, null, 1)) {
                        recyclerView.m1821k(i15);
                    } else {
                        if (zMo1733e) {
                            i13 = z12 ? -i15 : i15;
                        } else {
                            i13 = 0;
                        }
                        recyclerView.m1769A0(i13, zMo1735f ? i15 : 0, -1, -1, null, 0);
                        recyclerView.setScrollState(1);
                    }
                    handlerC0621y.sendEmptyMessageDelayed(0, 0L);
                    return;
                }
                int overScrollMode = recyclerView.getOverScrollMode();
                if (overScrollMode == 0) {
                    z9 = true;
                } else {
                    if (overScrollMode == 1) {
                        Rect rect2 = recyclerView.f2758Z4;
                        int childCount = recyclerView.getChildCount();
                        if (childCount != 0 && (childCount != recyclerView.f2790i2.getItemCount() || recyclerView.getChildAt(0).getTop() < rect2.top || recyclerView.getChildAt(childCount - 1).getBottom() > recyclerView.getHeight() - rect2.bottom)) {
                            z9 = true;
                        }
                    }
                    z9 = false;
                }
                if (z9 && !recyclerView.f2723O4) {
                    if (zMo1733e) {
                        recyclerView.m1774D();
                        recyclerView.m1776E();
                    } else {
                        recyclerView.m1778F();
                        recyclerView.m1772C();
                    }
                    int i16 = recyclerView.f2720N4;
                    if (i16 == 2) {
                        if (zMo1733e) {
                            recyclerView.f2688E2.onAbsorb(10000);
                            if (!recyclerView.f2694G2.isFinished()) {
                                recyclerView.f2694G2.onRelease();
                            }
                        } else {
                            recyclerView.f2691F2.onAbsorb(10000);
                            if (!recyclerView.f2698H2.isFinished()) {
                                recyclerView.f2698H2.onRelease();
                            }
                        }
                    } else if (i16 == 1) {
                        if (zMo1733e) {
                            recyclerView.f2694G2.onAbsorb(10000);
                            if (!recyclerView.f2688E2.isFinished()) {
                                recyclerView.f2688E2.onRelease();
                            }
                        } else {
                            recyclerView.f2698H2.onAbsorb(10000);
                            if (!recyclerView.f2691F2.isFinished()) {
                                recyclerView.f2691F2.onRelease();
                            }
                        }
                    }
                    recyclerView.invalidate();
                    recyclerView.f2723O4 = true;
                }
                if (recyclerView.f2704J2 == 1) {
                    recyclerView.setScrollState(0);
                }
                if (z9 || recyclerView.f2723O4) {
                    return;
                }
                recyclerView.f2723O4 = true;
            }
        }
    }
}
