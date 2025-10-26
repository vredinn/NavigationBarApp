package com.example.navigationbarapp;

import android.app.NotificationManager;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;


public class NotificationFragment extends Fragment {

    public NotificationFragment() {
        // Required empty public constructor
    }

    Button btn;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notification, container, false);
        btn = view.findViewById(R.id.button_notification);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MyPushNotification myPushNotification = new MyPushNotification(
                        requireContext(),
                        requireContext().getSystemService(NotificationManager.class)
                );
                myPushNotification.sendNotify("Данные студента", "Дмитриев Виктор\nТ-333902у-НТ");
            }
        });

        return view;
    }

}