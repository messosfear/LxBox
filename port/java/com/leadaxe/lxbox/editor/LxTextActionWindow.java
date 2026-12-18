package com.leadaxe.lxbox.editor;

import android.content.Context;
import android.os.Build.VERSION;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageButton;
import com.leadaxe.lxbox.R.drawable;
import io.github.rosemoe.sora.R.id;
import io.github.rosemoe.sora.widget.CodeEditor;
import io.github.rosemoe.sora.widget.component.EditorTextActionWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LxTextActionWindow extends EditorTextActionWindow {
   @Nullable
   private ImageButton deleteBtn;

   public LxTextActionWindow(@NotNull CodeEditor editor) {

super(editor);
      Intrinsics.checkNotNullParameter(editor, "editor");

      View btn = this.getView().findViewById(id.panel_hv);
      ViewGroup ctx = btn instanceof ViewGroup ? (ViewGroup)btn : null;
      View cut = ctx != null ? ctx.getChildAt(0) : null;
      ViewGroup row = cut instanceof ViewGroup ? (ViewGroup)cut : null;
      cut = this.getView().findViewById(id.panel_btn_cut);
      if (row != null && cut != null) {
         Context ctxx = row.getContext();
         ImageButton btnx = new ImageButton(ctxx);
         btnx.setLayoutParams((LayoutParams)(new android.widget.LinearLayout.LayoutParams(cut.getLayoutParams())));
         btnx.setImageResource(drawable.lx_editor_delete_20);
         TypedValue bg = new TypedValue();
         if (ctxx.getTheme().resolveAttribute(16843534, bg, true)) {
            btnx.setBackgroundResource(bg.resourceId);
         }

         btnx.setContentDescription("Delete");
         if (VERSION.SDK_INT >= 26) {
            btnx.setTooltipText("Delete");
         }

         btnx.setOnClickListener((OnClickListener)this);
         row.addView((View)btnx, row.indexOfChild(cut));
         this.deleteBtn = btnx;
         this.applyColorScheme();
      }
   }

   protected void applyColorScheme() {
      super.applyColorScheme();
      if (this.deleteBtn != null) {
         ImageButton btn = this.deleteBtn;
         this.applyColorFilter(btn, this.getEditor().getColorScheme().getColor(66));
      }
   }

   public void displayWindow() {
      if (this.deleteBtn != null) {
         this.deleteBtn.setVisibility(this.getEditor().getCursor().isSelected() && this.getEditor().isEditable() ? 0 : 8);
      }

      super.displayWindow();
   }

   public void onClick(@NotNull View v) {
      Intrinsics.checkNotNullParameter(v, "v");
      if (v != this.deleteBtn) {
         super.onClick(v);
      } else {
         if (this.getEditor().getCursor().isSelected() && this.getEditor().isEditable()) {
            this.getEditor().deleteText();
            this.getEditor().notifyIMEExternalCursorChange();
         }

         this.dismiss();
      }
   }
}
