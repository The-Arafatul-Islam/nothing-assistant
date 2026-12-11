package com.example.nothing;

import android.content.Context;
import android.os.Bundle;
import android.service.voice.VoiceInteractionSession;

public class MySession extends VoiceInteractionSession {
    public MySession(Context context) {
        super(context);
    }

    @Override
    public void onShow(Bundle args, int showFlags) {
        super.onShow(args, showFlags);
        finish();
    }
}
