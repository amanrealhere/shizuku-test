package p086d7;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p010a9.C0179d;
import p114e7.C4200c;
import p114e7.C4202e;
import p114e7.C4203f;
import p114e7.InterfaceC4201d;
import p141f7.AbstractC4628f;
import p141f7.C4623a;

/* JADX INFO: renamed from: d7.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3953k {

    /* JADX INFO: renamed from: a */
    public final ArrayList f20573a;

    public C3953k(int i11) {
        this.f20573a = new ArrayList(i11);
    }

    /* JADX INFO: renamed from: a */
    public void m11379a(Object obj) {
        this.f20573a.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m11380b(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z9 = obj instanceof Object[];
        ArrayList arrayList = this.f20573a;
        if (z9) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
    }

    public C3953k(C0179d trackers) {
        AbstractC6405j.m14278f(trackers, "trackers");
        C4200c c4200c = new C4200c((AbstractC4628f) trackers.f524c, 0);
        C4200c c4200c2 = new C4200c((C4623a) trackers.f525d);
        C4200c c4200c3 = new C4200c((AbstractC4628f) trackers.f527f, 4);
        AbstractC4628f abstractC4628f = (AbstractC4628f) trackers.f526e;
        C4200c c4200c4 = new C4200c(abstractC4628f, 2);
        C4200c c4200c5 = new C4200c(abstractC4628f, 3);
        C4203f c4203f = new C4203f(abstractC4628f);
        C4202e c4202e = new C4202e(abstractC4628f);
        Context context = (Context) trackers.f523b;
        String str = AbstractC3954l.f20574a;
        AbstractC6405j.m14278f(context, "context");
        Object systemService = context.getSystemService("connectivity");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f20573a = AbstractC7329l.m15704u(new InterfaceC4201d[]{c4200c, c4200c2, c4200c3, c4200c4, c4200c5, c4203f, c4202e, new C3946d((ConnectivityManager) systemService)});
    }
}
