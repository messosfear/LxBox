package com.leadaxe.lxbox.editor;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.MethodChannel.MethodCallHandler;
import io.flutter.plugin.common.MethodChannel.Result;
import io.flutter.plugin.platform.PlatformView;
import io.github.rosemoe.sora.event.ColorSchemeUpdateEvent;
import io.github.rosemoe.sora.event.ContentChangeEvent;
import io.github.rosemoe.sora.event.PublishSearchResultEvent;
import io.github.rosemoe.sora.event.ScrollEvent;
import io.github.rosemoe.sora.event.SelectionChangeEvent;
import io.github.rosemoe.sora.graphics.Paint;
import io.github.rosemoe.sora.lang.EmptyLanguage;
import io.github.rosemoe.sora.lang.Language;
import io.github.rosemoe.sora.langs.textmate.TextMateColorScheme;
import io.github.rosemoe.sora.langs.textmate.TextMateLanguage;
import io.github.rosemoe.sora.langs.textmate.registry.ThemeRegistry;
import io.github.rosemoe.sora.text.Content;
import io.github.rosemoe.sora.text.Cursor;
import io.github.rosemoe.sora.widget.EditorScroller;
import io.github.rosemoe.sora.widget.EditorSearcher;
import io.github.rosemoe.sora.widget.EditorSearcher.SearchOptions;
import io.github.rosemoe.sora.widget.component.EditorBuiltinComponent;
import io.github.rosemoe.sora.widget.component.EditorTextActionWindow;
import io.github.rosemoe.sora.widget.component.Magnifier;
import io.github.rosemoe.sora.widget.schemes.EditorColorScheme;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSoraEditorPlatformView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SoraEditorPlatformView.kt\ncom/leadaxe/lxbox/editor/SoraEditorPlatformView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,829:1\n692#1,8:833\n692#1,8:841\n692#1,8:849\n692#1,8:857\n1915#2,2:830\n1#3:832\n*S KotlinDebug\n*F\n+ 1 SoraEditorPlatformView.kt\ncom/leadaxe/lxbox/editor/SoraEditorPlatformView\n*L\n778#1:833,8\n782#1:841,8\n788#1:849,8\n798#1:857,8\n533#1:830,2\n*E\n"})
public final class SoraEditorPlatformView implements PlatformView, MethodCallHandler {
   @NotNull
   private final LxSoraEditor editor;
   @NotNull
   private final MethodChannel channel;
   @NotNull
   private final Handler main;
   private final float density;
   private boolean readOnly;
   @Nullable
   private String language;
   @NotNull
   private Map<Integer, Integer> colors;
   private boolean applyingFromDart;
   private boolean pending;
   @NotNull
   private final Runnable flushChanged;
   private boolean applyingColors;
   private boolean colorsPosted;
   private boolean replacing;
   private int sentRows;
   private int sentScroll;
   private boolean sentCanUndo;
   private boolean sentCanRedo;
   private boolean sentLayoutBusy;
   @NotNull
   private final List<Result> layoutReplies;

   public SoraEditorPlatformView(@NotNull Context context, int id, @NotNull BinaryMessenger messenger, @Nullable Map<?, ?> args) {

super();
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(messenger, "messenger");

      Object t0 = args != null ? args.get("locale") : null;
      this.editor = new LxSoraEditor(SoraEditorPlatformViewKt.access$localized(context, t0 instanceof String ? (String)t0 : null));
      this.channel = new MethodChannel(messenger, "com.leadaxe.lxbox/sora_editor_" + id);
      this.main = new Handler(Looper.getMainLooper());
      this.density = context.getResources().getDisplayMetrics().density;
      this.colors = MapsKt.emptyMap();
      this.flushChanged = () -> SoraEditorPlatformView.flushChanged$lambda$0(this);
      this.sentRows = -1;
      this.sentScroll = -1;
      this.layoutReplies = new ArrayList<>();
      long t0x = System.nanoTime();
      SoraTextMate.INSTANCE.ensure(context);
      Object var8 = args != null ? args.get("dark") : null;
      SoraTextMate.INSTANCE.setDark((var8 instanceof Boolean ? (Boolean)var8 : null) != null ? var8 instanceof Boolean ? (Boolean)var8 : null : false);
      this.colors = this.parseColors(args != null ? args.get("colors") : null);
      this.editor.setColorScheme((EditorColorScheme)TextMateColorScheme.create(ThemeRegistry.getInstance()));
      Paint sticky = (Paint)(args != null ? args.get("language") : null);
      this.setLanguage((String)sticky instanceof String ? (String)sticky : null);
      sticky = this.editor.getTextPaint();
      int $i$a$_apply_SoraEditorPlatformView$1_1_346_0 = 0;
      sticky.setSubpixelText(true);
      sticky.setLinearText(true);
      sticky.setHinting(0);
      this.editor.setTypefaceText(Typeface.MONOSPACE);
      this.editor.setTypefaceLineNumber(Typeface.MONOSPACE);
      var8 = args != null ? args.get("fontSize") : null;
      this.editor
         .setTextSizePx(
            ((var8 instanceof Number ? (Number)var8 : null) != null ? (var8 instanceof Number ? (Number)var8 : null).floatValue() : 12.0F) * this.density
         );
      var8 = args != null ? args.get("lineNumbers") : null;
      this.editor.setLineNumberEnabled((var8 instanceof Boolean ? (Boolean)var8 : null) != null ? var8 instanceof Boolean ? (Boolean)var8 : null : true);
      var8 = args != null ? args.get("wordWrap") : null;
      this.applyWordWrap((var8 instanceof Boolean ? (Boolean)var8 : null) != null ? var8 instanceof Boolean ? (Boolean)var8 : null : true);
      this.editor.setScalable(false);
      this.editor.setBlockLineEnabled(false);
      this.editor.getProps().drawSideBlockLine = false;
      Object var16 = args != null ? args.get("stickyHeaders") : null;
      boolean stickyx = (var16 instanceof Boolean ? (Boolean)var16 : null) != null ? var16 instanceof Boolean ? (Boolean)var16 : null : false;
      this.editor.getProps().stickyScroll = stickyx;
      this.editor.getProps().stickyScrollMaxLines = 3;
      this.editor.setDisableSoftKbdIfHardKbdAvailable(false);
      this.editor.replaceComponent(EditorTextActionWindow.class, (EditorBuiltinComponent)(new LxTextActionWindow(this.editor)));
      ((Magnifier)this.editor.getComponent(Magnifier.class)).setWithinEditorForcibly(true);
      Magnifier var10000 = (Magnifier)this.editor.getComponent(Magnifier.class);
      Object var17 = args != null ? args.get("magnifier") : null;
      var10000.setEnabled((var17 instanceof Boolean ? (Boolean)var17 : null) != null ? var17 instanceof Boolean ? (Boolean)var17 : null : true);
      Object var18 = args != null ? args.get("readOnly") : null;
      this.setReadOnly((var18 instanceof Boolean ? (Boolean)var18 : null) != null ? var18 instanceof Boolean ? (Boolean)var18 : null : false);
      Object var19 = args != null ? args.get("text") : null;
      String var10001 = var19 instanceof String ? (String)var19 : null;
      if ((var19 instanceof String ? (String)var19 : null) == null) {
         var10001 = "";
      }

      this.setTextFromDart(var10001);
      if ((args != null ? Intrinsics.areEqual(args.get("autofocus"), true) : false) && !this.readOnly) {
         this.editor.post(() -> SoraEditorPlatformView._init_$lambda$1(this));
      }

      this.editor.addOnLayoutChangeListener((p0, p1, p2, p3, p4, p5, p6, p7, p8) -> SoraEditorPlatformView._init_$lambda$2(this, p0, p1, p2, p3, p4, p5, p6, p7, p8));
      this.editor.setOnLayoutReady(() -> SoraEditorPlatformView._init_$lambda$3(this));
      this.editor.setOnLayoutBusy((p0) -> SoraEditorPlatformView._init_$lambda$4(this, p0));
      this.editor.subscribeAlways(ContentChangeEvent.class, (p0) -> SoraEditorPlatformView._init_$lambda$5(this, p0));
      this.editor.subscribeAlways(SelectionChangeEvent.class, (p0) -> SoraEditorPlatformView._init_$lambda$6(this, p0));
      this.editor.subscribeAlways(PublishSearchResultEvent.class, (p0) -> SoraEditorPlatformView._init_$lambda$7(this, p0));
      this.editor.subscribeAlways(ScrollEvent.class, (p0) -> SoraEditorPlatformView._init_$lambda$8(this, p0));
      this.editor.subscribeAlways(ColorSchemeUpdateEvent.class, (p0) -> SoraEditorPlatformView._init_$lambda$9(this, p0));
      this.editor.setOnFocusChangeListener((p0, p1) -> SoraEditorPlatformView._init_$lambda$10(this, p0, p1));
      this.channel.setMethodCallHandler(this);
      Log.d("SoraEditor", "created id=" + id + " in " + (System.nanoTime() - t0x) / 1000000 + " ms");
   }

   @NotNull
   public View getView() {
      return (View)this.editor;
   }

   public void dispose() {
      this.flushPending();
      this.replyLayoutDone();
      this.channel.invokeMethod("disposed", null);
      this.channel.setMethodCallHandler(null);
      this.editor.release();
   }

   private final void flushPending() {
      this.main.removeCallbacks(this.flushChanged);
      if (this.pending) {
         this.pending = false;
         this.sendChanged(true);
      }
   }

   private final void setTextFromDart(String text) {
      this.main.removeCallbacks(this.flushChanged);
      this.pending = false;
      this.applyingFromDart = true;

      try {
         this.editor.setText(text);
      } finally {
         this.applyingFromDart = false;
      }

      this.editor.post(() -> SoraEditorPlatformView.setTextFromDart$lambda$0(this));
      this.editor.post(() -> SoraEditorPlatformView.setTextFromDart$lambda$1(this));
   }

   private final void setLanguage(String value) {
      this.language = value;
      String scope = SoraTextMate.INSTANCE.scopeOf(value);
      this.editor.setEditorLanguage((Language)(scope == null ? new EmptyLanguage() : (EmptyLanguage)TextMateLanguage.create(scope, false)));
   }

   private final void applyWordWrap(boolean on) {
      this.editor.setWordwrap(on);
      this.editor.setHighlightCurrentLine(!on);
      this.editor.post(() -> SoraEditorPlatformView.applyWordWrap$lambda$0(this));
   }

   private final void replyLayoutDone() {
      if (!this.layoutReplies.isEmpty()) {
         List pending = CollectionsKt.toList(this.layoutReplies);
         this.layoutReplies.clear();
         Iterable $this$forEach_1 = pending;
         int $i$f$forEach_1_533 = 0;

         for (Object element_1 : $this$forEach_1) {
            Result it_2 = (Result)element_1;
            int $i$a$_forEach_SoraEditorPlatformView$replyLayoutDone$1_2_830_0 = 0;
            it_2.success(null);
         }
      }
   }

   private final void setReadOnly(boolean value) {
      this.readOnly = value;
      this.editor.setEditable(!value);
      this.editor.setSoftKeyboardEnabled(!value);
      this.editor.setHighlightBracketPair(!value);
      if (value) {
         this.editor.hideSoftInput();
      }

      this.applyColors();
   }

   private final void applyColors() {
      if (!this.applyingColors) {
         this.applyingColors = true;

         try {
            EditorColorScheme var10000 = this.editor.getColorScheme();
            Intrinsics.checkNotNullExpressionValue(var10000, "getColorScheme(...)");
            EditorColorScheme scheme = var10000;

            for (Entry var3 : this.colors.entrySet()) {
               int key = ((Number)var3.getKey()).intValue();
               int value = ((Number)var3.getValue()).intValue();
               scheme.setColor(key, value);
            }

            scheme.setColor(41, 0);
            if (this.readOnly) {
               scheme.setColor(7, 0);
               scheme.setColor(9, 0);
            }
         } finally {
            this.applyingColors = false;
         }
      }
   }

   private final Map<Integer, Integer> parseColors(Object raw) {
      Map var10000 = raw instanceof Map ? (Map)raw : null;
      if ((raw instanceof Map ? (Map)raw : null) == null) {
         return MapsKt.emptyMap();
      } else {
         Map map = var10000;
         HashMap out = new HashMap();
         int[] var4 = new int[]{4, 3};
         parseColors$put(map, out, "background", var4);
         var4 = new int[]{5, 45};
         parseColors$put(map, out, "text", var4);
         var4 = new int[]{2};
         parseColors$put(map, out, "lineNumber", var4);
         var4 = new int[]{1, 62};
         parseColors$put(map, out, "divider", var4);
         var4 = new int[]{6};
         parseColors$put(map, out, "selection", var4);
         var4 = new int[]{7, 8, 39, 40};
         parseColors$put(map, out, "caret", var4);
         var4 = new int[]{9};
         parseColors$put(map, out, "currentLine", var4);
         var4 = new int[]{29};
         parseColors$put(map, out, "match", var4);
         var4 = new int[]{65};
         parseColors$put(map, out, "menuBackground", var4);
         var4 = new int[]{66};
         parseColors$put(map, out, "menuIcon", var4);
         return out;
      }
   }

   private final int rows() {
      SoraEditorPlatformView var2 = this;

      Object $this$rows_u24lambda_u240_1;
      try {
         $this$rows_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_SoraEditorPlatformView$rows$layoutRows$1_1_592_0 = 0;
         $this$rows_u24lambda_u240_1 = (SoraEditorPlatformView)KotlinResult.ok($this$rows_u24lambda_u240_1.editor.getLayout().getRowCount());
      } catch (Throwable var5) {
         $this$rows_u24lambda_u240_1 = (SoraEditorPlatformView)KotlinResult.ok(ResultKt.createFailure(var5));
      }

      Integer var8 = 0;
      int layoutRows = ((Number)(KotlinResult.isFailure($this$rows_u24lambda_u240_1) ? var8 : $this$rows_u24lambda_u240_1)).intValue();
      return Math.max(layoutRows, this.editor.getText().getLineCount());
   }

   private final void sendChanged(boolean withText) {
      if (!this.editor.isReleased()) {
         HashMap args = new HashMap();
         if (withText) {
            args.put("text", this.editor.getText().toString());
         }

         int n = this.rows();
         this.sentRows = n;
         args.put("lines", n);
         args.put("rowHeight", this.editor.getRowHeight());
         args.put("textOffsetX", (double)this.editor.measureTextRegionOffset());
         this.channel.invokeMethod("changed", args);
         sendScrollState$default(this, 0, 1, null);
      }
   }

   private final void sendUndoState() {
      if (!this.editor.isReleased()) {
         boolean u = this.editor.canUndo();
         boolean r = this.editor.canRedo();
         if (u != this.sentCanUndo || r != this.sentCanRedo) {
            this.sentCanUndo = u;
            this.sentCanRedo = r;
            MethodChannel var10000 = this.channel;
            Pair[] var3 = new Pair[]{TuplesKt.to("canUndo", u), TuplesKt.to("canRedo", r)};
            var10000.invokeMethod("undoState", MapsKt.hashMapOf(var3));
         }
      }
   }

   private final void sendScrollState(int offsetY) {
      if (!this.editor.isReleased()) {
         SoraEditorPlatformView maxY = this;

         Object $this$sendScrollState_u24lambda_u240_1;
         try {
            $this$sendScrollState_u24lambda_u240_1 = maxY;
            int $i$a$_runCatching_SoraEditorPlatformView$sendScrollState$maxX$1_1_627_0 = 0;
            $this$sendScrollState_u24lambda_u240_1 = (SoraEditorPlatformView)KotlinResult.ok(
               $this$sendScrollState_u24lambda_u240_1.editor.getScrollMaxX()
            );
         } catch (Throwable var10) {
            $this$sendScrollState_u24lambda_u240_1 = (SoraEditorPlatformView)KotlinResult.ok(ResultKt.createFailure(var10));
         }

         Integer var14 = 0;
         int maxX = ((Number)(KotlinResult.isFailure($this$sendScrollState_u24lambda_u240_1) ? var14 : $this$sendScrollState_u24lambda_u240_1))
            .intValue();
         $this$sendScrollState_u24lambda_u240_1 = this;

         Object $this$sendScrollState_u24lambda_u241_2;
         try {
            $this$sendScrollState_u24lambda_u241_2 = $this$sendScrollState_u24lambda_u240_1;
            int $i$a$_runCatching_SoraEditorPlatformView$sendScrollState$maxY$1_2_628_0 = 0;
            $this$sendScrollState_u24lambda_u241_2 = (SoraEditorPlatformView)KotlinResult.ok(
               $this$sendScrollState_u24lambda_u241_2.editor.getScrollMaxY()
            );
         } catch (Throwable var9) {
            $this$sendScrollState_u24lambda_u241_2 = (SoraEditorPlatformView)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Integer var20 = 0;
         int maxYx = ((Number)(KotlinResult.isFailure($this$sendScrollState_u24lambda_u241_2) ? var20 : $this$sendScrollState_u24lambda_u241_2))
            .intValue();
         boolean canScrollX = maxX > 0;
         boolean top = offsetY <= 0;
         boolean bottom = offsetY >= maxYx;
         int bits = (canScrollX ? 1 : 0) | (top ? 2 : 0) | (bottom ? 4 : 0);
         if (bits != this.sentScroll) {
            this.sentScroll = bits;
            MethodChannel var10000 = this.channel;
            Pair[] var8 = new Pair[]{TuplesKt.to("canScrollX", canScrollX), TuplesKt.to("scrollTop", top), TuplesKt.to("scrollBottom", bottom)};
            var10000.invokeMethod("scrollState", MapsKt.hashMapOf(var8));
         }
      }
   }

   // $VF: synthetic method
   static void sendScrollState$default(SoraEditorPlatformView var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.editor.getOffsetY();
      }

      var0.sendScrollState(var1);
   }

   private final void sendCursor() {
      if (!this.editor.isReleased()) {
         Cursor c = this.editor.getCursor();
         int rowH = this.editor.getRowHeight();
         SoraEditorPlatformView rightBottom = this;

         Object $this$sendCursor_u24lambda_u240_1;
         try {
            $this$sendCursor_u24lambda_u240_1 = rightBottom;
            int $i$a$_runCatching_SoraEditorPlatformView$sendCursor$bottom$1_1_650_0 = 0;
            $this$sendCursor_u24lambda_u240_1 = (SoraEditorPlatformView)KotlinResult.ok(
               $this$sendCursor_u24lambda_u240_1.editor.getLayout().getCharLayoutOffset(c.getLeftLine(), c.getLeftColumn())[0]
            );
         } catch (Throwable var11) {
            $this$sendCursor_u24lambda_u240_1 = (SoraEditorPlatformView)KotlinResult.ok(ResultKt.createFailure(var11));
         }

         Float var15 = (float)((c.getLeftLine() + 1) * rowH);
         float bottom = ((Number)(KotlinResult.isFailure($this$sendCursor_u24lambda_u240_1) ? var15 : $this$sendCursor_u24lambda_u240_1)).floatValue();
         $this$sendCursor_u24lambda_u240_1 = this;

         Object $this$sendCursor_u24lambda_u241_2;
         try {
            $this$sendCursor_u24lambda_u241_2 = $this$sendCursor_u24lambda_u240_1;
            int $i$a$_runCatching_SoraEditorPlatformView$sendCursor$rightBottom$1_2_653_0 = 0;
            $this$sendCursor_u24lambda_u241_2 = (SoraEditorPlatformView)KotlinResult.ok(
               $this$sendCursor_u24lambda_u241_2.editor.getLayout().getCharLayoutOffset(c.getRightLine(), c.getRightColumn())[0]
            );
         } catch (Throwable var10) {
            $this$sendCursor_u24lambda_u241_2 = (SoraEditorPlatformView)KotlinResult.ok(ResultKt.createFailure(var10));
         }

         Float var21 = (float)((c.getRightLine() + 1) * rowH);
         float rightBottomx = ((Number)(KotlinResult.isFailure($this$sendCursor_u24lambda_u241_2) ? var21 : $this$sendCursor_u24lambda_u241_2))
            .floatValue();
         $this$sendCursor_u24lambda_u241_2 = this;

         Object $this$sendCursor_u24lambda_u242_3;
         try {
            $this$sendCursor_u24lambda_u242_3 = $this$sendCursor_u24lambda_u241_2;
            int $i$a$_runCatching_SoraEditorPlatformView$sendCursor$layoutH$1_3_656_0 = 0;
            $this$sendCursor_u24lambda_u242_3 = (SoraEditorPlatformView)KotlinResult.ok(
               (float)$this$sendCursor_u24lambda_u242_3.editor.getLayout().getLayoutHeight()
            );
         } catch (Throwable var9) {
            $this$sendCursor_u24lambda_u242_3 = (SoraEditorPlatformView)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Float var27 = (float)(this.editor.getText().getLineCount() * rowH);
         float layoutH = ((Number)(KotlinResult.isFailure($this$sendCursor_u24lambda_u242_3) ? var27 : $this$sendCursor_u24lambda_u242_3)).floatValue();
         MethodChannel var10000 = this.channel;
         $this$sendCursor_u24lambda_u241_2 = new Pair[]{
            TuplesKt.to("y", (double)(bottom - rowH - this.editor.getOffsetY())),
            TuplesKt.to("rowHeight", rowH),
            TuplesKt.to("focused", this.editor.hasFocus()),
            TuplesKt.to("atTop", bottom <= rowH * 1.5F),
            TuplesKt.to("atBottom", rightBottomx >= layoutH - rowH * 0.5F),
            TuplesKt.to("selected", c.isSelected())
         };
         var10000.invokeMethod("cursor", MapsKt.hashMapOf($this$sendCursor_u24lambda_u241_2));
      }
   }

   private final void sendSearchResult() {
      if (!this.editor.isReleased()) {
         EditorSearcher s = this.editor.getSearcher();
         boolean has = s.hasQuery();
         MethodChannel var10000 = this.channel;
         Pair[] var3 = new Pair[]{
            TuplesKt.to("index", has ? s.getCurrentMatchedPositionIndex() : -1), TuplesKt.to("count", has ? s.getMatchedPositionCount() : 0)
         };
         var10000.invokeMethod("searchResult", MapsKt.hashMapOf(var3));
      }
   }

   private final void withoutFocusSteal(Function0<Unit> block) {
      int $i$f$withoutFocusSteal = 0;
      if (this.editor.hasFocus()) {
         block.invoke();
      } else {
         this.editor.setSuppressFocus(true);

         try {
            block.invoke();
         } finally {
            InlineMarker.finallyStart(1);
            this.editor.setSuppressFocus(false);
            InlineMarker.finallyEnd(1);
         }
      }
   }

   public void onMethodCall(@NotNull MethodCall call, @NotNull Result result) {
      Intrinsics.checkNotNullParameter(call, "call");
      Intrinsics.checkNotNullParameter(result, "result");
      String var3 = call.method;
      label732:
      if (var3 != null) {
         switch (var3.hashCode()) {
            case -1940045966:
               if (var3.equals("setFontSize")) {
                  Number var66 = (Number)call.argument("fontSize");
                  float size = var66 != null ? var66.floatValue() : 12.0F;
                  this.editor.setTextSizePx(size * this.density);
                  this.editor.post(() -> SoraEditorPlatformView.onMethodCall$lambda$9(this));
                  result.success(null);
                  return;
               }
               break label732;
            case -1233067443:
               if (var3.equals("replaceAll")) {
                  String var64 = (String)call.argument("text");
                  if (var64 == null) {
                     var64 = "";
                  }

                  String text = var64;
                  this.main.removeCallbacks(this.flushChanged);
                  this.pending = false;
                  this.replacing = true;

                  try {
                     Content var65 = this.editor.getText();
                     Intrinsics.checkNotNullExpressionValue(var65, "getText(...)");
                     Content content = var65;
                     content.replace(0, content.length(), text);
                  } finally {
                     this.replacing = false;
                  }

                  this.editor.setSelection(0, 0);
                  this.sendChanged(true);
                  this.editor.post(() -> SoraEditorPlatformView.onMethodCall$lambda$0(this));
                  this.editor.post(() -> SoraEditorPlatformView.onMethodCall$lambda$1(this));
                  result.success(null);
                  return;
               }
               break label732;
            case -906336856:
               if (var3.equals("search")) {
                  String var63 = (String)call.argument("query");
                  if (var63 == null) {
                     var63 = "";
                  }

                  String q = var63;
                  EditorSearcher searcher = this.editor.getSearcher();
                  if (q.length() == 0) {
                     searcher.stopSearch();
                     this.sendSearchResult();
                  } else {
                     searcher.search(q, new SearchOptions(true, false));
                  }

                  result.success(null);
                  return;
               }
               break label732;
            case -710651717:
               if (var3.equals("searchNext")) {
                  if (this.editor.getSearcher().hasQuery()) {
                     int $i$f$withoutFocusSteal_1_778 = 0;
                     if (this.editor.hasFocus()) {
                        int $i$a$_withoutFocusSteal_SoraEditorPlatformView$onMethodCall$3_2_833_0 = 0;
                        this.editor.getSearcher().gotoNext();
                     } else {
                        this.editor.setSuppressFocus(true);

                        try {
                           int $i$a$_withoutFocusSteal_SoraEditorPlatformView$onMethodCall$3_3_836_0 = 0;
                           this.editor.getSearcher().gotoNext();
                        } finally {
                           this.editor.setSuppressFocus(false);
                        }
                     }
                  }

                  result.success(null);
                  return;
               }
               break label732;
            case -477824580:
               if (var3.equals("setMagnifier")) {
                  Magnifier var62 = (Magnifier)this.editor.getComponent(Magnifier.class);
                  Boolean var69 = (Boolean)call.argument("enabled");
                  var62.setEnabled(var69 != null ? var69 : true);
                  result.success(null);
                  return;
               }
               break label732;
            case -75125341:
               if (var3.equals("getText")) {
                  this.main.removeCallbacks(this.flushChanged);
                  this.pending = false;
                  result.success(this.editor.getText().toString());
                  return;
               }
               break label732;
            case 3496446:
               if (!var3.equals("redo")) {
                  break label732;
               }
               break;
            case 3594468:
               if (!var3.equals("undo")) {
                  break label732;
               }
               break;
            case 97604824:
               if (var3.equals("focus")) {
                  if (!this.editor.isReleased() && !this.editor.hasFocus()) {
                     this.editor.requestFocus();
                  }

                  result.success(null);
                  return;
               }
               break label732;
            case 269489652:
               if (var3.equals("setLineNumbers")) {
                  LxSoraEditor var61 = this.editor;
                  Boolean var68 = (Boolean)call.argument("enabled");
                  var61.setLineNumberEnabled(var68 != null ? var68 : true);
                  this.editor.post(() -> SoraEditorPlatformView.onMethodCall$lambda$8(this));
                  result.success(null);
                  return;
               }
               break label732;
            case 375730650:
               if (var3.equals("setLanguage")) {
                  String value = (String)call.argument("language");
                  if (!Intrinsics.areEqual(value, this.language)) {
                     this.setLanguage(value);
                  }

                  result.success(null);
                  return;
               }
               break label732;
            case 882662591:
               if (var3.equals("searchPrevious")) {
                  if (this.editor.getSearcher().hasQuery()) {
                     int $i$f$withoutFocusSteal_4_782 = 0;
                     if (this.editor.hasFocus()) {
                        int $i$a$_withoutFocusSteal_SoraEditorPlatformView$onMethodCall$4_5_841_0 = 0;
                        this.editor.getSearcher().gotoPrevious();
                     } else {
                        this.editor.setSuppressFocus(true);

                        try {
                           int $i$a$_withoutFocusSteal_SoraEditorPlatformView$onMethodCall$4_6_844_0 = 0;
                           this.editor.getSearcher().gotoPrevious();
                        } finally {
                           this.editor.setSuppressFocus(false);
                        }
                     }
                  }

                  result.success(null);
                  return;
               }
               break label732;
            case 1121636580:
               if (var3.equals("setReadOnly")) {
                  Boolean var67 = (Boolean)call.argument("readOnly");
                  this.setReadOnly(var67 != null ? var67 : false);
                  result.success(null);
                  return;
               }
               break label732;
            case 1359226903:
               if (var3.equals("goToLine")) {
                  int count = this.editor.getText().getLineCount();
                  Integer var60 = (Integer)call.argument("line");
                  int line = RangesKt.coerceIn((var60 != null ? var60 : 1) - 1, 0, Math.max(count - 1, 0));
                  int $i$f$withoutFocusSteal_10_798 = 0;
                  if (this.editor.hasFocus()) {
                     int $i$a$_withoutFocusSteal_SoraEditorPlatformView$onMethodCall$7_11_857_0 = 0;
                     this.editor.setSelection(line, 0);
                  } else {
                     this.editor.setSuppressFocus(true);

                     try {
                        int $i$a$_withoutFocusSteal_SoraEditorPlatformView$onMethodCall$7_12_860_0 = 0;
                        this.editor.setSelection(line, 0);
                     } finally {
                        this.editor.setSuppressFocus(false);
                     }
                  }

                  this.editor.ensurePositionVisible(line, 0);
                  this.editor.hideSoftInput();
                  this.main.postDelayed(() -> SoraEditorPlatformView.onMethodCall$lambda$7(this), 250L);
                  result.success(null);
                  return;
               }
               break label732;
            case 1984503544:
               if (var3.equals("setDark")) {
                  this.colors = this.parseColors(call.argument("colors"));
                  SoraTextMate var59 = SoraTextMate.INSTANCE;
                  Boolean var10001 = (Boolean)call.argument("dark");
                  var59.setDark(var10001 != null ? var10001 : false);
                  this.applyColors();
                  result.success(null);
                  return;
               }
               break label732;
            case 1984984239:
               if (var3.equals("setText")) {
                  long t0 = System.nanoTime();
                  String var58 = (String)call.argument("text");
                  if (var58 == null) {
                     var58 = "";
                  }

                  String text = var58;
                  this.setTextFromDart(text);
                  Log.d("SoraEditor", "setText " + text.length() + " chars in " + (System.nanoTime() - t0) / 1000000 + " ms");
                  if (Intrinsics.areEqual(call.argument("waitLayout"), true)) {
                     this.layoutReplies.add(result);
                  } else {
                     result.success(null);
                  }

                  return;
               }
               break label732;
            case 2017793270:
               if (var3.equals("setWordWrap")) {
                  Boolean var10000 = (Boolean)call.argument("wordWrap");
                  boolean on = var10000 != null ? var10000 : true;
                  if (on == this.editor.isWordwrap()) {
                     result.success(null);
                  } else {
                     this.layoutReplies.add(result);
                     this.applyWordWrap(on);
                  }

                  return;
               }
            default:
               break label732;
         }

         if (!this.readOnly) {
            int $i$f$withoutFocusSteal_7_788 = 0;
            if (this.editor.hasFocus()) {
               int $i$a$_withoutFocusSteal_SoraEditorPlatformView$onMethodCall$5_8_849_0 = 0;
               if (Intrinsics.areEqual(call.method, "undo")) {
                  this.editor.undo();
               } else {
                  this.editor.redo();
               }
            } else {
               this.editor.setSuppressFocus(true);

               try {
                  int $i$a$_withoutFocusSteal_SoraEditorPlatformView$onMethodCall$5_9_852_0 = 0;
                  if (Intrinsics.areEqual(call.method, "undo")) {
                     this.editor.undo();
                  } else {
                     this.editor.redo();
                  }
               } finally {
                  this.editor.setSuppressFocus(false);
               }
            }

            this.editor.post(() -> SoraEditorPlatformView.onMethodCall$lambda$5(this));
         }

         result.success(null);
         return;
      }

      result.notImplemented();
   }

   private static final void flushChanged$lambda$0(SoraEditorPlatformView this$0) {
      this$0.flushPending();
   }

   private static final void lambda$2$0(SoraEditorPlatformView this$0) {
      sendScrollState$default(this$0, 0, 1, null);
   }

   private static final void lambda$2$1(SoraEditorPlatformView this$0) {
      this$0.sendChanged(false);
   }

   private static final void lambda$2$2(SoraEditorPlatformView this$0) {
      EditorScroller s = this$0.editor.getScroller();
      s.forceFinished(true);
      s.startScroll(this$0.editor.getOffsetX(), this$0.editor.getOffsetY(), 0, -this$0.editor.getOffsetY(), 0);
      this$0.editor.invalidate();
   }

   private static final void lambda$2$3(SoraEditorPlatformView this$0) {
      this$0.editor.ensureSelectionVisible();
      this$0.sendCursor();
   }

   private static final void lambda$3$0(SoraEditorPlatformView this$0) {
      this$0.sendChanged(false);
   }

   private static final void lambda$4$0(boolean $busy, SoraEditorPlatformView this$0) {
      if (!$busy) {
         this$0.replyLayoutDone();
      }

      if (!this$0.editor.isReleased() && $busy != this$0.sentLayoutBusy) {
         this$0.sentLayoutBusy = $busy;
         MethodChannel var10000 = this$0.channel;
         Pair[] var2 = new Pair[]{TuplesKt.to("busy", $busy)};
         var10000.invokeMethod("layoutBusy", MapsKt.hashMapOf(var2));
      }
   }

   private static final void lambda$5$0(SoraEditorPlatformView this$0) {
      if (!this$0.editor.isReleased() && this$0.rows() != this$0.sentRows) {
         this$0.sendChanged(false);
      }
   }

   private static final void lambda$5$1(SoraEditorPlatformView this$0) {
      this$0.sendUndoState();
   }

   private static final void lambda$9$0(SoraEditorPlatformView this$0) {
      this$0.colorsPosted = false;
      if (!this$0.editor.isReleased()) {
         this$0.applyColors();
      }
   }

   private static final void _init_$lambda$1(SoraEditorPlatformView this$0) {
      if (!this$0.editor.isReleased()) {
         this$0.editor.requestFocus();
         this$0.editor.showSoftInput();
      }
   }

   private static final void _init_$lambda$2(
      SoraEditorPlatformView this$0, View var1, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom
   ) {
      int h = bottom - top;
      if (h != oldBottom - oldTop) {
         this$0.editor.post(() -> SoraEditorPlatformView.lambda$2$0(this$0));
      }

      if (right - left != oldRight - oldLeft) {
         this$0.editor.post(() -> SoraEditorPlatformView.lambda$2$1(this$0));
      }

      if (h > oldBottom - oldTop && this$0.editor.getOffsetY() > 0 && this$0.editor.getLayout().getLayoutHeight() <= h) {
         this$0.editor.post(() -> SoraEditorPlatformView.lambda$2$2($result, $out));
      }

      if (h < oldBottom - oldTop && this$0.editor.hasFocus()) {
         this$0.editor.post(() -> SoraEditorPlatformView.lambda$2$3(this$0));
      }
   }

   private static final Unit _init_$lambda$3(SoraEditorPlatformView this$0) {
      this$0.editor.post(() -> SoraEditorPlatformView.lambda$3$0(this$0, it));
      return Unit.INSTANCE;
   }

   private static final Unit _init_$lambda$4(SoraEditorPlatformView this$0, boolean busy) {
      this$0.main.post(() -> SoraEditorPlatformView.lambda$4$0($busy, this$0));
      return Unit.INSTANCE;
   }

   private static final void _init_$lambda$5(SoraEditorPlatformView this$0, ContentChangeEvent it) {
      if (!this$0.applyingFromDart && !this$0.replacing) {
         if (this$0.editor.getText().length() <= 262144) {
            this$0.main.removeCallbacks(this$0.flushChanged);
            this$0.pending = false;
            this$0.sendChanged(true);
         } else {
            this$0.pending = true;
            this$0.sendChanged(false);
            this$0.main.removeCallbacks(this$0.flushChanged);
            this$0.main.postDelayed(this$0.flushChanged, 300L);
         }

         this$0.editor.post(() -> SoraEditorPlatformView.lambda$5$0(this$0));
         this$0.editor.post(() -> SoraEditorPlatformView.lambda$5$1(this$0));
      }
   }

   private static final void _init_$lambda$6(SoraEditorPlatformView this$0, SelectionChangeEvent it) {
      this$0.sendCursor();
      if (this$0.editor.getSearcher().hasQuery()) {
         this$0.sendSearchResult();
      }
   }

   private static final void _init_$lambda$7(SoraEditorPlatformView this$0, PublishSearchResultEvent it) {
      this$0.sendSearchResult();
   }

   private static final void _init_$lambda$8(SoraEditorPlatformView this$0, ScrollEvent it) {
      this$0.sendScrollState(it.getEndY());
   }

   private static final void _init_$lambda$9(SoraEditorPlatformView this$0, ColorSchemeUpdateEvent it) {
      if (!this$0.applyingColors && !this$0.colorsPosted) {
         this$0.colorsPosted = true;
         this$0.editor.post(() -> SoraEditorPlatformView.lambda$9$0(this$0));
      }
   }

   private static final void _init_$lambda$10(SoraEditorPlatformView this$0, View var1, boolean focused) {
      if (!focused) {
         this$0.flushPending();
      }

      this$0.sendCursor();
   }

   private static final void setTextFromDart$lambda$0(SoraEditorPlatformView this$0) {
      this$0.sendChanged(false);
   }

   private static final void setTextFromDart$lambda$1(SoraEditorPlatformView this$0) {
      this$0.sendUndoState();
   }

   private static final void applyWordWrap$lambda$0(SoraEditorPlatformView this$0) {
      sendScrollState$default(this$0, 0, 1, null);
   }

   private static final void parseColors$put(Map<?, ?> map, HashMap<Integer, Integer> out, String name, int... keys) {
      Object var6 = map.get(name);
      Number var10000 = var6 instanceof Number ? (Number)var6 : null;
      if ((var6 instanceof Number ? (Number)var6 : null) != null) {
         int v = var10000.intValue();
         int var5 = 0;

         for (int var8 = keys.length; var5 < var8; var5++) {
            int k = keys[var5];
            out.put(k, v);
         }
      }
   }

   private static final void onMethodCall$lambda$0(SoraEditorPlatformView this$0) {
      this$0.sendChanged(false);
   }

   private static final void onMethodCall$lambda$1(SoraEditorPlatformView this$0) {
      this$0.sendUndoState();
   }

   private static final void onMethodCall$lambda$5(SoraEditorPlatformView this$0) {
      this$0.sendUndoState();
   }

   private static final void onMethodCall$lambda$7(SoraEditorPlatformView this$0) {
      if (!this$0.editor.isReleased()) {
         this$0.editor.hideSoftInput();
      }
   }

   private static final void onMethodCall$lambda$8(SoraEditorPlatformView this$0) {
      this$0.sendChanged(false);
   }

   private static final void onMethodCall$lambda$9(SoraEditorPlatformView this$0) {
      this$0.sendChanged(false);
   }
}
