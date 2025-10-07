package interfaces;

import enums.Cargo;

public interface Apuravel {
    void apurar(Cargo cargo);
}

/* abstração "do que" fazer, o como fica a cargo da classe urna (main)
 * faz sentido ter se o projeto for ampliado e, por exemplo, houver mais de uma urna, em regiões diferentes
 * ou se houver diferentes tipos de apuração
 */
