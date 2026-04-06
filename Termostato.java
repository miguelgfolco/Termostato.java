public class Termostato {

    private double temperatura;

    // Construtor
    public Termostato(double temperaturaInicial) {
        setTemperatura(temperaturaInicial);
    }

    // Getter
    public double getTemperatura() {
        return temperatura;
    }

    // Setter com proteção (ENCAPSULAMENTO)
    public void setTemperatura(double temperatura) {
        if (temperatura < -50 || temperatura > 150) {
            throw new IllegalArgumentException("Temperatura inválida!");
        }
        this.temperatura = temperatura;
    }

    // Método de leitura
    public void exibirTemperatura() {
        System.out.println("Temperatura atual: " + temperatura);
    }

    // Teste
    public static void main(String[] args) {

        Termostato t = new Termostato(25);
        t.exibirTemperatura();

        // Teste de erro
        try {
            t.setTemperatura(200); // inválido
        } catch (Exception e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
    }
}

/*
Encapsulamento:

A variável temperatura foi protegida (private),
impedindo acesso direto.

A alteração só pode ser feita pelo método setTemperatura(),
que valida os limites seguros.

Isso impede erros e evita que o sistema quebre.
*/