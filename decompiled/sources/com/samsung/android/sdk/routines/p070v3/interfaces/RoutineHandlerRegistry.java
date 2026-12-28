package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.RoutineSdkProvider;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\fH\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineHandlerRegistry;", "", "<init>", "()V", "", "", "tags", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineActionHandlerFactory;", "factory", "", "addActions", "([Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineActionHandlerFactory;)V", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineConditionHandlerFactory;", "addConditions", "([Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineConditionHandlerFactory;)V", "Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolTags;", "Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolHandlerFactory;", "add", "(Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolTags;Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolHandlerFactory;)V", "Landroid/content/Context;", "context", "tag", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineActionHandler;", "getActionHandler", "(Landroid/content/Context;Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineActionHandler;", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineConditionHandler;", "getConditionHandler", "(Landroid/content/Context;Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineConditionHandler;", "LazyHandler", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class RoutineHandlerRegistry {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f18017a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f18018b = new LinkedHashMap();

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineHandlerRegistry$LazyHandler;", "", "T", "Lkotlin/Function1;", "Landroid/content/Context;", "create", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "context", "resolve", "(Landroid/content/Context;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function1;", "getCreate", "()Lkotlin/jvm/functions/Function1;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class LazyHandler<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Function1 create;

        /* JADX INFO: renamed from: b */
        public Object f18020b;

        public LazyHandler(Function1 create) {
            AbstractC6405j.m14278f(create, "create");
            this.create = create;
        }

        public final Function1 getCreate() {
            return this.create;
        }

        public final synchronized T resolve(Context context) {
            AbstractC6405j.m14278f(context, "context");
            T t5 = (T) this.f18020b;
            if (t5 != null) {
                return t5;
            }
            T t8 = (T) this.create.invoke(context);
            this.f18020b = t8;
            return t8;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final RoutineActionHandler m8592a(LazyHandler lazyHandler, UnifiedToolTags unifiedToolTags, Context context) {
        AbstractC6405j.m14278f(context, "context");
        return new UnifiedToolActionAdapter((UnifiedToolHandler) lazyHandler.resolve(context), unifiedToolTags);
    }

    public final void add(final UnifiedToolTags tags, UnifiedToolHandlerFactory factory) {
        LazyHandler lazyHandler;
        AbstractC6405j.m14278f(tags, "tags");
        AbstractC6405j.m14278f(factory, "factory");
        final LazyHandler lazyHandler2 = new LazyHandler(new RoutineHandlerRegistry$add$handler$1(factory));
        final int i11 = 0;
        LazyHandler lazyHandler3 = new LazyHandler(new Function1() { // from class: com.samsung.android.sdk.routines.v3.interfaces.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        return RoutineHandlerRegistry.m8592a(lazyHandler2, (UnifiedToolTags) tags, (Context) obj);
                    default:
                        return RoutineHandlerRegistry.m8593a(lazyHandler2, (String) tags, (Context) obj);
                }
            }
        });
        final String notify = tags.getNotify();
        if (notify != null) {
            final int i12 = 1;
            lazyHandler = new LazyHandler(new Function1() { // from class: com.samsung.android.sdk.routines.v3.interfaces.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i12) {
                        case 0:
                            return RoutineHandlerRegistry.m8592a(lazyHandler2, (UnifiedToolTags) notify, (Context) obj);
                        default:
                            return RoutineHandlerRegistry.m8593a(lazyHandler2, (String) notify, (Context) obj);
                    }
                }
            });
        } else {
            lazyHandler = null;
        }
        for (String str : AbstractC7329l.m15704u(new String[]{tags.getGet(), tags.getSet(), tags.getNavigate()})) {
            if (this.f18017a.put(str, lazyHandler3) != null) {
                throw new IllegalArgumentException(AbstractC2834b.m8492i("Duplicate action handler: ", str).toString());
            }
        }
        String notify2 = tags.getNotify();
        if (notify2 != null) {
            LinkedHashMap linkedHashMap = this.f18018b;
            if (lazyHandler == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (linkedHashMap.put(notify2, lazyHandler) != null) {
                throw new IllegalArgumentException("Duplicate condition handler: ".concat(notify2).toString());
            }
        }
    }

    public final void addActions(String[] tags, RoutineActionHandlerFactory factory) {
        AbstractC6405j.m14278f(tags, "tags");
        AbstractC6405j.m14278f(factory, "factory");
        LazyHandler lazyHandler = new LazyHandler(new RoutineHandlerRegistry$addActions$entry$1(factory));
        for (String str : tags) {
            if (this.f18017a.put(str, lazyHandler) != null) {
                throw new IllegalArgumentException(AbstractC2834b.m8492i("Duplicate action handler: ", str).toString());
            }
        }
    }

    public final void addConditions(String[] tags, RoutineConditionHandlerFactory factory) {
        AbstractC6405j.m14278f(tags, "tags");
        AbstractC6405j.m14278f(factory, "factory");
        LazyHandler lazyHandler = new LazyHandler(new RoutineHandlerRegistry$addConditions$entry$1(factory));
        for (String str : tags) {
            if (this.f18018b.put(str, lazyHandler) != null) {
                throw new IllegalArgumentException(AbstractC2834b.m8492i("Duplicate condition handler: ", str).toString());
            }
        }
    }

    public final RoutineActionHandler getActionHandler(Context context, String tag) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        LazyHandler lazyHandler = (LazyHandler) this.f18017a.get(tag);
        if (lazyHandler != null) {
            return (RoutineActionHandler) lazyHandler.resolve(context);
        }
        return null;
    }

    public final RoutineConditionHandler getConditionHandler(Context context, String tag) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        LazyHandler lazyHandler = (LazyHandler) this.f18018b.get(tag);
        if (lazyHandler != null) {
            return (RoutineConditionHandler) lazyHandler.resolve(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static final RoutineConditionHandler m8593a(LazyHandler lazyHandler, String str, Context context) {
        AbstractC6405j.m14278f(context, "context");
        UnifiedToolHandler unifiedToolHandler = (UnifiedToolHandler) lazyHandler.resolve(context);
        RoutineSdk routineSdkProvider = RoutineSdkProvider.getInstance();
        AbstractC6405j.m14277e(routineSdkProvider, "getInstance(...)");
        return new UnifiedToolConditionAdapter(unifiedToolHandler, str, routineSdkProvider);
    }
}
