package com.la3ert.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    String inputData  = "";
    TextView rv;
    TextView rpv;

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

        rv = findViewById(R.id.result_view);
        rpv = findViewById(R.id.result_preview);

        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button btn5 = findViewById(R.id.btn5);
        Button btn6 = findViewById(R.id.btn6);
        Button btn7 = findViewById(R.id.btn7);
        Button btn8 = findViewById(R.id.btn8);
        Button btn9 = findViewById(R.id.btn9);
        Button btn0 = findViewById(R.id.btn0);
        Button btn_plus = findViewById(R.id.btn_plus);
        Button btn_minus = findViewById(R.id.btn_minus);
        Button btn_multiply = findViewById(R.id.btn_multiply);
        Button btn_divide = findViewById(R.id.btn_divide);
        Button btn_result = findViewById(R.id.btn_result);
        Button btn_clear = findViewById(R.id.btn_clear);
        Button btn_dot = findViewById(R.id.btn_dot);
        Button btnAC = findViewById(R.id.btnAC);
        Button btn_plus_minus = findViewById(R.id.btn_plus_minus);
        Button btn_percent = findViewById(R.id.btn_percent);


        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "1";
                inputText(inputData);
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "2";
                inputText(inputData);
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "3";
                inputText(inputData);
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "4";
                inputText(inputData);
            }
        });

        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "5";
                inputText(inputData);
            }
        });

        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "6";
                inputText(inputData);
            }
        });

        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "7";
                inputText(inputData);
            }
        });

        btn8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "8";
                inputText(inputData);
            }
        });

        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "9";
                inputText(inputData);
            }
        });

        btn0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData += "0";
                inputText(inputData);
            }
        });

        btn_plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (canAppendOperator()) {
                    inputData += "+";
                    inputText(inputData);
                    showResultFromInput();
                }
            }
        });

        btn_minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (canAppendMinus()) {
                    inputData += "-";
                    inputText(inputData);
                    showResultFromInput();
                }
            }
        });

        btn_multiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (canAppendOperator()) {
                    inputData += "*";
                    inputText(inputData);
                    showResultFromInput();
                }
            }
        });

        btn_divide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (canAppendOperator()) {
                    inputData += "/";
                    inputText(inputData);
                    showResultFromInput();
                }
            }
        });

        btn_dot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (canAppendDot()) {
                    inputData += ".";
                    inputText(inputData);
                }
            }
        });

        btn_result.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showResultFromInput();
                rv.setText(rpv.getText());
                inputData = rpv.getText().toString();
                rpv.setText("");
            }
        });

        btn_clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!inputData.isEmpty()) {
                    inputData = inputData.substring(0, inputData.length() - 1);
                    inputText(inputData);
                }
            }
        });

        btnAC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputData = "";
                inputText(inputData);
                rpv.setText("");
            }
        });

        btn_plus_minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!inputData.isEmpty()) {
                    if (inputData.charAt(0) == '-') {
                        inputData = inputData.substring(1);
                    } else {
                        inputData = "-" + inputData;
                    }
                    inputText(inputData);
                }
            }
        });

        btn_percent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (canAppendOperator()) {
                    inputData += "%";
                    inputText(inputData);
                    showResultFromInput();
                }
            }
        });


    }

    private void inputText(String str) {
        rv.setText(str);
    }

    private boolean lastCharIsDigit() {
        if (inputData == null || inputData.isEmpty()) return false;
        char c = inputData.charAt(inputData.length() - 1);
        return Character.isDigit(c);
    }

    private boolean currentNumberHasDot() {
        for (int i = inputData.length() - 1; i >= 0; i--) {
            char c = inputData.charAt(i);
            if (c == '.') return true;
            if (c == '+' || c == '-' || c == '*' || c == '/') break;
        }
        return false;
    }

    private boolean canAppendOperator() {
        return lastCharIsDigit();
    }

    private boolean canAppendMinus() {
        return inputData.isEmpty() || lastCharIsDigit();
    }

    private boolean canAppendDot() {
        return lastCharIsDigit() && !currentNumberHasDot();
    }
    private String computeExpression(String expr) {
        if (expr == null || expr.trim().isEmpty()) {
            rv.setText("");
            rpv.setText("");
            return "";
        }

        int end = expr.length();
        while (end > 0) {
            char last = expr.charAt(end - 1);
            if (Character.isDigit(last) || last == '.' || last == '%') break;
            end--;
        }
        expr = expr.substring(0, end).trim();

        if (expr.isEmpty()) {
            rv.setText("");
            rpv.setText("");
            return "";
        }

        List<String> tokens = tokenize(expr);
        if (tokens.isEmpty()) {
            rv.setText("");
            rpv.setText("");
            return "";
        }

        List<Double> numbers = new ArrayList<>();
        List<Boolean> isPercent = new ArrayList<>();
        List<String> ops = new ArrayList<>();

        for (int i = 0; i < tokens.size(); i++) {
            String t = tokens.get(i);
            if (t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/")) {
                ops.add(t);
            } else if (t.equals("%")) {
            } else {
                try {
                    double val = Double.parseDouble(t);
                    boolean perc = (i + 1 < tokens.size() && tokens.get(i + 1).equals("%"));
                    if (perc) i++;
                    numbers.add(val);
                    isPercent.add(perc);
                } catch (NumberFormatException e) {
                    rv.setText("Ошибка");
                    rpv.setText("");
                    return "Ошибка";
                }
            }
        }

        if (numbers.isEmpty()) {
            rv.setText("");
            rpv.setText("");
            return "";
        }

        while (ops.size() > Math.max(0, numbers.size() - 1)) {
            ops.remove(ops.size() - 1);
        }

        for (int i = 0; i < numbers.size(); i++) {
            if (isPercent.get(i)) {
                if (i == 0) {
                    numbers.set(i, numbers.get(i) / 100.0);
                } else {
                    String prevOp = ops.get(i - 1);
                    if (prevOp.equals("+") || prevOp.equals("-")) {
                        double base = numbers.get(i - 1);
                        double b = numbers.get(i);
                        numbers.set(i, base * b / 100.0);
                    } else {
                        numbers.set(i, numbers.get(i) / 100.0);
                    }
                }
            }
        }

        for (int i = 0; i < ops.size(); ) {
            String op = ops.get(i);
            if (op.equals("*") || op.equals("/")) {
                double a = numbers.get(i);
                double b = numbers.get(i + 1);
                double res = op.equals("*") ? a * b : a / b;
                numbers.set(i, res);
                numbers.remove(i + 1);
                ops.remove(i);
            } else {
                i++;
            }
        }

        double result = numbers.get(0);
        for (int i = 0; i < ops.size(); i++) {
            String op = ops.get(i);
            double b = numbers.get(i + 1);
            if (op.equals("+")) result += b;
            else result -= b;
        }

        String out;
        if (Math.abs(result - Math.rint(result)) < 1e-10) {
            out = String.valueOf((long) Math.rint(result));
        } else {
            out = String.valueOf(result);
        }

        rpv.setText(out);
        return out;
    }

    private List<String> tokenize(String expr) {
        List<String> tokens = new ArrayList<>();
        StringBuilder num = new StringBuilder();
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (Character.isWhitespace(c)) continue;
            if ((c >= '0' && c <= '9') || c == '.') {
                num.append(c);
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '%') {
                if (c == '%') {
                    if (num.length() > 0) {
                        tokens.add(num.toString());
                        num.setLength(0);
                        tokens.add("%");
                    } else {
                    }
                } else {
                    if (num.length() == 0) {
                        if (c == '-') {
                            num.append('-');
                        } else if (c == '+') {
                        } else {
                            tokens.add(String.valueOf(c));
                        }
                    } else {
                        tokens.add(num.toString());
                        num.setLength(0);
                        tokens.add(String.valueOf(c));
                    }
                }
            } else {
            }
        }
        if (num.length() > 0) tokens.add(num.toString());
        return tokens;
    }



    private void showResultFromInput() {
        computeExpression(inputData);
    }

}