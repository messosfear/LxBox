package com.leadaxe.lxbox.vpn;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class TaildropNoteReceiver extends BroadcastReceiver {
   public void onReceive(@NotNull Context context, @NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(intent, "intent");
      Context app = context.getApplicationContext();
      int id = intent.getIntExtra("note_id", -1);
      String tag = intent.getStringExtra("note_tag");
      String name = intent.getStringExtra("note_name");
      if (id >= 0) {
         CharSequence text = tag;
         if (text != null && text.length() != 0) {
            text = name;
            if (text != null && text.length() != 0) {
               Taildrop.NoteText var10000;
               String var10002 = intent.getStringExtra("note_title");
               if (var10002 == null) {
                  var10002 = "";
               }

               String var10003 = intent.getStringExtra("note_body");
               if (var10003 == null) {
                  var10003 = "";
               }

               String var10004 = intent.getStringExtra("note_subtitle");
               if (var10004 == null) {
                  var10004 = "";
               }

               var10000 = new Taildrop.NoteText(var10002, var10003, var10004);
               Taildrop.NoteText textx = var10000;
               String var8 = intent.getAction();
               if (var8 != null) {
                  switch (var8.hashCode()) {
                     case -2142090846:
                        if (var8.equals("com.leadaxe.lxbox.taildrop.DELETE")) {
                           Taildrop.INSTANCE.runInBackground(() -> TaildropNoteReceiver.onReceive$lambda$2($app, $id, $tag, $name, $text));
                        }
                        break;
                     case -1181672652:
                        if (var8.equals("com.leadaxe.lxbox.taildrop.SAVE")) {
                           Taildrop.CoreNote.Received note = new Taildrop.CoreNote.Received(tag, name);
                           Taildrop var14 = Taildrop.INSTANCE;
                           Intrinsics.checkNotNull(app);
                           Taildrop.showCoreNotification$default(var14, app, id, note, textx, tag, null, false, 32, null);
                           Taildrop.INSTANCE.runInBackground(() -> TaildropNoteReceiver.onReceive$lambda$1($app, $id, $note, $text));
                        }
                        break;
                     case -451099022:
                        if (var8.equals("com.leadaxe.lxbox.taildrop.CANCEL_RECEIVING")) {
                           String sender = intent.getStringExtra("note_sender");
                           CharSequence var10 = sender;
                           if (var10 == null || var10.length() == 0) {
                              return;
                           }

                           Taildrop.INSTANCE.runInBackground(() -> TaildropNoteReceiver.onReceive$lambda$0($app, $id, $tag, $sender, $name));
                        }
                  }
               }

               return;
            }
         }
      }
   }

   private static final Unit onReceive$lambda$0(Context $app, int $id, String $tag, String $sender, String $name) {
      Taildrop var10000 = Taildrop.INSTANCE;
      Intrinsics.checkNotNull($app);
      var10000.cancelReceivingFromNotification$app_debug($app, $id, new Taildrop.CoreNote.Receiving($tag, $sender, $name));
      return Unit.INSTANCE;
   }

   private static final Unit onReceive$lambda$1(Context $app, int $id, Taildrop.CoreNote.Received $note, Taildrop.NoteText $text) {
      Taildrop var10000 = Taildrop.INSTANCE;
      Intrinsics.checkNotNull($app);
      var10000.saveFromNotification$app_debug($app, $id, $note, $text);
      return Unit.INSTANCE;
   }

   private static final Unit onReceive$lambda$2(Context $app, int $id, String $tag, String $name, Taildrop.NoteText $text) {
      Taildrop var10000 = Taildrop.INSTANCE;
      Intrinsics.checkNotNull($app);
      var10000.deleteFromNotification$app_debug($app, $id, new Taildrop.CoreNote.Received($tag, $name), $text);
      return Unit.INSTANCE;
   }
}
