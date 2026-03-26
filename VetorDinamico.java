public class VetorDinamico {
    private int quantidade;
    private int capacidade;
    private int [] elementos;

    //construtor
    public VetorDinamico(){
        quantidade = 0;
        capacidade = 4;
        elementos = new int[capacidade];
    }

    //metodo de adicionar elementos no vetor
    public void adicionar(int e){
        if (estaCheio()){
            aumentarCapacidade();
        }
        elementos[quantidade] = e;
        quantidade++;
    }

    //metodo de aumentar capacidade do vetor
    public void aumentarCapacidade(){
        capacidade = capacidade * 2;
        var novo = new int[capacidade];
        for (int i = 0; i < quantidade; i ++){
            novo[i] = elementos[i];
        }
        elementos = novo;
    }

    //metodo de vetor vazio
    public boolean estaVazio(){
        return quantidade == 0;
    }

    //metodo de vetor cheio
    public boolean estaCheio(){
        return quantidade == capacidade;
    }
    
    //toString
    @Override
    public String toString(){
        var sb = new StringBuilder("");
        sb.append("Qtde: ").append(quantidade); //sb.append concatenar no toString, substitui o +
        sb.append("\n").append("Cap: ").append(capacidade);
        if(!estaVazio()){
            sb.append("\n");
            for (int i = 0; i < quantidade; i ++){
                sb.append(elementos[i]).append(" ");
            }
        }
        return sb.toString();
    }
}
