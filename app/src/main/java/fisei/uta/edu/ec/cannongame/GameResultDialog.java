package fisei.uta.edu.ec.cannongame;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class GameResultDialog extends DialogFragment {
    private static final String ARG_MESSAGE_ID = "message_id";
    private static final String ARG_SHOTS = "shots";
    private static final String ARG_TOTAL_TIME = "total_time";

    public static GameResultDialog newInstance(int messageId, int shotsFired, double totalElapsedTime) {
        GameResultDialog d = new GameResultDialog();
        Bundle args = new Bundle();
        args.putInt(ARG_MESSAGE_ID, messageId);
        args.putInt(ARG_SHOTS, shotsFired);
        args.putDouble(ARG_TOTAL_TIME, totalElapsedTime);
        d.setArguments(args);
        return d;
    }

    public GameResultDialog() { }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Activity a = getActivity();
        int messageId = getArguments() != null ? getArguments().getInt(ARG_MESSAGE_ID) : 0;
        int shots = getArguments() != null ? getArguments().getInt(ARG_SHOTS) : 0;
        double total = getArguments() != null ? getArguments().getDouble(ARG_TOTAL_TIME) : 0.0;

        AlertDialog.Builder builder = new AlertDialog.Builder(a);
        builder.setTitle(getResources().getString(messageId));
        builder.setMessage(getResources().getString(R.string.results_format, shots, total));
        builder.setPositiveButton(R.string.reset_game, (dialog, which) -> {
            if (a != null) {
                CannonView v = a.findViewById(R.id.cannonView);
                if (v != null) {
                    v.onGameResultDialogDismissed();
                    v.newGame();
                }
            }
        });
        setCancelable(false);
        return builder.create();
    }

    @Override
    public void onDismiss(@NonNull android.content.DialogInterface dialog) {
        super.onDismiss(dialog);
        Activity a = getActivity();
        if (a != null) {
            CannonView v = a.findViewById(R.id.cannonView);
            if (v != null) {
                v.onGameResultDialogDismissed();
            }
        }
    }
}
