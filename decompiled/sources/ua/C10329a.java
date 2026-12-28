package ua;

import android.graphics.RectF;
import p522w9.AbstractC11042eg;

/* JADX INFO: renamed from: ua.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10329a extends AbstractC11042eg {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41434a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10331c f41435b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10331c f41436c;

    public /* synthetic */ C10329a(C10331c c10331c, C10331c c10331c2, int i11) {
        this.f41434a = i11;
        this.f41435b = c10331c;
        this.f41436c = c10331c2;
    }

    @Override // p522w9.AbstractC11042eg
    /* JADX INFO: renamed from: a */
    public final float mo7268a(Object obj) {
        float f11;
        float f12;
        switch (this.f41434a) {
            case 0:
                f11 = ((RectF) obj).left;
                f12 = this.f41435b.f41439a;
                break;
            case 1:
                f11 = ((RectF) obj).top;
                f12 = this.f41435b.f41439a;
                break;
            case 2:
                f11 = ((RectF) obj).right;
                f12 = this.f41435b.f41439a;
                break;
            default:
                f11 = ((RectF) obj).bottom;
                f12 = this.f41435b.f41439a;
                break;
        }
        return f11 * f12;
    }

    @Override // p522w9.AbstractC11042eg
    /* JADX INFO: renamed from: b */
    public final void mo7269b(Object obj, float f11) {
        switch (this.f41434a) {
            case 0:
                RectF rectF = (RectF) obj;
                rectF.left = f11 / this.f41435b.f41439a;
                C10331c.m19585b(this.f41436c, rectF);
                break;
            case 1:
                RectF rectF2 = (RectF) obj;
                rectF2.top = f11 / this.f41435b.f41439a;
                C10331c.m19585b(this.f41436c, rectF2);
                break;
            case 2:
                RectF rectF3 = (RectF) obj;
                rectF3.right = f11 / this.f41435b.f41439a;
                C10331c.m19585b(this.f41436c, rectF3);
                break;
            default:
                RectF rectF4 = (RectF) obj;
                rectF4.bottom = f11 / this.f41435b.f41439a;
                C10331c.m19585b(this.f41436c, rectF4);
                break;
        }
    }
}
