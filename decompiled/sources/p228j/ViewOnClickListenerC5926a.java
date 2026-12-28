package p228j;

import android.os.Message;
import android.view.View;
import androidx.picker.widget.SeslDatePicker;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.SwitchPreferenceCompat;

/* JADX INFO: renamed from: j.a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC5926a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26556a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26557b;

    public /* synthetic */ ViewOnClickListenerC5926a(int i11, Object obj) {
        this.f26556a = i11;
        this.f26557b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message messageObtain;
        Message message;
        Message message2;
        Message message3;
        switch (this.f26556a) {
            case 0:
                C5942i c5942i = (C5942i) this.f26557b;
                if (view == c5942i.f26693i && (message3 = c5942i.f26695k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view != c5942i.f26696l || (message2 = c5942i.f26698n) == null) {
                    messageObtain = (view != c5942i.f26699o || (message = c5942i.f26701q) == null) ? null : Message.obtain(message);
                } else {
                    messageObtain = Message.obtain(message2);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                c5942i.f26683I.obtainMessage(1, c5942i.f26686b).sendToTarget();
                break;
            case 1:
                SeslDatePicker seslDatePicker = (SeslDatePicker) this.f26557b;
                seslDatePicker.m1567p((seslDatePicker.f2365n2 + 1) % 2, true);
                break;
            case 2:
                ((Preference) this.f26557b).mo1621w(view);
                break;
            case 3:
                ((SwitchPreference) this.f26557b).mo1643b();
                break;
            default:
                ((SwitchPreferenceCompat) this.f26557b).mo1643b();
                break;
        }
    }
}
