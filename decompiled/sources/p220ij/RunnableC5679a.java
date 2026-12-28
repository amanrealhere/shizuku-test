package p220ij;

import android.content.Context;
import android.media.MediaScannerConnection;
import com.samsung.android.app.smartcapture.pinscreen.repository.GifFileSaveFactory;
import com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity;

/* JADX INFO: renamed from: ij.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5679a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25820a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f25821b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f25822c;

    public /* synthetic */ RunnableC5679a(Context context, String str, int i11) {
        this.f25820a = i11;
        this.f25821b = context;
        this.f25822c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f25820a;
        String str = this.f25822c;
        Context context = this.f25821b;
        switch (i11) {
            case 0:
                int i12 = GifFileSaveFactory.f13808d;
                MediaScannerConnection.scanFile(context, new String[]{str}, null, null);
                break;
            default:
                int i13 = GifPreviewActivity.f15862C3;
                MediaScannerConnection.scanFile(context, new String[]{str}, null, null);
                break;
        }
    }
}
