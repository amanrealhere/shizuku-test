package p137f3;

import p043c3.C1515a;

/* JADX INFO: renamed from: f3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4535a extends AbstractC4539e {

    /* JADX INFO: renamed from: H */
    public int f22201H;

    /* JADX INFO: renamed from: L */
    public int f22202L;

    /* JADX INFO: renamed from: M */
    public C1515a f22203M;

    public boolean getAllowsGoneWidget() {
        return this.f22203M.f6094s0;
    }

    public int getMargin() {
        return this.f22203M.f6095t0;
    }

    public int getType() {
        return this.f22201H;
    }

    public void setAllowsGoneWidget(boolean supportGone) {
        this.f22203M.f6094s0 = supportGone;
    }

    public void setDpMargin(int margin) {
        this.f22203M.f6095t0 = (int) ((margin * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int margin) {
        this.f22203M.f6095t0 = margin;
    }

    public void setType(int type) {
        this.f22201H = type;
    }
}
