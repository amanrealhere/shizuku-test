package az;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Response;
import p504vm.C10762a;
import p513vy.C10882u;
import p513vy.InterfaceC10883v;
import p624zy.C13219d;
import p624zy.C13224i;

/* JADX INFO: renamed from: az.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C0952g {

    /* JADX INFO: renamed from: a */
    public final C13224i f4009a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f4010b;

    /* JADX INFO: renamed from: c */
    public final int f4011c;

    /* JADX INFO: renamed from: d */
    public final C13219d f4012d;

    /* JADX INFO: renamed from: e */
    public final C10762a f4013e;

    /* JADX INFO: renamed from: f */
    public final int f4014f;

    /* JADX INFO: renamed from: g */
    public final int f4015g;

    /* JADX INFO: renamed from: h */
    public final int f4016h;

    /* JADX INFO: renamed from: i */
    public int f4017i;

    public C0952g(C13224i c13224i, ArrayList arrayList, int i11, C13219d c13219d, C10762a request, int i12, int i13, int i14) {
        AbstractC6405j.m14278f(request, "request");
        this.f4009a = c13224i;
        this.f4010b = arrayList;
        this.f4011c = i11;
        this.f4012d = c13219d;
        this.f4013e = request;
        this.f4014f = i12;
        this.f4015g = i13;
        this.f4016h = i14;
    }

    /* JADX INFO: renamed from: a */
    public static C0952g m2496a(C0952g c0952g, int i11, C13219d c13219d, C10762a c10762a, int i12) {
        if ((i12 & 1) != 0) {
            i11 = c0952g.f4011c;
        }
        int i13 = i11;
        if ((i12 & 2) != 0) {
            c13219d = c0952g.f4012d;
        }
        C13219d c13219d2 = c13219d;
        if ((i12 & 4) != 0) {
            c10762a = c0952g.f4013e;
        }
        C10762a request = c10762a;
        int i14 = c0952g.f4014f;
        int i15 = c0952g.f4015g;
        int i16 = c0952g.f4016h;
        AbstractC6405j.m14278f(request, "request");
        return new C0952g(c0952g.f4009a, c0952g.f4010b, i13, c13219d2, request, i14, i15, i16);
    }

    /* JADX INFO: renamed from: b */
    public final Response m2497b(C10762a request) {
        AbstractC6405j.m14278f(request, "request");
        ArrayList arrayList = this.f4010b;
        int size = arrayList.size();
        int i11 = this.f4011c;
        if (i11 >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f4017i++;
        C13219d c13219d = this.f4012d;
        if (c13219d != null) {
            if (!c13219d.f48459c.m22679b((C10882u) request.f42935c)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i11 - 1) + " must retain the same host and port").toString());
            }
            if (this.f4017i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i11 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i12 = i11 + 1;
        C0952g c0952gM2496a = m2496a(this, i12, null, request, 58);
        InterfaceC10883v interfaceC10883v = (InterfaceC10883v) arrayList.get(i11);
        Response responseMo2483a = interfaceC10883v.mo2483a(c0952gM2496a);
        if (responseMo2483a == null) {
            throw new NullPointerException("interceptor " + interfaceC10883v + " returned null");
        }
        if (c13219d != null && i12 < arrayList.size() && c0952gM2496a.f4017i != 1) {
            throw new IllegalStateException(("network interceptor " + interfaceC10883v + " must call proceed() exactly once").toString());
        }
        if (responseMo2483a.f32781s != null) {
            return responseMo2483a;
        }
        throw new IllegalStateException(("interceptor " + interfaceC10883v + " returned a response with no body").toString());
    }
}
