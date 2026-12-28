package va;

import android.content.Context;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.C0079g;
import p083d4.C3902p;
import p331o.AbstractC7710c;
import p331o.C7708a;
import p381q.C8363a;
import p458ta.InterfaceC9782a;
import p495v3.AbstractC10659a;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: va.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10745b implements InterfaceC9782a {

    /* JADX INFO: renamed from: d */
    public static final C10744a f42880d;

    /* JADX INFO: renamed from: e */
    public static final List f42881e;

    /* JADX INFO: renamed from: a */
    public final C8363a f42882a = new C8363a();

    /* JADX INFO: renamed from: b */
    public List f42883b = C7339v.f30921a;

    /* JADX INFO: renamed from: c */
    public final String f42884c;

    static {
        C10744a c10744a = new C10744a(R.dimen.sesl_figma_elevation_zero, new C7708a(AbstractC7710c.f32198a, AbstractC7710c.f32199b));
        f42880d = c10744a;
        f42881e = AbstractC7333p.m15780j(c10744a, new C10744a(R.dimen.sesl_figma_elevation_sm, new C7708a(AbstractC7710c.f32200c, AbstractC7710c.f32201d)), new C10744a(R.dimen.sesl_figma_elevation_md, new C7708a(AbstractC7710c.f32202e, AbstractC7710c.f32203f)), new C10744a(R.dimen.sesl_figma_elevation_lg, new C7708a(AbstractC7710c.f32204g, AbstractC7710c.f32205h)), new C10744a(R.dimen.sesl_figma_elevation_xl, new C7708a(AbstractC7710c.f32206i, AbstractC7710c.f32207j)));
    }

    public C10745b(Context context) {
        m20078b(context);
        this.f42884c = "SeslFloatingBlurElevationPolicy";
    }

    /* JADX INFO: renamed from: a */
    public final C3902p m20077a(Context context, float f11) {
        if (this.f42883b.isEmpty()) {
            m20078b(context);
        }
        List list = this.f42883b;
        if (list.isEmpty()) {
            AbstractC10659a.m20003d(this, "curveParameterForElevation se is empty. return default Blur Info");
            return (C3902p) f42880d.f42879b.mo15950a(context);
        }
        if (f11 <= ((Number) ((Pair) AbstractC7332o.m15720H(list)).f28131a).floatValue()) {
            return (C3902p) ((C7708a) ((Pair) AbstractC7332o.m15720H(list)).f28132b).mo15950a(context);
        }
        if (f11 >= ((Number) ((Pair) AbstractC7332o.m15729Q(list)).f28131a).floatValue()) {
            return (C3902p) ((C7708a) ((Pair) AbstractC7332o.m15729Q(list)).f28132b).mo15950a(context);
        }
        int i11 = 0;
        while (i11 < list.size() - 1) {
            int i12 = i11 + 1;
            if (((Number) ((Pair) list.get(i12)).f28131a).floatValue() >= f11) {
                break;
            }
            i11 = i12;
        }
        Pair pair = (Pair) list.get(i11);
        float fFloatValue = ((Number) pair.f28131a).floatValue();
        C7708a c7708a = (C7708a) pair.f28132b;
        Pair pair2 = (Pair) list.get(i11 + 1);
        float fFloatValue2 = ((Number) pair2.f28131a).floatValue();
        C7708a c7708a2 = (C7708a) pair2.f28132b;
        if (f11 <= fFloatValue) {
            return (C3902p) c7708a.mo15950a(context);
        }
        float f12 = fFloatValue2 - fFloatValue;
        return this.f42882a.evaluate(f12 > 0.0f ? AbstractC11346v1.m20595b((f11 - fFloatValue) / f12, 0.0f, 1.0f) : 1.0f, (C3902p) c7708a.mo15950a(context), (C3902p) c7708a2.mo15950a(context));
    }

    /* JADX INFO: renamed from: b */
    public final void m20078b(Context context) {
        List<C10744a> list = f42881e;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        for (C10744a c10744a : list) {
            arrayList.add(new Pair(Float.valueOf(context.getResources().getDimension(c10744a.f42878a)), c10744a.f42879b));
        }
        this.f42883b = AbstractC7332o.m15754p0(arrayList, new C0079g(23));
        AbstractC10659a.m20000a(this, "update context policy=" + this.f42883b);
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return this.f42884c;
    }
}
