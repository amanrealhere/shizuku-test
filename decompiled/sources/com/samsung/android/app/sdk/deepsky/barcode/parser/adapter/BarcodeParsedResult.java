package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "", DynamicActionBarProvider.METHOD_GET_DATA, "", "getBody", "getBodyTts", "getActions", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "getSnackBarTitle", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface BarcodeParsedResult {
    List<Action> getActions();

    String getBody();

    String getBodyTts();

    String getSnackBarTitle();

    String getTitle();
}
