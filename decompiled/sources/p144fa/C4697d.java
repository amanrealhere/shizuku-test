package p144fa;

import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.functions.Function0;
import p416r6.C8897c;
import p416r6.C8898d;

/* JADX INFO: renamed from: fa.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4697d implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22955a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22956b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f22957c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f22958d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f22959e;

    public /* synthetic */ C4697d(Object obj, int i11, int i12, int i13, int i14) {
        this.f22955a = i14;
        this.f22959e = obj;
        this.f22956b = i11;
        this.f22957c = i12;
        this.f22958d = i13;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f22955a;
        int i12 = this.f22958d;
        int i13 = this.f22957c;
        int i14 = this.f22956b;
        Object obj = this.f22959e;
        switch (i11) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj;
                int i15 = AppBarLayout.f6851U2;
                appBarLayout.getClass();
                return "state 0x" + Integer.toHexString(i14) + " -> 0x" + Integer.toHexString(i13) + " offset=" + i12 + " height=" + appBarLayout.getHeight() + " collapsedHeight=" + appBarLayout.f6902z2;
            default:
                C8898d c8898d = (C8898d) obj;
                c8898d.getClass();
                StringBuilder sb2 = new StringBuilder("onScrolled while IDLE -> dispatchSelected(");
                sb2.append(i14);
                sb2.append(") offsetPx=");
                C8897c c8897c = c8898d.f37074g;
                sb2.append(c8897c.f37067c);
                sb2.append(" offset=");
                sb2.append(c8897c.f37066b);
                sb2.append(" dx=");
                sb2.append(i13);
                sb2.append(" dy=");
                sb2.append(i12);
                return sb2.toString();
        }
    }
}
