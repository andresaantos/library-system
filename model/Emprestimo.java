package model;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Leitor leitor;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevisaoEmprestimo;
    private LocalDate dataDevolucaoReal;
    private boolean ativo;

    public Emprestimo(Leitor leitor, Livro livro){
        this.leitor = leitor;
        this.livro = livro;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevisaoEmprestimo = LocalDate.now().minusDays(1);
        this.ativo = true;
    }

    public Leitor getLeitor() {
        return this.leitor;
    }

    public double calcularMulta(){
        if(dataDevolucaoReal == null){
            return 0;
        }

        long diasAtraso = ChronoUnit.DAYS.between(dataPrevisaoEmprestimo, dataDevolucaoReal);

        if (diasAtraso > 0) {
            return diasAtraso * 2.0; //R$ 2,00 por dia de atraso
        }
        return 0.0;

    }

    public void finalizarEmprestimo() {
        this.dataDevolucaoReal = LocalDate.now();
        this.ativo = false;
    }

    public Livro getLivro() { return livro; }
    public boolean isAtivo() { return ativo; }
    public LocalDate getDataPrevistaDevolucao() { return dataDevolucaoReal; }
}
