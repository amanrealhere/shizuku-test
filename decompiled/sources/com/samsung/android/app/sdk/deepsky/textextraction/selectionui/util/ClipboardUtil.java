package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/ClipboardUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/ClipData;", "clip", "", "setPrimaryClip", "(Landroid/content/Context;Landroid/content/ClipData;)V", "", "text", "copyClipboard", "(Landroid/content/Context;Ljava/lang/String;)V", "htmlText", "copyHtmlClipboard", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ClipboardUtil {
    public static final ClipboardUtil INSTANCE = new ClipboardUtil();

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.ClipboardUtil$setPrimaryClip$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.ClipboardUtil$setPrimaryClip$1", m18691f = "ClipboardUtil.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C22001 extends AbstractC9534h implements Function2 {
        final /* synthetic */ ClipData $clip;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22001(Context context, ClipData clipData, Continuation<? super C22001> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$clip = clipData;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C22001(this.$context, this.$clip, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            Object systemService = this.$context.getSystemService("clipboard");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(this.$clip);
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C22001) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    private ClipboardUtil() {
    }

    private final void setPrimaryClip(Context context, ClipData clip) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new C22001(context, clip, null), 3);
    }

    public final void copyClipboard(Context context, String text) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(text, "text");
        ClipData clipDataNewPlainText = ClipData.newPlainText(null, text);
        AbstractC6405j.m14275c(clipDataNewPlainText);
        setPrimaryClip(context, clipDataNewPlainText);
    }

    public final void copyHtmlClipboard(Context context, String text, String htmlText) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(text, "text");
        AbstractC6405j.m14278f(htmlText, "htmlText");
        if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG()) {
            Iterator it = AbstractC12165o.m21652G(htmlText).iterator();
            while (it.hasNext()) {
                LibLogger.m5344i("ClipboardUtil", "html: " + ((String) it.next()));
            }
        }
        ClipData clipDataNewHtmlText = ClipData.newHtmlText(null, text, htmlText);
        AbstractC6405j.m14277e(clipDataNewHtmlText, "newHtmlText(...)");
        setPrimaryClip(context, clipDataNewHtmlText);
    }
}
