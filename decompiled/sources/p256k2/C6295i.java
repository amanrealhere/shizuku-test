package p256k2;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7333p;
import p010a9.C0179d;

/* JADX INFO: renamed from: k2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C6295i extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f27792b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0179d f27793c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6295i(C0179d c0179d, int i11) {
        super(0);
        this.f27792b = i11;
        this.f27793c = c0179d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        Object obj2;
        switch (this.f27792b) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f27793c.f527f;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fM14571a = ((C6297k) obj3).f27801a.f36819L.m14571a();
                    int iM15778h = AbstractC7333p.m15778h(arrayList);
                    int i11 = 1;
                    if (1 <= iM15778h) {
                        while (true) {
                            Object obj4 = arrayList.get(i11);
                            float fM14571a2 = ((C6297k) obj4).f27801a.f36819L.m14571a();
                            if (Float.compare(fM14571a, fM14571a2) < 0) {
                                obj3 = obj4;
                                fM14571a = fM14571a2;
                            }
                            if (i11 != iM15778h) {
                                i11++;
                            }
                        }
                    }
                    obj = obj3;
                }
                C6297k c6297k = (C6297k) obj;
                return Float.valueOf(c6297k != null ? c6297k.f27801a.f36819L.m14571a() : 0.0f);
            default:
                ArrayList arrayList2 = (ArrayList) this.f27793c.f527f;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fMo431d = ((C6297k) obj5).f27801a.mo431d();
                    int iM15778h2 = AbstractC7333p.m15778h(arrayList2);
                    int i12 = 1;
                    if (1 <= iM15778h2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i12);
                            float fMo431d2 = ((C6297k) obj6).f27801a.mo431d();
                            if (Float.compare(fMo431d, fMo431d2) < 0) {
                                obj5 = obj6;
                                fMo431d = fMo431d2;
                            }
                            if (i12 != iM15778h2) {
                                i12++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                C6297k c6297k2 = (C6297k) obj2;
                return Float.valueOf(c6297k2 != null ? c6297k2.f27801a.mo431d() : 0.0f);
        }
    }
}
