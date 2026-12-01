import java.util.Scanner;

public class FileExplorer {

    private Scanner entrada;
    private GerenciadorArquivos gerenciador;

    public FileExplorer(Scanner entrada, GerenciadorArquivos gerenciador) {
        this.entrada = entrada;
        this.gerenciador = gerenciador;
    }

    public void iniciar() {

        System.out.println("--------------------------------");
        System.out.println("         FILE EXPLORER");
        System.out.println("--------------------------------");

        System.out.println("Digite 'help' para ver os comandos.");

        boolean executando = true;

        while (executando) {
            String comando = entrada.nextLine().trim();

            String[] partes = comando.split("\\s+", 2);
            String acao = partes[0];

            switch (acao) {

                case "pwd":
                    gerenciador.mostrarCaminho();
                    break;

                case "ls":
                    gerenciador.listarArquivo();
                    break;

                case "mkdir":
                    if (partes.length < 2 || partes[1].trim().isEmpty()) {
                        System.out.println("Informe o nome da pasta.");
                    } else {
                        gerenciador.criarPasta(partes[1].trim());
                    }
                    break;

                case "cd":
                    if((partes.length < 2 || partes[1].trim().isEmpty())){
                        System.out.println("Informe o nome da pasta");
                    }else {
                        gerenciador.entrarPasta(partes[1].trim());
                    }
                    break;
                case "touch":
                    if (partes.length < 2 || partes[1].trim().isEmpty()) {
                        System.out.println("Informe o nome do arquivo.");
                    }else{
                        String nomeArquivo = partes[1].trim();

                        System.out.println("Digite o conteúdo:");
                        String conteudo = entrada.nextLine();

                        gerenciador.escreverArquivo(nomeArquivo, conteudo);
                    }
                    break;
                case"cat":
                    if((partes.length < 2 || partes[1].trim().isEmpty())){
                     System.out.println("Informe o nome do arquivo.");
                    }else{
                         gerenciador.lerArquivo(partes[1].trim());
                    }
                    break;
                case"rm":
                    if((partes.length < 2 || partes[1].trim().isEmpty())){
                     System.out.println("Informe o nome do arquivo.");
                    }else{
                         gerenciador.removerArquivo(partes[1].trim());
                    }
                    break;
                    
                case "help":
                    System.out.println("Comandos disponíveis:");
                    System.out.println("-----------------------");
                    System.out.println("pwd");
                    System.out.println("Mostrar o caminho do diretório atual");
                     System.out.println("-----------------------");
                    System.out.println("ls");
                    System.out.println("Listar arquivos e pastas do diretório atual");
                     System.out.println("-----------------------");
                    System.out.println("mkdir -nome_da_pasta");
                    System.out.println("Criar uma nova pasta");
                     System.out.println("-----------------------");
                    System.out.println("cd -nome_da_pasta");
                    System.out.println("Entrar em uma pasta");
                     System.out.println("-----------------------");
                    System.out.println("touch -nome_do_arquivo");
                    System.out.println("Criar um arquivo e escrever conteúdo");
                     System.out.println("-----------------------");
                    System.out.println("cat -Nome_do_arquivo");
                    System.out.println("Exibir o conteúdo de um arquivo");
                     System.out.println("-----------------------");
                    System.out.println("rm    -nome_do_arquivo");
                    System.out.println("Remover um arquivo");
                     System.out.println("-----------------------");
                    System.out.println("help");
                    System.out.println("Exibir a lista de comandos disponíveis");
                     System.out.println("-----------------------");
                    System.out.println("exit ");
                    System.out.println("Sair do programa");
                    break;

                default:
                    System.out.println("Comando não reconhecido.");
            }
        }
    }
}



   

