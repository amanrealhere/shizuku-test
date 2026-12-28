package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.Xml;
import cg.C1701c;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandlerFactory;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandlerFactory;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineHandlerRegistry;
import com.samsung.android.sdk.routines.p070v3.interfaces.UnifiedToolHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.UnifiedToolHandlerFactory;
import com.samsung.android.sdk.routines.p070v3.interfaces.UnifiedToolTags;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2933b;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7315c0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p004a3.AbstractC0073a;
import p015ak.C0270e;
import p534wx.AbstractC11564l;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/internal/HandlerFactoryMetadata;", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineHandlerRegistry;", "Companion", "Binding", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class HandlerFactoryMetadata extends RoutineHandlerRegistry {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0014\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010\r¨\u0006+"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/internal/HandlerFactoryMetadata$Binding;", "", "", "kind", "tag", "factory", "", "unified", "group", "operation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/internal/HandlerFactoryMetadata$Binding;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getKind", "b", "getTag", "c", "getFactory", "d", "Z", "getUnified", "e", "getGroup", "f", "getOperation", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class Binding {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String kind;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String tag;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String factory;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean unified;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String group;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final String operation;

        public Binding(String kind, String tag, String factory, boolean z9, String group, String operation) {
            AbstractC6405j.m14278f(kind, "kind");
            AbstractC6405j.m14278f(tag, "tag");
            AbstractC6405j.m14278f(factory, "factory");
            AbstractC6405j.m14278f(group, "group");
            AbstractC6405j.m14278f(operation, "operation");
            this.kind = kind;
            this.tag = tag;
            this.factory = factory;
            this.unified = z9;
            this.group = group;
            this.operation = operation;
        }

        public static /* synthetic */ Binding copy$default(Binding binding, String str, String str2, String str3, boolean z9, String str4, String str5, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = binding.kind;
            }
            if ((i11 & 2) != 0) {
                str2 = binding.tag;
            }
            if ((i11 & 4) != 0) {
                str3 = binding.factory;
            }
            if ((i11 & 8) != 0) {
                z9 = binding.unified;
            }
            if ((i11 & 16) != 0) {
                str4 = binding.group;
            }
            if ((i11 & 32) != 0) {
                str5 = binding.operation;
            }
            String str6 = str4;
            String str7 = str5;
            return binding.copy(str, str2, str3, z9, str6, str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFactory() {
            return this.factory;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getUnified() {
            return this.unified;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getGroup() {
            return this.group;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getOperation() {
            return this.operation;
        }

        public final Binding copy(String kind, String tag, String factory, boolean unified, String group, String operation) {
            AbstractC6405j.m14278f(kind, "kind");
            AbstractC6405j.m14278f(tag, "tag");
            AbstractC6405j.m14278f(factory, "factory");
            AbstractC6405j.m14278f(group, "group");
            AbstractC6405j.m14278f(operation, "operation");
            return new Binding(kind, tag, factory, unified, group, operation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Binding)) {
                return false;
            }
            Binding binding = (Binding) other;
            return AbstractC6405j.m14274b(this.kind, binding.kind) && AbstractC6405j.m14274b(this.tag, binding.tag) && AbstractC6405j.m14274b(this.factory, binding.factory) && this.unified == binding.unified && AbstractC6405j.m14274b(this.group, binding.group) && AbstractC6405j.m14274b(this.operation, binding.operation);
        }

        public final String getFactory() {
            return this.factory;
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getKind() {
            return this.kind;
        }

        public final String getOperation() {
            return this.operation;
        }

        public final String getTag() {
            return this.tag;
        }

        public final boolean getUnified() {
            return this.unified;
        }

        public int hashCode() {
            return this.operation.hashCode() + AbstractC2933b.m8661a(this.group, AbstractC0073a.m151c(AbstractC2933b.m8661a(this.factory, AbstractC2933b.m8661a(this.tag, this.kind.hashCode() * 31, 31), 31), 31, this.unified), 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Binding(kind=");
            sb2.append(this.kind);
            sb2.append(", tag=");
            sb2.append(this.tag);
            sb2.append(", factory=");
            sb2.append(this.factory);
            sb2.append(", unified=");
            sb2.append(this.unified);
            sb2.append(", group=");
            sb2.append(this.group);
            sb2.append(", operation=");
            return AbstractC2932a.m8660a(sb2, this.operation, ')');
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/internal/HandlerFactoryMetadata$Companion;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineHandlerRegistry;", "load", "(Landroid/content/Context;)Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineHandlerRegistry;", "", "TAG", "Ljava/lang/String;", "PREFIX", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX INFO: renamed from: a */
        public static void m8639a(XmlPullParser xmlPullParser, String str, LinkedHashMap linkedHashMap) throws XmlPullParserException, IOException {
            String str2;
            String attributeValue;
            while (xmlPullParser.getEventType() != 1) {
                if (xmlPullParser.getEventType() == 2 && xmlPullParser.getDepth() == 2 && AbstractC6405j.m14274b(xmlPullParser.getName(), str) && (attributeValue = xmlPullParser.getAttributeValue(null, "handlerFactory")) != null) {
                    String attributeValue2 = xmlPullParser.getAttributeValue(null, "tag");
                    String str3 = attributeValue2 == null ? "" : attributeValue2;
                    if (AbstractC12165o.m21648C(str3) || AbstractC12165o.m21648C(attributeValue)) {
                        throw new IllegalArgumentException(("Empty handler factory or tag: " + str + '/' + str3).toString());
                    }
                    String attributeValue3 = xmlPullParser.getAttributeValue(null, "handlerFactoryType");
                    if (attributeValue3 != null && !attributeValue3.equals("unified")) {
                        throw new IllegalArgumentException("Unknown handler factory type: ".concat(attributeValue3).toString());
                    }
                    boolean zM14274b = AbstractC6405j.m14274b(attributeValue3, "unified");
                    String attributeValue4 = xmlPullParser.getAttributeValue(null, "toolGroupId");
                    String str4 = attributeValue4 == null ? "" : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(null, "toolOperation");
                    str2 = str;
                    if (linkedHashMap.put(new Pair(str2, str3), new Binding(str2, str3, attributeValue, zM14274b, str4, attributeValue5 == null ? "" : attributeValue5)) != null) {
                        throw new IllegalArgumentException(("Duplicate handler factory: " + str2 + '/' + str3).toString());
                    }
                } else {
                    str2 = str;
                }
                xmlPullParser.next();
                str = str2;
            }
        }

        public final RoutineHandlerRegistry load(Context context) {
            int i11;
            AbstractC6405j.m14278f(context, "context");
            Log.m8646i("HandlerFactoryMetadata", "load: package=" + context.getPackageName());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                AbstractC6405j.m14277e(applicationInfo, "getApplicationInfo(...)");
                for (Pair pair : AbstractC7333p.m15780j(new Pair(CommandContract.KEY_ACTION, "ACTION"), new Pair("condition", "CONDITION"))) {
                    String str = (String) pair.f28131a;
                    String str2 = (String) pair.f28132b;
                    Bundle bundle = applicationInfo.metaData;
                    if (bundle != null) {
                        if (bundle.containsKey("com.samsung.android.sdk.routines.v3.meta." + str2)) {
                            Log.m8646i("HandlerFactoryMetadata", "load: resource metadata=" + str2);
                            XmlResourceParser xmlResourceParserLoadXmlMetaData = applicationInfo.loadXmlMetaData(context.getPackageManager(), "com.samsung.android.sdk.routines.v3.meta." + str2);
                            if (xmlResourceParserLoadXmlMetaData == null) {
                                throw new IllegalArgumentException(("Cannot open handler metadata: " + str2).toString());
                            }
                            try {
                                HandlerFactoryMetadata.INSTANCE.getClass();
                                m8639a(xmlResourceParserLoadXmlMetaData, str, linkedHashMap);
                                AbstractC12489ke.m21999a(xmlResourceParserLoadXmlMetaData, null);
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    AbstractC12489ke.m21999a(xmlResourceParserLoadXmlMetaData, th2);
                                    throw th3;
                                }
                            }
                        }
                    }
                    Bundle bundle2 = applicationInfo.metaData;
                    if (bundle2 != null) {
                        if (bundle2.containsKey("com.samsung.android.sdk.routines.v3.meta." + str2 + "_ASSET")) {
                            String string = applicationInfo.metaData.getString("com.samsung.android.sdk.routines.v3.meta." + str2 + "_ASSET");
                            if (string == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            Log.m8646i("HandlerFactoryMetadata", "load: asset metadata=" + str2 + ", path=" + string);
                            InputStream inputStreamOpen = context.getAssets().open(string);
                            try {
                                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                xmlPullParserNewPullParser.setInput(inputStreamOpen, null);
                                HandlerFactoryMetadata.INSTANCE.getClass();
                                m8639a(xmlPullParserNewPullParser, str, linkedHashMap);
                                AbstractC12417gd.m21935a(inputStreamOpen, null);
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    AbstractC12417gd.m21935a(inputStreamOpen, th4);
                                    throw th5;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
                HandlerFactoryMetadata handlerFactoryMetadata = new HandlerFactoryMetadata(null);
                Collection collectionValues = linkedHashMap.values();
                AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
                handlerFactoryMetadata.m8638a(context, AbstractC7332o.m15762v0(collectionValues));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("load: complete, actions=");
                Collection collectionValues2 = linkedHashMap.values();
                AbstractC6405j.m14277e(collectionValues2, "<get-values>(...)");
                int i12 = 0;
                if ((collectionValues2 instanceof Collection) && collectionValues2.isEmpty()) {
                    i11 = 0;
                } else {
                    Iterator it = collectionValues2.iterator();
                    i11 = 0;
                    while (it.hasNext()) {
                        if (AbstractC6405j.m14274b(((Binding) it.next()).getKind(), CommandContract.KEY_ACTION) && (i11 = i11 + 1) < 0) {
                            AbstractC7333p.m15784n();
                            throw null;
                        }
                    }
                }
                sb2.append(i11);
                sb2.append(", conditions=");
                Collection collectionValues3 = linkedHashMap.values();
                AbstractC6405j.m14277e(collectionValues3, "<get-values>(...)");
                if (!(collectionValues3 instanceof Collection) || !collectionValues3.isEmpty()) {
                    Iterator it2 = collectionValues3.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC6405j.m14274b(((Binding) it2.next()).getKind(), "condition") && (i12 = i12 + 1) < 0) {
                            AbstractC7333p.m15784n();
                            throw null;
                        }
                    }
                }
                sb2.append(i12);
                Log.m8646i("HandlerFactoryMetadata", sb2.toString());
                return handlerFactoryMetadata;
            } catch (Exception e2) {
                throw new IllegalStateException("Cannot initialize handler metadata for " + context.getPackageName() + ": " + e2.getMessage(), e2);
            }
        }
    }

    public HandlerFactoryMetadata(DefaultConstructorMarker defaultConstructorMarker) {
    }

    /* JADX INFO: renamed from: a */
    public static final RoutineActionHandler m8632a(Pair pair, String[] strArr, Function0 function0, Context it) {
        AbstractC6405j.m14278f(it, "it");
        Log.m8646i("HandlerFactoryMetadata", "create: action factory=" + ((String) pair.f28132b) + ", tags=" + AbstractC7329l.m15671E(strArr, null, null, null, null, 63));
        return ((RoutineActionHandlerFactory) function0.invoke()).create(it);
    }

    /* JADX INFO: renamed from: b */
    public static final RoutineConditionHandler m8637b(Pair pair, String[] strArr, Function0 function0, Context it) {
        AbstractC6405j.m14278f(it, "it");
        Log.m8646i("HandlerFactoryMetadata", "create: condition factory=" + ((String) pair.f28132b) + ", tags=" + AbstractC7329l.m15671E(strArr, null, null, null, null, 63));
        return ((RoutineConditionHandlerFactory) function0.invoke()).create(it);
    }

    public static final RoutineHandlerRegistry load(Context context) {
        return INSTANCE.load(context);
    }

    /* JADX INFO: renamed from: a */
    public static final UnifiedToolHandler m8633a(List list, String str, Function0 function0, Context it) {
        AbstractC6405j.m14278f(it, "it");
        Log.m8646i("HandlerFactoryMetadata", "create: unified factory=" + ((Binding) AbstractC7332o.m15720H(list)).getFactory() + ", group=" + str);
        return ((UnifiedToolHandlerFactory) function0.invoke()).create(it);
    }

    /* JADX INFO: renamed from: a */
    public static Function0 m8636a(Context context, String str, Class cls) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, context.getClassLoader()).asSubclass(cls);
            Iterator it = AbstractC11564l.m20814g(clsAsSubclass, new C1701c(5)).iterator();
            while (it.hasNext()) {
                if (!Modifier.isPublic(((Class) it.next()).getModifiers())) {
                    throw new IllegalArgumentException(("Factory must be public and concrete: " + str).toString());
                }
            }
            if (!Modifier.isAbstract(clsAsSubclass.getModifiers())) {
                return new C0270e(3, clsAsSubclass.getConstructor(null), str);
            }
            throw new IllegalArgumentException(("Factory must be public and concrete: " + str).toString());
        } catch (ClassCastException e2) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("Invalid handler factory type: ", str, "; expected ");
            sbM8501r.append(cls.getName());
            throw new IllegalStateException(sbM8501r.toString(), e2);
        } catch (ReflectiveOperationException e11) {
            throw new IllegalStateException(AbstractC2834b.m8492i("Cannot initialize handler factory: ", str), e11);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Class m8634a(Class it) {
        AbstractC6405j.m14278f(it, "it");
        return it.getEnclosingClass();
    }

    /* JADX INFO: renamed from: a */
    public static final Object m8635a(Constructor constructor, String str) {
        try {
            Object objNewInstance = constructor.newInstance(null);
            AbstractC6405j.m14275c(objNewInstance);
            return objNewInstance;
        } catch (ReflectiveOperationException e2) {
            throw new IllegalStateException(AbstractC2834b.m8492i("Cannot create handler factory: ", str), e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8638a(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((Binding) obj).getUnified()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj2 = arrayList.get(i12);
            i12++;
            Binding binding = (Binding) obj2;
            Pair pair = new Pair(binding.getKind(), binding.getFactory());
            Object arrayList2 = linkedHashMap.get(pair);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(pair, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            final Pair pair2 = (Pair) entry.getKey();
            List list2 = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((Binding) it.next()).getTag());
            }
            final String[] strArr = (String[]) arrayList3.toArray(new String[0]);
            Object obj3 = pair2.f28131a;
            Object obj4 = pair2.f28132b;
            if (AbstractC6405j.m14274b(obj3, CommandContract.KEY_ACTION)) {
                final Function0 function0M8636a = m8636a(context, (String) obj4, RoutineActionHandlerFactory.class);
                addActions(strArr, new RoutineActionHandlerFactory() { // from class: com.samsung.android.sdk.routines.v3.internal.g
                    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandlerFactory
                    public final RoutineActionHandler create(Context context2) {
                        return HandlerFactoryMetadata.m8632a(pair2, strArr, function0M8636a, context2);
                    }
                });
            } else {
                final Function0 function0M8636a2 = m8636a(context, (String) obj4, RoutineConditionHandlerFactory.class);
                addConditions(strArr, new RoutineConditionHandlerFactory() { // from class: com.samsung.android.sdk.routines.v3.internal.h
                    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandlerFactory
                    public final RoutineConditionHandler create(Context context2) {
                        return HandlerFactoryMetadata.m8637b(pair2, strArr, function0M8636a2, context2);
                    }
                });
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : list) {
            if (((Binding) obj5).getUnified()) {
                arrayList4.add(obj5);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size2 = arrayList4.size();
        while (i11 < size2) {
            Object obj6 = arrayList4.get(i11);
            i11++;
            String group = ((Binding) obj6).getGroup();
            Object arrayList5 = linkedHashMap2.get(group);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap2.put(group, arrayList5);
            }
            ((List) arrayList5).add(obj6);
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            final String str = (String) entry2.getKey();
            final List<Binding> list3 = (List) entry2.getValue();
            if (AbstractC12165o.m21648C(str)) {
                throw new IllegalArgumentException(("Unified factory requires toolGroupId: " + ((Binding) AbstractC7332o.m15720H(list3)).getTag()).toString());
            }
            ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList6.add(((Binding) it2.next()).getFactory());
            }
            if (AbstractC7332o.m15712B(arrayList6).size() == 1) {
                int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(list3, 10));
                if (iM15647a < 16) {
                    iM15647a = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM15647a);
                for (Object obj7 : list3) {
                    linkedHashMap3.put(((Binding) obj7).getOperation(), obj7);
                }
                if (linkedHashMap3.size() == list3.size()) {
                    for (Binding binding2 : list3) {
                        if (!AbstractC7329l.m15683Q(new String[]{"GET", "SET", "NAVIGATE", "NOTIFY"}).contains(binding2.getOperation()) || AbstractC6405j.m14274b(binding2.getKind(), "condition") != AbstractC6405j.m14274b(binding2.getOperation(), "NOTIFY")) {
                            throw new IllegalArgumentException(("Invalid unified operation for " + binding2.getKind() + '/' + binding2.getTag() + ": " + binding2.getOperation()).toString());
                        }
                    }
                    final Function0 function0M8636a3 = m8636a(context, ((Binding) AbstractC7332o.m15720H(list3)).getFactory(), UnifiedToolHandlerFactory.class);
                    Binding binding3 = (Binding) linkedHashMap3.get("GET");
                    String tag = null;
                    String tag2 = binding3 != null ? binding3.getTag() : null;
                    Binding binding4 = (Binding) linkedHashMap3.get("SET");
                    String tag3 = binding4 != null ? binding4.getTag() : null;
                    Binding binding5 = (Binding) linkedHashMap3.get("NAVIGATE");
                    String tag4 = binding5 != null ? binding5.getTag() : null;
                    Binding binding6 = (Binding) linkedHashMap3.get("NOTIFY");
                    if (binding6 != null) {
                        tag = binding6.getTag();
                    }
                    add(new UnifiedToolTags(tag2, tag3, tag4, tag), new UnifiedToolHandlerFactory() { // from class: com.samsung.android.sdk.routines.v3.internal.i
                        @Override // com.samsung.android.sdk.routines.p070v3.interfaces.UnifiedToolHandlerFactory
                        public final UnifiedToolHandler create(Context context2) {
                            return HandlerFactoryMetadata.m8633a(list3, str, function0M8636a3, context2);
                        }
                    });
                } else {
                    throw new IllegalArgumentException("Duplicate unified operation: ".concat(str).toString());
                }
            } else {
                throw new IllegalArgumentException("Conflicting factories for toolGroupId: ".concat(str).toString());
            }
        }
    }
}
