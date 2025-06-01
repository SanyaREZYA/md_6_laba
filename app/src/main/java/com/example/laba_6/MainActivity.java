package com.example.laba_6;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.laba_6.API.Currency;
import com.example.laba_6.API.NetworkService;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    Spinner chooseCurrency;
    Spinner chooseConvertCurrency;
    TextView showRateCross;
    TextInputEditText inputAmount;
    TextInputEditText showResult;
    Button convertBtn;
    Button replaceBtn;
    RadioGroup radioGroup;
    RadioButton radioBtn1;
    RadioButton radioBtn2;
    RadioButton radioBtn3;
    List<Currency> currenciesArray;
    List<String> currencyNames;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        currenciesArray = new ArrayList<>();
        currencyNames = new ArrayList<>();
        receiveCurrencies();

        initializeUIElements();
        fillSpinner();

        convertBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                workWithCurrency();
            }
        });

        replaceBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String firstCurrencyName = chooseCurrency.getSelectedItem().toString();
                String secondCurrencyName = chooseConvertCurrency.getSelectedItem().toString();

                int firstPosition = ((ArrayAdapter<String>) chooseCurrency.getAdapter()).getPosition(secondCurrencyName);
                int secondPosition = ((ArrayAdapter<String>) chooseConvertCurrency.getAdapter()).getPosition(firstCurrencyName);

                chooseCurrency.setSelection(firstPosition);
                chooseConvertCurrency.setSelection(secondPosition);

                workWithCurrency();
            }
        });
    }

    private void initializeUIElements() {
        chooseCurrency = findViewById(R.id.spinner);
        chooseConvertCurrency = findViewById(R.id.spinner2);
        showRateCross = findViewById(R.id.textView6);
        inputAmount = findViewById(R.id.textInput1);
        showResult = findViewById(R.id.textInput2);
        showResult.setFocusable(false);
        showResult.setClickable(false);
        convertBtn = findViewById(R.id.button);
        replaceBtn = findViewById(R.id.replace_button);
        radioGroup = findViewById(R.id.radioGroup);
        radioBtn1 = findViewById(R.id.radioButton);
        radioBtn2 = findViewById(R.id.radioButton2);
        radioBtn3 = findViewById(R.id.radioButton3);
    }

    private void workWithCurrency() {
        int selectedId = radioGroup.getCheckedRadioButtonId();
        if (selectedId != -1) {
            RadioButton selectedRadioButton = findViewById(selectedId);
            String selectedText = selectedRadioButton.getText().toString();
            switch (selectedText) {
                case "Покупка":
                    buyCurrency();
                    break;
                case "Продаж":
                    sellCurrency();
                    break;
                case "НБУ":
                    crossCurrency();
                    break;
            }
        } else {
            Toast.makeText(MainActivity.this, "Виберіть дію з валютами", Toast.LENGTH_SHORT).show();
        }
    }

    private void receiveCurrencies() {
        NetworkService.getInstance()
                .getMonoAPI()
                .getCurrencies()
                .enqueue(new Callback<List<Currency>>() {
                    @Override
                    public void onResponse(Call<List<Currency>> call, Response<List<Currency>> response) {
                        List<Currency> currencies = response.body();
                        for (Currency currency : currencies){
                            if (currency.getCodeA() == 840) {
                                Currency dollar = new Currency();
                                dollar.setCodeA(currency.getCodeA());
                                dollar.setCodeB(currency.getCodeB());
                                dollar.setDate(currency.getDate());
                                dollar.setRateBuy(currency.getRateBuy());
                                dollar.setRateSell(currency.getRateSell());
                                dollar.setRateCross(currency.getRateCross());
                                currenciesArray.add(dollar);
                            }
                            if (currency.getCodeA() == 978) {
                                Currency euro = new Currency();
                                euro.setCodeA(currency.getCodeA());
                                euro.setCodeB(currency.getCodeB());
                                euro.setDate(currency.getDate());
                                euro.setRateBuy(currency.getRateBuy());
                                euro.setRateSell(currency.getRateSell());
                                euro.setRateCross(currency.getRateCross());
                                currenciesArray.add(euro);
                            }
                            if (currency.getCodeA() == 826) {
                                Currency pound = new Currency();
                                pound.setCodeA(currency.getCodeA());
                                pound.setCodeB(currency.getCodeB());
                                pound.setDate(currency.getDate());
                                pound.setRateBuy(currency.getRateBuy());
                                pound.setRateSell(currency.getRateSell());
                                pound.setRateCross(currency.getRateCross());
                                currenciesArray.add(pound);
                            }
                            if (currency.getCodeA() == 985) {
                                Currency zloty = new Currency();
                                zloty.setCodeA(currency.getCodeA());
                                zloty.setCodeB(currency.getCodeB());
                                zloty.setDate(currency.getDate());
                                zloty.setRateBuy(currency.getRateBuy());
                                zloty.setRateSell(currency.getRateSell());
                                zloty.setRateCross(currency.getRateCross());
                                currenciesArray.add(zloty);
                            }
                        }
                    }

                    @Override
                    public void onFailure(Call<List<Currency>> call, Throwable t) {

                    }
                });
    }

    private void fillSpinner() {
        currencyNames.add("USD - Долар США");
        currencyNames.add("EUR - Євро");
        currencyNames.add("GBP - Фунт Стерлінга");
        currencyNames.add("PLN - Польський злотий");
        currencyNames.add("UAH - Українська гривня");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_spinner_item, currencyNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        chooseCurrency.setAdapter(adapter);
        chooseConvertCurrency.setAdapter(adapter);
    }

    private Currency checkSpinnerValue(String currencyName) {
        for (Currency currency : currenciesArray) {
            if (currencyName.contains("USD") && currency.getCodeA() == 840) return currency;
            if (currencyName.contains("EUR") && currency.getCodeA() == 978) return currency;
            if (currencyName.contains("GBP") && currency.getCodeA() == 826) return currency;
            if (currencyName.contains("PLN") && currency.getCodeA() == 985) return currency;
        }
        return null;
    }

    private void buyCurrency() {
        String firstCurrencyName = chooseCurrency.getSelectedItem().toString();
        String secondCurrencyName = chooseConvertCurrency.getSelectedItem().toString();
        Currency firstCurrency = checkSpinnerValue(firstCurrencyName);
        Currency secondCurrency = checkSpinnerValue(secondCurrencyName);

        if (firstCurrency == null && secondCurrency == null || firstCurrencyName.equals(secondCurrencyName)) {
            showResult.setText(inputAmount.getText());
            showRateCross.setText("1.0");
            return;
        }

        if (inputAmount.getText().toString().isEmpty()) {
            Toast.makeText(MainActivity.this, "Введіть суму", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(inputAmount.getText().toString());

        if (firstCurrency == null) {
            double rate = secondCurrency.getRateBuy() > 0 ? secondCurrency.getRateBuy() : secondCurrency.getRateCross();
            double result = amount / rate;
            showResult.setText(String.format("%.2f", result));
            showRateCross.setText(String.format("%.2f", rate));
        } else if (secondCurrency == null) {
            double rate = firstCurrency.getRateBuy() > 0 ? firstCurrency.getRateBuy() : firstCurrency.getRateCross();
            double result = amount * rate;
            showResult.setText(String.format("%.2f", result));
            showRateCross.setText(String.format("%.2f", rate));
        } else {
            double sellRate = firstCurrency.getRateSell() > 0 ? firstCurrency.getRateSell() : firstCurrency.getRateCross();
            double buyRate = secondCurrency.getRateBuy() > 0 ? secondCurrency.getRateBuy() : secondCurrency.getRateCross();
            double convert = amount * sellRate;
            double result = convert / buyRate;
            showResult.setText(String.format("%.2f", result));
            showRateCross.setText(String.format("%.2f", result / amount));
        }
    }

    private void sellCurrency() {
        String firstCurrencyName = chooseCurrency.getSelectedItem().toString();
        String secondCurrencyName = chooseConvertCurrency.getSelectedItem().toString();
        Currency firstCurrency = checkSpinnerValue(firstCurrencyName);
        Currency secondCurrency = checkSpinnerValue(secondCurrencyName);

        if (firstCurrency == null && secondCurrency == null || firstCurrencyName.equals(secondCurrencyName)) {
            showResult.setText(inputAmount.getText());
            showRateCross.setText("1.0");
            return;
        }

        if (inputAmount.getText().toString().isEmpty()) {
            Toast.makeText(MainActivity.this, "Введіть суму", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(inputAmount.getText().toString());

        if (firstCurrency == null) {
            double rate = secondCurrency.getRateSell() > 0 ? secondCurrency.getRateSell() : secondCurrency.getRateCross();
            double result = amount / rate;
            showResult.setText(String.format("%.2f", result));
            showRateCross.setText(String.format("%.2f", rate));
        } else if (secondCurrency == null) {
            double rate = firstCurrency.getRateSell() > 0 ? firstCurrency.getRateSell() : firstCurrency.getRateCross();
            double result = amount * rate;
            showResult.setText(String.format("%.2f", result));
            showRateCross.setText(String.format("%.2f", rate));
        } else {
            double buyRate = firstCurrency.getRateBuy() > 0 ? firstCurrency.getRateBuy() : firstCurrency.getRateCross();
            double sellRate = secondCurrency.getRateSell() > 0 ? secondCurrency.getRateSell() : secondCurrency.getRateCross();
            double convert = amount * buyRate;
            double result = convert / sellRate;
            showResult.setText(String.format("%.2f", result));
            showRateCross.setText(String.format("%.2f", result / amount));
        }
    }

    private void crossCurrency() {
        String firstCurrencyName = chooseCurrency.getSelectedItem().toString();
        String secondCurrencyName = chooseConvertCurrency.getSelectedItem().toString();
        Currency firstCurrency = checkSpinnerValue(firstCurrencyName);
        Currency secondCurrency = checkSpinnerValue(secondCurrencyName);

        if (firstCurrency == null && secondCurrency == null || firstCurrencyName.equals(secondCurrencyName)) {
            showResult.setText(inputAmount.getText());
            showRateCross.setText("1.0");
            return;
        }

        if (inputAmount.getText().toString().isEmpty()) {
            Toast.makeText(MainActivity.this, "Введіть суму", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(inputAmount.getText().toString());

        if (firstCurrency == null) {
            double rate = secondCurrency.getRateCross();
            double result = amount / rate;
            showResult.setText(String.format("%.2f", result));
            showRateCross.setText(String.format("%.2f", rate));
        } else if (secondCurrency == null) {
            double rate = firstCurrency.getRateCross();
            double result = amount * rate;
            showResult.setText(String.format("%.2f", result));
            showRateCross.setText(String.format("%.2f", rate));
        } else {
            double buyRate = firstCurrency.getRateCross();
            double sellRate = secondCurrency.getRateCross();

            if (Math.abs(buyRate) < 1e-9 && Math.abs(sellRate) < 1e-9) {
                showResult.setText("0");
                showRateCross.setText("0");
                Toast.makeText(MainActivity.this, "Відсутня крос ціна обох валют", Toast.LENGTH_SHORT).show();
                return;
            }

            if (Math.abs(buyRate) < 1e-9) {
                showResult.setText("0");
                showRateCross.setText("0");
                Toast.makeText(MainActivity.this, "Відсутня крос ціна на першу валюту", Toast.LENGTH_SHORT).show();
                return;
            }
            if (Math.abs(sellRate) < 1e-9) {
                showResult.setText("0");
                showRateCross.setText("0");
                Toast.makeText(MainActivity.this, "Відсутня крос ціна на другу валюту", Toast.LENGTH_SHORT).show();
                return;
            }
            double convert = amount * buyRate;
            double result = convert / sellRate;
            showResult.setText(String.format("%.2f", result));
            showRateCross.setText(String.format("%.2f", result / amount));
        }
    }

}