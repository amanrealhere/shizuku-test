package p003a2;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: a2.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0068z implements InterfaceC0037j0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC0037j0 f143b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0023e0 f144c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f145d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC0037j0 f146e;

    public /* synthetic */ C0068z(InterfaceC0037j0 interfaceC0037j0, C0023e0 c0023e0, int i11, InterfaceC0037j0 interfaceC0037j1, int i12) {
        this.f142a = i12;
        this.f144c = c0023e0;
        this.f145d = i11;
        this.f146e = interfaceC0037j1;
        this.f143b = interfaceC0037j0;
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: a */
    public final Map mo101a() {
        switch (this.f142a) {
            case 0:
                break;
        }
        return this.f143b.mo101a();
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: b */
    public final void mo102b() {
        boolean z9;
        switch (this.f142a) {
            case 0:
                int i11 = this.f145d;
                C0023e0 c0023e0 = this.f144c;
                c0023e0.f68e = i11;
                this.f146e.mo102b();
                Set setEntrySet = c0023e0.f61X.entrySet();
                AbstractC6405j.m14278f(setEntrySet, "<this>");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    InterfaceC0018c1 interfaceC0018c1 = (InterfaceC0018c1) entry.getValue();
                    int iM19938k = c0023e0.f62Y.m19938k(key);
                    if (iM19938k < 0 || iM19938k >= c0023e0.f68e) {
                        interfaceC0018c1.dispose();
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        it.remove();
                    }
                }
                break;
            default:
                int i12 = this.f145d;
                C0023e0 c0023e1 = this.f144c;
                c0023e1.f67d = i12;
                this.f146e.mo102b();
                c0023e1.m73d(c0023e1.f67d);
                break;
        }
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: c */
    public final Function1 mo103c() {
        switch (this.f142a) {
            case 0:
                break;
        }
        return this.f143b.mo103c();
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getHeight() {
        switch (this.f142a) {
            case 0:
                break;
        }
        return this.f143b.getHeight();
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getWidth() {
        switch (this.f142a) {
            case 0:
                break;
        }
        return this.f143b.getWidth();
    }
}
