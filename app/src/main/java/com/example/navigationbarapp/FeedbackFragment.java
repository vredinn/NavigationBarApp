package com.example.navigationbarapp;

import android.content.DialogInterface;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FeedbackFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FeedbackFragment extends Fragment {

    public FeedbackFragment() {
        // Required empty public constructor
    }

    Button btn;

    EditText txtName, txtEmail;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_feedback, container, false);
        btn = view.findViewById(R.id.button_submit);
        txtName = view.findViewById(R.id.editTextName);
        txtEmail = view.findViewById(R.id.editTextEmail);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = txtName.getText().toString();
                String email = txtEmail.getText().toString();
                if(email.isEmpty() || name.isEmpty()) {
                    Toast toast = Toast.makeText(requireContext(), "Пожалуйста заполните данные",Toast.LENGTH_SHORT);
                    toast.show();
                } else {
                    AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());

                    builder
                            .setTitle("Успешно")
                            .setMessage(name + ", Ваша заявка успешно отправлена и находится в обработке, ожидайте ответа на указанный адрес электронной почты")
                            .setNegativeButton("Ок", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.cancel();
                                }
                            });

                    AlertDialog alert = builder.create();
                    alert.show();
                    txtEmail.setText("");
                    txtName.setText("");
                }
            }
        });
        return view;
    }
}