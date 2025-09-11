package com.zero.rxnorm;

import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.zero.rxnorm.databinding.ActivityIntroBinding;
import com.zero.rxnorm.home.HomeActivity;
import com.zero.rxnorm.login.LoginActivity;
import com.zero.rxnorm.signup.SignupActivity;

import java.util.Optional;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class IntroActivity extends AppCompatActivity {

    private ActivityIntroBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityIntroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Optional.ofNullable(FirebaseAuth.getInstance().getCurrentUser())
                .ifPresentOrElse(
                        firebaseUser -> {
                            finishAffinity();
                            startActivity(new Intent(this, HomeActivity.class));
                        },
                        () -> {
                            binding.signup.setVisibility(VISIBLE);
                            binding.login.setVisibility(VISIBLE);
                        }
                );

        binding.login.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
        });
        binding.signup.setOnClickListener(v -> {
            startActivity(new Intent(this, SignupActivity.class));
        });
    }
}