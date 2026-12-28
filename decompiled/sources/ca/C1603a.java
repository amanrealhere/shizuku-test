package ca;

import kotlin.jvm.internal.AbstractC6405j;
import ls.AbstractC6835b;

/* JADX INFO: renamed from: ca.a */
/* JADX INFO: loaded from: classes.dex */
public class C1603a extends IllegalStateException {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f6533b = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6534a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1603a(int i11, String str, Throwable th2) {
        super(str, th2);
        this.f6534a = i11;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        switch (this.f6534a) {
            case 1:
                return null;
            default:
                return super.getCause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1603a(String str, int i11) {
        super(str);
        this.f6534a = i11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1603a(String str, boolean z9) {
        super(str);
        this.f6534a = 5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603a(String message) {
        super(message);
        this.f6534a = 5;
        AbstractC6405j.m14278f(message, "message");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603a() {
        super("Client already closed");
        this.f6534a = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603a(AbstractC6835b response, String cachedResponseText) {
        super("Bad response: " + response + ". Text: \"" + cachedResponseText + '\"');
        this.f6534a = 2;
        AbstractC6405j.m14278f(response, "response");
        AbstractC6405j.m14278f(cachedResponseText, "cachedResponseText");
    }
}
