package io.ktor.client.engine.cio;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p040c0.C1275f;
import p355os.C7977d0;
import p545x9.AbstractC11678c0;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5714b extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7977d0 f25898b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f25899c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f25900d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5715c f25901e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f25902f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5714b(C7977d0 c7977d0, String str, int i11, C5715c c5715c, String str2) {
        super(0);
        this.f25898b = c7977d0;
        this.f25899c = str;
        this.f25900d = i11;
        this.f25901e = c5715c;
        this.f25902f = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zM20963a = AbstractC11678c0.m20963a(this.f25898b);
        C5715c c5715c = this.f25901e;
        return new C5726n(this.f25899c, this.f25900d, zM20963a, c5715c.f25906e, c5715c.f25903H, c5715c.f25905M, new C1275f(7, c5715c, this.f25902f));
    }
}
