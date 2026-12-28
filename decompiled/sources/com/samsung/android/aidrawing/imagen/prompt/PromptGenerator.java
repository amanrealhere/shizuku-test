package com.samsung.android.aidrawing.imagen.prompt;

import android.content.Context;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.param.gemini.GeminiPrompt;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/prompt/PromptGenerator;", "", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PromptGenerator {

    /* JADX INFO: renamed from: b */
    public static final Companion f9301b = new Companion(0);

    /* JADX INFO: renamed from: c */
    public static volatile PromptGenerator f9302c;

    /* JADX INFO: renamed from: d */
    public static volatile PromptRepository f9303d;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9304a;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/prompt/PromptGenerator$Companion;", "", "<init>", "()V", "Lcom/samsung/android/aidrawing/imagen/prompt/PromptGenerator;", "instance", "Lcom/samsung/android/aidrawing/imagen/prompt/PromptGenerator;", "Lcom/samsung/android/aidrawing/imagen/prompt/PromptRepository;", "promptRepository", "Lcom/samsung/android/aidrawing/imagen/prompt/PromptRepository;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static PromptGenerator m4972a(Context context) {
            PromptGenerator promptGenerator;
            AbstractC6405j.m14278f(context, "context");
            PromptGenerator promptGenerator2 = PromptGenerator.f9302c;
            if (promptGenerator2 != null) {
                return promptGenerator2;
            }
            synchronized (PromptGenerator.class) {
                promptGenerator = PromptGenerator.f9302c;
                if (promptGenerator == null) {
                    promptGenerator = new PromptGenerator(0);
                    PromptGenerator.f9302c = promptGenerator;
                    PromptGenerator.f9303d = new PromptRepository(context);
                }
            }
            return promptGenerator;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PromptGenerator(int i11) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static GeminiPrompt m4968a() {
        return new GeminiPrompt("Identify the subject in the drawing\nCreate a realistic and photographic description that can be used to generate lifelike images using Artificial Intelligence.\nRespond with a maximum of 3 sentences\nBefore creating a response, avoid using terms such as \"Sketch\", \"Cartoonish\", \"Drawing\".\nBefore creating a response, remove colors in the response.\nBefore creating a response, remove logo, trademark in the response.");
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: b */
    public final String m4969b(String styleOfImage) {
        AbstractC6405j.m14278f(styleOfImage, "styleOfImage");
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        if (((Boolean) stateFlowDelegate.f8632Q.f8587H.f21943a.getValue()).booleanValue() && ((CharSequence) stateFlowDelegate.f8632Q.f8589J.f21943a.getValue()).length() > 0) {
            String str = (String) stateFlowDelegate.f8632Q.f8589J.f21943a.getValue();
            this.f9304a.m4853d(AbstractC2834b.m8492i("set Debug negative : ", str), new Object[0]);
            return str;
        }
        PromptRepository promptRepository = f9303d;
        if (promptRepository == null) {
            AbstractC6405j.m14283k("promptRepository");
            throw null;
        }
        if (!((Boolean) stateFlowDelegate.f8632Q.f8587H.f21943a.getValue()).booleanValue() || ((CharSequence) stateFlowDelegate.f8632Q.f8588I.f21943a.getValue()).length() <= 0) {
            PromptSet promptSet = (PromptSet) promptRepository.f9306b.get(styleOfImage);
            return promptSet == null ? "negative style prompt not exist" : AbstractC10177l0.m19442h(promptSet.f9308b, ArcCommonLog.TAG_COMMA, promptSet.f9309c);
        }
        String str2 = (String) stateFlowDelegate.f8632Q.f8589J.f21943a.getValue();
        promptRepository.f9305a.m4853d(AbstractC2834b.m8492i("set Debug negative : ", str2), new Object[0]);
        return str2;
    }

    /* JADX INFO: renamed from: c */
    public final String m4970c(String descriptionOfImage, String styleOfImage) {
        AbstractC6405j.m14278f(descriptionOfImage, "descriptionOfImage");
        AbstractC6405j.m14278f(styleOfImage, "styleOfImage");
        String strM4971d = m4971d(styleOfImage);
        if (descriptionOfImage.length() == 0) {
            descriptionOfImage = "pasta";
        }
        return AbstractC10177l0.m19442h(strM4971d, " ", descriptionOfImage);
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: d */
    public final String m4971d(String styleOfImage) {
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        if (((Boolean) stateFlowDelegate.f8632Q.f8587H.f21943a.getValue()).booleanValue() && ((CharSequence) stateFlowDelegate.f8632Q.f8588I.f21943a.getValue()).length() > 0) {
            String str = (String) stateFlowDelegate.f8632Q.f8588I.f21943a.getValue();
            this.f9304a.m4853d(AbstractC2834b.m8492i("set Debug Style : ", str), new Object[0]);
            return str;
        }
        PromptRepository promptRepository = f9303d;
        if (promptRepository == null) {
            AbstractC6405j.m14283k("promptRepository");
            throw null;
        }
        AbstractC6405j.m14278f(styleOfImage, "styleOfImage");
        if (!((Boolean) stateFlowDelegate.f8632Q.f8587H.f21943a.getValue()).booleanValue() || ((CharSequence) stateFlowDelegate.f8632Q.f8588I.f21943a.getValue()).length() <= 0) {
            PromptSet promptSet = (PromptSet) promptRepository.f9306b.get(styleOfImage);
            return promptSet != null ? promptSet.f9307a : "style prompt not exist";
        }
        String str2 = (String) stateFlowDelegate.f8632Q.f8588I.f21943a.getValue();
        promptRepository.f9305a.m4853d(AbstractC2834b.m8492i("set Debug Style : ", str2), new Object[0]);
        return str2;
    }

    private PromptGenerator() {
        Logger.f8663a.getClass();
        this.f9304a = Logger.Companion.m4849a("PromptGenerator");
    }
}
