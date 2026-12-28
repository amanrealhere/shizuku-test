package aw;

import bw.C1215e;
import bw.C1218h;
import com.samsung.android.ocr.AbstractC2834b;
import cw.C3573j;
import cw.InterfaceC3574k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6407l;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p105dw.C4044d;
import p105dw.C4045e;
import rw.AbstractC9242d;
import rw.C9240b;

/* JADX INFO: renamed from: aw.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0859x0 {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ KProperty[] f3867l;

    /* JADX INFO: renamed from: a */
    public final int f3868a;

    /* JADX INFO: renamed from: b */
    public final C0861y0 f3869b;

    /* JADX INFO: renamed from: c */
    public final C0861y0 f3870c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f3871d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f3872e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f3873f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f3874g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f3875h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f3876i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f3877j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f3878k;

    static {
        C6407l c6407l = new C6407l(C0859x0.class, "_hasSetter", "get_hasSetter()Z", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f3867l = new KProperty[]{c6417v.mo14290e(c6407l), AbstractC2834b.m8488e(C0859x0.class, "_hasGetter", "get_hasGetter()Z", 0, c6417v)};
    }

    public C0859x0(String name, int i11, int i12, int i13) {
        int i14;
        AbstractC6405j.m14278f(name, "name");
        this.f3868a = i11;
        C9240b HAS_SETTER = AbstractC9242d.f38118A;
        AbstractC6405j.m14277e(HAS_SETTER, "HAS_SETTER");
        C1218h c1218h = new C1218h(HAS_SETTER);
        C1215e c1215e = C1215e.f5111b;
        int i15 = c1218h.f5115b;
        if (i15 != 1 || (i14 = c1218h.f5116c) != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h, " was passed").toString());
        }
        C9240b HAS_GETTER = AbstractC9242d.f38159z;
        AbstractC6405j.m14277e(HAS_GETTER, "HAS_GETTER");
        C1218h c1218h2 = new C1218h(HAS_GETTER);
        if (c1218h2.f5115b != 1 || c1218h2.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h2, " was passed").toString());
        }
        int i16 = 1 << c1218h2.f5114a;
        C0861y0 c0861y0 = new C0861y0(i12);
        KProperty[] kPropertyArr = f3867l;
        KProperty property = kPropertyArr[1];
        AbstractC6405j.m14278f(property, "property");
        this.f3868a = i16 | this.f3868a;
        this.f3869b = c0861y0;
        KProperty property2 = kPropertyArr[0];
        AbstractC6405j.m14278f(property2, "property");
        this.f3870c = ((((Number) c1215e.get(this)).intValue() >>> c1218h.f5114a) & ((1 << i15) - 1)) == i14 ? new C0861y0(i13) : null;
        this.f3871d = new ArrayList(0);
        this.f3872e = new ArrayList(0);
        new ArrayList(0);
        this.f3873f = new ArrayList();
        this.f3874g = new ArrayList(0);
        this.f3875h = new ArrayList(0);
        this.f3876i = new ArrayList(0);
        this.f3877j = new ArrayList(0);
        InterfaceC3574k.f19404a.getClass();
        List listM10787a = C3573j.m10787a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM10787a, 10));
        Iterator it = listM10787a.iterator();
        while (it.hasNext()) {
            ((C4044d) ((InterfaceC3574k) it.next())).getClass();
            arrayList.add(new C4045e());
        }
        this.f3878k = arrayList;
    }
}
