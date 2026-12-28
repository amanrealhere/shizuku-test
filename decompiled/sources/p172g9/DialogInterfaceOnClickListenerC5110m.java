package p172g9;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: renamed from: g9.m */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC5110m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24016a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f24017b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24018c;

    public /* synthetic */ DialogInterfaceOnClickListenerC5110m(Intent intent, Object obj, int i11) {
        this.f24016a = i11;
        this.f24017b = intent;
        this.f24018c = obj;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [f9.f, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public final void m12586a() {
        switch (this.f24016a) {
            case 0:
                Intent intent = this.f24017b;
                if (intent != null) {
                    ((GoogleApiActivity) this.f24018c).startActivityForResult(intent, 2);
                }
                break;
            default:
                Intent intent2 = this.f24017b;
                if (intent2 != null) {
                    this.f24018c.m12125b(intent2, 2);
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        try {
            try {
                m12586a();
            } catch (ActivityNotFoundException e2) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e2);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
