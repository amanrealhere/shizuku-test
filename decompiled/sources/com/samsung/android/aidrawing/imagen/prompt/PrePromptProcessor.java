package com.samsung.android.aidrawing.imagen.prompt;

import com.samsung.android.aidrawing.common.logging.LoggerBase;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/prompt/PrePromptProcessor;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PrePromptProcessor {

    /* JADX INFO: renamed from: a */
    public static final PrePromptProcessor f9297a = new PrePromptProcessor();

    private PrePromptProcessor() {
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static String m4967a(String descriptionOfImage) {
        AbstractC6405j.m14278f(descriptionOfImage, "descriptionOfImage");
        PrePromptRepository.f9298a.getClass();
        ?? r1 = PrePromptRepository.f9300c;
        LoggerBase loggerBase = PrePromptRepository.f9299b;
        loggerBase.m4853d("orig = " + ((Object) descriptionOfImage), new Object[0]);
        for (Map.Entry entry : r1.entrySet()) {
            descriptionOfImage = AbstractC12172v.m21691l(descriptionOfImage, (String) entry.getKey(), (String) entry.getValue(), true);
        }
        loggerBase.m4853d("modified = " + ((Object) descriptionOfImage), new Object[0]);
        return descriptionOfImage;
    }
}
