public class cuentaBancaria {
    private double Saldo;
    private int NumCuenta;
    
    public void depositar (double monto){
        if(monto > 0){
            Saldo += monto;
            System.out.println("Monto valido");
        }
        else {
            System.out.println("Monto invalido");
        }
    }
    
    public double getSaldo(){
        return Saldo;
    }


    
}
