package al;

import android.view.textclassifier.TextClassification;
import com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: al.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0273a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f802a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function1 f803b;

    public /* synthetic */ C0273a(int i11, Function1 function1) {
        this.f802a = i11;
        this.f803b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f802a) {
            case 0:
                List it = (List) obj;
                AbstractC6405j.m14278f(it, "it");
                this.f803b.invoke(it);
                return Unit.f28134a;
            case 1:
                return WiggleAnimationConfig.buildListener$lambda$4$lambda$0(this.f803b, obj);
            case 2:
                return WiggleAnimationConfig.buildListener$lambda$4$lambda$1(this.f803b, obj);
            case 3:
                return WiggleAnimationConfig.buildListener$lambda$4$lambda$3$lambda$2(this.f803b, obj);
            case 4:
                return TextClassificationHelper.classifyTextWithTimeout$lambda$1(this.f803b, (TextClassification) obj);
            default:
                this.f803b.invoke(obj);
                return obj;
        }
    }
}
