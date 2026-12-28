package p083d4;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p004a3.C0080h;
import p301m3.C7141d;
import p403qr.C8642l;

/* JADX INFO: renamed from: d4.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3917w0 extends WindowInsetsAnimation.Callback {

    /* JADX INFO: renamed from: a */
    public final AbstractC3915v0 f20498a;

    /* JADX INFO: renamed from: b */
    public List f20499b;

    /* JADX INFO: renamed from: c */
    public ArrayList f20500c;

    /* JADX INFO: renamed from: d */
    public final HashMap f20501d;

    public C3917w0(AbstractC3915v0 abstractC3915v0) {
        super(abstractC3915v0.f20496a);
        this.f20501d = new HashMap();
        this.f20498a = abstractC3915v0;
    }

    /* JADX INFO: renamed from: a */
    public final C3919x0 m11346a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.f20501d;
        C3919x0 c3919x0 = (C3919x0) map.get(windowInsetsAnimation);
        if (c3919x0 != null) {
            return c3919x0;
        }
        C3919x0 c3919x1 = new C3919x0();
        c3919x1.f20507a = new C8642l(10, new WindowInsetsAnimation(0, null, 0L));
        c3919x1.f20507a = new C8642l(10, windowInsetsAnimation);
        map.put(windowInsetsAnimation, c3919x1);
        return c3919x1;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f20498a.mo11342j(m11346a(windowInsetsAnimation));
        this.f20501d.remove(windowInsetsAnimation);
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f20498a.mo11343l(m11346a(windowInsetsAnimation));
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f20500c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f20500c = arrayList2;
            this.f20499b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            C3919x0 c3919x0M11346a = m11346a(windowInsetsAnimation);
            ((WindowInsetsAnimation) c3919x0M11346a.f20507a.f36396b).setFraction(windowInsetsAnimation.getFraction());
            this.f20500c.add(c3919x0M11346a);
        }
        return this.f20498a.mo11344m(C3896m1.m11308f(null, windowInsets), this.f20499b).m11313e();
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        C0080h c0080hMo11345n = this.f20498a.mo11345n(m11346a(windowInsetsAnimation), new C0080h(bounds));
        c0080hMo11345n.getClass();
        return new WindowInsetsAnimation.Bounds(((C7141d) c0080hMo11345n.f202b).m15479d(), ((C7141d) c0080hMo11345n.f203c).m15479d());
    }
}
