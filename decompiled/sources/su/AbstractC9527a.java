package su;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.AlarmParameter;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.AbstractC6405j;
import p306m8.C7238b;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: renamed from: su.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9527a implements Continuation, CoroutineStackFrame, Serializable {
    private final Continuation<Object> completion;

    public AbstractC9527a(Continuation continuation) {
        this.completion = continuation;
    }

    public Continuation<Unit> create(Continuation<?> completion) {
        AbstractC6405j.m14278f(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public CoroutineStackFrame getCallerFrame() {
        Continuation<Object> continuation = this.completion;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    public final Continuation<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strM18690c;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        InterfaceC9530d interfaceC9530d = (InterfaceC9530d) getClass().getAnnotation(InterfaceC9530d.class);
        String str = null;
        if (interfaceC9530d == null || interfaceC9530d.m18694v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField(AlarmParameter.FIELD_LABEL);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i11 = iIntValue >= 0 ? interfaceC9530d.m18692l()[iIntValue] : -1;
        C7238b c7238b = AbstractC9531e.f39166b;
        C7238b c7238b2 = AbstractC9531e.f39165a;
        if (c7238b == null) {
            try {
                C7238b c7238b3 = new C7238b(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), 21);
                AbstractC9531e.f39166b = c7238b3;
                c7238b = c7238b3;
            } catch (Exception unused2) {
                AbstractC9531e.f39166b = c7238b2;
                c7238b = c7238b2;
            }
        }
        if (c7238b != c7238b2 && (method = (Method) c7238b.f30697b) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) c7238b.f30698c) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) c7238b.f30699d;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strM18690c = interfaceC9530d.m18690c();
        } else {
            strM18690c = str + '/' + interfaceC9530d.m18690c();
        }
        return new StackTraceElement(strM18690c, interfaceC9530d.m18693m(), interfaceC9530d.m18691f(), i11);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        ?? r5 = this;
        while (true) {
            AbstractC9527a abstractC9527a = (AbstractC9527a) r5;
            Continuation<Object> continuation = abstractC9527a.completion;
            AbstractC6405j.m14275c(continuation);
            try {
                obj = abstractC9527a.invokeSuspend(obj);
                if (obj == EnumC9174a.COROUTINE_SUSPENDED) {
                    return;
                }
            } catch (Throwable th2) {
                obj = AbstractC11267qe.m20541a(th2);
            }
            abstractC9527a.releaseIntercepted();
            if (!(continuation instanceof AbstractC9527a)) {
                continuation.resumeWith(obj);
                return;
            }
            r5 = continuation;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb2.append(stackTraceElement);
        return sb2.toString();
    }

    public Continuation<Unit> create(Object obj, Continuation<?> completion) {
        AbstractC6405j.m14278f(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
