package p136f2;

import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: renamed from: f2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4526a {
    /* JADX INFO: renamed from: a */
    public static AutofillId m11947a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j11) {
        return contentCaptureSession.newAutofillId(autofillId, j11);
    }

    /* JADX INFO: renamed from: b */
    public static ViewStructure m11948b(ContentCaptureSession contentCaptureSession, View view) {
        return contentCaptureSession.newViewStructure(view);
    }

    /* JADX INFO: renamed from: c */
    public static ViewStructure m11949c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j11) {
        return contentCaptureSession.newVirtualViewStructure(autofillId, j11);
    }

    /* JADX INFO: renamed from: d */
    public static void m11950d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
        contentCaptureSession.notifyViewAppeared(viewStructure);
    }

    /* JADX INFO: renamed from: e */
    public static void m11951e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
        contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
    }

    /* JADX INFO: renamed from: f */
    public static void m11952f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
        contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
    }
}
