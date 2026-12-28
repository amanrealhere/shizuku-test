package com.samsung.android.sdk.routines.p070v3.template;

import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7323g0;
import p004a3.AbstractC0073a;
import p200hv.C5478g;
import p200hv.C5479h;
import p534wx.AbstractC11564l;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12161k;
import p566xx.C12163m;
import p566xx.InterfaceC12160j;
import p578y9.AbstractC12524md;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\rJ%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/UiTextPlaceholderContract;", "", "", "template", "", "argCount", "what", "", EternalContract.METHOD_VALIDATE, "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/samsung/android/sdk/routines/v3/template/UiTextPlaceholderContract$Analysis;", "analyze", "(Ljava/lang/String;I)Lcom/samsung/android/sdk/routines/v3/template/UiTextPlaceholderContract$Analysis;", "Analysis", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class UiTextPlaceholderContract {
    public static final UiTextPlaceholderContract INSTANCE = new UiTextPlaceholderContract();

    /* JADX INFO: renamed from: a */
    public static final C12163m f18272a = new C12163m("%(?:(\\d+)\\$)?([-#+ 0,(<]*)?(\\d+)?(?:\\.(\\d+))?(?:[tT][HIklMSLNpzZsQBbhAaCYyjmdeRTrDFc]|[bBhHsScCdoxXeEfgGaA%n])");

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bJ\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\r¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/UiTextPlaceholderContract$Analysis;", "", "", "requiredArgCount", "", "allIndexed", "mixedIndexing", "malformed", "<init>", "(IZZZ)V", "component1", "()I", "component2", "()Z", "component3", "component4", "copy", "(IZZZ)Lcom/samsung/android/sdk/routines/v3/template/UiTextPlaceholderContract$Analysis;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getRequiredArgCount", "b", "Z", "getAllIndexed", "c", "getMixedIndexing", "d", "getMalformed", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class Analysis {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int requiredArgCount;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean allIndexed;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean mixedIndexing;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean malformed;

        public Analysis(int i11, boolean z9, boolean z11, boolean z12) {
            this.requiredArgCount = i11;
            this.allIndexed = z9;
            this.mixedIndexing = z11;
            this.malformed = z12;
        }

        public static /* synthetic */ Analysis copy$default(Analysis analysis, int i11, boolean z9, boolean z11, boolean z12, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = analysis.requiredArgCount;
            }
            if ((i12 & 2) != 0) {
                z9 = analysis.allIndexed;
            }
            if ((i12 & 4) != 0) {
                z11 = analysis.mixedIndexing;
            }
            if ((i12 & 8) != 0) {
                z12 = analysis.malformed;
            }
            return analysis.copy(i11, z9, z11, z12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRequiredArgCount() {
            return this.requiredArgCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAllIndexed() {
            return this.allIndexed;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getMixedIndexing() {
            return this.mixedIndexing;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getMalformed() {
            return this.malformed;
        }

        public final Analysis copy(int requiredArgCount, boolean allIndexed, boolean mixedIndexing, boolean malformed) {
            return new Analysis(requiredArgCount, allIndexed, mixedIndexing, malformed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analysis)) {
                return false;
            }
            Analysis analysis = (Analysis) other;
            return this.requiredArgCount == analysis.requiredArgCount && this.allIndexed == analysis.allIndexed && this.mixedIndexing == analysis.mixedIndexing && this.malformed == analysis.malformed;
        }

        public final boolean getAllIndexed() {
            return this.allIndexed;
        }

        public final boolean getMalformed() {
            return this.malformed;
        }

        public final boolean getMixedIndexing() {
            return this.mixedIndexing;
        }

        public final int getRequiredArgCount() {
            return this.requiredArgCount;
        }

        public int hashCode() {
            return Boolean.hashCode(this.malformed) + AbstractC0073a.m151c(AbstractC0073a.m151c(Integer.hashCode(this.requiredArgCount) * 31, 31, this.allIndexed), 31, this.mixedIndexing);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Analysis(requiredArgCount=");
            sb2.append(this.requiredArgCount);
            sb2.append(", allIndexed=");
            sb2.append(this.allIndexed);
            sb2.append(", mixedIndexing=");
            sb2.append(this.mixedIndexing);
            sb2.append(", malformed=");
            return AbstractC2834b.m8497n(sb2, this.malformed, ')');
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x015c A[EDGE_INSN: B:76:0x015c->B:77:0x015d BREAK  A[LOOP:2: B:71:0x0148->B:110:?]] */
    public final Analysis analyze(String template, int argCount) {
        boolean z9;
        boolean z11;
        AbstractC6405j.m14278f(template, "template");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listM20819l = AbstractC11564l.m20819l(C12163m.m21639c(f18272a, template));
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM20819l, 10));
        Iterator it = listM20819l.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C12161k) ((InterfaceC12160j) it.next())).m21636b().f25222a));
        }
        Set setM15711A0 = AbstractC7332o.m15711A0(arrayList);
        boolean z12 = listM20819l.isEmpty() && argCount == 0;
        Iterable c5479h = new C5479h(0, template.length() - 1, 1);
        if ((c5479h instanceof Collection) && ((Collection) c5479h).isEmpty()) {
            z9 = false;
        } else {
            C5478g it2 = c5479h.iterator();
            while (true) {
                if (it2.f25227c) {
                    int iNextInt = it2.nextInt();
                    if (template.charAt(iNextInt) == '%' && !setM15711A0.contains(Integer.valueOf(iNextInt))) {
                        if (z12) {
                            INSTANCE.getClass();
                            int i11 = iNextInt + 1;
                            Character chValueOf = (i11 < 0 || i11 >= template.length()) ? null : Character.valueOf(template.charAt(i11));
                            if (chValueOf != null) {
                                char cCharValue = chValueOf.charValue();
                                if (Character.isLetterOrDigit(cCharValue) || AbstractC12165o.m21673t("-$#+ 0,(<", cCharValue)) {
                                }
                            } else {
                                continue;
                            }
                        }
                        z9 = true;
                    }
                } else {
                    z9 = false;
                }
            }
        }
        Iterator it3 = listM20819l.iterator();
        int i12 = 0;
        while (it3.hasNext()) {
            C12161k c12161k = (C12161k) ((InterfaceC12160j) it3.next());
            char cM21649D = AbstractC12165o.m21649D(c12161k.m21637c());
            if (cM21649D != '%' && !AbstractC12524md.m22041b(cM21649D, 'n', true)) {
                String str = (String) ((C7323g0) c12161k.m21635a()).get(1);
                if (!AbstractC12165o.m21673t((CharSequence) ((C7323g0) c12161k.m21635a()).get(2), '<')) {
                    if (str.length() == 0) {
                        i12++;
                    } else {
                        Integer numM21695p = AbstractC12172v.m21695p(str);
                        if (numM21695p != null && numM21695p.intValue() > 0) {
                            linkedHashSet.add(numM21695p);
                        }
                    }
                }
                z9 = true;
            }
        }
        Integer num = (Integer) AbstractC7332o.m15731S(linkedHashSet);
        int iIntValue = num != null ? num.intValue() : 0;
        if (!linkedHashSet.isEmpty()) {
            Iterable c5479h2 = new C5479h(1, iIntValue, 1);
            if (!(c5479h2 instanceof Collection) || !((Collection) c5479h2).isEmpty()) {
                C5478g it4 = c5479h2.iterator();
                while (true) {
                    if (!it4.f25227c) {
                        z11 = false;
                        break;
                    }
                    if (!linkedHashSet.contains(Integer.valueOf(it4.nextInt()))) {
                        z11 = true;
                        break;
                    }
                }
            } else {
                z11 = false;
                break;
            }
        } else {
            z11 = false;
            break;
        }
        boolean z13 = (i12 > 0 && !linkedHashSet.isEmpty()) || z11;
        if (linkedHashSet.isEmpty()) {
            iIntValue = i12;
        }
        return new Analysis(iIntValue, i12 == 0, z13, z9);
    }

    public final void validate(String template, int argCount, String what) {
        AbstractC6405j.m14278f(template, "template");
        AbstractC6405j.m14278f(what, "what");
        Analysis analysisAnalyze = analyze(template, argCount);
        if (analysisAnalyze.getMalformed()) {
            throw new IllegalArgumentException(what.concat(" contains an invalid String.format placeholder").toString());
        }
        if (analysisAnalyze.getMixedIndexing()) {
            throw new IllegalArgumentException(what.concat(" must not mix indexed and unindexed placeholders or leave index gaps").toString());
        }
        if (analysisAnalyze.getRequiredArgCount() == argCount) {
            if (argCount >= 2 && !analysisAnalyze.getAllIndexed()) {
                throw new IllegalArgumentException(what.concat(" with 2+ args must use indexed placeholders (e.g. %1$s)").toString());
            }
        } else {
            StringBuilder sbM8500q = AbstractC2834b.m8500q(what, " placeholder count ");
            sbM8500q.append(analysisAnalyze.getRequiredArgCount());
            sbM8500q.append(" does not match arg count ");
            sbM8500q.append(argCount);
            throw new IllegalArgumentException(sbM8500q.toString().toString());
        }
    }
}
