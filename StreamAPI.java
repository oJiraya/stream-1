import java.util.*;
import java.util.stream.*;

public class StreamAPI {
    public static void main(String... args) {
        List<Empresa> empresas = Arrays.asList(
                new Empresa("TechNow", Arrays.asList(
                        new Funcionario("Mariana", 1980, 2800, "CLT", 22),
                        new Funcionario("Carlos", 1972, 5000, "PJ", 35),
                        new Funcionario("João", 1979, 2900, "CLT", 23)
                )),
                new Empresa("CodeLab", Arrays.asList(
                        new Funcionario("Ana", 1985, 2500, "CLT", 21),
                        new Funcionario("Rafaela", 1990, 3200, "CLT", 26),
                        new Funcionario("Lucas", 1981, 2700, "CLT", 24)
                )),
                new Empresa("Inova", Arrays.asList(
                        new Funcionario("Marcos", 1977, 3100, "CLT", 24),
                        new Funcionario("Bruno", 1976, 2800, "PJ", 28),
                        new Funcionario("Paula", 1983, 2600, "CLT", 22)
                ))
        );

        List<Funcionario> filtrados = empresas.stream()
                .flatMap(e -> e.getFuncionarios().stream())
                .filter(f -> f.getAnoNascimento() >= 1975 && f.getAnoNascimento() <= 1985 && f.getSalario() <= 3000)
                .collect(Collectors.toList());

        System.out.println("Funcionários filtrados:");
        filtrados.forEach(f -> System.out.println(f.getNome() + " - " + f.getAnoNascimento() + " - R$" + f.getSalario()));

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        int somaPares = somaNumerosPares(numeros);
        System.out.println("\nSoma dos números pares: " + somaPares);

        List<Double> maioresSalarios = maioresSalariosCLT(empresas);
        System.out.println("\n30 maiores salários CLT (<25 anos):");
        maioresSalarios.forEach(System.out::println);
    }

    private static int somaNumerosPares(List<Integer> numeros) {
        return numeros.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    private static List<Double> maioresSalariosCLT(List<Empresa> empresas) {
        return empresas.stream()
                .flatMap(e -> e.getFuncionarios().stream())
                .filter(f -> f.getTipo().equals("CLT") && f.getIdade() < 25)
                .map(Funcionario::getSalario)
                .sorted(Comparator.reverseOrder())
                .limit(30)
                .collect(Collectors.toList());
    }
}

class Empresa {
    private String nome;
    private List<Funcionario> funcionarios;
    public Empresa(String nome, List<Funcionario> funcionarios) {
        this.nome = nome;
        this.funcionarios = funcionarios;
    }
    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }
}

class Funcionario {
    private String nome;
    private int anoNascimento;
    private double salario;
    private String tipo;
    private int idade;
    public Funcionario(String nome, int anoNascimento, double salario, String tipo, int idade) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.salario = salario;
        this.tipo = tipo;
        this.idade = idade;
    }
    public String getNome() { return nome; }
    public int getAnoNascimento() { return anoNascimento; }
    public double getSalario() { return salario; }
    public String getTipo() { return tipo; }
    public int getIdade() { return idade; }
}
