package eg;

import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.TextActionModeCallback;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: eg.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4264b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21507a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextActionModeCallback f21508b;

    public /* synthetic */ C4264b(TextActionModeCallback textActionModeCallback, int i11) {
        this.f21507a = i11;
        this.f21508b = textActionModeCallback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f21507a;
        TextActionModeCallback textActionModeCallback = this.f21508b;
        switch (i11) {
            case 0:
                return TextActionModeCallback.onTranslateClicked$lambda$3(textActionModeCallback);
            default:
                return TextActionModeCallback.onCopyClicked$lambda$1(textActionModeCallback);
        }
    }
}
