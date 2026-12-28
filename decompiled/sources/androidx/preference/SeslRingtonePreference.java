package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.samsung.android.app.smartcapture.R;
import java.lang.reflect.Method;
import p303m5.AbstractC7171f0;
import p545x9.AbstractC11804m6;

/* JADX INFO: loaded from: classes.dex */
public class SeslRingtonePreference extends Preference {
    public SeslRingtonePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ringtonePreferenceStyle, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30483j, R.attr.ringtonePreferenceStyle, 0);
        typedArrayObtainStyledAttributes.getInt(0, 1);
        typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f2564Z = new Intent("android.intent.action.RINGTONE_PICKER");
        Method methodM21105d = AbstractC11804m6.m21105d(UserHandle.class, "hidden_myUserId", new Class[0]);
        if (methodM21105d != null) {
            boolean z9 = AbstractC11804m6.m21109h(null, methodM21105d, new Object[0]) instanceof Integer;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: r */
    public final Object mo1627r(TypedArray typedArray, int i11) {
        return typedArray.getString(i11);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: v */
    public final void mo1655v(Object obj, boolean z9) {
        String str = (String) obj;
        if (z9 || TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        m1656x(uri != null ? uri.toString() : "");
    }
}
