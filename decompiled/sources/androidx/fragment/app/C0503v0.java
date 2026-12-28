package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
import p133f.C4444a;
import p133f.InterfaceC4445b;

/* JADX INFO: renamed from: androidx.fragment.app.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0503v0 implements InterfaceC4445b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2084a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0441f1 f2085b;

    public /* synthetic */ C0503v0(AbstractC0441f1 abstractC0441f1, int i11) {
        this.f2084a = i11;
        this.f2085b = abstractC0441f1;
    }

    @Override // p133f.InterfaceC4445b
    /* JADX INFO: renamed from: c */
    public final void mo572c(Object obj) {
        switch (this.f2084a) {
            case 0:
                Map map = (Map) obj;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    iArr[i11] = ((Boolean) arrayList.get(i11)).booleanValue() ? 0 : -1;
                }
                AbstractC0441f1 abstractC0441f1 = this.f2085b;
                C0425b1 c0425b1 = (C0425b1) abstractC0441f1.f1859F.pollFirst();
                if (c0425b1 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str = c0425b1.f1817a;
                    int i12 = c0425b1.f1818b;
                    Fragment fragmentM1422c = abstractC0441f1.f1872c.m1422c(str);
                    if (fragmentM1422c == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    } else {
                        fragmentM1422c.onRequestPermissionsResult(i12, strArr, iArr);
                    }
                }
                break;
            case 1:
                C4444a c4444a = (C4444a) obj;
                AbstractC0441f1 abstractC0441f2 = this.f2085b;
                C0425b1 c0425b2 = (C0425b1) abstractC0441f2.f1859F.pollLast();
                if (c0425b2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    String str2 = c0425b2.f1817a;
                    int i13 = c0425b2.f1818b;
                    Fragment fragmentM1422c2 = abstractC0441f2.f1872c.m1422c(str2);
                    if (fragmentM1422c2 == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    } else {
                        fragmentM1422c2.onActivityResult(i13, c4444a.f21964a, c4444a.f21965b);
                    }
                }
                break;
            default:
                C4444a c4444a2 = (C4444a) obj;
                AbstractC0441f1 abstractC0441f3 = this.f2085b;
                C0425b1 c0425b3 = (C0425b1) abstractC0441f3.f1859F.pollFirst();
                if (c0425b3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    String str3 = c0425b3.f1817a;
                    int i14 = c0425b3.f1818b;
                    Fragment fragmentM1422c3 = abstractC0441f3.f1872c.m1422c(str3);
                    if (fragmentM1422c3 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    } else {
                        fragmentM1422c3.onActivityResult(i14, c4444a2.f21964a, c4444a2.f21965b);
                    }
                }
                break;
        }
    }
}
