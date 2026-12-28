package com.samsung.android.sdk.routines.p070v3.internal;

import androidx.fragment.app.C0422a2;
import com.google.gson.JsonElement;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterType;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.RawParameter;
import gd.C5130a;
import java.io.IOException;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p610zc.C13107k;
import p610zc.C13108l;
import p610zc.C13111o;
import p610zc.C13117u;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ%\u0010\b\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0019\u0010\b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0006*\u00028\u0000H\u0007¢\u0006\u0004\b\r\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0006\u0018\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0086\b¢\u0006\u0004\b\u0011\u0010\u0013J'\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0015J+\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u000e\u001a\u00020\u00162\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0017J%\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0018¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/internal/GsonWrapper;", "", "", "", "isRawParameterConvertableJsonString", "(Ljava/lang/String;)Z", "T", "data", "toJson", "(Ljava/lang/Object;)Ljava/lang/String;", "Ljava/lang/reflect/Type;", "type", "(Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/String;", "toJsonDirectly", OCRServiceConstant.KEY_PARAM_JSON, "Ljava/lang/Class;", "classOfT", "fromJson", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "(Ljava/lang/String;)Ljava/lang/Object;", "typeOfT", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "Lcom/google/gson/JsonElement;", "(Lcom/google/gson/JsonElement;Ljava/lang/Class;)Ljava/lang/Object;", "(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class GsonWrapper {
    public static final GsonWrapper INSTANCE = new GsonWrapper();

    public static final boolean isRawParameterConvertableJsonString(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        RawParameter rawParameter = (RawParameter) INSTANCE.fromJson(str, RawParameter.class);
        return (rawParameter == null || rawParameter.getType() == null || ParameterType.INSTANCE.fromValue(rawParameter.getType()) == ParameterType.ANY) ? false : true;
    }

    public final <T> T fromJson(JsonElement json, Class<T> classOfT) {
        AbstractC6405j.m14278f(json, "json");
        AbstractC6405j.m14278f(classOfT, "classOfT");
        try {
            C13108l c13108l = new C13108l();
            c13108l.f48308i = true;
            return (T) new C13107k(c13108l).m22568a(json, C5130a.get((Class) classOfT));
        } catch (C13117u unused) {
            return null;
        }
    }

    public final <T> String toJson(T data) {
        try {
            C13108l c13108l = new C13108l();
            c13108l.f48308i = true;
            return new C13107k(c13108l).m22577j(data);
        } catch (C13111o unused) {
            return null;
        }
    }

    public final <T> String toJsonDirectly(T t5) {
        String json;
        return (t5 == null || (json = toJson(t5)) == null) ? "" : json;
    }

    public final <T> T fromJson(JsonElement json, Type typeOfT) {
        AbstractC6405j.m14278f(json, "json");
        AbstractC6405j.m14278f(typeOfT, "typeOfT");
        try {
            C13108l c13108l = new C13108l();
            c13108l.f48308i = true;
            return (T) new C13107k(c13108l).m22568a(json, C5130a.get(typeOfT));
        } catch (C13117u unused) {
            return null;
        }
    }

    public final <T> String toJson(T data, Type type) {
        AbstractC6405j.m14278f(type, "type");
        try {
            C13108l c13108l = new C13108l();
            c13108l.f48308i = true;
            C13107k c13107k = new C13107k(c13108l);
            StringBuilder sb2 = new StringBuilder();
            try {
                c13107k.m22579l(data, type, c13107k.m22576i(new C0422a2(sb2)));
                return sb2.toString();
            } catch (IOException e2) {
                throw new C13111o(e2);
            }
        } catch (C13111o unused) {
            return null;
        }
    }

    public final <T> T fromJson(String json, Class<T> classOfT) {
        AbstractC6405j.m14278f(classOfT, "classOfT");
        if (json == null) {
            return null;
        }
        try {
            C13108l c13108l = new C13108l();
            c13108l.f48308i = true;
            return (T) new C13107k(c13108l).m22571d(json, classOfT);
        } catch (Exception unused) {
            return null;
        }
    }

    public final <T> T fromJson(String json, Type typeOfT) {
        AbstractC6405j.m14278f(typeOfT, "typeOfT");
        if (json == null) {
            return null;
        }
        try {
            C13108l c13108l = new C13108l();
            c13108l.f48308i = true;
            return (T) new C13107k(c13108l).m22572e(json, typeOfT);
        } catch (Exception unused) {
            return null;
        }
    }

    public final /* synthetic */ <T> T fromJson(String json) {
        AbstractC6405j.m14281i();
        throw null;
    }
}
