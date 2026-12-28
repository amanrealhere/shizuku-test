package gq;

import io.grpc.ClientInterceptor;
import iq.C5825a;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.C8610b;

/* JADX INFO: renamed from: gq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5148b implements ClientInterceptor {

    /* JADX INFO: renamed from: a */
    public final C5825a f24110a;

    /* JADX INFO: renamed from: b */
    public final String f24111b;

    /* JADX INFO: renamed from: c */
    public final String f24112c;

    /* JADX INFO: renamed from: d */
    public final Map f24113d;

    public C5148b(C5825a c5825a, String str, String str2, Map map) {
        this.f24110a = c5825a;
        this.f24111b = str;
        this.f24112c = str2;
        this.f24113d = map;
    }

    @Override // io.grpc.ClientInterceptor
    /* JADX INFO: renamed from: a */
    public final AbstractC8618d mo12323a(C7480a method, C8610b callOptions, AbstractC8618d next) {
        AbstractC6405j.m14278f(method, "method");
        AbstractC6405j.m14278f(callOptions, "callOptions");
        AbstractC6405j.m14278f(next, "next");
        String str = method.f31295b;
        AbstractC6405j.m14277e(str, "getFullMethodName(...)");
        Set set = Collections.EMPTY_SET;
        AbstractC6405j.m14277e(set, "emptySet(...)");
        Set set2 = (Set) this.f24113d.getOrDefault(str, set);
        return new C5147a(method, callOptions, next, this.f24110a, this.f24111b, this.f24112c, set2);
    }
}
