package com.samsung.android.spen.pdf;

import android.view.Menu;
import android.view.MenuItem;
import com.samsung.android.settings.external.ExternalSettingsProvider;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfContextMenuListener;", "", "onCreateActionMode", "", ExternalSettingsProvider.EXTRA_MENU, "Landroid/view/Menu;", "onActionItemClicked", "item", "Landroid/view/MenuItem;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenPdfContextMenuListener {
    boolean onActionItemClicked(MenuItem item);

    boolean onCreateActionMode(Menu menu);
}
