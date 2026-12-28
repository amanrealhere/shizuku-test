package com.samsung.android.app.sdk.deepsky.textextraction.textclassification;

import al.C0273a;
import android.content.Context;
import android.os.Bundle;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher;
import im.C5685a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p405qu.C8703g;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJE\u0010\u0015\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000b2\u0014\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0017\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u0018JI\u0010\u001d\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\u0014\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0004\b\u001d\u0010\u0016J\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0013¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/textclassifier/TextClassifier;", "initSession", "()Landroid/view/textclassifier/TextClassifier;", "", "targetText", "", "isTextClassificationAvailable", "(Ljava/lang/String;)Z", "leftText", "rightText", "isDuplicatedEntityEnabled", "Lkotlin/Function1;", "Landroid/view/textclassifier/TextClassification;", "", "onClassificationComplete", "classifyTextWithTimeout", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "classifyTextInternal", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Landroid/view/textclassifier/TextClassification;", "Landroid/os/Bundle;", "makeTextClassificationExtraBundle", "(Z)Landroid/os/Bundle;", "classifyText", "classifyTextAsync", "isClassifying", "()Z", "cancelAsyncTask", "()V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "textClassifier", "Landroid/view/textclassifier/TextClassifier;", "Lkotlinx/coroutines/Job;", "classifyJob", "Lkotlinx/coroutines/Job;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextClassificationHelper {
    private Job classifyJob;
    private final Context context;
    private final TextClassifier textClassifier;

    public TextClassificationHelper(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.textClassifier = initSession();
    }

    public static /* synthetic */ TextClassification classifyText$default(TextClassificationHelper textClassificationHelper, String str, String str2, String str3, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        if ((i11 & 4) != 0) {
            str3 = "";
        }
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        return textClassificationHelper.classifyText(str, str2, str3, z9);
    }

    public static /* synthetic */ void classifyTextAsync$default(TextClassificationHelper textClassificationHelper, String str, String str2, String str3, boolean z9, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        if ((i11 & 4) != 0) {
            str3 = "";
        }
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        textClassificationHelper.classifyTextAsync(str, str2, str3, z9, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextClassification classifyTextInternal(String targetText, String leftText, String rightText, boolean isDuplicatedEntityEnabled) {
        TextClassification.Request requestBuild = new TextClassification.Request.Builder(AbstractC10177l0.m19442h(leftText, targetText, rightText), leftText.length(), targetText.length() + leftText.length()).setExtras(makeTextClassificationExtraBundle(isDuplicatedEntityEnabled)).build();
        AbstractC6405j.m14277e(requestBuild, "build(...)");
        TextClassification textClassificationClassifyText = this.textClassifier.classifyText(requestBuild);
        AbstractC6405j.m14277e(textClassificationClassifyText, "classifyText(...)");
        return textClassificationClassifyText;
    }

    private final void classifyTextWithTimeout(final String targetText, final String leftText, final String rightText, final boolean isDuplicatedEntityEnabled, Function1 onClassificationComplete) {
        this.classifyJob = SingleThreadCoroutineSwitcher.INSTANCE.newChain().onBackground(new Function1() { // from class: kg.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextClassificationHelper.classifyTextWithTimeout$lambda$0(this.f28063a, targetText, leftText, rightText, isDuplicatedEntityEnabled, (Unit) obj);
            }
        }).start(new C0273a(4, onClassificationComplete), new C5685a(14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextClassification classifyTextWithTimeout$lambda$0(TextClassificationHelper textClassificationHelper, String str, String str2, String str3, boolean z9, Unit it) {
        AbstractC6405j.m14278f(it, "it");
        return (TextClassification) AbstractC0878d0.m2349G(C8703g.f36530a, new TextClassificationHelper$classifyTextWithTimeout$1$1(textClassificationHelper, str, str2, str3, z9, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit classifyTextWithTimeout$lambda$1(Function1 function1, TextClassification textClassification) {
        function1.invoke(textClassification);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit classifyTextWithTimeout$lambda$2(Throwable it) {
        AbstractC6405j.m14278f(it, "it");
        LibLogger.m5343e("TextClassificationHelper", "text classification failed", it);
        return Unit.f28134a;
    }

    private final TextClassifier initSession() {
        TextClassificationManager textClassificationManager = (TextClassificationManager) this.context.getSystemService(TextClassificationManager.class);
        if (textClassificationManager != null) {
            TextClassifier textClassifier = textClassificationManager.getTextClassifier();
            AbstractC6405j.m14275c(textClassifier);
            return textClassifier;
        }
        LibLogger.m5345w("TextClassificationHelper", "getTextClassificationSession - NO_OP");
        TextClassifier textClassifier2 = TextClassifier.NO_OP;
        AbstractC6405j.m14275c(textClassifier2);
        return textClassifier2;
    }

    private final boolean isTextClassificationAvailable(String targetText) {
        if (AbstractC6405j.m14274b(this.textClassifier, TextClassifier.NO_OP)) {
            LibLogger.m5342e("TextClassificationHelper", "TextClassifier is NO_OP");
            return false;
        }
        if (targetText.length() != 0) {
            return true;
        }
        LibLogger.m5341d("TextClassificationHelper", "target text is empty");
        return false;
    }

    private final Bundle makeTextClassificationExtraBundle(boolean isDuplicatedEntityEnabled) {
        Bundle bundle = new Bundle();
        if (isDuplicatedEntityEnabled) {
            bundle.putBoolean("is-duplicated-entity-enabled", true);
        }
        bundle.putBoolean("is-locale-specified-enabled", true);
        bundle.putBoolean("is-across-multiple-lines-entity-enabled", true);
        bundle.putString("text_source_type_id", "image");
        return bundle;
    }

    public final void cancelAsyncTask() {
        Job job = this.classifyJob;
        if (job != null) {
            if (!job.mo2415a()) {
                job = null;
            }
            if (job != null) {
                job.mo2419e(null);
            }
        }
        this.classifyJob = null;
    }

    public final TextClassification classifyText(String targetText, String leftText, String rightText, boolean isDuplicatedEntityEnabled) {
        AbstractC6405j.m14278f(targetText, "targetText");
        AbstractC6405j.m14278f(leftText, "leftText");
        AbstractC6405j.m14278f(rightText, "rightText");
        if (isTextClassificationAvailable(targetText)) {
            return classifyTextInternal(targetText, leftText, rightText, isDuplicatedEntityEnabled);
        }
        return null;
    }

    public final void classifyTextAsync(String targetText, String leftText, String rightText, boolean isDuplicatedEntityEnabled, Function1 onClassificationComplete) {
        AbstractC6405j.m14278f(targetText, "targetText");
        AbstractC6405j.m14278f(leftText, "leftText");
        AbstractC6405j.m14278f(rightText, "rightText");
        AbstractC6405j.m14278f(onClassificationComplete, "onClassificationComplete");
        if (isTextClassificationAvailable(targetText)) {
            cancelAsyncTask();
            classifyTextWithTimeout(targetText, leftText, rightText, isDuplicatedEntityEnabled, onClassificationComplete);
        }
    }

    public final boolean isClassifying() {
        Job job = this.classifyJob;
        return job != null && job.mo2415a();
    }
}
