package p449t;

import android.view.ActionMode;
import android.view.SearchEvent;
import android.view.Window;

/* JADX INFO: renamed from: t.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9614l {
    /* JADX INFO: renamed from: a */
    public static boolean m18733a(Window.Callback callback, SearchEvent searchEvent) {
        return callback.onSearchRequested(searchEvent);
    }

    /* JADX INFO: renamed from: b */
    public static ActionMode m18734b(Window.Callback callback, ActionMode.Callback callback2, int i11) {
        return callback.onWindowStartingActionMode(callback2, i11);
    }
}
