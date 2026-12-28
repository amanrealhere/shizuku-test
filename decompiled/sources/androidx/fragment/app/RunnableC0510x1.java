package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;

/* JADX INFO: renamed from: androidx.fragment.app.x1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0510x1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2092a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f2093b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f2094c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f2095d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ArrayList f2096e;

    public RunnableC0510x1(int i11, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f2092a = i11;
        this.f2093b = arrayList;
        this.f2094c = arrayList2;
        this.f2095d = arrayList3;
        this.f2096e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i11 = 0; i11 < this.f2092a; i11++) {
            View view = (View) this.f2093b.get(i11);
            String str = (String) this.f2094c.get(i11);
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            AbstractC3880h0.m11280j(view, str);
            AbstractC3880h0.m11280j((View) this.f2095d.get(i11), (String) this.f2096e.get(i11));
        }
    }
}
