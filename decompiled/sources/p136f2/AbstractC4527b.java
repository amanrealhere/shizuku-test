package p136f2;

import android.view.ViewStructure;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;

/* JADX INFO: renamed from: f2.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4527b {
    /* JADX INFO: renamed from: a */
    public static void m11953a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
        contentCaptureSession.notifyViewsAppeared(list);
    }
}
