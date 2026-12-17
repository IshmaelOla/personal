import java.text.NumberFormat;

void main(){
    int pri = Integer.parseInt(IO.readln("Principal:\n "));
    double interest = Double.parseDouble(IO.readln("Interest rate:\n "));
    int time = Integer.parseInt(IO.readln("Period (years):\n "));

    NumberFormat gage = NumberFormat.getCurrencyInstance();
    String mortgage = gage.format(Mortgage(pri, interest, time));

    IO.println(mortgage);

}

public double Mortgage (int p, double i, int t) {

    double r = (i / 100) / 12;
    int n = t * 12;
    
    double equ = Math.pow(1 + r, n);
    double num = r * equ;
    double den = equ - 1;

    double mort = p * num / den; 
    return mort;
}