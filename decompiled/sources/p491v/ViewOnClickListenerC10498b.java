package p491v;

import android.view.View;
import androidx.appcompat.widget.SeslSwitchBar;
import androidx.appcompat.widget.SeslToggleSwitch;
import androidx.appcompat.widget.Toolbar;
import p449t.AbstractC9604b;
import p464u.C9949m;

/* JADX INFO: renamed from: v.b */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC10498b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41996a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41997b;

    public /* synthetic */ ViewOnClickListenerC10498b(int i11, Object obj) {
        this.f41996a = i11;
        this.f41997b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f41996a) {
            case 0:
                ((AbstractC9604b) this.f41997b).mo13648c();
                return;
            case 1:
                SeslSwitchBar seslSwitchBar = (SeslSwitchBar) this.f41997b;
                SeslToggleSwitch seslToggleSwitch = seslSwitchBar.f1105b;
                if (seslToggleSwitch == null || !seslToggleSwitch.isEnabled()) {
                    return;
                }
                try {
                    seslSwitchBar.f1114l2 = true;
                    SeslToggleSwitch seslToggleSwitch2 = seslSwitchBar.f1105b;
                    seslToggleSwitch2.setChecked(true ^ seslToggleSwitch2.isChecked());
                    return;
                } finally {
                    seslSwitchBar.f1114l2 = false;
                }
            default:
                C10600u3 c10600u3 = ((Toolbar) this.f41997b).f1177H2;
                C9949m c9949m = c10600u3 == null ? null : c10600u3.f42347b;
                if (c9949m != null) {
                    c9949m.collapseActionView();
                    return;
                }
                return;
        }
    }
}
