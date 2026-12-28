package p083d4;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: d4.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3865c0 extends AbstractC3871e0 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f20433e;

    public C3865c0(int i11, Class cls, int i12, int i13, int i14) {
        this.f20433e = i14;
        this.f20440a = i11;
        this.f20443d = cls;
        this.f20442c = i12;
        this.f20441b = i13;
    }

    @Override // p083d4.AbstractC3871e0
    /* JADX INFO: renamed from: c */
    public final Object mo11243c(View view) {
        switch (this.f20433e) {
            case 0:
                return AbstractC3889k0.m11297a(view);
            default:
                return AbstractC3895m0.m11306b(view);
        }
    }

    @Override // p083d4.AbstractC3871e0
    /* JADX INFO: renamed from: d */
    public final void mo11244d(View view, Object obj) {
        switch (this.f20433e) {
            case 0:
                AbstractC3889k0.m11300d(view, (CharSequence) obj);
                break;
            default:
                AbstractC3895m0.m11307c(view, (CharSequence) obj);
                break;
        }
    }

    @Override // p083d4.AbstractC3871e0
    /* JADX INFO: renamed from: g */
    public final boolean mo11245g(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.f20433e) {
            case 0:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
        }
        return !zEquals;
    }
}
