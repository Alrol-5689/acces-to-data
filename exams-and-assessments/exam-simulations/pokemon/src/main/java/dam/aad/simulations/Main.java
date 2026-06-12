package dam.aad.simulations;

import dam.aad.simulations.model.D_AbilityInfo;
import dam.aad.simulations.model.C_PokemonDetail;
import dam.aad.simulations.model.A_PokemonListResponse;
import dam.aad.simulations.model.B_PokemonSummary;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.Scanner;

public class Main {

    private static final String STRING_URL = "https://pokeapi.co/api/v2/pokemon";
    private static final ObjectMapper MAPPER = new ObjectMapper();
    // Partimos de un String stringUrl con la direccion de la API.
    // URI.create(stringUrl).toURL().openStream() abre un flujo de lectura del JSON.
    // ObjectMapper lee ese InputStream y lo convierte en la clase Java indicada.
    // Ejemplo: JSON de lista -> A_PokemonListResponse; JSON de detalle -> C_PokemonDetail.

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String option;

        do {
            System.out.println();
            System.out.println("1. Ver todos los pokemon");
            System.out.println("2. Ver pokemon por id");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            option = sc.nextLine();

            try {
                switch (option) {
                    case "1" -> showPokemonList(sc);
                    case "2" -> showPokemonById(sc);
                    case "0" -> System.out.println("Fin");
                    default -> System.out.println("Opcion no valida");
                }
            } catch (IOException e) {
                System.out.println("Error consultando PokeAPI");
            }
        } while (!"0".equals(option));

    }

    private static void showPokemonList(Scanner sc) throws IOException {
        System.out.print("Cuantos pokemon quieres ver? ");
        int limit = Integer.parseInt(sc.nextLine());

        A_PokemonListResponse response = readPokemonList(STRING_URL + "?limit=" + limit);

        for (B_PokemonSummary pokemon : response.getResults()) {
            System.out.println(pokemon.getName());
        }
    }

    private static void showPokemonById(Scanner sc) throws IOException {
        System.out.print("Id del pokemon: ");
        String id = sc.nextLine();

        C_PokemonDetail pokemon = readPokemonDetail(STRING_URL + "/" + id + "/");

        System.out.println("Nombre: " + pokemon.getName());
        System.out.println("Habilidades:");

        for (D_AbilityInfo abilityInfo : pokemon.getAbilities()) {
            System.out.println("- " + abilityInfo.getAbility().getName());
        }
    }

    private static A_PokemonListResponse readPokemonList(String stringUrl) throws IOException {
        try (InputStream inputStream = URI.create(stringUrl).toURL().openStream()) {
            return MAPPER.readValue(inputStream, A_PokemonListResponse.class);
        }
    }

    private static C_PokemonDetail readPokemonDetail(String stringUrl) throws IOException {
        try (InputStream inputStream = URI.create(stringUrl).toURL().openStream()) {
            return MAPPER.readValue(inputStream, C_PokemonDetail.class);
        }
    }
}
