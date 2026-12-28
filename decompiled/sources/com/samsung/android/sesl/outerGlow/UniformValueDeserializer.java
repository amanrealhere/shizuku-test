package com.samsung.android.sesl.outerGlow;

import androidx.annotation.Keep;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p610zc.C13109m;
import p610zc.C13114r;
import p610zc.C13115s;
import p610zc.InterfaceC13110n;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/sesl/outerGlow/UniformValueDeserializer;", "Lzc/n;", "", "<init>", "()V", "Lcom/google/gson/JsonElement;", OCRServiceConstant.KEY_PARAM_JSON, "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", "context", "deserialize", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Ljava/lang/Object;", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class UniformValueDeserializer implements InterfaceC13110n {
    @Override // p610zc.InterfaceC13110n
    @Keep
    public Object deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Object objValueOf;
        AbstractC6405j.m14278f(json, "json");
        AbstractC6405j.m14278f(typeOfT, "typeOfT");
        AbstractC6405j.m14278f(context, "context");
        if (json instanceof C13115s) {
            C13115s c13115sM3826r = json.m3826r();
            Serializable serializable = c13115sM3826r.f48319a;
            if (serializable instanceof Number) {
                objValueOf = Float.valueOf(c13115sM3826r.mo3822k());
            } else if (serializable instanceof String) {
                objValueOf = c13115sM3826r.mo3828t();
            } else {
                if (!(serializable instanceof Boolean)) {
                    throw new C13114r("Unsupported primitive uniform value type");
                }
                objValueOf = Boolean.valueOf(c13115sM3826r.mo3820h());
            }
            AbstractC6405j.m14275c(objValueOf);
            return objValueOf;
        }
        if (!(json instanceof C13109m)) {
            throw new C13114r("Unsupported uniform value type");
        }
        C13109m c13109mM3824m = json.m3824m();
        ArrayList<JsonElement> arrayList = c13109mM3824m.f48316a;
        int size = arrayList.size();
        if (size == 2) {
            return new float[]{c13109mM3824m.m22585w(0).mo3822k(), c13109mM3824m.m22585w(1).mo3822k()};
        }
        if (size == 3) {
            return new float[]{c13109mM3824m.m22585w(0).mo3822k(), c13109mM3824m.m22585w(1).mo3822k(), c13109mM3824m.m22585w(2).mo3822k()};
        }
        if (size == 4) {
            return new float[]{c13109mM3824m.m22585w(0).mo3822k(), c13109mM3824m.m22585w(1).mo3822k(), c13109mM3824m.m22585w(2).mo3822k(), c13109mM3824m.m22585w(3).mo3822k()};
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (JsonElement jsonElement : arrayList) {
            jsonElement.getClass();
            if (!(jsonElement instanceof C13115s)) {
                throw new C13114r("Array elements must be primitives");
            }
            C13115s c13115sM3826r2 = jsonElement.m3826r();
            Serializable serializable2 = c13115sM3826r2.f48319a;
            if (serializable2 instanceof Number) {
                arrayList2.add(Float.valueOf(c13115sM3826r2.mo3822k()));
            } else if (serializable2 instanceof String) {
                arrayList2.add(c13115sM3826r2.mo3828t());
            } else {
                if (!(serializable2 instanceof Boolean)) {
                    throw new C13114r("Unsupported array element type");
                }
                arrayList2.add(Boolean.valueOf(c13115sM3826r2.mo3820h()));
            }
        }
        return arrayList2;
    }
}
