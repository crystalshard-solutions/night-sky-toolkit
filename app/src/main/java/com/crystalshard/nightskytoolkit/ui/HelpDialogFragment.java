package com.crystalshard.nightskytoolkit.ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.crystalshard.nightskytoolkit.R;

public class HelpDialogFragment extends DialogFragment {

    private static final String ARG_TITLE = "title";
    private static final String ARG_MESSAGE = "message";

    public static HelpDialogFragment newInstance(String[] message) {
        HelpDialogFragment fragment = new HelpDialogFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, message[0]);
        args.putString(ARG_MESSAGE, message[1]);
        fragment.setArguments(args);
        return fragment;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        String title = getArguments() != null ? getArguments().getString(ARG_TITLE) : "Help";
        String message = getArguments() != null ? getArguments().getString(ARG_MESSAGE) : "No help available.";

        return new AlertDialog.Builder(requireContext())
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .create();
    }
}