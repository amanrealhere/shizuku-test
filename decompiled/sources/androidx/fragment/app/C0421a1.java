package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7340w;
import p133f.C4444a;
import p133f.C4453j;
import p162g.AbstractC4939b;
import p162g.C4938a;

/* JADX INFO: renamed from: androidx.fragment.app.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0421a1 extends AbstractC4939b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1798a;

    public /* synthetic */ C0421a1(int i11) {
        this.f1798a = i11;
    }

    @Override // p162g.AbstractC4939b
    /* JADX INFO: renamed from: a */
    public final Intent mo1259a(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.f1798a) {
            case 0:
                C4453j c4453j = (C4453j) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = c4453j.f21980b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        c4453j = new C4453j(c4453j.f21979a, null, c4453j.f21981c, c4453j.f21982d);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c4453j);
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                String[] input = (String[]) obj;
                AbstractC6405j.m14278f(input, "input");
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
                AbstractC6405j.m14277e(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra;
            default:
                Intent input2 = (Intent) obj;
                AbstractC6405j.m14278f(input2, "input");
                return input2;
        }
    }

    @Override // p162g.AbstractC4939b
    /* JADX INFO: renamed from: b */
    public C4938a mo1260b(Context context, Object obj) {
        switch (this.f1798a) {
            case 1:
                String[] input = (String[]) obj;
                AbstractC6405j.m14278f(input, "input");
                if (input.length == 0) {
                    return new C4938a(C7340w.f30922a);
                }
                for (String str : input) {
                    if (str == null) {
                        throw new NullPointerException("permission must be non-null");
                    }
                    if (context.checkPermission(str, Process.myPid(), Process.myUid()) != 0) {
                        return null;
                    }
                }
                int iM15647a = AbstractC7315c0.m15647a(input.length);
                if (iM15647a < 16) {
                    iM15647a = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
                for (String str2 : input) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new C4938a(linkedHashMap);
            default:
                return super.mo1260b(context, obj);
        }
    }

    @Override // p162g.AbstractC4939b
    /* JADX INFO: renamed from: c */
    public final Object mo1261c(int i11, Intent intent) {
        switch (this.f1798a) {
            case 0:
                return new C4444a(i11, intent);
            case 1:
                if (i11 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i12 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i12 == 0));
                        }
                        return AbstractC7313b0.m15645l(AbstractC7332o.m15715C0(AbstractC7329l.m15704u(stringArrayExtra), arrayList));
                    }
                }
                return C7340w.f30922a;
            default:
                return new C4444a(i11, intent);
        }
    }
}
