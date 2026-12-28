package dj;

import android.graphics.Canvas;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: dj.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4000d implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20768a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Canvas f20769b;

    public /* synthetic */ C4000d(Canvas canvas, int i11) {
        this.f20768a = i11;
        this.f20769b = canvas;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextExtractionDrawHelper it = (TextExtractionDrawHelper) obj;
        switch (this.f20768a) {
            case 0:
                AbstractC6405j.m14278f(it, "it");
                it.drawSelection(this.f20769b);
                break;
            default:
                AbstractC6405j.m14278f(it, "it");
                it.drawTranslation(this.f20769b);
                break;
        }
        return Unit.f28134a;
    }
}
