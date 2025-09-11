package com.zero.rxnorm.signup;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static android.widget.Toast.LENGTH_SHORT;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.zero.rxnorm.databinding.ActivitySignupBinding;
import com.zero.rxnorm.home.HomeActivity;

import java.util.Objects;
import java.util.Optional;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SignupActivity extends AppCompatActivity {


    private ActivitySignupBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setListeners();
    }

    private void setListeners() {
        binding.toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
        binding.nameE.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                binding.name.setError(null);
            }
        });
        binding.emailE.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                binding.email.setError(null);
            }
        });
        binding.passE.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                binding.password.setError(null);
            }
        });

        binding.signup.setOnClickListener(v -> validateInput());
    }

    private void validateInput() {
        var name = Optional.ofNullable(binding.nameE.getText()).map(Objects::toString).orElse("");
        if (name.isBlank()) {
            binding.name.setError("Invalid Name");
            return;
        }
        var email = Optional.ofNullable(binding.emailE.getText()).map(Objects::toString).orElse("");
        if (email.isBlank()) {
            binding.email.setError("Invalid Email");
            return;
        }
        var password = Optional.ofNullable(binding.passE.getText()).map(Objects::toString).orElse("");
        if (password.isBlank()) {
            binding.password.setError("Invalid Password");
            return;
        }

        signupUsingFirebase(name, email, password);
    }

    private void signupUsingFirebase(String name, String email, String password) {
        binding.shadowScrim.setVisibility(VISIBLE);
        FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> binding.shadowScrim.setVisibility(GONE))
                .addOnSuccessListener(this, authResult -> {
                    Log.e("TAG", "signupUsingFirebase: " + Optional.ofNullable(FirebaseAuth.getInstance().getCurrentUser()).map(FirebaseUser::getEmail).orElse("NONE"));
                    FirebaseAuth.getInstance().getCurrentUser().updateProfile(new UserProfileChangeRequest.Builder().setDisplayName(name).build()).addOnCompleteListener(this, task -> {
                        finishAffinity();
                        startActivity(new Intent(this, HomeActivity.class));
                    });
                })
                .addOnFailureListener(this, e -> {
                    Toast.makeText(this, "Error: " + e.getLocalizedMessage(), LENGTH_SHORT).show();
                });
    }

}
