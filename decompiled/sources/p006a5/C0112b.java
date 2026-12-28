package p006a5;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;

/* JADX INFO: renamed from: a5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0112b {

    /* JADX INFO: renamed from: a */
    public final IntentFilter f292a;

    /* JADX INFO: renamed from: b */
    public final BroadcastReceiver f293b;

    /* JADX INFO: renamed from: c */
    public boolean f294c;

    /* JADX INFO: renamed from: d */
    public boolean f295d;

    public C0112b(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        this.f292a = intentFilter;
        this.f293b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("Receiver{");
        sb2.append(this.f293b);
        sb2.append(" filter=");
        sb2.append(this.f292a);
        if (this.f295d) {
            sb2.append(" DEAD");
        }
        sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        return sb2.toString();
    }
}
