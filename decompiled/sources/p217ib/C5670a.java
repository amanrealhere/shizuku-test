package p217ib;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: renamed from: ib.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5670a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25796a;

    /* JADX INFO: renamed from: b */
    public final SideSheetBehavior f25797b;

    public /* synthetic */ C5670a(SideSheetBehavior sideSheetBehavior, int i11) {
        this.f25796a = i11;
        this.f25797b = sideSheetBehavior;
    }

    /* JADX INFO: renamed from: a */
    public final int m13199a() {
        switch (this.f25796a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f25797b;
                return Math.max(0, sideSheetBehavior.f7152Z + sideSheetBehavior.f7149V1);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f25797b;
                return Math.max(0, (sideSheetBehavior2.f7151Y - sideSheetBehavior2.f7150X) - sideSheetBehavior2.f7149V1);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m13200b() {
        switch (this.f25796a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f25797b;
                return (-sideSheetBehavior.f7150X) - sideSheetBehavior.f7149V1;
            default:
                return this.f25797b.f7151Y;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m13201c(View view) {
        switch (this.f25796a) {
            case 0:
                return view.getRight() + this.f25797b.f7149V1;
            default:
                return view.getLeft() - this.f25797b.f7149V1;
        }
    }
}
