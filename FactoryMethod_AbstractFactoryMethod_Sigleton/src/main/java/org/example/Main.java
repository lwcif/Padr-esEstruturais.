package org.example;

// ========== FACTORY METHOD ==========
interface Transporte { void entregar(); }
class Caminhao implements Transporte { public void entregar(){ System.out.println("Entrega por caminhão 🚚"); } }
class Navio implements Transporte { public void entregar(){ System.out.println("Entrega por navio 🚢"); } }
class TransporteFactory {
    public static Transporte criar(String tipo) {
        if ("caminhao".equalsIgnoreCase(tipo)) return new Caminhao();
        else return new Navio();
    }
}

// ========== ABSTRACT FACTORY ==========
interface Botao { void desenhar(); }
class BotaoWindows implements Botao { public void desenhar(){ System.out.println("Botão estilo Windows 🪟"); } }
class BotaoMac implements Botao { public void desenhar(){ System.out.println("Botão estilo Mac 🍎"); } }
interface UIFabrica { Botao criarBotao(); }
class UIFabricaWindows implements UIFabrica { public Botao criarBotao(){ return new BotaoWindows(); } }
class UIFabricaMac implements UIFabrica { public Botao criarBotao(){ return new BotaoMac(); } }

// ========== SINGLETON ==========
class Configuracao {
    private static Configuracao instancia;
    private Configuracao() {} // construtor privado
    public static Configuracao getInstancia() {
        if (instancia == null) instancia = new Configuracao();
        return instancia;
    }
    public void mostrar() { System.out.println("Usando configuração única 🔧"); }
}

// ========== MAIN ==========
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Factory Method ===");
        Transporte t1 = TransporteFactory.criar("caminhao");
        t1.entregar();
        Transporte t2 = TransporteFactory.criar("navio");
        t2.entregar();

        System.out.println("\n=== Abstract Factory ===");
        UIFabrica fabrica = new UIFabricaMac(); // trocar para UIFabricaWindows se quiser
        Botao b = fabrica.criarBotao();
        b.desenhar();

        System.out.println("\n=== Singleton ===");
        Configuracao c1 = Configuracao.getInstancia();
        Configuracao c2 = Configuracao.getInstancia();
        c1.mostrar();
        System.out.println("Mesma instância? " + (c1 == c2));
    }
}
