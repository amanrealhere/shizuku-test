package p491v;

import androidx.appcompat.widget.AppCompatTextView;
import p031b8.AbstractC1084g;

/* JADX INFO: renamed from: v.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10597u0 extends AbstractC1084g {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AppCompatTextView f42338c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AppCompatTextView f42339d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10597u0(AppCompatTextView appCompatTextView) {
        super(10, appCompatTextView);
        this.f42339d = appCompatTextView;
        this.f42338c = appCompatTextView;
    }

    @Override // p491v.InterfaceC10592t0
    /* JADX INFO: renamed from: a0 */
    public final void mo19893a0(int i11) {
        super/*android.widget.TextView*/.setLastBaselineToBottomHeight(i11);
    }

    @Override // p491v.InterfaceC10592t0
    /* JADX INFO: renamed from: s0 */
    public final void mo19894s0(int i11) {
        super/*android.widget.TextView*/.setFirstBaselineToTopHeight(i11);
    }

    @Override // p491v.InterfaceC10592t0
    /* JADX INFO: renamed from: z0 */
    public final void mo19895z0(int i11, float f11) {
        super/*android.widget.TextView*/.setLineHeight(i11, f11);
    }
}
