package p144fa;

import android.database.SQLException;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p474u9.AbstractC10184l7;
import p605z5.C13002e;

/* JADX INFO: renamed from: fa.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4698e implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22960a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f22961b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22962c;

    public /* synthetic */ C4698e(Object obj, boolean z9, int i11) {
        this.f22960a = i11;
        this.f22962c = obj;
        this.f22961b = z9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f22960a;
        boolean z9 = this.f22961b;
        Object obj = this.f22962c;
        switch (i11) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj;
                int i12 = AppBarLayout.f6851U2;
                return "allowStateToHideInternal " + appBarLayout.f6874S2 + " -> " + z9 + " requested=false orientationChanged=" + appBarLayout.f6860H2;
            default:
                C13002e c13002e = (C13002e) obj;
                String str = z9 ? "reader" : "writer";
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Timed out attempting to acquire a " + str + " connection.");
                sb2.append("\n\nWriter pool:\n");
                c13002e.f48075b.m22528d(sb2);
                sb2.append("Reader pool:");
                sb2.append('\n');
                c13002e.f48074a.m22528d(sb2);
                try {
                    AbstractC10184l7.m19464b(5, sb2.toString());
                    throw null;
                } catch (SQLException e2) {
                    int i13 = c13002e.f48080s;
                    if (i13 == 1) {
                        throw e2;
                    }
                    if (i13 == 2) {
                        e2.printStackTrace();
                    }
                    return Unit.f28134a;
                }
        }
    }
}
