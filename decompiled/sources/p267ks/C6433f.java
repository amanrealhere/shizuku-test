package p267ks;

import gt.AbstractC5162d;
import gt.C5165g;

/* JADX INFO: renamed from: ks.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6433f extends AbstractC5162d {

    /* JADX INFO: renamed from: g */
    public static final C5165g f28199g = new C5165g("Before", 0);

    /* JADX INFO: renamed from: h */
    public static final C5165g f28200h = new C5165g("State", 0);

    /* JADX INFO: renamed from: i */
    public static final C5165g f28201i = new C5165g("Transform", 0);

    /* JADX INFO: renamed from: j */
    public static final C5165g f28202j = new C5165g("Render", 0);

    /* JADX INFO: renamed from: k */
    public static final C5165g f28203k = new C5165g("Send", 0);

    /* JADX INFO: renamed from: l */
    public static final C5165g f28204l = new C5165g("Before", 0);

    /* JADX INFO: renamed from: m */
    public static final C5165g f28205m = new C5165g("State", 0);

    /* JADX INFO: renamed from: n */
    public static final C5165g f28206n = new C5165g("Monitoring", 0);

    /* JADX INFO: renamed from: o */
    public static final C5165g f28207o = new C5165g("Engine", 0);

    /* JADX INFO: renamed from: p */
    public static final C5165g f28208p = new C5165g("Receive", 0);

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f28209e;

    /* JADX INFO: renamed from: f */
    public final boolean f28210f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6433f(int i11, boolean z9) {
        super(f28199g, f28200h, f28201i, f28202j, f28203k);
        this.f28209e = i11;
        switch (i11) {
            case 1:
                super(f28204l, f28205m, f28206n, f28207o, f28208p);
                this.f28210f = z9;
                break;
            default:
                this.f28210f = z9;
                break;
        }
    }

    @Override // gt.AbstractC5162d
    /* JADX INFO: renamed from: d */
    public final boolean mo12627d() {
        switch (this.f28209e) {
            case 0:
                break;
        }
        return this.f28210f;
    }
}
