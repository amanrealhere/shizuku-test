package p534wx;

import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.C2634xdf34517f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7336s;
import p077ct.C3552m;
import p563xu.C12099g;
import p563xu.EnumC12101i;

/* JADX INFO: renamed from: wx.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C11561i implements InterfaceC11562j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44674a;

    /* JADX INFO: renamed from: b */
    public final Object f44675b;

    /* JADX INFO: renamed from: c */
    public final Object f44676c;

    public /* synthetic */ C11561i(int i11, Object obj, Object obj2) {
        this.f44674a = i11;
        this.f44675b = obj;
        this.f44676c = obj2;
    }

    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        switch (this.f44674a) {
            case 0:
                return new C11560h(this);
            case 1:
                C11569q c11569q = (C11569q) this.f44675b;
                ArrayList arrayList = new ArrayList();
                Iterator it = c11569q.iterator();
                while (true) {
                    C3552m c3552m = (C3552m) it;
                    if (!c3552m.hasNext()) {
                        AbstractC7336s.m15787q(arrayList, (C2634xdf34517f) this.f44676c);
                        return arrayList.iterator();
                    }
                    arrayList.add(c3552m.next());
                }
                break;
            default:
                return new C12099g(this);
        }
    }

    public C11561i(File start, EnumC12101i enumC12101i) {
        this.f44674a = 2;
        AbstractC6405j.m14278f(start, "start");
        this.f44675b = start;
        this.f44676c = enumC12101i;
    }
}
