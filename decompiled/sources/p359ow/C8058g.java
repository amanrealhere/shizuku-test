package p359ow;

import java.security.AccessControlException;
import java.util.HashMap;
import p129ew.AbstractC4336w;
import p328nw.InterfaceC7675n;
import p328nw.InterfaceC7677p;
import p334o2.C7783n;
import p489uw.C10469b;
import p489uw.C10470c;
import p532wv.C11523a;
import p578y9.AbstractC12620s1;

/* JADX INFO: renamed from: ow.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C8058g implements InterfaceC7677p {

    /* JADX INFO: renamed from: L */
    public static final boolean f34119L;

    /* JADX INFO: renamed from: M */
    public static final HashMap f34120M;

    /* JADX INFO: renamed from: H */
    public String[] f34121H;

    /* JADX INFO: renamed from: a */
    public int[] f34122a;

    /* JADX INFO: renamed from: b */
    public String f34123b;

    /* JADX INFO: renamed from: c */
    public int f34124c;

    /* JADX INFO: renamed from: d */
    public String[] f34125d;

    /* JADX INFO: renamed from: e */
    public String[] f34126e;

    /* JADX INFO: renamed from: f */
    public String[] f34127f;

    /* JADX INFO: renamed from: s */
    public EnumC8053b f34128s;

    static {
        try {
            f34119L = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f34119L = false;
        }
        HashMap map = new HashMap();
        f34120M = map;
        map.put(AbstractC12620s1.m22154b(new C10470c("kotlin.jvm.internal.KotlinClass")), EnumC8053b.CLASS);
        map.put(AbstractC12620s1.m22154b(new C10470c("kotlin.jvm.internal.KotlinFileFacade")), EnumC8053b.FILE_FACADE);
        map.put(AbstractC12620s1.m22154b(new C10470c("kotlin.jvm.internal.KotlinMultifileClass")), EnumC8053b.MULTIFILE_CLASS);
        map.put(AbstractC12620s1.m22154b(new C10470c("kotlin.jvm.internal.KotlinMultifileClassPart")), EnumC8053b.MULTIFILE_CLASS_PART);
        map.put(AbstractC12620s1.m22154b(new C10470c("kotlin.jvm.internal.KotlinSyntheticClass")), EnumC8053b.SYNTHETIC_CLASS);
    }

    @Override // p328nw.InterfaceC7677p
    /* JADX INFO: renamed from: i */
    public final InterfaceC7675n mo2256i(C10469b c10469b, C11523a c11523a) {
        EnumC8053b enumC8053b;
        C10470c c10470cM19754a = c10469b.m19754a();
        if (c10470cM19754a.equals(AbstractC4336w.f21642a)) {
            return new C8055d(this);
        }
        if (c10470cM19754a.equals(AbstractC4336w.f21656o)) {
            return new C8056e(0, this);
        }
        if (f34119L || this.f34128s != null || (enumC8053b = (EnumC8053b) f34120M.get(c10469b)) == null) {
            return null;
        }
        this.f34128s = enumC8053b;
        return new C7783n(this);
    }
}
