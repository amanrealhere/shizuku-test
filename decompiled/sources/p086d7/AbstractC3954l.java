package p086d7;

import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p187h7.C5349r;
import p606z6.C13066y;

/* JADX INFO: renamed from: d7.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3954l {

    /* JADX INFO: renamed from: a */
    public static final String f20574a;

    static {
        String strM22548g = C13066y.m22548g("WorkConstraintsTracker");
        AbstractC6405j.m14277e(strM22548g, "tagWithPrefix(...)");
        f20574a = strM22548g;
    }

    /* JADX INFO: renamed from: a */
    public static final C0915p1 m11381a(C3953k c3953k, C5349r c5349r, AbstractC6422a dispatcher, InterfaceC3948f listener) {
        AbstractC6405j.m14278f(c3953k, "<this>");
        AbstractC6405j.m14278f(dispatcher, "dispatcher");
        AbstractC6405j.m14278f(listener, "listener");
        return AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(dispatcher), null, null, new C0154r0(c3953k, c5349r, listener, null, 9), 3);
    }
}
