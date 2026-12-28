package p228j;

import android.view.ViewGroup;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p083d4.AbstractC3898n0;
import p083d4.C3909s0;

/* JADX INFO: renamed from: j.v */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5965v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26791a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LayoutInflaterFactory2C5937f0 f26792b;

    public /* synthetic */ RunnableC5965v(LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0, int i11) {
        this.f26791a = i11;
        this.f26792b = layoutInflaterFactory2C5937f0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f26791a) {
            case 0:
                LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = this.f26792b;
                if ((layoutInflaterFactory2C5937f0.f26639P2 & 1) != 0) {
                    layoutInflaterFactory2C5937f0.m13605v(0);
                }
                if ((layoutInflaterFactory2C5937f0.f26639P2 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
                    layoutInflaterFactory2C5937f0.m13605v(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC);
                }
                layoutInflaterFactory2C5937f0.f26638O2 = false;
                layoutInflaterFactory2C5937f0.f26639P2 = 0;
                break;
            default:
                LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f1 = this.f26792b;
                layoutInflaterFactory2C5937f1.f26658m2.showAtLocation(layoutInflaterFactory2C5937f1.f26657l2, 55, 0, 0);
                C3909s0 c3909s0 = layoutInflaterFactory2C5937f1.f26660o2;
                if (c3909s0 != null) {
                    c3909s0.m11331b();
                }
                layoutInflaterFactory2C5937f1.f26657l2.m640j(true);
                if (layoutInflaterFactory2C5937f1.f26661p2 && (viewGroup = layoutInflaterFactory2C5937f1.f26662q2) != null && viewGroup.isLaidOut()) {
                    layoutInflaterFactory2C5937f1.f26657l2.setAlpha(0.0f);
                    layoutInflaterFactory2C5937f1.f26657l2.setVisibility(0);
                    C3909s0 c3909s0M11315a = AbstractC3898n0.m11315a(layoutInflaterFactory2C5937f1.f26657l2);
                    c3909s0M11315a.m11330a(1.0f);
                    c3909s0M11315a.m11334e(LayoutInflaterFactory2C5937f0.f26618b3.longValue());
                    c3909s0M11315a.m11332c(LayoutInflaterFactory2C5937f0.f26619c3.longValue());
                    layoutInflaterFactory2C5937f1.f26660o2 = c3909s0M11315a;
                    c3909s0M11315a.m11333d(new C5966w(0, this));
                } else {
                    layoutInflaterFactory2C5937f1.f26657l2.setAlpha(1.0f);
                    layoutInflaterFactory2C5937f1.f26657l2.setVisibility(0);
                }
                break;
        }
    }
}
