package com.aether.contactsaver;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.Intent;
import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0006\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0014J\u0012\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0015H\u0003J\u0006\u0010#\u001a\u00020\u0015J\u0006\u0010$\u001a\u00020\u0015J\b\u0010%\u001a\u00020\u0015H\u0002J\b\u0010&\u001a\u00020\u0015H\u0002J\b\u0010'\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/aether/contactsaver/CaptureService;", "Landroid/accessibilityservice/AccessibilityService;", "()V", "autoHandler", "Landroid/os/Handler;", "autoRunnable", "com/aether/contactsaver/CaptureService$autoRunnable$1", "Lcom/aether/contactsaver/CaptureService$autoRunnable$1;", "autoScrollOn", "", "lastCaptureAt", "", "overlayPauseBtn", "Landroid/widget/Button;", "overlayShown", "overlayStatus", "Landroid/widget/TextView;", "overlayView", "Landroid/view/View;", "startedOnce", "captureFrom", "", "root", "Landroid/view/accessibility/AccessibilityNodeInfo;", "hideOverlay", "onAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "onDestroy", "onInterrupt", "onServiceConnected", "onUnbind", "intent", "Landroid/content/Intent;", "showOverlay", "startAutoScroll", "stopAutoScroll", "swipeUp", "updateOverlayCount", "updatePauseBtn", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CaptureService extends AccessibilityService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PKG_WA_BUSINESS = "com.whatsapp.w4b";
    public static final String PKG_WHATSAPP = "com.whatsapp";
    private static volatile CaptureService instance;
    private final Handler autoHandler = new Handler(Looper.getMainLooper());
    private final CaptureService$autoRunnable$1 autoRunnable = new Runnable() { // from class: com.aether.contactsaver.CaptureService$autoRunnable$1
        @Override // java.lang.Runnable
        public void run() {
            CharSequence packageName;
            if (this.this$0.autoScrollOn) {
                AccessibilityNodeInfo rootInActiveWindow = this.this$0.getRootInActiveWindow();
                String string = (rootInActiveWindow == null || (packageName = rootInActiveWindow.getPackageName()) == null) ? null : packageName.toString();
                if (string != null && Intrinsics.areEqual(string, ContactStore.INSTANCE.source(this.this$0))) {
                    this.this$0.startedOnce = true;
                    this.this$0.showOverlay();
                    this.this$0.swipeUp();
                    this.this$0.autoHandler.postDelayed(this, 2600L);
                    return;
                }
                if (!this.this$0.startedOnce) {
                    this.this$0.autoHandler.postDelayed(this, 800L);
                } else {
                    this.this$0.autoScrollOn = false;
                    this.this$0.hideOverlay();
                }
            }
        }
    };
    private boolean autoScrollOn;
    private long lastCaptureAt;
    private Button overlayPauseBtn;
    private boolean overlayShown;
    private TextView overlayStatus;
    private View overlayView;
    private boolean startedOnce;

    /* JADX INFO: compiled from: CaptureService.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/aether/contactsaver/CaptureService$Companion;", "", "()V", "PKG_WA_BUSINESS", "", "PKG_WHATSAPP", "instance", "Lcom/aether/contactsaver/CaptureService;", "getInstance", "()Lcom/aether/contactsaver/CaptureService;", "setInstance", "(Lcom/aether/contactsaver/CaptureService;)V", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CaptureService getInstance() {
            return CaptureService.instance;
        }

        public final void setInstance(CaptureService captureService) {
            CaptureService.instance = captureService;
        }
    }

    private final void captureFrom(AccessibilityNodeInfo root) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(root);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (!arrayDeque.isEmpty()) {
            int i2 = i + 1;
            if (i >= 1200) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) arrayDeque.removeLast();
            CharSequence text = accessibilityNodeInfo.getText();
            if (text != null) {
                Iterator<T> it = ContactsSaver.INSTANCE.extractNumbers(text.toString()).iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
            }
            CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
            if (contentDescription != null) {
                Iterator<T> it2 = ContactsSaver.INSTANCE.extractNumbers(contentDescription.toString()).iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) it2.next());
                }
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i3);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i = i2;
        }
        if (!arrayList.isEmpty()) {
            ContactStore.INSTANCE.addNumbers(this, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideOverlay() {
        if (this.overlayShown) {
            this.overlayShown = false;
            try {
                Object systemService = getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                ((WindowManager) systemService).removeView(this.overlayView);
            } catch (Exception e) {
            }
            this.overlayView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOverlay() {
        if (this.overlayShown) {
            return;
        }
        this.overlayShown = true;
        Object systemService = getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        Object systemService2 = getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService2).inflate(R.layout.overlay_autoscroll, (ViewGroup) null);
        this.overlayView = viewInflate;
        this.overlayStatus = (TextView) viewInflate.findViewById(R.id.ov_status);
        this.overlayPauseBtn = (Button) viewInflate.findViewById(R.id.ov_pause);
        ((Button) viewInflate.findViewById(R.id.ov_close)).setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.CaptureService$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CaptureService.showOverlay$lambda$6(this.f$0, view);
            }
        });
        Button button = this.overlayPauseBtn;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.aether.contactsaver.CaptureService$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CaptureService.showOverlay$lambda$7(this.f$0, view);
                }
            });
        }
        updatePauseBtn();
        updateOverlayCount();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 40, -3);
        layoutParams.gravity = 49;
        layoutParams.y = 200;
        try {
            windowManager.addView(viewInflate, layoutParams);
        } catch (Exception e) {
            this.overlayShown = false;
            this.overlayView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverlay$lambda$6(CaptureService this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.stopAutoScroll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverlay$lambda$7(CaptureService this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.autoScrollOn = !this$0.autoScrollOn;
        this$0.updatePauseBtn();
        if (this$0.autoScrollOn) {
            this$0.autoHandler.post(this$0.autoRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void swipeUp() {
        try {
            Path path = new Path();
            path.moveTo(540.0f, 2100.0f);
            path.lineTo(540.0f, 500.0f);
            dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 350L)).build(), null, null);
        } catch (Exception e) {
        }
    }

    private final void updateOverlayCount() {
        TextView textView = this.overlayStatus;
        if (textView == null) {
            return;
        }
        textView.setText("Capturing: " + ContactStore.INSTANCE.numbers(this).size());
    }

    private final void updatePauseBtn() {
        Button button = this.overlayPauseBtn;
        if (button == null) {
            return;
        }
        button.setText(this.autoScrollOn ? "⏸ PAUSE" : "▶ RESUME");
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        CharSequence packageName = event.getPackageName();
        if (packageName == null || (string = packageName.toString()) == null || !Intrinsics.areEqual(string, ContactStore.INSTANCE.source(this))) {
            return;
        }
        int eventType = event.getEventType();
        if (eventType == 32 || eventType == 4096 || eventType == 2048) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastCaptureAt < 700) {
                return;
            }
            this.lastCaptureAt = jCurrentTimeMillis;
            AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
            if (rootInActiveWindow == null) {
                return;
            }
            captureFrom(rootInActiveWindow);
            updateOverlayCount();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.autoScrollOn = false;
        this.autoHandler.removeCallbacks(this.autoRunnable);
        hideOverlay();
        instance = null;
        super.onDestroy();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        super.onServiceConnected();
        instance = this;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        this.autoScrollOn = false;
        this.autoHandler.removeCallbacks(this.autoRunnable);
        hideOverlay();
        instance = null;
        return super.onUnbind(intent);
    }

    public final void startAutoScroll() {
        this.autoScrollOn = true;
        this.startedOnce = false;
        this.autoHandler.removeCallbacks(this.autoRunnable);
        this.autoHandler.post(this.autoRunnable);
    }

    public final void stopAutoScroll() {
        this.autoScrollOn = false;
        this.autoHandler.removeCallbacks(this.autoRunnable);
        hideOverlay();
    }
}
