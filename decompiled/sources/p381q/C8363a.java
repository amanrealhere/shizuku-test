package p381q;

import android.animation.TypeEvaluator;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3902p;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: q.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8363a implements TypeEvaluator {
    /* JADX INFO: renamed from: b */
    public static float m17484b(float f11, float f12, float f13) {
        return AbstractC2834b.m8484a(f13, f12, f11, f12);
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C3902p evaluate(float f11, C3902p startValue, C3902p endValue) {
        AbstractC6405j.m14278f(startValue, "startValue");
        AbstractC6405j.m14278f(endValue, "endValue");
        float fM20595b = AbstractC11346v1.m20595b(AbstractC11346v1.m20595b(f11, 0.0f, 1.0f), 0.0f, 1.0f);
        int i11 = startValue.f20469a;
        return new C3902p((int) (((endValue.f20469a - i11) * fM20595b) + i11), m17484b(fM20595b, startValue.f20470b, endValue.f20470b), m17484b(fM20595b, startValue.f20471c, endValue.f20471c), m17484b(fM20595b, startValue.f20472d, endValue.f20472d), m17484b(fM20595b, startValue.f20473e, endValue.f20473e), m17484b(fM20595b, startValue.f20474f, endValue.f20474f), m17484b(fM20595b, startValue.f20475g, endValue.f20475g));
    }
}
