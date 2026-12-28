package c50;

import as.C0770b;
import java.io.Serializable;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: c50.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C1558b extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6367a;

    /* JADX INFO: renamed from: b */
    public final Serializable f6368b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1558b(int i11, Exception exc, String str) {
        super(str);
        this.f6367a = i11;
        this.f6368b = exc;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        switch (this.f6367a) {
            case 0:
                return (Exception) this.f6368b;
            case 1:
                return (Exception) this.f6368b;
            case 2:
                return (Exception) this.f6368b;
            default:
                return super.getCause();
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        switch (this.f6367a) {
            case 3:
                return (String) this.f6368b;
            default:
                return super.getMessage();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1558b(String str) {
        super(str);
        this.f6367a = 2;
    }

    public C1558b(C0770b call) {
        this.f6367a = 3;
        AbstractC6405j.m14278f(call, "call");
        this.f6368b = "Response already received: " + call;
    }
}
