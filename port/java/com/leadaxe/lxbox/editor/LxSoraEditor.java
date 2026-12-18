package com.leadaxe.lxbox.editor;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import io.github.rosemoe.sora.widget.CodeEditor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LxSoraEditor extends CodeEditor {
   private boolean suppressFocus;
   @Nullable
   private Function0<Unit> onLayoutReady;
   @Nullable
   private Function1<? super Boolean, Unit> onLayoutBusy;
   private int layoutWidth;
   @NotNull
   private final Runnable relayout;

   public LxSoraEditor(@NotNull Context context) {

super(context);
      Intrinsics.checkNotNullParameter(context, "context");

      this.relayout = () -> LxSoraEditor.relayout$lambda$0(this);
   }

   public final boolean getSuppressFocus() {
      return this.suppressFocus;
   }

   public final void setSuppressFocus(boolean var1) {
      this.suppressFocus = var1;
   }

   @Nullable
   public final Function0<Unit> getOnLayoutReady() {
      return this.onLayoutReady;
   }

   public final void setOnLayoutReady(@Nullable Function0<Unit> var1) {
      this.onLayoutReady = var1;
   }

   @Nullable
   public final Function1<Boolean, Unit> getOnLayoutBusy() {
      return this.onLayoutBusy;
   }

   public final void setOnLayoutBusy(@Nullable Function1<? super Boolean, Unit> var1) {
      this.onLayoutBusy = var1;
   }

   public void setLayoutBusy(boolean busy) {
      super.setLayoutBusy(busy);
      if (this.onLayoutBusy != null) {
         this.onLayoutBusy.invoke(busy);
      }

      if (!busy) {
         if (this.onLayoutReady != null) {
            this.onLayoutReady.invoke();
         }
      }
   }

   protected void onSizeChanged(int w, int h, int oldw, int oldh) {
      if (w != 0 && h != 0) {
         this.removeCallbacks(this.relayout);
         if (this.isWordwrap() && this.layoutWidth != 0) {
            super.onSizeChanged(w, h, w, oldh);
            if (w != this.layoutWidth) {
               this.postDelayed(this.relayout, 500L);
            }
         } else {
            this.layoutWidth = w;
            super.onSizeChanged(w, h, oldw, oldh);
         }
      }
   }

   public void setWordwrap(boolean wordwrap, boolean antiWordBreaking) {
      this.removeCallbacks(this.relayout);
      this.layoutWidth = this.getWidth();
      super.setWordwrap(wordwrap, antiWordBreaking);
   }

   public boolean requestFocus(int direction, @Nullable Rect previouslyFocusedRect) {
      return this.suppressFocus ? false : super.requestFocus(direction, previouslyFocusedRect);
   }

   public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
      Intrinsics.checkNotNullParameter(event, "event");
      if (keyCode == 23 && this.isEditable()) {
         this.showSoftInput();
         return true;
      } else {
         return super.onKeyDown(keyCode, event);
      }
   }

   private static final void relayout$lambda$0(LxSoraEditor this$0) {
      if (!this$0.isReleased() && this$0.isWordwrap() && this$0.getWidth() != 0 && this$0.getWidth() != this$0.layoutWidth) {
         this$0.layoutWidth = this$0.getWidth();
         this$0.createLayout();
      }
   }
}
