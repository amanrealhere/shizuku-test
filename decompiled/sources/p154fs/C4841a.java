package p154fs;

import com.google.common.util.concurrent.C1728c;
import gt.C5161c;
import gt.C5165g;
import gt.C5166h;
import gt.C5167i;
import is.C5829c;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import ls.C6834a;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.C0076d;
import p008a7.C0154r0;
import p076cs.C3529c;
import p077ct.C3540a;
import p086d7.C3951i;
import p115e8.C4208e;
import p131ey.C4382h0;
import p131ey.C4402o;
import p199hs.AbstractC5464i;
import p199hs.C5465j;
import p199hs.C5466k;
import p199hs.InterfaceC5462g;
import p267ks.C6433f;
import p500v9.C10736h;
import p509vt.C10806c;
import p522w9.AbstractC10951a1;
import p619zr.C13177c;

/* JADX INFO: renamed from: fs.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4841a implements InterfaceC4875u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23199a;

    public /* synthetic */ C4841a(int i11) {
        this.f23199a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x013f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0148  */
    /* JADX WARN: Code duplicated, block: B:43:0x0173  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x01ad -> B:48:0x01b3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public static final java.lang.Object m12327c(p154fs.InterfaceC4868n0 r17, p267ks.C6431d r18, as.C0770b r19, p619zr.C13177c r20, su.AbstractC9529c r21) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p154fs.C4841a.m12327c(fs.n0, ks.d, as.b, zr.c, su.c):java.lang.Object");
    }

    @Override // p154fs.InterfaceC4875u
    /* JADX INFO: renamed from: a */
    public final void mo12328a(Object obj, C13177c scope) throws C1728c {
        AbstractC10951a1 abstractC10951a1;
        C5165g c5165g;
        int i11 = 2;
        int i12 = 0;
        int i13 = 3;
        int i14 = 1;
        Continuation continuation = null;
        switch (this.f23199a) {
            case 0:
                AbstractC6405j.m14278f((C4845c) obj, "plugin");
                AbstractC6405j.m14278f(scope, "scope");
                C5165g c5165g2 = new C5165g("ObservableContent", 0);
                C6433f c6433f = scope.f48407e;
                C5165g reference = C6433f.f28202j;
                ArrayList arrayList = c6433f.f24154a;
                AbstractC6405j.m14278f(reference, "reference");
                if (!c6433f.m12628e(c5165g2)) {
                    int iM12626c = c6433f.m12626c(reference);
                    if (iM12626c == -1) {
                        throw new C1728c("Phase " + reference + " was not registered for this pipeline");
                    }
                    int i15 = iM12626c + 1;
                    int iM15778h = AbstractC7333p.m15778h(arrayList);
                    if (i15 <= iM15778h) {
                        while (true) {
                            Object obj2 = arrayList.get(i15);
                            C5161c c5161c = obj2 instanceof C5161c ? (C5161c) obj2 : null;
                            if (c5161c != null && (abstractC10951a1 = c5161c.f24151b) != null) {
                                C5166h c5166h = abstractC10951a1 instanceof C5166h ? (C5166h) abstractC10951a1 : null;
                                if (c5166h != null && (c5165g = c5166h.f24162a) != null && c5165g.equals(reference)) {
                                    iM12626c = i15;
                                }
                                if (i15 != iM15778h) {
                                    i15++;
                                }
                            }
                        }
                    }
                    arrayList.add(iM12626c + 1, new C5161c(c5165g2, new C5166h(reference)));
                }
                c6433f.m12629f(c5165g2, new C4843b(i13, continuation, i12));
                scope.f48399H.m12629f(C6834a.f29765i, new C3951i(i13, continuation, i14));
                return;
            case 1:
                C4855h plugin = (C4855h) obj;
                AbstractC6405j.m14278f(plugin, "plugin");
                AbstractC6405j.m14278f(scope, "scope");
                scope.f48407e.m12629f(C6433f.f28199g, new C4853g(plugin, null));
                return;
            case 2:
                C4872r plugin2 = (C4872r) obj;
                AbstractC6405j.m14278f(plugin2, "plugin");
                AbstractC6405j.m14278f(scope, "scope");
                scope.f48407e.m12629f(C6433f.f28199g, new C4382h0(plugin2, continuation, i14));
                C5165g c5165g3 = new C5165g("BeforeReceive", 0);
                C6834a c6834a = scope.f48408f;
                C5165g reference2 = C6834a.f29766j;
                c6834a.getClass();
                AbstractC6405j.m14278f(reference2, "reference");
                if (!c6834a.m12628e(c5165g3)) {
                    int iM12626c2 = c6834a.m12626c(reference2);
                    if (iM12626c2 == -1) {
                        throw new C1728c("Phase " + reference2 + " was not registered for this pipeline");
                    }
                    c6834a.f24154a.add(iM12626c2, new C5161c(c5165g3, new C5167i()));
                }
                c6834a.m12629f(c5165g3, new C4382h0(plugin2, continuation, i11));
                C4841a c4841a = C4856h0.f23235b;
                ((C4856h0) AbstractC4876v.m12340a(scope)).f23237a.add(new C4382h0(plugin2, continuation, i13));
                return;
            case 3:
                C4878x plugin3 = (C4878x) obj;
                AbstractC6405j.m14278f(plugin3, "plugin");
                AbstractC6405j.m14278f(scope, "scope");
                scope.f48407e.m12629f(C6433f.f28202j, new C4877w(plugin3, continuation, i12));
                scope.f48408f.m12629f(C6834a.f29768l, new C4877w(plugin3, continuation, i14));
                return;
            case 4:
                C4842a0 plugin4 = (C4842a0) obj;
                AbstractC6405j.m14278f(plugin4, "plugin");
                AbstractC6405j.m14278f(scope, "scope");
                C4841a c4841a2 = C4856h0.f23235b;
                ((C4856h0) AbstractC4876v.m12340a(scope)).f23237a.add(new C3529c(plugin4, scope, continuation, i11));
                return;
            case 5:
                AbstractC6405j.m14278f((C4846c0) obj, "plugin");
                AbstractC6405j.m14278f(scope, "scope");
                scope.f48407e.m12629f(C6433f.f28199g, new C3951i(scope, continuation, i13));
                return;
            case 6:
                C4856h0 plugin5 = (C4856h0) obj;
                AbstractC6405j.m14278f(plugin5, "plugin");
                AbstractC6405j.m14278f(scope, "scope");
                scope.f48407e.m12629f(C6433f.f28203k, new C3529c(plugin5, scope, continuation, i13));
                return;
            default:
                C5466k plugin6 = (C5466k) obj;
                AbstractC6405j.m14278f(plugin6, "plugin");
                AbstractC6405j.m14278f(scope, "scope");
                int i16 = 5;
                scope.f48409s.m12629f(C6433f.f28206n, new C3951i(plugin6, continuation, i16));
                C6834a c6834a2 = scope.f48399H;
                c6834a2.m12629f(C6834a.f29764h, new C3529c(plugin6, (Continuation) null));
                scope.f48408f.m12629f(C6834a.f29766j, new C4382h0(plugin6, continuation, i16));
                if (plugin6.f25196b.m13009a()) {
                    c6834a2.m12629f(C6834a.f29765i, new C4402o(new C5829c(new C0154r0(plugin6, continuation, 22)), scope, continuation, i14));
                    return;
                }
                return;
        }
    }

    @Override // p154fs.InterfaceC4875u
    /* JADX INFO: renamed from: b */
    public final Object mo12329b(Function1 function1) {
        int i11 = 4;
        switch (this.f23199a) {
            case 0:
                return new C4845c();
            case 1:
                return new C4855h(function1);
            case 2:
                C4869o c4869o = new C4869o();
                function1.invoke(c4869o);
                return new C4872r(AbstractC7332o.m15747i0(c4869o.f23262a), AbstractC7332o.m15747i0(c4869o.f23263b), c4869o.f23264c);
            case 3:
                C0076d c0076d = new C0076d(15);
                function1.invoke(c0076d);
                return new C4878x((LinkedHashSet) c0076d.f178b, (LinkedHashMap) c0076d.f179c, (Charset) c0076d.f180d);
            case 4:
                function1.invoke(new C10736h(i11));
                return new C4842a0();
            case 5:
                return new C4846c0();
            case 6:
                function1.invoke(new C10806c((byte) 0, i11));
                return new C4856h0();
            default:
                C5465j c5465j = new C5465j();
                function1.invoke(c5465j);
                InterfaceC5462g c4208e = c5465j.f25191c;
                if (c4208e == null) {
                    int i12 = AbstractC5464i.f25188a;
                    c4208e = new C4208e(15);
                }
                return new C5466k(c4208e, c5465j.f25192d, c5465j.f25189a, c5465j.f25190b);
        }
    }

    @Override // p154fs.InterfaceC4875u
    public final C3540a getKey() {
        switch (this.f23199a) {
            case 0:
                return C4845c.f23210b;
            case 1:
                return C4855h.f23233c;
            case 2:
                return C4872r.f23274e;
            case 3:
                return C4878x.f23291e;
            case 4:
                return C4842a0.f23201b;
            case 5:
                return C4846c0.f23212b;
            case 6:
                return C4856h0.f23236c;
            default:
                return C5466k.f25194f;
        }
    }
}
