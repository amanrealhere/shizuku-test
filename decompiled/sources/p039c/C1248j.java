package p039c;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.EnumC0555p;
import androidx.lifecycle.InterfaceC0567v;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p039c.C1248j;
import p133f.C4444a;
import p133f.C4448e;
import p133f.C4449f;
import p133f.C4450g;
import p133f.C4451h;
import p133f.C4453j;
import p133f.InterfaceC4445b;
import p162g.AbstractC4939b;
import p162g.C4938a;
import p232j3.InterfaceC6024a;
import p534wx.AbstractC11564l;
import p534wx.C11553a;

/* JADX INFO: renamed from: c.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1248j {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f5194a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f5195b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f5196c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayList f5197d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final transient LinkedHashMap f5198e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f5199f = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public final Bundle f5200g = new Bundle();

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractActivityC1250l f5201h;

    public C1248j(AbstractActivityC1250l abstractActivityC1250l) {
        this.f5201h = abstractActivityC1250l;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2971a(int i11, int i12, Intent intent) {
        String str = (String) this.f5194a.get(Integer.valueOf(i11));
        if (str == null) {
            return false;
        }
        C4448e c4448e = (C4448e) this.f5198e.get(str);
        if ((c4448e != null ? c4448e.f21970a : null) != null) {
            ArrayList arrayList = this.f5197d;
            if (arrayList.contains(str)) {
                c4448e.f21970a.mo572c(c4448e.f21971b.mo1261c(i12, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f5199f.remove(str);
        this.f5200g.putParcelable(str, new C4444a(i12, intent));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final void m2972b(int i11, AbstractC4939b contract, Object obj) {
        Bundle bundleExtra;
        int i12;
        AbstractC6405j.m14278f(contract, "contract");
        AbstractActivityC1250l abstractActivityC1250l = this.f5201h;
        C4938a c4938aMo1260b = contract.mo1260b(abstractActivityC1250l, obj);
        if (c4938aMo1260b != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC1247i(this, i11, c4938aMo1260b, 0));
            return;
        }
        Intent intentMo1259a = contract.mo1259a(abstractActivityC1250l, obj);
        if (intentMo1259a.getExtras() != null) {
            Bundle extras = intentMo1259a.getExtras();
            AbstractC6405j.m14275c(extras);
            if (extras.getClassLoader() == null) {
                intentMo1259a.setExtrasClassLoader(abstractActivityC1250l.getClassLoader());
            }
        }
        if (intentMo1259a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentMo1259a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentMo1259a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo1259a.getAction())) {
            String[] stringArrayExtra = intentMo1259a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            HashSet hashSet = new HashSet();
            for (String str : stringArrayExtra) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                }
            }
            int size = hashSet.size();
            String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
            if (size > 0) {
                if (size == stringArrayExtra.length) {
                    return;
                }
                int i13 = 0;
                for (int i14 = 0; i14 < stringArrayExtra.length; i14++) {
                    if (!hashSet.contains(Integer.valueOf(i14))) {
                        strArr[i13] = stringArrayExtra[i14];
                        i13++;
                    }
                }
            }
            if (abstractActivityC1250l instanceof InterfaceC6024a) {
            }
            abstractActivityC1250l.requestPermissions(stringArrayExtra, i11);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo1259a.getAction())) {
            abstractActivityC1250l.startActivityForResult(intentMo1259a, i11, bundle);
            return;
        }
        C4453j c4453j = (C4453j) intentMo1259a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            AbstractC6405j.m14275c(c4453j);
            i12 = i11;
            try {
                abstractActivityC1250l.startIntentSenderForResult(c4453j.f21979a, i12, c4453j.f21980b, c4453j.f21981c, c4453j.f21982d, 0, bundle);
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                new Handler(Looper.getMainLooper()).post(new RunnableC1247i(this, i12, e, 1));
            }
        } catch (IntentSender.SendIntentException e11) {
            e = e11;
            i12 = i11;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C4451h m2973c(final String key, LifecycleOwner lifecycleOwner, final AbstractC4939b contract, final InterfaceC4445b callback) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(contract, "contract");
        AbstractC6405j.m14278f(callback, "callback");
        AbstractC0557q lifecycle = lifecycleOwner.getLifecycle();
        C0573y c0573y = (C0573y) lifecycle;
        if (c0573y.f2218d.m1509a(EnumC0555p.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + c0573y.f2218d + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        m2975e(key);
        LinkedHashMap linkedHashMap = this.f5196c;
        C4449f c4449f = (C4449f) linkedHashMap.get(key);
        if (c4449f == null) {
            c4449f = new C4449f(lifecycle);
        }
        InterfaceC0567v interfaceC0567v = new InterfaceC0567v() { // from class: f.d
            @Override // androidx.lifecycle.InterfaceC0567v
            /* JADX INFO: renamed from: e */
            public final void mo1258e(LifecycleOwner lifecycleOwner2, EnumC0553o enumC0553o) {
                C1248j c1248j = this.f21966a;
                LinkedHashMap linkedHashMap2 = c1248j.f5198e;
                EnumC0553o enumC0553o2 = EnumC0553o.ON_START;
                String str = key;
                if (enumC0553o2 != enumC0553o) {
                    if (EnumC0553o.ON_STOP == enumC0553o) {
                        linkedHashMap2.remove(str);
                        return;
                    } else {
                        if (EnumC0553o.ON_DESTROY == enumC0553o) {
                            c1248j.m2976f(str);
                            return;
                        }
                        return;
                    }
                }
                Bundle bundle = c1248j.f5200g;
                LinkedHashMap linkedHashMap3 = c1248j.f5199f;
                AbstractC4939b abstractC4939b = contract;
                InterfaceC4445b interfaceC4445b = callback;
                linkedHashMap2.put(str, new C4448e(abstractC4939b, interfaceC4445b));
                if (linkedHashMap3.containsKey(str)) {
                    Object obj = linkedHashMap3.get(str);
                    linkedHashMap3.remove(str);
                    interfaceC4445b.mo572c(obj);
                }
                C4444a c4444a = (C4444a) bundle.getParcelable(str, C4444a.class);
                if (c4444a != null) {
                    bundle.remove(str);
                    interfaceC4445b.mo572c(abstractC4939b.mo1261c(c4444a.f21964a, c4444a.f21965b));
                }
            }
        };
        c4449f.f21972a.mo1512a(interfaceC0567v);
        c4449f.f21973b.add(interfaceC0567v);
        linkedHashMap.put(key, c4449f);
        return new C4451h(this, key, contract, 0);
    }

    /* JADX INFO: renamed from: d */
    public final C4451h m2974d(String key, AbstractC4939b abstractC4939b, InterfaceC4445b interfaceC4445b) {
        AbstractC6405j.m14278f(key, "key");
        m2975e(key);
        this.f5198e.put(key, new C4448e(abstractC4939b, interfaceC4445b));
        LinkedHashMap linkedHashMap = this.f5199f;
        if (linkedHashMap.containsKey(key)) {
            Object obj = linkedHashMap.get(key);
            linkedHashMap.remove(key);
            interfaceC4445b.mo572c(obj);
        }
        Bundle bundle = this.f5200g;
        C4444a c4444a = (C4444a) bundle.getParcelable(key, C4444a.class);
        if (c4444a != null) {
            bundle.remove(key);
            interfaceC4445b.mo572c(abstractC4939b.mo1261c(c4444a.f21964a, c4444a.f21965b));
        }
        return new C4451h(this, key, abstractC4939b, 1);
    }

    /* JADX INFO: renamed from: e */
    public final void m2975e(String str) {
        LinkedHashMap linkedHashMap = this.f5195b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : (C11553a) AbstractC11564l.m20815h(C4450g.f21974b)) {
            Integer numValueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f5194a;
            if (!linkedHashMap2.containsKey(numValueOf)) {
                int iIntValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: f */
    public final void m2976f(String key) {
        Integer num;
        AbstractC6405j.m14278f(key, "key");
        if (!this.f5197d.contains(key) && (num = (Integer) this.f5195b.remove(key)) != null) {
            this.f5194a.remove(num);
        }
        this.f5198e.remove(key);
        LinkedHashMap linkedHashMap = this.f5199f;
        if (linkedHashMap.containsKey(key)) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("Dropping pending result for request ", key, ": ");
            sbM8501r.append(linkedHashMap.get(key));
            Log.w("ActivityResultRegistry", sbM8501r.toString());
            linkedHashMap.remove(key);
        }
        Bundle bundle = this.f5200g;
        if (bundle.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((C4444a) bundle.getParcelable(key, C4444a.class)));
            bundle.remove(key);
        }
        LinkedHashMap linkedHashMap2 = this.f5196c;
        C4449f c4449f = (C4449f) linkedHashMap2.get(key);
        if (c4449f != null) {
            ArrayList arrayList = c4449f.f21973b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c4449f.f21972a.mo1513b((InterfaceC0567v) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(key);
        }
    }
}
