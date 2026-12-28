package p522w9;

import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: w9.jc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11132jc {
    /* JADX INFO: renamed from: a */
    public static final boolean m20429a(Exception exc) {
        for (Throwable cause = exc; cause != null; cause = cause.getCause()) {
            String message = cause.getMessage();
            if (message != null && AbstractC12165o.m21672s(message, "stream was reset", true) && AbstractC12165o.m21672s(message, "NO_ERROR", true)) {
                return true;
            }
        }
        return false;
    }
}
