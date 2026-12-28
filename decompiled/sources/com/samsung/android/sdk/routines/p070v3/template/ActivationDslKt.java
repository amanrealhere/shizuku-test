package com.samsung.android.sdk.routines.p070v3.template;

import android.os.Bundle;
import androidx.fragment.app.C0436e0;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\n\u001a\u001d\u0010\f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\n\u001a!\u0010\u000f\u001a\u00020\u00022\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\r\"\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0011\u001a\u00020\u00022\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\r\"\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001a\u001a\u00020\u0015*\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m14256d2 = {"", "sourceKey", "Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;", "isSet", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;", "isEmpty", "isNotEmpty", "Lcom/samsung/android/sdk/routines/v3/template/ActivationOperand;", "operand", "equal", "(Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/template/ActivationOperand;)Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;", "notEqual", "contains", "", "expressions", "allOf", "([Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;)Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;", "anyOf", "expression", "not", "(Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;)Lcom/samsung/android/sdk/routines/v3/template/ActivationExpression;", "Lcom/samsung/android/sdk/routines/v3/template/ActivationRules;", "Landroid/os/Bundle;", "toWireBundle", "(Lcom/samsung/android/sdk/routines/v3/template/ActivationRules;)Landroid/os/Bundle;", "next", "merge", "(Lcom/samsung/android/sdk/routines/v3/template/ActivationRules;Lcom/samsung/android/sdk/routines/v3/template/ActivationRules;)Lcom/samsung/android/sdk/routines/v3/template/ActivationRules;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 2, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ActivationDslKt {
    /* JADX INFO: renamed from: a */
    public static final Bundle m8664a(ActivationExpression activationExpression) {
        Bundle bundle = new Bundle();
        if (activationExpression instanceof ActivationExpression.IsSet) {
            bundle.putString("operator", "is_set");
            bundle.putString("source_key", ((ActivationExpression.IsSet) activationExpression).getSourceKey());
            return bundle;
        }
        if (activationExpression instanceof ActivationExpression.IsEmpty) {
            bundle.putString("operator", "is_empty");
            bundle.putString("source_key", ((ActivationExpression.IsEmpty) activationExpression).getSourceKey());
            return bundle;
        }
        if (activationExpression instanceof ActivationExpression.Equal) {
            ActivationExpression.Equal equal = (ActivationExpression.Equal) activationExpression;
            m8665a(bundle, "equal", equal.getSourceKey(), equal.getOperand());
            return bundle;
        }
        if (activationExpression instanceof ActivationExpression.NotEqual) {
            ActivationExpression.NotEqual notEqual = (ActivationExpression.NotEqual) activationExpression;
            m8665a(bundle, "not_equal", notEqual.getSourceKey(), notEqual.getOperand());
            return bundle;
        }
        if (activationExpression instanceof ActivationExpression.Contains) {
            ActivationExpression.Contains contains = (ActivationExpression.Contains) activationExpression;
            m8665a(bundle, "contains", contains.getSourceKey(), contains.getOperand());
            return bundle;
        }
        if (activationExpression instanceof ActivationExpression.And) {
            m8666a(bundle, "and", ((ActivationExpression.And) activationExpression).getExpressions());
            return bundle;
        }
        if (activationExpression instanceof ActivationExpression.C2934Or) {
            m8666a(bundle, "or", ((ActivationExpression.C2934Or) activationExpression).getExpressions());
            return bundle;
        }
        if (!(activationExpression instanceof ActivationExpression.Not)) {
            throw new C0436e0(7);
        }
        bundle.putString("operator", "not");
        bundle.putBundle("expression", m8664a(((ActivationExpression.Not) activationExpression).getExpression()));
        return bundle;
    }

    public static final ActivationExpression allOf(ActivationExpression... expressions) {
        AbstractC6405j.m14278f(expressions, "expressions");
        List listM15681O = AbstractC7329l.m15681O(expressions);
        if (listM15681O.size() >= 2) {
            return new ActivationExpression.And(listM15681O);
        }
        throw new IllegalArgumentException("allOf requires at least two expressions");
    }

    public static final ActivationExpression anyOf(ActivationExpression... expressions) {
        AbstractC6405j.m14278f(expressions, "expressions");
        List listM15681O = AbstractC7329l.m15681O(expressions);
        if (listM15681O.size() >= 2) {
            return new ActivationExpression.C2934Or(listM15681O);
        }
        throw new IllegalArgumentException("anyOf requires at least two expressions");
    }

    public static final ActivationExpression contains(String sourceKey, ActivationOperand operand) {
        AbstractC6405j.m14278f(sourceKey, "sourceKey");
        AbstractC6405j.m14278f(operand, "operand");
        if (AbstractC12165o.m21648C(sourceKey)) {
            throw new IllegalArgumentException("activation sourceKey must not be blank");
        }
        return new ActivationExpression.Contains(sourceKey, operand);
    }

    public static final ActivationExpression equal(String sourceKey, ActivationOperand operand) {
        AbstractC6405j.m14278f(sourceKey, "sourceKey");
        AbstractC6405j.m14278f(operand, "operand");
        if (AbstractC12165o.m21648C(sourceKey)) {
            throw new IllegalArgumentException("activation sourceKey must not be blank");
        }
        return new ActivationExpression.Equal(sourceKey, operand);
    }

    public static final ActivationExpression isEmpty(String sourceKey) {
        AbstractC6405j.m14278f(sourceKey, "sourceKey");
        if (AbstractC12165o.m21648C(sourceKey)) {
            throw new IllegalArgumentException("activation sourceKey must not be blank");
        }
        return new ActivationExpression.IsEmpty(sourceKey);
    }

    public static final ActivationExpression isNotEmpty(String sourceKey) {
        AbstractC6405j.m14278f(sourceKey, "sourceKey");
        return not(isEmpty(sourceKey));
    }

    public static final ActivationExpression isSet(String sourceKey) {
        AbstractC6405j.m14278f(sourceKey, "sourceKey");
        if (AbstractC12165o.m21648C(sourceKey)) {
            throw new IllegalArgumentException("activation sourceKey must not be blank");
        }
        return new ActivationExpression.IsSet(sourceKey);
    }

    public static final ActivationRules merge(ActivationRules activationRules, ActivationRules next) {
        AbstractC6405j.m14278f(next, "next");
        ActivationExpression visibleWhen = activationRules != null ? activationRules.getVisibleWhen() : null;
        ActivationExpression visibleWhen2 = next.getVisibleWhen();
        if (visibleWhen == null) {
            visibleWhen = visibleWhen2;
        } else if (visibleWhen2 != null) {
            visibleWhen = new ActivationExpression.And(AbstractC7333p.m15780j(visibleWhen, visibleWhen2));
        }
        ActivationExpression enabledWhen = activationRules != null ? activationRules.getEnabledWhen() : null;
        ActivationExpression enabledWhen2 = next.getEnabledWhen();
        if (enabledWhen == null) {
            enabledWhen = enabledWhen2;
        } else if (enabledWhen2 != null) {
            enabledWhen = new ActivationExpression.And(AbstractC7333p.m15780j(enabledWhen, enabledWhen2));
        }
        return new ActivationRules(visibleWhen, enabledWhen);
    }

    public static final ActivationExpression not(ActivationExpression expression) {
        AbstractC6405j.m14278f(expression, "expression");
        return new ActivationExpression.Not(expression);
    }

    public static final ActivationExpression notEqual(String sourceKey, ActivationOperand operand) {
        AbstractC6405j.m14278f(sourceKey, "sourceKey");
        AbstractC6405j.m14278f(operand, "operand");
        if (AbstractC12165o.m21648C(sourceKey)) {
            throw new IllegalArgumentException("activation sourceKey must not be blank");
        }
        return new ActivationExpression.NotEqual(sourceKey, operand);
    }

    public static final Bundle toWireBundle(ActivationRules activationRules) {
        AbstractC6405j.m14278f(activationRules, "<this>");
        Bundle bundle = new Bundle();
        ActivationExpression visibleWhen = activationRules.getVisibleWhen();
        if (visibleWhen != null) {
            bundle.putBundle("visible_when", m8664a(visibleWhen));
        }
        ActivationExpression enabledWhen = activationRules.getEnabledWhen();
        if (enabledWhen != null) {
            bundle.putBundle("enabled_when", m8664a(enabledWhen));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public static final void m8665a(Bundle bundle, String str, String str2, ActivationOperand activationOperand) {
        bundle.putString("operator", str);
        bundle.putString("source_key", str2);
        Bundle bundle2 = new Bundle();
        if (activationOperand instanceof ActivationOperand.BooleanValue) {
            bundle2.putString("kind", "boolean");
            bundle2.putBoolean("boolean_value", ((ActivationOperand.BooleanValue) activationOperand).getValue());
        } else if (activationOperand instanceof ActivationOperand.NumberValue) {
            bundle2.putString("kind", TextConst.KEY_PARAM_NUMBER);
            bundle2.putFloat("number_value", ((ActivationOperand.NumberValue) activationOperand).getValue());
        } else if (activationOperand instanceof ActivationOperand.Text) {
            bundle2.putString("kind", "text");
            bundle2.putString("string_value", ((ActivationOperand.Text) activationOperand).getValue());
        } else if (activationOperand instanceof ActivationOperand.Enum) {
            bundle2.putString("kind", "enum");
            bundle2.putString("string_value", ((ActivationOperand.Enum) activationOperand).getValue());
        } else {
            if (!(activationOperand instanceof ActivationOperand.App)) {
                throw new C0436e0(7);
            }
            bundle2.putString("kind", "app");
            bundle2.putString("string_value", ((ActivationOperand.App) activationOperand).getPackageName());
        }
        bundle.putBundle("operand", bundle2);
    }

    /* JADX INFO: renamed from: a */
    public static final void m8666a(Bundle bundle, String str, List list) {
        bundle.putString("operator", str);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m8664a((ActivationExpression) it.next()));
        }
        bundle.putParcelableArrayList("expressions", new ArrayList<>(arrayList));
    }
}
