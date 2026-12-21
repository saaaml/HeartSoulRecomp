package com.heartsoul.recomp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;


/**
 * Starts the game again in a new process, the native stand-in for the GBA's
 * soft reset (after the credits, or A+B+START+SELECT). A reset starts the
 * game from the copyright screen with its memory cleared. Natively the
 * game's state is spread over globals that cannot all be put back, so the
 * game's process ends and a new one starts.
 *
 * This activity runs in its own process (":restart" in the manifest), so it
 * outlives the game's. It makes sure the old process is gone, starts the
 * game, and ends its own process.
 */
public class RestartActivity extends Activity {
    private static final String EXTRA_GAME_PID = "game_pid";

    /** Called from the game's process, just before it exits. */
    static void start(Context context) {
        Intent intent = new Intent(context, RestartActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.putExtra(EXTRA_GAME_PID, Process.myPid());
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int gamePid = getIntent().getIntExtra(EXTRA_GAME_PID, -1);
        if (gamePid > 0) {
            // It exits by itself; this is for when it has not yet.
            Process.killProcess(gamePid);
        }
        Intent game = new Intent(this, HeartSoulActivity.class);
        game.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(game);
        finish();
        Runtime.getRuntime().exit(0);
    }
}
