public class Objeto {
    private int id;
    private String desc;

    //construtor para criar o objeto com essas variaveis como padrao dele
    public Objeto(int id, String desc){
        this.id = id;
        this.desc = desc;
    }
    
    
    //getter e setter para acessar e modificar as variaveis
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    //toString para imprimir sempre essa mensagem 
    public String toString(){
        return "ID: " + id + " - Descrição: " + desc;
    }
    
}
