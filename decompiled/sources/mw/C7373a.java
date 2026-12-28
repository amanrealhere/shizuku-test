package mw;

import com.google.protobuf.C1832g6;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p360ox.InterfaceC8062d;

/* JADX INFO: renamed from: mw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7373a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30973a = 1;

    /* JADX INFO: renamed from: b */
    public final List f30974b;

    public C7373a(List list, C1832g6 c1832g6) {
        this.f30974b = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f30973a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                for (InterfaceC8062d interfaceC8062d : this.f30974b) {
                    AbstractC6405j.m14278f(interfaceC8062d, "<this>");
                    AbstractC7022x abstractC7022xM15145g = AbstractC6979c.m15145g((AbstractC7022x) interfaceC8062d);
                    if (abstractC7022xM15145g != null) {
                        arrayList.add(abstractC7022xM15145g);
                    }
                }
                return arrayList;
            default:
                return this.f30974b;
        }
    }

    public C7373a(List list) {
        this.f30974b = list;
    }
}
