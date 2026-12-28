package p087d8;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.LocaleList;
import com.samsung.android.sdk.cover.ScoverState;
import p188h8.AbstractC5363f;

/* JADX INFO: renamed from: d8.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3967m extends Paint {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20654a;

    /* JADX INFO: renamed from: a */
    private final void m11398a(LocaleList localeList) {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i11) {
        switch (this.f20654a) {
            case 2:
                PointF pointF = AbstractC5363f.f24835a;
                super.setAlpha(Math.max(0, Math.min(ScoverState.TYPE_NFC_SMART_COVER, i11)));
                break;
            default:
                super.setAlpha(i11);
                break;
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
        switch (this.f20654a) {
            case 2:
                break;
            default:
                super.setTextLocales(localeList);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3967m(int i11, int i12) {
        super(i11);
        this.f20654a = i12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3967m(PorterDuff.Mode mode) {
        super(1);
        this.f20654a = 2;
        setXfermode(new PorterDuffXfermode(mode));
    }
}
