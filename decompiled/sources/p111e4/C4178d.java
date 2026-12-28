package p111e4;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: e4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4178d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21292a;

    /* JADX INFO: renamed from: b */
    public Object f21293b;

    public /* synthetic */ C4178d(int i11, Object obj) {
        this.f21292a = i11;
        this.f21293b = obj;
    }

    /* JADX INFO: renamed from: b */
    public static C4178d m11576b(int i11, int i12, int i13, int i14, boolean z9) {
        return new C4178d(0, AccessibilityNodeInfo.CollectionItemInfo.obtain(i11, i12, i13, i14, false, z9));
    }

    /* JADX INFO: renamed from: a */
    public String m11577a() {
        Object obj = this.f21293b;
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public String toString() {
        switch (this.f21292a) {
            case 1:
                return this.f21293b.toString();
            default:
                return super.toString();
        }
    }
}
