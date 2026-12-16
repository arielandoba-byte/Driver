package com.driverpro.app;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.*;
import android.text.InputType;
import java.util.Locale;
public class MainActivity extends Activity {
 LinearLayout root; EditText[][] fields=new EditText[2][3]; EditText minMile,minHour; TextView result;
 TextView text(String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(Color.WHITE);t.setPadding(0,12,0,8);root.addView(t);return t;}
 EditText field(String hint,String value){EditText e=new EditText(this);e.setHint(hint);e.setText(value);e.setSingleLine(true);e.setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_FLAG_DECIMAL);root.addView(e);return e;}
 @Override public void onCreate(Bundle b){super.onCreate(b);ScrollView scroll=new ScrollView(this);root=new LinearLayout(this);root.setOrientation(1);root.setPadding(32,64,32,48);root.setBackgroundColor(Color.rgb(18,23,32));scroll.addView(root);setContentView(scroll);text("DRIVER PRO",30);text("Comparador manual • USD / millas",16);String[] names={"Uber","Lyft"};for(int i=0;i<2;i++){text(names[i],24);fields[i][0]=field("Pago total ($)","");fields[i][1]=field("Millas totales, incluida recogida","");fields[i][2]=field("Minutos totales, incluida recogida","");}text("Rentabilidad mínima",20);minMile=field("Dólares por milla",getPreferences(0).getString("mile","1.50"));minHour=field("Dólares por hora",getPreferences(0).getString("hour","25"));Button btn=new Button(this);btn.setText("Comparar ofertas");root.addView(btn);result=text("Introduce ambas ofertas con el vehículo detenido.",18);btn.setOnClickListener(v->compare());}
 double num(EditText e){double n=Double.parseDouble(e.getText().toString().trim());if(!Double.isFinite(n)||n<0)throw new IllegalArgumentException();return n;}
 void compare(){try{double mm=num(minMile),mh=num(minHour);getPreferences(0).edit().putString("mile",minMile.getText().toString()).putString("hour",minHour.getText().toString()).apply();String[] names={"Uber","Lyft"};StringBuilder s=new StringBuilder();int best=-1;double bestHour=-1,bestMile=-1;for(int i=0;i<2;i++){double p=num(fields[i][0]),d=num(fields[i][1]),t=num(fields[i][2]);if(d<=0||t<=0)throw new IllegalArgumentException();double m=p/d,h=p*60/t;boolean ok=m>=mm&&h>=mh;s.append(String.format(Locale.US,"%s: $%.2f/milla • $%.2f/hora\n%s\n\n",names[i],m,h,ok?"Cumple mínimos":"No cumple mínimos"));if(ok&&(h>bestHour||(h==bestHour&&m>bestMile))){best=i;bestHour=h;bestMile=m;}}s.append(best<0?"Ninguna oferta cumple tus mínimos.":"Recomendación: "+names[best]);s.append("\nIngresos brutos, sin gastos. Acepta manualmente en la app original.");result.setText(s);}catch(Exception e){result.setText("Completa todos los campos con números válidos. Millas y minutos deben ser mayores que cero.");}}
}
