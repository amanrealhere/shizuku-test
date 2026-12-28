package p392qc;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: renamed from: qc.d */
/* JADX INFO: loaded from: classes.dex */
public class C8563d extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final StringBuffer f36184a;

    public C8563d(Exception exc, String str) {
        super(str == null ? exc != null ? exc.getMessage() : null : str, exc);
        if (!(exc instanceof C8563d)) {
            this.f36184a = new StringBuffer(200);
            return;
        }
        String string = ((C8563d) exc).f36184a.toString();
        StringBuffer stringBuffer = new StringBuffer(string.length() + 200);
        this.f36184a = stringBuffer;
        stringBuffer.append(string);
    }

    /* JADX INFO: renamed from: a */
    public static C8563d m17671a(Exception exc, String str) {
        C8563d c8563d = exc instanceof C8563d ? (C8563d) exc : new C8563d(exc, null);
        StringBuffer stringBuffer = c8563d.f36184a;
        if (str == null) {
            throw new NullPointerException("str == null");
        }
        stringBuffer.append(str);
        if (!str.endsWith("\n")) {
            stringBuffer.append('\n');
        }
        return c8563d;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        printStream.println(this.f36184a);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        printWriter.println(this.f36184a);
    }
}
