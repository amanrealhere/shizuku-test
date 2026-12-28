package ls;

import gt.AbstractC5162d;
import gt.C5165g;

/* JADX INFO: renamed from: ls.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6834a extends AbstractC5162d {

    /* JADX INFO: renamed from: g */
    public static final C5165g f29763g = new C5165g("Before", 0);

    /* JADX INFO: renamed from: h */
    public static final C5165g f29764h = new C5165g("State", 0);

    /* JADX INFO: renamed from: i */
    public static final C5165g f29765i = new C5165g("After", 0);

    /* JADX INFO: renamed from: j */
    public static final C5165g f29766j = new C5165g("Receive", 0);

    /* JADX INFO: renamed from: k */
    public static final C5165g f29767k = new C5165g("Parse", 0);

    /* JADX INFO: renamed from: l */
    public static final C5165g f29768l = new C5165g("Transform", 0);

    /* JADX INFO: renamed from: m */
    public static final C5165g f29769m = new C5165g("State", 0);

    /* JADX INFO: renamed from: n */
    public static final C5165g f29770n = new C5165g("After", 0);

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f29771e;

    /* JADX INFO: renamed from: f */
    public final boolean f29772f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6834a(int i11, boolean z9) {
        super(f29763g, f29764h, f29765i);
        this.f29771e = i11;
        switch (i11) {
            case 1:
                super(f29766j, f29767k, f29768l, f29769m, f29770n);
                this.f29772f = z9;
                break;
            default:
                this.f29772f = z9;
                break;
        }
    }

    @Override // gt.AbstractC5162d
    /* JADX INFO: renamed from: d */
    public final boolean mo12627d() {
        switch (this.f29771e) {
            case 0:
                break;
        }
        return this.f29772f;
    }
}
