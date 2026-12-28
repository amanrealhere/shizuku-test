package p079d0;

import android.content.Context;
import android.widget.EdgeEffect;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p494v2.C10648i;

/* JADX INFO: renamed from: d0.y */
/* JADX INFO: loaded from: classes.dex */
public final class C3681y {

    /* JADX INFO: renamed from: a */
    public final Context f19768a;

    /* JADX INFO: renamed from: b */
    public final int f19769b;

    /* JADX INFO: renamed from: c */
    public long f19770c = 0;

    /* JADX INFO: renamed from: d */
    public EdgeEffect f19771d;

    /* JADX INFO: renamed from: e */
    public EdgeEffect f19772e;

    /* JADX INFO: renamed from: f */
    public EdgeEffect f19773f;

    /* JADX INFO: renamed from: g */
    public EdgeEffect f19774g;

    /* JADX INFO: renamed from: h */
    public EdgeEffect f19775h;

    /* JADX INFO: renamed from: i */
    public EdgeEffect f19776i;

    /* JADX INFO: renamed from: j */
    public EdgeEffect f19777j;

    /* JADX INFO: renamed from: k */
    public EdgeEffect f19778k;

    public C3681y(Context context, int i11) {
        this.f19768a = context;
        this.f19769b = i11;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m10900f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m10901g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !(C3646h.f19652a.m10882b(edgeEffect) == 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public final EdgeEffect m10902a() {
        EdgeEffect edgeEffectM10881a = C3646h.f19652a.m10881a(this.f19768a, null);
        edgeEffectM10881a.setColor(this.f19769b);
        if (!C10648i.m19975a(this.f19770c, 0L)) {
            long j11 = this.f19770c;
            edgeEffectM10881a.setSize((int) (j11 >> 32), (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
        }
        return edgeEffectM10881a;
    }

    /* JADX INFO: renamed from: b */
    public final EdgeEffect m10903b() {
        EdgeEffect edgeEffect = this.f19772e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10902a = m10902a();
        this.f19772e = edgeEffectM10902a;
        return edgeEffectM10902a;
    }

    /* JADX INFO: renamed from: c */
    public final EdgeEffect m10904c() {
        EdgeEffect edgeEffect = this.f19773f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10902a = m10902a();
        this.f19773f = edgeEffectM10902a;
        return edgeEffectM10902a;
    }

    /* JADX INFO: renamed from: d */
    public final EdgeEffect m10905d() {
        EdgeEffect edgeEffect = this.f19774g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10902a = m10902a();
        this.f19774g = edgeEffectM10902a;
        return edgeEffectM10902a;
    }

    /* JADX INFO: renamed from: e */
    public final EdgeEffect m10906e() {
        EdgeEffect edgeEffect = this.f19771d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM10902a = m10902a();
        this.f19771d = edgeEffectM10902a;
        return edgeEffectM10902a;
    }
}
