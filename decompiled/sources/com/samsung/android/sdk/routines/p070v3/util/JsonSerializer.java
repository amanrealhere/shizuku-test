package com.samsung.android.sdk.routines.p070v3.util;

import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import mu.C7328k;
import p005a4.C0099k;
import p191hb.C5374f;
import p330ny.InterfaceC7696a;
import p463ty.AbstractC9913l;
import p463ty.C9904c;
import p545x9.AbstractC11759i9;
import p545x9.AbstractC11761j;
import p554xk.C12033a;
import sy.AbstractC9564c;
import sy.AbstractC9575m;
import sy.C9570h;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001J\u001c\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00028\u0000H\u0086\b¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0007\u001a\u00020\u0006\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00028\u0000H\u0086\b¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u00020\u0006*\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\u0086\b¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u0004\u0010\rJ\u001c\u0010\u000e\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0006H\u0086\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/util/JsonSerializer;", "", "T", "", "encodeToJsonString", "(Ljava/lang/Object;)Ljava/lang/String;", "Lsy/m;", "encodeToJsonElement", "(Ljava/lang/Object;)Lsy/m;", "parseToJsonElement", "(Ljava/lang/String;)Lsy/m;", "decodeFromJsonString", "(Ljava/lang/String;)Ljava/lang/Object;", "(Lsy/m;)Ljava/lang/String;", "decodeFromJsonElement", "(Lsy/m;)Ljava/lang/Object;", "Lsy/c;", "a", "Lsy/c;", "getJson", "()Lsy/c;", OCRServiceConstant.KEY_PARAM_JSON, "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class JsonSerializer {
    public static final JsonSerializer INSTANCE = new JsonSerializer();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final AbstractC9564c json = AbstractC11759i9.m21073a(new C12033a(1));

    /* JADX INFO: renamed from: a */
    public static final Unit m8687a(C9570h Json) {
        AbstractC6405j.m14278f(Json, "$this$Json");
        Json.f39278d = false;
        Json.f39277c = true;
        Json.f39275a = true;
        Json.f39279e = true;
        return Unit.f28134a;
    }

    public final <T> T decodeFromJsonElement(AbstractC9575m abstractC9575m) {
        AbstractC6405j.m14278f(abstractC9575m, "<this>");
        C5374f c5374f = getJson().f39265b;
        AbstractC6405j.m14281i();
        throw null;
    }

    public final <T> T decodeFromJsonString(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        C5374f c5374f = getJson().f39265b;
        AbstractC6405j.m14281i();
        throw null;
    }

    public final <T> AbstractC9575m encodeToJsonElement(T t5) {
        C5374f c5374f = getJson().f39265b;
        AbstractC6405j.m14281i();
        throw null;
    }

    public final String encodeToJsonString(AbstractC9575m abstractC9575m) {
        char[] cArr;
        AbstractC6405j.m14278f(abstractC9575m, "<this>");
        AbstractC9564c abstractC9564c = json;
        InterfaceC7696a interfaceC7696aM21075b = AbstractC11761j.m21075b(abstractC9564c.f39265b, AbstractC6416u.m14285a(AbstractC9575m.class));
        C0099k c0099k = new C0099k(8, false);
        C9904c c9904c = C9904c.f40575c;
        synchronized (c9904c) {
            C7328k c7328k = (C7328k) c9904c.f1667b;
            cArr = null;
            char[] cArr2 = (char[]) (c7328k.isEmpty() ? null : c7328k.removeLast());
            if (cArr2 != null) {
                c9904c.f1666a -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        c0099k.f268c = cArr;
        try {
            AbstractC9913l.m19166h(abstractC9564c, c0099k, interfaceC7696aM21075b, abstractC9575m);
            return c0099k.toString();
        } finally {
            c0099k.m327x();
        }
    }

    public final AbstractC9564c getJson() {
        return json;
    }

    public final AbstractC9575m parseToJsonElement(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        return json.m18713b(str);
    }

    public final <T> String encodeToJsonString(T t5) {
        C5374f c5374f = getJson().f39265b;
        AbstractC6405j.m14281i();
        throw null;
    }
}
