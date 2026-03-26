public class VetorDinamico {
    private int quantidade;
    private int capacidade;
    private int [] elementos;
    private static final int CAP_MINIMA = 4;

    //construtor
    public VetorDinamico(){
        quantidade = 0;
        capacidade = CAP_MINIMA;
        elementos = new int[capacidade];
    }

    //metodo de adicionar elementos no vetor
    public void adicionar(int e){
        if (estaCheio()){
            redimensionar(2);
        }
        elementos[quantidade] = e;
        quantidade++;
    }

    //metodo de remover elementos
    public void remover(){
        if (!estaVazio()){
            quantidade--;
            if (capacidade > CAP_MINIMA && quantidade == capacidade / 4) {
                redimensionar(0.5);
            }
        }
    }

    //metodo de redimensionar
    private void redimensionar(double fator){
        var novo = new int [(int)(capacidade * fator)];
        for (int i = 0; i < quantidade; i ++){
            novo[i] = elementos[i];
        }
        capacidade = novo.length;
        elementos = novo;
    }
    //metodo de reduzir a capacidade
    /*private void reduzirCapacidade(){
        capacidade = capacidade / 2;
        var novo = new int[capacidade];
        for (int i = 0; i < quantidade; i++){
            novo[i] = elementos[i];
        }
        elementos = novo;
    }

    //metodo de aumentar capacidade do vetor
    private void aumentarCapacidade(){
        capacidade = capacidade * 2;
        var novo = new int[capacidade];
        for (int i = 0; i < quantidade; i ++){
            novo[i] = elementos[i];
        }
        elementos = novo;
    }*/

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
