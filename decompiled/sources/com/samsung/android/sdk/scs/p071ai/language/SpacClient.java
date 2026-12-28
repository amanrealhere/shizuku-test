package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.tasks.TaskCompletionSource;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2963b;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.SpacCancelRunnable;
import com.samsung.android.sdk.scs.p071ai.language.service.SpacServiceRunnable;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.ChatClient;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletion;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionChunk;
import com.samsung.android.sdk.scs.p071ai.language.spac.chat.model.ChatCompletionCreateParams;
import com.samsung.android.sdk.scs.p071ai.language.spac.common.SpacStreamingTask;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.ImageClient;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImageEditParams;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.ImagesResponse;
import com.samsung.android.sivs.p073ai.sdkcommon.language.ISpacClientService;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Supplier;
import p316n5.ExecutorC7483d;

/* JADX INFO: loaded from: classes2.dex */
public final class SpacClient {
    private final AtomicReference<SpacServiceRunnable> activeRequest;
    private final AppInfo boundAppInfo;
    private final Context context;
    private final Object releaseLock;
    private boolean releasing;
    private final LanguageServiceExecutor<ISpacClientService> serviceExecutor;

    public interface ResultMapper<T> {
        T map(SpacResult spacResult);
    }

    public SpacClient(Context context, AppInfo appInfo) {
        this(LanguageServiceExecutors.spacClient(context), context, appInfo);
    }

    private static void diagnosticChunk(String str, long j11, ChatCompletionChunk chatCompletionChunk) {
        String strM8492i = AbstractC2834b.m8492i("SCS requestId=", str);
        Log.m9289d("SpacStreamDiag", strM8492i + " typed.chunk seq=" + j11 + " choices=" + chatCompletionChunk.choices().size() + " usage=" + chatCompletionChunk.usage().isPresent());
        for (ChatCompletionChunk.Choice choice : chatCompletionChunk.choices()) {
            ChatCompletionChunk.Delta delta = choice.delta();
            String strOrElse = choice.finishReason().orElse("none");
            if (!Arrays.asList("none", "stop", "length", "tool_calls", "content_filter", "function_call").contains(strOrElse)) {
                strOrElse = "other";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM8492i);
            sb2.append(" typed.choice seq=");
            sb2.append(j11);
            sb2.append(" index=");
            sb2.append(choice.index());
            sb2.append(" contentChars=");
            sb2.append(delta == null ? 0 : ((Integer) delta.content().map(new C2963b(2)).orElse(0)).intValue());
            sb2.append(" toolCalls=");
            sb2.append(delta == null ? 0 : ((Integer) delta.toolCalls().map(new C2994a(2)).orElse(0)).intValue());
            sb2.append(" extraFields=");
            sb2.append(delta == null ? 0 : ((Integer) delta.extraFields().map(new C2994a(3)).orElse(0)).intValue());
            sb2.append(" finishReason=");
            sb2.append(strOrElse);
            Log.m9289d("SpacStreamDiag", sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$createStreamingChat$0(AtomicReference atomicReference) {
        return cancel((String) atomicReference.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createStreamingChat$1(AtomicReference atomicReference, SpacStreamingTaskImpl spacStreamingTaskImpl, AtomicLong atomicLong, Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            StringBuilder sb2 = new StringBuilder("SCS requestId=");
            sb2.append((String) atomicReference.get());
            sb2.append(" raw.failure type=");
            sb2.append(exception == null ? "none" : exception.getClass().getSimpleName());
            Log.m9289d("SpacStreamDiag", sb2.toString());
            if (exception == null) {
                exception = new IllegalStateException("SPAC stream failed");
            }
            spacStreamingTaskImpl.fail(exception);
            return;
        }
        SpacResult spacResult = (SpacResult) task.getResult();
        try {
            if (spacResult == null) {
                return;
            }
            if ("chunk".equals(spacResult.getEventType())) {
                long jIncrementAndGet = atomicLong.incrementAndGet();
                Log.m9289d("SpacStreamDiag", "SCS requestId=" + ((String) atomicReference.get()) + " raw.chunk seq=" + jIncrementAndGet);
                ChatCompletionChunk chatCompletionChunkChunk = SpacResponseParser.chunk(spacResult);
                diagnosticChunk((String) atomicReference.get(), jIncrementAndGet, chatCompletionChunkChunk);
                spacStreamingTaskImpl.next(chatCompletionChunkChunk);
            } else if ("complete".equals(spacResult.getEventType())) {
                Log.m9289d("SpacStreamDiag", "SCS requestId=" + ((String) atomicReference.get()) + " raw.complete chunks=" + atomicLong.get());
                spacStreamingTaskImpl.complete();
            }
        } catch (RuntimeException e2) {
            Log.m9289d("SpacStreamDiag", "SCS requestId=" + ((String) atomicReference.get()) + " typed.failure type=" + e2.getClass().getSimpleName());
            spacStreamingTaskImpl.fail(e2);
        } finally {
            spacResult.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createStreamingChat$2(final AtomicReference atomicReference, final SpacStreamingTaskImpl spacStreamingTaskImpl, final AtomicLong atomicLong, Task task) {
        atomicReference.set(task.getTaskId());
        Log.m9289d("SpacStreamDiag", "SCS requestId=" + ((String) atomicReference.get()) + " typed.prepared");
        task.addOnCompleteListener(new ExecutorC7483d(0), new OnCompleteListener() { // from class: com.samsung.android.sdk.scs.ai.language.k
            @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                SpacClient.lambda$createStreamingChat$1(atomicReference, spacStreamingTaskImpl, atomicLong, task2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$map$5(TaskCompletionSource taskCompletionSource, ResultMapper resultMapper, Task task) {
        if (!task.isSuccessful()) {
            taskCompletionSource.trySetException(task.getException());
            return;
        }
        SpacResult spacResult = (SpacResult) task.getResult();
        try {
            taskCompletionSource.trySetResult(resultMapper.map(spacResult));
        } catch (RuntimeException e2) {
            taskCompletionSource.trySetException(e2);
        } finally {
            if (spacResult != null) {
                spacResult.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$request$3(Task task) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$submit$4(SpacServiceRunnable spacServiceRunnable, Task task) {
        if (!task.isSuccessful()) {
            this.activeRequest.compareAndSet(spacServiceRunnable, null);
            return;
        }
        SpacResult spacResult = (SpacResult) task.getResult();
        if (spacResult != null) {
            if ("complete".equals(spacResult.getEventType()) || "result".equals(spacResult.getEventType())) {
                this.activeRequest.compareAndSet(spacServiceRunnable, null);
            }
        }
    }

    private <T> Task<T> map(Task<SpacResult> task, ResultMapper<T> resultMapper) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        task.addOnCompleteListener(new ExecutorC7483d(0), new C3000g(0, taskCompletionSource, resultMapper));
        return taskCompletionSource.getTask();
    }

    private void requireBoundAppInfo() {
        if (this.boundAppInfo == null) {
            throw new IllegalStateException("Use AiServices.getSpacClient(context, appInfo)");
        }
    }

    private Task<SpacResult> submit(SpacRequestEnvelope spacRequestEnvelope, SpacServiceRunnable spacServiceRunnable, Consumer<Task<SpacResult>> consumer) {
        synchronized (this.releaseLock) {
            if (this.releasing || !this.activeRequest.compareAndSet(null, spacServiceRunnable)) {
                spacRequestEnvelope.close();
                throw new IllegalStateException("SPAC client already has an active request");
            }
            spacServiceRunnable.configure(spacRequestEnvelope.bundle(), new RunnableC2998e(1, spacRequestEnvelope));
        }
        Task<SpacResult> task = spacServiceRunnable.getTask();
        task.addOnCompleteListener(new ExecutorC7483d(0), new C3000g(1, this, spacServiceRunnable));
        try {
            try {
                consumer.accept(task);
                spacServiceRunnable.startDeadline();
                synchronized (this.releaseLock) {
                    try {
                        if (!this.releasing && !task.isComplete()) {
                            this.serviceExecutor.execute(spacServiceRunnable);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return task;
            } catch (RuntimeException e2) {
                spacServiceRunnable.getSource().trySetException(e2);
                throw e2;
            }
        } catch (Throwable th3) {
            this.activeRequest.compareAndSet(spacServiceRunnable, null);
            spacServiceRunnable.closeInput();
            throw th3;
        }
    }

    private AppInfo withStreaming(boolean z9) {
        requireBoundAppInfo();
        return new AppInfo.Builder().setApiKey(this.boundAppInfo.getApiKey()).setSigningKey(this.boundAppInfo.getSigningKey()).setAppId(this.boundAppInfo.getAppId()).setAccessToken(this.boundAppInfo.getAccessToken()).setUserId(this.boundAppInfo.getUserId()).setServerUrl(this.boundAppInfo.getServerUrl()).setAccountType(this.boundAppInfo.getAccountType()).setRequestType(this.boundAppInfo.getRequestType()).setStreamingMode(z9).build();
    }

    public Task<Boolean> cancel() {
        SpacServiceRunnable spacServiceRunnable = this.activeRequest.get();
        return cancel(spacServiceRunnable == null ? null : spacServiceRunnable.getRequestId());
    }

    public ChatClient chat() {
        requireBoundAppInfo();
        return SpacClientFacades.chat(this);
    }

    public Task<ChatCompletion> createChat(ChatCompletionCreateParams chatCompletionCreateParams) {
        SpacRequestPayload spacRequestPayloadSerialize = SpacRequestSerializer.serialize(chatCompletionCreateParams);
        try {
            return map(request(withStreaming(false), chatCompletionCreateParams.taskName(), spacRequestPayloadSerialize.requestJson(), spacRequestPayloadSerialize.attachments()), new C2999f(1));
        } finally {
            spacRequestPayloadSerialize.close();
        }
    }

    public SpacStreamingTask<ChatCompletionChunk> createStreamingChat(ChatCompletionCreateParams chatCompletionCreateParams) {
        SpacRequestPayload spacRequestPayloadSerialize = SpacRequestSerializer.serialize(chatCompletionCreateParams);
        final AtomicReference atomicReference = new AtomicReference();
        AtomicLong atomicLong = new AtomicLong();
        SpacStreamingTaskImpl spacStreamingTaskImpl = new SpacStreamingTaskImpl(new Supplier() { // from class: com.samsung.android.sdk.scs.ai.language.h
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.f18369a.lambda$createStreamingChat$0(atomicReference);
            }
        }, new Supplier() { // from class: com.samsung.android.sdk.scs.ai.language.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return (String) atomicReference.get();
            }
        });
        try {
            request(withStreaming(true), chatCompletionCreateParams.taskName(), spacRequestPayloadSerialize.requestJson(), spacRequestPayloadSerialize.attachments(), new C3003j(atomicReference, spacStreamingTaskImpl, atomicLong, 0));
            return spacStreamingTaskImpl;
        } finally {
            spacRequestPayloadSerialize.close();
        }
    }

    public Task<ImagesResponse> editImage(ImageEditParams imageEditParams) {
        SpacRequestPayload spacRequestPayloadSerialize = SpacRequestSerializer.serialize(imageEditParams);
        try {
            return map(request(withStreaming(false), imageEditParams.taskName(), spacRequestPayloadSerialize.requestJson(), spacRequestPayloadSerialize.attachments()), new C2999f(0));
        } finally {
            spacRequestPayloadSerialize.close();
        }
    }

    public ImageClient image() {
        requireBoundAppInfo();
        return SpacClientFacades.image(this);
    }

    public void release() {
        Object obj;
        synchronized (this.releaseLock) {
            try {
                if (this.releasing) {
                    return;
                }
                this.releasing = true;
                SpacServiceRunnable andSet = this.activeRequest.getAndSet(null);
                if (andSet != null) {
                    try {
                        andSet.release();
                    } catch (Throwable th2) {
                        try {
                            this.serviceExecutor.deInit();
                            synchronized (obj) {
                                throw th2;
                            }
                        } finally {
                            synchronized (this.releaseLock) {
                                this.releasing = false;
                            }
                        }
                    }
                }
                try {
                    this.serviceExecutor.deInit();
                    synchronized (this.releaseLock) {
                        this.releasing = false;
                    }
                } catch (Throwable th3) {
                    synchronized (this.releaseLock) {
                        this.releasing = false;
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public Task<SpacResult> request(AppInfo appInfo, String str, String str2) {
        return request(appInfo, str, str2, Collections.EMPTY_MAP);
    }

    public SpacClient(Context context) {
        this(LanguageServiceExecutors.spacClient(context), context, null);
    }

    public Task<SpacResult> request(AppInfo appInfo, String str, String str2, Map<String, ParcelFileDescriptor> map) {
        return request(appInfo, str, str2, map, new C3012s(2));
    }

    public SpacClient(LanguageServiceExecutor<ISpacClientService> languageServiceExecutor, Context context, AppInfo appInfo) {
        this.activeRequest = new AtomicReference<>();
        this.releaseLock = new Object();
        this.serviceExecutor = languageServiceExecutor;
        this.context = context;
        this.boundAppInfo = appInfo;
    }

    private Task<Boolean> cancel(String str) {
        SpacServiceRunnable spacServiceRunnable = this.activeRequest.get();
        if (str != null && spacServiceRunnable != null && str.equals(spacServiceRunnable.getRequestId())) {
            SpacCancelRunnable spacCancelRunnable = new SpacCancelRunnable(this.serviceExecutor, str);
            this.serviceExecutor.execute(spacCancelRunnable);
            return spacCancelRunnable.getTask();
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(Boolean.FALSE);
        return taskCompletionSource.getTask();
    }

    private Task<SpacResult> request(AppInfo appInfo, String str, String str2, Map<String, ParcelFileDescriptor> map, Consumer<Task<SpacResult>> consumer) {
        SpacContract.Operation operationValidateRequest = SpacContract.validateRequest(appInfo, str2);
        return submit(SpacRequestEnvelope.create(str, str2, map), new SpacServiceRunnable(this.serviceExecutor, operationValidateRequest.streaming(), new AuthHeader(appInfo).generateHeaderMap(this.context)), consumer);
    }
}
