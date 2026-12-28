package p449t;

import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.Window;
import java.util.List;

/* JADX INFO: renamed from: t.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9615m {
    /* JADX INFO: renamed from: a */
    public static void m18735a(Window.Callback callback, List<KeyboardShortcutGroup> list, Menu menu, int i11) {
        callback.onProvideKeyboardShortcuts(list, menu, i11);
    }
}
