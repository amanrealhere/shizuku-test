package com.samsung.android.lvmmanager.utils.logger;

import ai.C0260c;
import aq.C0731e;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ContextualIAManager;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionAllowedTools;
import java.util.HashMap;
import java.util.function.BiConsumer;
import ki.C6362a;
import p546xa.C12011y;
import p610zc.C13113q;

/* JADX INFO: renamed from: com.samsung.android.lvmmanager.utils.logger.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2829a implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17901a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17902b;

    public /* synthetic */ C2829a(int i11, Object obj) {
        this.f17901a = i11;
        this.f17902b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i11 = this.f17901a;
        Object obj3 = this.f17902b;
        switch (i11) {
            case 0:
                Logger.lambda$print$1((StringBuilder) obj3, (String) obj, (LogItemTemplate) obj2);
                break;
            case 1:
                ParameterValues.lambda$toJsonString$0((C13113q) obj3, (String) obj, obj2);
                break;
            case 2:
                ParameterValues.lambda$getJsonStringMap$1((HashMap) obj3, (String) obj, obj2);
                break;
            case 3:
                ((ChatCompletionAllowedTools.Tool.Builder) obj3).putAdditionalProperty((String) obj, (String) obj2);
                break;
            case 4:
                ((C0731e) obj3).invoke((HashMap) obj, obj2);
                break;
            case 5:
                ContextualIAManager.Companion companion = ContextualIAManager.f12843j;
                ((C6362a) obj3).invoke(obj, obj2);
                break;
            case 6:
                ScreenAiEngineIAManager.Companion companion2 = ScreenAiEngineIAManager.f12857k;
                ((C6362a) obj3).invoke(obj, obj2);
                break;
            case 7:
                ((C12011y) obj3).invoke(obj, obj2);
                break;
            case 8:
                ((C0260c) obj3).invoke(obj, obj2);
                break;
            default:
                ((C12011y) obj3).invoke(obj, obj2);
                break;
        }
    }
}
