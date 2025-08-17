public class Calculos implements faceCalculadora{

    @Override
    public double somar(double numero1, double numero2){
        return numero1+numero2;
    }

    @Override
    public double diminuir(double numero1, double numero2){
        return numero1-numero2;
    }

    @Override
    public double multiplicar(double numero1, double numero2){
        return numero1*numero2;
    }

    @Override
    public double quadrado(double numero1){
        return numero1*numero1;
    }

    @Override
    public double dividir(double numero1, double numero2){
        if(numero2==0){
            System.out.println("Impossível dividir por 0");
            return 0;
        } else{
            return numero1/numero2;
        }
    }

    @Override
    public double raizQuadrada(double numero1){
        return Math.sqrt(numero1);
    }

}
