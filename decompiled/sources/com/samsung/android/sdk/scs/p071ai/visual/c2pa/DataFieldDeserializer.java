package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import gd.C5130a;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import p610zc.C13109m;
import p610zc.C13113q;
import p610zc.InterfaceC13110n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/visual/c2pa/DataFieldDeserializer;", "Lzc/n;", "", "<init>", "()V", "Lcom/google/gson/JsonElement;", OCRServiceConstant.KEY_PARAM_JSON, "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", "context", "deserialize", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Ljava/lang/Object;", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class DataFieldDeserializer implements InterfaceC13110n {
    @Override // p610zc.InterfaceC13110n
    public Object deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        if (json == null) {
            return null;
        }
        if (json instanceof C13113q) {
            json = json.m3825q().m22588B("actions");
        } else if (!(json instanceof C13109m)) {
            json = null;
        }
        return new Data(context != null ? (List) context.mo3817k(json, new C5130a<List<? extends Action>>() { // from class: com.samsung.android.sdk.scs.ai.visual.c2pa.DataFieldDeserializer$deserialize$actionsList$1
        }.getType()) : null);
    }
}
