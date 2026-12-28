package p083d4;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: renamed from: d4.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3882i {

    /* JADX INFO: renamed from: a */
    public ViewParent f20447a;

    /* JADX INFO: renamed from: b */
    public ViewParent f20448b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f20449c;

    /* JADX INFO: renamed from: d */
    public boolean f20450d;

    /* JADX INFO: renamed from: e */
    public int[] f20451e;

    public C3882i(ViewGroup viewGroup) {
        this.f20449c = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11283a(float f11, float f12, boolean z9) {
        ViewParent viewParentM11287e;
        if (this.f20450d && (viewParentM11287e = m11287e(0)) != null) {
            try {
                return viewParentM11287e.onNestedFling(this.f20449c, f11, f12, z9);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM11287e + " does not implement interface method onNestedFling", e2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11284b(float f11, float f12) {
        ViewParent viewParentM11287e;
        if (this.f20450d && (viewParentM11287e = m11287e(0)) != null) {
            try {
                return viewParentM11287e.onNestedPreFling(this.f20449c, f11, f12);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM11287e + " does not implement interface method onNestedPreFling", e2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11285c(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        ViewParent viewParentM11287e;
        int i14;
        int i15;
        int[] iArr3;
        if (!this.f20450d || (viewParentM11287e = m11287e(i13)) == null) {
            return false;
        }
        if (i11 == 0 && i12 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f20449c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i14 = iArr2[0];
            i15 = iArr2[1];
        } else {
            i14 = 0;
            i15 = 0;
        }
        if (iArr == null) {
            if (this.f20451e == null) {
                this.f20451e = new int[2];
            }
            iArr3 = this.f20451e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (viewParentM11287e instanceof InterfaceC3885j) {
            ((InterfaceC3885j) viewParentM11287e).onNestedPreScroll(viewGroup, i11, i12, iArr3, i13);
            viewGroup = viewGroup;
        } else if (i13 == 0) {
            try {
                viewParentM11287e.onNestedPreScroll(viewGroup, i11, i12, iArr3);
            } catch (AbstractMethodError e2) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM11287e + " does not implement interface method onNestedPreScroll", e2);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i14;
            iArr2[1] = iArr2[1] - i15;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11286d(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        ViewParent viewParentM11287e;
        int i16;
        int i17;
        int[] iArr3;
        if (this.f20450d && (viewParentM11287e = m11287e(i15)) != null) {
            if (i11 != 0 || i12 != 0 || i13 != 0 || i14 != 0) {
                ViewGroup viewGroup = this.f20449c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i16 = iArr[0];
                    i17 = iArr[1];
                } else {
                    i16 = 0;
                    i17 = 0;
                }
                if (iArr2 == null) {
                    if (this.f20451e == null) {
                        this.f20451e = new int[2];
                    }
                    int[] iArr4 = this.f20451e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentM11287e instanceof InterfaceC3888k) {
                    ((InterfaceC3888k) viewParentM11287e).onNestedScroll(viewGroup, i11, i12, i13, i14, i15, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i13;
                    iArr3[1] = iArr3[1] + i14;
                    if (viewParentM11287e instanceof InterfaceC3885j) {
                        ((InterfaceC3885j) viewParentM11287e).onNestedScroll(viewGroup, i11, i12, i13, i14, i15);
                    } else if (i15 == 0) {
                        try {
                            viewParentM11287e.onNestedScroll(viewGroup, i11, i12, i13, i14);
                        } catch (AbstractMethodError e2) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentM11287e + " does not implement interface method onNestedScroll", e2);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i16;
                    iArr[1] = iArr[1] - i17;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final ViewParent m11287e(int i11) {
        if (i11 == 0) {
            return this.f20447a;
        }
        if (i11 != 1) {
            return null;
        }
        return this.f20448b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m11288f(int i11, int i12) {
        boolean zOnStartNestedScroll;
        if (m11287e(i12) != null) {
            return true;
        }
        if (this.f20450d) {
            View view = this.f20449c;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z9 = parent instanceof InterfaceC3885j;
                if (z9) {
                    zOnStartNestedScroll = ((InterfaceC3885j) parent).onStartNestedScroll(view2, view, i11, i12);
                } else if (i12 == 0) {
                    try {
                        zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i11);
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e2);
                        zOnStartNestedScroll = false;
                    }
                } else {
                    zOnStartNestedScroll = false;
                }
                if (zOnStartNestedScroll) {
                    if (i12 == 0) {
                        this.f20447a = parent;
                    } else if (i12 == 1) {
                        this.f20448b = parent;
                    }
                    if (z9) {
                        ((InterfaceC3885j) parent).onNestedScrollAccepted(view2, view, i11, i12);
                    } else if (i12 == 0) {
                        try {
                            parent.onNestedScrollAccepted(view2, view, i11);
                        } catch (AbstractMethodError e11) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e11);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m11289g(int i11) {
        ViewParent viewParentM11287e = m11287e(i11);
        if (viewParentM11287e != null) {
            boolean z9 = viewParentM11287e instanceof InterfaceC3885j;
            ViewGroup viewGroup = this.f20449c;
            if (z9) {
                ((InterfaceC3885j) viewParentM11287e).onStopNestedScroll(viewGroup, i11);
            } else if (i11 == 0) {
                try {
                    viewParentM11287e.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e2) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentM11287e + " does not implement interface method onStopNestedScroll", e2);
                }
            }
            if (i11 == 0) {
                this.f20447a = null;
            } else {
                if (i11 != 1) {
                    return;
                }
                this.f20448b = null;
            }
        }
    }
}
