package p087d8;

import aq.C0726b0;
import java.util.List;
import java.util.Locale;
import p004a3.AbstractC0073a;
import p010a9.C0179d;
import p031b8.C1078a;
import p031b8.C1079b;
import p031b8.C1082e;
import p048c8.EnumC1584h;
import p115e8.C4206c;
import p498v7.C10703i;

/* JADX INFO: renamed from: d8.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3963i {

    /* JADX INFO: renamed from: a */
    public final List f20620a;

    /* JADX INFO: renamed from: b */
    public final C10703i f20621b;

    /* JADX INFO: renamed from: c */
    public final String f20622c;

    /* JADX INFO: renamed from: d */
    public final long f20623d;

    /* JADX INFO: renamed from: e */
    public final EnumC3961g f20624e;

    /* JADX INFO: renamed from: f */
    public final long f20625f;

    /* JADX INFO: renamed from: g */
    public final String f20626g;

    /* JADX INFO: renamed from: h */
    public final List f20627h;

    /* JADX INFO: renamed from: i */
    public final C1082e f20628i;

    /* JADX INFO: renamed from: j */
    public final int f20629j;

    /* JADX INFO: renamed from: k */
    public final int f20630k;

    /* JADX INFO: renamed from: l */
    public final int f20631l;

    /* JADX INFO: renamed from: m */
    public final float f20632m;

    /* JADX INFO: renamed from: n */
    public final float f20633n;

    /* JADX INFO: renamed from: o */
    public final float f20634o;

    /* JADX INFO: renamed from: p */
    public final float f20635p;

    /* JADX INFO: renamed from: q */
    public final C1078a f20636q;

    /* JADX INFO: renamed from: r */
    public final C0726b0 f20637r;

    /* JADX INFO: renamed from: s */
    public final C1079b f20638s;

    /* JADX INFO: renamed from: t */
    public final List f20639t;

    /* JADX INFO: renamed from: u */
    public final EnumC3962h f20640u;

    /* JADX INFO: renamed from: v */
    public final boolean f20641v;

    /* JADX INFO: renamed from: w */
    public final C4206c f20642w;

    /* JADX INFO: renamed from: x */
    public final C0179d f20643x;

    /* JADX INFO: renamed from: y */
    public final EnumC1584h f20644y;

    public C3963i(List list, C10703i c10703i, String str, long j11, EnumC3961g enumC3961g, long j12, String str2, List list2, C1082e c1082e, int i11, int i12, int i13, float f11, float f12, float f13, float f14, C1078a c1078a, C0726b0 c0726b0, List list3, EnumC3962h enumC3962h, C1079b c1079b, boolean z9, C4206c c4206c, C0179d c0179d, EnumC1584h enumC1584h) {
        this.f20620a = list;
        this.f20621b = c10703i;
        this.f20622c = str;
        this.f20623d = j11;
        this.f20624e = enumC3961g;
        this.f20625f = j12;
        this.f20626g = str2;
        this.f20627h = list2;
        this.f20628i = c1082e;
        this.f20629j = i11;
        this.f20630k = i12;
        this.f20631l = i13;
        this.f20632m = f11;
        this.f20633n = f12;
        this.f20634o = f13;
        this.f20635p = f14;
        this.f20636q = c1078a;
        this.f20637r = c0726b0;
        this.f20639t = list3;
        this.f20640u = enumC3962h;
        this.f20638s = c1079b;
        this.f20641v = z9;
        this.f20642w = c4206c;
        this.f20643x = c0179d;
        this.f20644y = enumC1584h;
    }

    /* JADX INFO: renamed from: a */
    public final String m11397a(String str) {
        int i11;
        StringBuilder sbM170v = AbstractC0073a.m170v(str);
        sbM170v.append(this.f20622c);
        sbM170v.append("\n");
        long j11 = this.f20625f;
        C10703i c10703i = this.f20621b;
        C3963i c3963i = (C3963i) c10703i.f42705i.get(j11);
        if (c3963i != null) {
            sbM170v.append("\t\tParents: ");
            sbM170v.append(c3963i.f20622c);
            for (C3963i c3963i2 = (C3963i) c10703i.f42705i.get(c3963i.f20625f); c3963i2 != null; c3963i2 = (C3963i) c10703i.f42705i.get(c3963i2.f20625f)) {
                sbM170v.append("->");
                sbM170v.append(c3963i2.f20622c);
            }
            sbM170v.append(str);
            sbM170v.append("\n");
        }
        List list = this.f20627h;
        if (!list.isEmpty()) {
            sbM170v.append(str);
            sbM170v.append("\tMasks: ");
            sbM170v.append(list.size());
            sbM170v.append("\n");
        }
        int i12 = this.f20629j;
        if (i12 != 0 && (i11 = this.f20630k) != 0) {
            sbM170v.append(str);
            sbM170v.append("\tBackground: ");
            sbM170v.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i12), Integer.valueOf(i11), Integer.valueOf(this.f20631l)));
        }
        List list2 = this.f20620a;
        if (!list2.isEmpty()) {
            sbM170v.append(str);
            sbM170v.append("\tShapes:\n");
            for (Object obj : list2) {
                sbM170v.append(str);
                sbM170v.append("\t\t");
                sbM170v.append(obj);
                sbM170v.append("\n");
            }
        }
        return sbM170v.toString();
    }

    public final String toString() {
        return m11397a("");
    }
}
