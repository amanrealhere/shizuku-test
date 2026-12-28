package p398ql;

import android.graphics.ImageDecoder;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.TextExtractionCustomView;

/* JADX INFO: renamed from: ql.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8594a implements ImageDecoder.OnHeaderDecodedListener {
    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        int i11 = TextExtractionCustomView.f17799t2;
        imageDecoder.setMutableRequired(true);
    }
}
