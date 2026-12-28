package io.ktor.network.util;

import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p155ft.AbstractC4881a;

/* JADX INFO: renamed from: io.ktor.network.util.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5737d extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public static final C5737d f26017b = new C5737d(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TimeZone timeZone = AbstractC4881a.f23307a;
        return Long.valueOf(System.currentTimeMillis());
    }
}
