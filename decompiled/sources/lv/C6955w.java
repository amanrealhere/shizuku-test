package lv;

import java.util.HashSet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p202hx.C5511v;
import pw.C8314j0;

/* JADX INFO: renamed from: lv.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C6955w implements Function2 {

    /* JADX INFO: renamed from: b */
    public static final C6955w f30014b = new C6955w(0);

    /* JADX INFO: renamed from: c */
    public static final C6955w f30015c = new C6955w(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30016a;

    public /* synthetic */ C6955w(int i11) {
        this.f30016a = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C5511v deserializeToDescriptor = (C5511v) obj;
        C8314j0 proto = (C8314j0) obj2;
        switch (this.f30016a) {
            case 0:
                HashSet hashSet = C6891d0.f29899d;
                AbstractC6405j.m14278f(deserializeToDescriptor, "$this$deserializeToDescriptor");
                AbstractC6405j.m14278f(proto, "proto");
                break;
            default:
                int i11 = C6959x0.f30025d;
                AbstractC6405j.m14278f(deserializeToDescriptor, "$this$deserializeToDescriptor");
                AbstractC6405j.m14278f(proto, "proto");
                break;
        }
        return deserializeToDescriptor.m13041g(proto, true);
    }
}
