package p132ez;

import android.util.Log;
import com.samsung.android.sivs.p073ai.sdkcommon.tts.TextToSpeechConst;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: ez.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4434d extends Handler {

    /* JADX INFO: renamed from: a */
    public static final C4434d f21953a = new C4434d();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord record) {
        int i11;
        int iMin;
        AbstractC6405j.m14278f(record, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = AbstractC4433c.f21951a;
        String loggerName = record.getLoggerName();
        AbstractC6405j.m14277e(loggerName, "record.loggerName");
        int iIntValue = record.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i11 = 5;
        } else {
            i11 = record.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = record.getMessage();
        AbstractC6405j.m14277e(message, "record.message");
        Throwable thrown = record.getThrown();
        String strM21668W = (String) AbstractC4433c.f21952b.get(loggerName);
        if (strM21668W == null) {
            strM21668W = AbstractC12165o.m21668W(23, loggerName);
        }
        if (Log.isLoggable(strM21668W, i11)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i12 = 0;
            while (i12 < length) {
                int iM21679z = AbstractC12165o.m21679z(message, '\n', i12, 4);
                if (iM21679z == -1) {
                    iM21679z = length;
                }
                while (true) {
                    iMin = Math.min(iM21679z, i12 + TextToSpeechConst.MAX_SPEECH_INPUT);
                    String strSubstring = message.substring(i12, iMin);
                    AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i11, strM21668W, strSubstring);
                    if (iMin >= iM21679z) {
                        break;
                    } else {
                        i12 = iMin;
                    }
                }
                i12 = iMin + 1;
            }
        }
    }
}
