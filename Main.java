import java.util.*;

abstract class Conta {
  private String numero;
  private String titular;
  private double saldo;
  
  public Conta(String numero,String titular, double saldo){
     this.numero = numero;
     this.titular = titular;
     this.saldo = saldo;
  }
  
  public String getNumero() {
    return this.numero;
  }

  public String titular() {   
    return this.titular;
  }

  public double getSaldo() {
    return this.saldo;
  }
  
  abstract void aplicarRegra();

  public void depositar(double valor){
    valor=saldo;
  }
  
   @Override
    public String toString() {
        return "Conta " + numero + " | Titular: " + titular
                + " | Saldo: R$ " + String.format("%.2f", saldo);
    }
} 

class ContaCorrente extends Conta {
  private double taxaManutenção;

  public ContaCorrente(String numero, String titular, double saldo, double taxaManutenção) {
    super(numero, titular, saldo);
    this.taxaManutenção = taxaManutenção;
  }

  public double getTaxaManutenção(){
    return taxaManutenção;
  }

  @Override
  public void aplicarRegra() {
     double total = getSaldo() - getTaxaManutenção();
     depositar(total);
  }
}

class ContaPoupanca extends Conta {
  private double taxaRendimento;

  public ContaPoupanca(String numero, String titular, double saldo, double taxaRendimento) {
    super(numero, titular, saldo);
    this.taxaRendimento = taxaRendimento; 
  }

  public double getTaxarendimento(){
    return taxaRendimento;
  }


  @Override
  public void aplicarRegra() {
    double total = getSaldo() * getTaxarendimento();
    depositar(total);
  }
}

public class Main {
    public static void main(String[] args) {
      ContaCorrente c1 = new ContaCorrente("123","Zé",1000.00,25.00);
      ContaPoupanca c2 = new ContaPoupanca("321","Eva",2000.00 ,0.5);

      ArrayList<Conta> contas = new ArrayList<>();
      contas.add(c1);
      contas.add(c2);
      double total = 0.0;

      for(Conta c : contas){
        c.aplicarRegra();
        System.out.println(c.toString());

        if(c instanceof ContaCorrente){
            System.out.println("-> Esta é uma conta corrente.");
        }else if(c instanceof ContaPoupanca){
            System.out.println("-> Esta é uma conta poupança.");
        }

        System.out.println();
        total += c.getSaldo();
        }
        
        System.out.printf("Saldo total de todas as contas: R$ %.2f%n", total);
    }
}