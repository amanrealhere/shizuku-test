package com.samsung.android.spen.pen.engine;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/engine/SpenRemoverListener;", "", "onHighlighterRemoverTouchesNormalStroke", "", "onTapeRemoverTouchesNonTapeStroke", "onRemoverFinished", "tooltype", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenRemoverListener {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void onRemoverFinished(SpenRemoverListener spenRemoverListener, int i11) {
        }

        public static void onTapeRemoverTouchesNonTapeStroke(SpenRemoverListener spenRemoverListener) {
        }
    }

    void onHighlighterRemoverTouchesNormalStroke();

    void onRemoverFinished(int tooltype);

    void onTapeRemoverTouchesNonTapeStroke();
}
