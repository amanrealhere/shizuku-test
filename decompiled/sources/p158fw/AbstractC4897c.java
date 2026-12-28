package p158fw;

import aq.C0726b0;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import gw.InterfaceC5197h;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p129ew.AbstractC4336w;
import p225iw.C5873f;
import p294lw.InterfaceC6968b;
import p358ov.AbstractC8046p;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p564xv.AbstractC12109d;
import p564xv.C12111e;
import p578y9.AbstractC12620s1;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: fw.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4897c {

    /* JADX INFO: renamed from: a */
    public static final C10473f f23336a = C10473f.m19773e(Contract.MESSAGE);

    /* JADX INFO: renamed from: b */
    public static final C10473f f23337b = C10473f.m19773e("allowedTargets");

    /* JADX INFO: renamed from: c */
    public static final C10473f f23338c = C10473f.m19773e("value");

    /* JADX INFO: renamed from: d */
    public static final Object f23339d = AbstractC7313b0.m15640g(new Pair(AbstractC8046p.f34081t, AbstractC4336w.f21644c), new Pair(AbstractC8046p.f34084w, AbstractC4336w.f21645d), new Pair(AbstractC8046p.f34085x, AbstractC4336w.f21647f));

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static InterfaceC5197h m12359a(C10470c kotlinName, InterfaceC6968b annotationOwner, C0726b0 c11) {
        C12111e c12111eMo15116a;
        AbstractC6405j.m14278f(kotlinName, "kotlinName");
        AbstractC6405j.m14278f(annotationOwner, "annotationOwner");
        AbstractC6405j.m14278f(c11, "c");
        if (kotlinName.equals(AbstractC8046p.f34074m)) {
            C10470c DEPRECATED_ANNOTATION = AbstractC4336w.f21646e;
            AbstractC6405j.m14277e(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            C12111e c12111eMo15116a2 = annotationOwner.mo15116a(DEPRECATED_ANNOTATION);
            if (c12111eMo15116a2 != null) {
                return new C4901g(c12111eMo15116a2, c11);
            }
        }
        C10470c c10470c = (C10470c) f23339d.get(kotlinName);
        if (c10470c == null || (c12111eMo15116a = annotationOwner.mo15116a(c10470c)) == null) {
            return null;
        }
        return m12360b(c11, c12111eMo15116a, false);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5197h m12360b(C0726b0 c11, C12111e annotation, boolean z9) {
        AbstractC6405j.m14278f(annotation, "annotation");
        AbstractC6405j.m14278f(c11, "c");
        C10469b c10469bM21542a = AbstractC12109d.m21542a(AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation.f46045a)));
        C10470c TARGET_ANNOTATION = AbstractC4336w.f21644c;
        AbstractC6405j.m14277e(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (c10469bM21542a.equals(AbstractC12620s1.m22154b(TARGET_ANNOTATION))) {
            return new C4904j(annotation, c11);
        }
        C10470c RETENTION_ANNOTATION = AbstractC4336w.f21645d;
        AbstractC6405j.m14277e(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (c10469bM21542a.equals(AbstractC12620s1.m22154b(RETENTION_ANNOTATION))) {
            return new C4903i(annotation, c11);
        }
        C10470c DOCUMENTED_ANNOTATION = AbstractC4336w.f21647f;
        AbstractC6405j.m14277e(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (c10469bM21542a.equals(AbstractC12620s1.m22154b(DOCUMENTED_ANNOTATION))) {
            return new C4896b(c11, annotation, AbstractC8046p.f34085x);
        }
        C10470c DEPRECATED_ANNOTATION = AbstractC4336w.f21646e;
        AbstractC6405j.m14277e(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (c10469bM21542a.equals(AbstractC12620s1.m22154b(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new C5873f(c11, annotation, z9);
    }
}
