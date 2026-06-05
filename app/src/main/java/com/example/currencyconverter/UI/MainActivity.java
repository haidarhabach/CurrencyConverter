    package com.example.currencyconverter.UI;

    import android.content.Intent;
    import android.content.SharedPreferences;
    import android.graphics.Color;
    import android.os.Bundle;
    import android.view.Menu;
    import android.view.MenuItem;


    import androidx.annotation.NonNull;
    import androidx.appcompat.app.AppCompatActivity;
    import androidx.appcompat.app.AppCompatDelegate;
    import androidx.appcompat.widget.Toolbar;
    import androidx.lifecycle.Observer;
    import androidx.navigation.NavController;
    import androidx.navigation.Navigation;
    import androidx.navigation.fragment.NavHostFragment;
    import androidx.navigation.ui.AppBarConfiguration;
    import androidx.navigation.ui.NavigationUI;
    import androidx.recyclerview.widget.RecyclerView;
    import androidx.room.Room;

    import com.example.currencyconverter.R;
    import com.example.currencyconverter.databinding.ActivityMainBinding;
    import com.example.currencyconverter.db.AppDataBase;
    import com.example.currencyconverter.db.Info;
    import com.example.currencyconverter.db.Masseg;

    import java.util.ArrayList;
    import java.util.List;

    public class MainActivity extends AppCompatActivity {
    public static AppDataBase db;
    ActivityMainBinding binding;
        Toolbar toolbar;
        AppBarConfiguration ap ;
        NavController nav ;
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            binding=ActivityMainBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());
            SharedPreferences prefs =
                    getSharedPreferences("settings", MODE_PRIVATE);

            boolean darkMode = prefs.getBoolean("dark_mode", false);
//            hayde lfunction lms2le 3an eno t8er lmode tb3 app ben nioght w light ..
            AppCompatDelegate.setDefaultNightMode(
                    darkMode ?
                            AppCompatDelegate.MODE_NIGHT_YES :
                            AppCompatDelegate.MODE_NIGHT_NO
            );
             toolbar = findViewById(R.id.toolbar);
            setSupportActionBar(toolbar);

            if (darkMode) {
                toolbar.setBackgroundColor(Color.BLACK);
                toolbar.setTitleTextColor(Color.WHITE);


            } else {
                toolbar.setBackgroundColor(Color.WHITE);
                toolbar.setTitleTextColor(Color.BLACK);

            }

            //intialise data base
             db = Room.databaseBuilder(
                    getApplicationContext(),
                    AppDataBase.class,
                    "chat_db"
            ).fallbackToDestructiveMigration().build();

            NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                    .findFragmentById(R.id.nav_host_fragment);
            if(navHostFragment != null){
                nav = navHostFragment.getNavController();
            }
        ap = new AppBarConfiguration.Builder(R.id.ChatFrag,R.id.CurrencyFrag,R.id.SettingFrag).build();
            NavigationUI.setupWithNavController(binding.bottomNavigation,nav);
            NavigationUI.setupActionBarWithNavController(this,nav,ap);
        }


        @Override
        public boolean onCreateOptionsMenu(Menu menu) {
            getMenuInflater().inflate(R.menu.top_bar_menu, menu);
            return true;
        }

        @Override
        public boolean onOptionsItemSelected(@NonNull MenuItem item) {
            if (item.getItemId() == R.id.action_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return super.onOptionsItemSelected(item);
        }
    }
