public class Main {
    public static  void main(String[] args){
        Double salarioBruto = 5000.00;
        Double perinss = 11.5;
        Double perir = 27.5;

        Double vlrinss = salarioBruto * perinss / 100.0;
        Double salarioBaseIr = salarioBruto - vlrinss;
        Double vlrir = salarioBaseIr * perir / 100.0;
        Double salarioLiquido = salarioBruto - vlrinss - vlrir;
        System.out.println("O salário Bruto é" + salarioBruto);
        System.out.println("% INSS("+ perinss + "): R$" +vlrinss);
        System.out.println("% IR("+ perir + "%):R$" + vlrir);

        System.out.println("Salario Liquido: R$ " + salarioLiquido);
    }
}
//Criar uma calculadora de salaraio
//Onde tera o salario bruto, o percentual de inss, o percentual de IR
//e no final exibira detalhadamente qual o salario liquido
//Saida:
//Salario bruto
// % INSS (11,5%): R$ 5.000
// % IR (27,5%): R$ 250.00
// Salario liquido: R$ 4.100,00
// Base INSS  = S.B
// Base IR = S.B - VLR_INSS