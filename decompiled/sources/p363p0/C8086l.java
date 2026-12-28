package p363p0;

import android.content.Context;
import android.view.ViewGroup;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p271kx.C6455o;

/* JADX INFO: renamed from: p0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C8086l extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final int f34189a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f34190b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f34191c;

    /* JADX INFO: renamed from: d */
    public final C6455o f34192d;

    /* JADX INFO: renamed from: e */
    public int f34193e;

    public C8086l(Context context) {
        super(context);
        this.f34189a = 5;
        ArrayList arrayList = new ArrayList();
        this.f34190b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f34191c = arrayList2;
        this.f34192d = new C6455o(22);
        setClipChildren(false);
        C8088n c8088n = new C8088n(context);
        addView(c8088n);
        arrayList.add(c8088n);
        arrayList2.add(c8088n);
        this.f34193e = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    public final C8088n m17171a(InterfaceC8087m interfaceC8087m) {
        C6455o c6455o = this.f34192d;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c6455o.f28242b;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) c6455o.f28242b;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) c6455o.f28243c;
        C8088n c8088n = (C8088n) linkedHashMap.get(interfaceC8087m);
        if (c8088n != null) {
            return c8088n;
        }
        ArrayList arrayList = this.f34191c;
        AbstractC6405j.m14278f(arrayList, "<this>");
        C8088n c8088n2 = (C8088n) (arrayList.isEmpty() ? null : arrayList.remove(0));
        if (c8088n2 == null) {
            int i11 = this.f34193e;
            ArrayList arrayList2 = this.f34190b;
            if (i11 > AbstractC7333p.m15778h(arrayList2)) {
                c8088n2 = new C8088n(getContext());
                addView(c8088n2);
                arrayList2.add(c8088n2);
            } else {
                c8088n2 = (C8088n) arrayList2.get(this.f34193e);
                InterfaceC8087m interfaceC8087m2 = (InterfaceC8087m) linkedHashMap3.get(c8088n2);
                if (interfaceC8087m2 != null) {
                    interfaceC8087m2.mo17163x();
                    C8088n c8088n3 = (C8088n) linkedHashMap2.get(interfaceC8087m2);
                    if (c8088n3 != null) {
                    }
                    linkedHashMap2.remove(interfaceC8087m2);
                    c8088n2.m17174c();
                }
            }
            int i12 = this.f34193e;
            if (i12 < this.f34189a - 1) {
                this.f34193e = i12 + 1;
            } else {
                this.f34193e = 0;
            }
        }
        linkedHashMap2.put(interfaceC8087m, c8088n2);
        linkedHashMap3.put(c8088n2, interfaceC8087m);
        return c8088n2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
