package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.graphics.Paint;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/TextHighlightRenderer;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextHighlightRenderer {

    /* JADX INFO: renamed from: a */
    public final WeakReference f12651a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f12652b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final Paint f12653c;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/TextHighlightRenderer$Companion;", "", "<init>", "()V", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public TextHighlightRenderer(OverlayView overlayView) {
        this.f12651a = new WeakReference(overlayView);
        Paint paint = new Paint();
        paint.setColor(overlayView.getContext().getResources().getColor(R.color.ai_select_text_highlight, null));
        paint.setStyle(Paint.Style.FILL);
        this.f12653c = paint;
    }
}
