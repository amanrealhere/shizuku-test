package p303m5;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.preference.Preference;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: m5.p */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnCreateContextMenuListenerC7185p implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a */
    public final Preference f30507a;

    public ViewOnCreateContextMenuListenerC7185p(Preference preference) {
        this.f30507a = preference;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Preference preference = this.f30507a;
        CharSequence charSequenceMo1634h = preference.mo1634h();
        if (!preference.f2587w2 || TextUtils.isEmpty(charSequenceMo1634h)) {
            return;
        }
        contextMenu.setHeaderTitle(charSequenceMo1634h);
        contextMenu.add(0, 0, 0, R.string.copy).setOnMenuItemClickListener(this);
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Preference preference = this.f30507a;
        ClipboardManager clipboardManager = (ClipboardManager) preference.mo1646e().getSystemService("clipboard");
        CharSequence charSequenceMo1634h = preference.mo1634h();
        clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceMo1634h));
        Toast.makeText(preference.mo1646e(), preference.mo1646e().getString(R.string.preference_copied, charSequenceMo1634h), 0).show();
        return true;
    }
}
