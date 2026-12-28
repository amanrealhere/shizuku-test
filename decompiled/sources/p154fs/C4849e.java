package p154fs;

import ca.C1603a;
import kotlin.jvm.internal.AbstractC6405j;
import ls.AbstractC6835b;

/* JADX INFO: renamed from: fs.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4849e extends C1603a {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f23216c;

    /* JADX INFO: renamed from: d */
    public final String f23217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4849e(AbstractC6835b response, String cachedResponseText, int i11) {
        super(response, cachedResponseText);
        this.f23216c = i11;
        switch (i11) {
            case 1:
                AbstractC6405j.m14278f(response, "response");
                AbstractC6405j.m14278f(cachedResponseText, "cachedResponseText");
                super(response, cachedResponseText);
                this.f23217d = "Unhandled redirect: " + response.mo2303b().m2297c().mo2300D().f33906a + ' ' + response.mo2303b().m2297c().mo2302s() + ". Status: " + response.mo2307g() + ". Text: \"" + cachedResponseText + '\"';
                break;
            case 2:
                AbstractC6405j.m14278f(response, "response");
                AbstractC6405j.m14278f(cachedResponseText, "cachedResponseText");
                super(response, cachedResponseText);
                this.f23217d = "Server error(" + response.mo2303b().m2297c().mo2300D().f33906a + ' ' + response.mo2303b().m2297c().mo2302s() + ": " + response.mo2307g() + ". Text: \"" + cachedResponseText + '\"';
                break;
            default:
                AbstractC6405j.m14278f(response, "response");
                AbstractC6405j.m14278f(cachedResponseText, "cachedResponseText");
                this.f23217d = "Client request(" + response.mo2303b().m2297c().mo2300D().f33906a + ' ' + response.mo2303b().m2297c().mo2302s() + ") invalid: " + response.mo2307g() + ". Text: \"" + cachedResponseText + '\"';
                break;
        }
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        switch (this.f23216c) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f23217d;
    }
}
