package p217ib;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p183h3.AbstractC5299c;
import p522w9.AbstractC11065g1;
import p545x9.AbstractC11660a6;

/* JADX INFO: renamed from: ib.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5671b extends AbstractC11065g1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25798a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC5299c f25799b;

    public /* synthetic */ C5671b(AbstractC5299c abstractC5299c, int i11) {
        this.f25798a = i11;
        this.f25799b = abstractC5299c;
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: a */
    public final int mo13191a(View view, int i11) {
        int iM13199a;
        int i12;
        switch (this.f25798a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f25799b;
                C5670a c5670a = sideSheetBehavior.f7153a;
                switch (c5670a.f25796a) {
                    case 0:
                        iM13199a = -c5670a.f25797b.f7150X;
                        break;
                    default:
                        iM13199a = c5670a.m13199a();
                        break;
                }
                C5670a c5670a2 = sideSheetBehavior.f7153a;
                switch (c5670a2.f25796a) {
                    case 0:
                        i12 = c5670a2.f25797b.f7149V1;
                        break;
                    default:
                        i12 = c5670a2.f25797b.f7151Y;
                        break;
                }
                return AbstractC11660a6.m20947b(i11, iM13199a, i12);
            default:
                return view.getLeft();
        }
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: b */
    public final int mo13192b(View view, int i11) {
        switch (this.f25798a) {
            case 0:
                return view.getTop();
            default:
                return AbstractC11660a6.m20947b(i11, ((BottomSheetBehavior) this.f25799b).m3699z(), mo13202d());
        }
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: c */
    public int mo13193c(View view) {
        switch (this.f25798a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f25799b;
                return sideSheetBehavior.f7150X + sideSheetBehavior.f7149V1;
            default:
                return super.mo13193c(view);
        }
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: d */
    public int mo13202d() {
        switch (this.f25798a) {
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f25799b;
                return bottomSheetBehavior.f7028A2 ? bottomSheetBehavior.f7044N2 : bottomSheetBehavior.f7084y2;
            default:
                return super.mo13202d();
        }
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: f */
    public final void mo13195f(int i11) {
        switch (this.f25798a) {
            case 0:
                if (i11 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f25799b;
                    if (sideSheetBehavior.f7166s) {
                        sideSheetBehavior.m3724t(1);
                    }
                }
                break;
            default:
                if (i11 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f25799b;
                    if (bottomSheetBehavior.f7030C2) {
                        bottomSheetBehavior.m3686E(1);
                    }
                }
                break;
        }
    }

    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: g */
    public final void mo13196g(View view, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f25798a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f25799b;
                WeakReference weakReference = sideSheetBehavior.f7160i2;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    C5670a c5670a = sideSheetBehavior.f7153a;
                    int left = view.getLeft();
                    int right = view.getRight();
                    switch (c5670a.f25796a) {
                        case 0:
                            if (left <= c5670a.f25797b.f7151Y) {
                                marginLayoutParams.leftMargin = right;
                            }
                            break;
                        default:
                            int i13 = c5670a.f25797b.f7151Y;
                            if (left <= i13) {
                                marginLayoutParams.rightMargin = i13 - left;
                            }
                            break;
                    }
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f7164m2;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                C5670a c5670a2 = sideSheetBehavior.f7153a;
                switch (c5670a2.f25796a) {
                    case 0:
                        c5670a2.m13200b();
                        c5670a2.m13199a();
                        break;
                    default:
                        int i14 = c5670a2.f25797b.f7151Y;
                        c5670a2.m13199a();
                        break;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw AbstractC2834b.m8490g(it);
                }
                return;
            default:
                ((BottomSheetBehavior) this.f25799b).m3698w(i12);
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0100  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x012d  */
    /* JADX WARN: Code duplicated, block: B:72:0x012f  */
    /* JADX WARN: Code duplicated, block: B:83:0x016a  */
    /* JADX WARN: Code duplicated, block: B:84:0x016c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a2  */
    /* JADX WARN: Failed to find 'out' block for switch in B:57:0x00f8. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:68:0x0112. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:78:0x0150. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:92:0x018c. Please report as an issue. */
    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: h */
    public final void mo13197h(View view, float f11, float f12) {
        boolean z9;
        int i11;
        boolean z11;
        boolean z12;
        boolean z13;
        switch (this.f25798a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f25799b;
                switch (sideSheetBehavior.f7153a.f25796a) {
                    case 0:
                        if (f11 <= 0.0f) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        break;
                    default:
                        if (f11 >= 0.0f) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        break;
                }
                if (!z9) {
                    C5670a c5670a = sideSheetBehavior.f7153a;
                    switch (c5670a.f25796a) {
                        case 0:
                            float left = view.getLeft();
                            SideSheetBehavior sideSheetBehavior2 = c5670a.f25797b;
                            float fAbs = Math.abs((sideSheetBehavior2.f7148Q * f11) + left);
                            sideSheetBehavior2.getClass();
                            if (fAbs <= 0.5f) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            break;
                        default:
                            float right = view.getRight();
                            SideSheetBehavior sideSheetBehavior3 = c5670a.f25797b;
                            float fAbs2 = Math.abs((sideSheetBehavior3.f7148Q * f11) + right);
                            sideSheetBehavior3.getClass();
                            if (fAbs2 <= 0.5f) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            break;
                    }
                    if (z11) {
                        switch (sideSheetBehavior.f7153a.f25796a) {
                            case 0:
                                if (Math.abs(f11) > Math.abs(f12) && Math.abs(f11) > 500) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                break;
                            default:
                                if (Math.abs(f11) > Math.abs(f12) && Math.abs(f11) > 500) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                break;
                        }
                        if (!z12) {
                            C5670a c5670a2 = sideSheetBehavior.f7153a;
                            switch (c5670a2.f25796a) {
                                case 0:
                                    if (view.getRight() >= (c5670a2.m13199a() - c5670a2.m13200b()) / 2) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    break;
                                default:
                                    if (view.getLeft() <= (c5670a2.m13199a() + c5670a2.f25797b.f7151Y) / 2) {
                                        z13 = false;
                                    } else {
                                        z13 = true;
                                    }
                                    break;
                            }
                            if (z13) {
                            }
                        }
                    } else if (f11 == 0.0f || Math.abs(f11) <= Math.abs(f12)) {
                        int left2 = view.getLeft();
                        i11 = Math.abs(left2 - sideSheetBehavior.f7153a.m13199a()) < Math.abs(left2 - sideSheetBehavior.f7153a.m13200b()) ? 3 : 5;
                    }
                }
                sideSheetBehavior.m3726v(view, i11, true);
                break;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f25799b;
                int i12 = 6;
                if (f12 < 0.0f) {
                    if (bottomSheetBehavior.f7061b) {
                        i12 = 3;
                    } else {
                        int top = view.getTop();
                        SystemClock.uptimeMillis();
                        bottomSheetBehavior.getClass();
                        if (top <= bottomSheetBehavior.f7082w2) {
                            i12 = 3;
                        }
                    }
                } else if (bottomSheetBehavior.f7028A2 && bottomSheetBehavior.m3687F(view, f12)) {
                    if (Math.abs(f11) < Math.abs(f12) && f12 > bottomSheetBehavior.f7063d) {
                        i12 = 5;
                    } else if (view.getTop() > (bottomSheetBehavior.m3699z() + bottomSheetBehavior.f7044N2) / 2) {
                        i12 = 5;
                    } else if (bottomSheetBehavior.f7061b || Math.abs(view.getTop() - bottomSheetBehavior.m3699z()) < Math.abs(view.getTop() - bottomSheetBehavior.f7082w2)) {
                        i12 = 3;
                    }
                } else if (f12 == 0.0f || Math.abs(f11) > Math.abs(f12)) {
                    int top2 = view.getTop();
                    if (!bottomSheetBehavior.f7061b) {
                        int i13 = bottomSheetBehavior.f7082w2;
                        if (top2 < i13) {
                            if (top2 < Math.abs(top2 - bottomSheetBehavior.f7084y2)) {
                                i12 = 3;
                            } else {
                                bottomSheetBehavior.getClass();
                            }
                        } else if (Math.abs(top2 - i13) < Math.abs(top2 - bottomSheetBehavior.f7084y2)) {
                            bottomSheetBehavior.getClass();
                        } else {
                            i12 = 4;
                        }
                    } else if (Math.abs(top2 - bottomSheetBehavior.f7081v2) < Math.abs(top2 - bottomSheetBehavior.f7084y2)) {
                        i12 = 3;
                    } else {
                        i12 = 4;
                    }
                } else if (bottomSheetBehavior.f7061b) {
                    i12 = 4;
                } else {
                    int top3 = view.getTop();
                    if (Math.abs(top3 - bottomSheetBehavior.f7082w2) < Math.abs(top3 - bottomSheetBehavior.f7084y2)) {
                        bottomSheetBehavior.getClass();
                    } else {
                        i12 = 4;
                    }
                }
                bottomSheetBehavior.getClass();
                bottomSheetBehavior.m3688G(view, i12, true);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    @Override // p522w9.AbstractC11065g1
    /* JADX INFO: renamed from: i */
    public final boolean mo13198i(View view, int i11) {
        WeakReference weakReference;
        WeakReference weakReference2;
        switch (this.f25798a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f25799b;
                return (sideSheetBehavior.f7145H == 1 || (weakReference = sideSheetBehavior.f7159h2) == null || weakReference.get() != view) ? false : true;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f25799b;
                int i12 = bottomSheetBehavior.f7033F2;
                if (i12 != 1 && !bottomSheetBehavior.f7052U2) {
                    if (i12 == 3 && bottomSheetBehavior.f7050S2 == i11) {
                        WeakReference weakReference3 = bottomSheetBehavior.f7046P2;
                        View view2 = weakReference3 != null ? (View) weakReference3.get() : null;
                        if (view2 == null || !view2.canScrollVertically(-1)) {
                            SystemClock.uptimeMillis();
                            weakReference2 = bottomSheetBehavior.f7045O2;
                            if (weakReference2 == null) {
                            }
                        }
                    } else {
                        SystemClock.uptimeMillis();
                        weakReference2 = bottomSheetBehavior.f7045O2;
                        if (weakReference2 == null && weakReference2.get() == view) {
                            return true;
                        }
                    }
                }
                return false;
        }
    }
}
