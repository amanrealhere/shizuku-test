package com.google.common.util.concurrent;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: com.google.common.util.concurrent.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1728c extends Throwable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7349a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1728c(String str, int i11) {
        super(str);
        this.f7349a = i11;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        switch (this.f7349a) {
            case 0:
            case 2:
                return this;
            case 1:
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1728c(String message) {
        super(message);
        this.f7349a = 1;
        AbstractC6405j.m14278f(message, "message");
    }
}
