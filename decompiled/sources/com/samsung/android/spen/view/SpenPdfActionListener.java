package com.samsung.android.spen.view;

import com.samsung.android.spen.view.search.SpenSearchData;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H\u0016J \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/spen/view/SpenPdfActionListener;", "", "onLongPress", "", "pageIndex", "", "onImageSelected", "onSearchingText", "totalCount", "searchData", "Lcom/samsung/android/spen/view/search/SpenSearchData;", "onSearchTextFinished", "onZoom", "zoomRatio", "", "panX", "panY", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenPdfActionListener {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void onSearchTextFinished(SpenPdfActionListener spenPdfActionListener, int i11) {
        }

        public static void onSearchingText(SpenPdfActionListener spenPdfActionListener, int i11, SpenSearchData spenSearchData) {
        }

        public static void onZoom(SpenPdfActionListener spenPdfActionListener, float f11, float f12, float f13) {
        }
    }

    void onImageSelected(int pageIndex);

    void onLongPress(int pageIndex);

    void onSearchTextFinished(int totalCount);

    void onSearchingText(int totalCount, SpenSearchData searchData);

    void onZoom(float zoomRatio, float panX, float panY);
}
