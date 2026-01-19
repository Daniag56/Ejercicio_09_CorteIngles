public class TarjetaRegalo implements CT{
    int noTarjeta = (int) (Math.random() * 100000);
    double saldo = 0;
    public TarjetaRegalo(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }
     @Override
    public void gastar(double saldoGastado) {
        if (saldo < saldoGastado) {
            System.out.println("No tiene suficiente saldo para gastar "+ saldoGastado);
        }else{
            this.saldo -= saldoGastado;
        }
    }

    @Override
    public TarjetaRegalo fusionar(TarjetaRegalo t1) {
       double saldoFusionado = this.saldo + t1.saldo;

       TarjetaRegalo nueva = new TarjetaRegalo(saldoFusionado);

       return nueva;
    }
    
    @Override
    public String toString() {
        return "TarjetaRegalo no " + noTarjeta +"- Saldo "+saldo;
    }

   
}
