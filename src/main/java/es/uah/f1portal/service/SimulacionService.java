package es.uah.f1portal.service;

import es.uah.f1portal.model.Circuito;
import es.uah.f1portal.model.Coche;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class SimulacionService {

    // Constantes del Reglamento
    private static final double CAPACIDAD_BATERIA = 1.20; // 4MJ
    private static final double LIMITE_POR_VUELTA = 0.60; // 2MJ

    // --- CÁLCULO DE COMBUSTIBLE ---
    public Map<String, Double> calcularCombustible(Coche coche, Circuito circuito) {
        Map<String, Double> resultados = new HashMap<>();

        // Convertir longitud de metros a kilómetros
        double longitudKm = circuito.getLongitud() / 1000.0;

        // Fórmula: (Litros/100km * km_vuelta) / 100
        double consumoPorVuelta = (coche.getConsumo() * longitudKm) / 100.0;

        // Consumo total
        double consumoTotal = consumoPorVuelta * circuito.getNumeroVueltas();

        resultados.put("consumoVuelta", Math.round(consumoPorVuelta * 100.0) / 100.0);
        resultados.put("consumoTotal", Math.round(consumoTotal * 100.0) / 100.0);

        return resultados;
    }

    // --- CÁLCULO DE ERS (ENERGÍA) ---
    public Map<String, Object> calcularERS(Coche coche, Circuito circuito) {
        Map<String, Object> resultados = new HashMap<>();

        // 1. Calcular recuperación base teórica sumando todas las curvas
        double recuperacionBase =
                (coche.getErsCurvaLenta() * circuito.getCurvasLentas()) +
                        (coche.getErsCurvaMedia() * circuito.getCurvasMedias()) +
                        (coche.getErsCurvaRapida() * circuito.getCurvasRapidas());

        // 2. Calcular para cada modo de conducción
        resultados.put("Ahorrador", calcularDatosModo(recuperacionBase, 1.05)); // +5%
        resultados.put("Normal", calcularDatosModo(recuperacionBase, 0.75));    // -25%
        resultados.put("Deportivo", calcularDatosModo(recuperacionBase, 0.40)); // -60%

        return resultados;
    }

    private Map<String, Double> calcularDatosModo(double base, double factor) {
        Map<String, Double> datos = new HashMap<>();

        // Aplicar factor
        double energiaGenerada = base * factor;

        // Aplicar límite reglamentario (No se puede recuperar más de 0.6 por vuelta)
        if (energiaGenerada > LIMITE_POR_VUELTA) {
            energiaGenerada = LIMITE_POR_VUELTA;
        }

        // Calcular vueltas para carga completa (Capacidad / Generada por vuelta)
        double vueltasParaCarga = 0;
        if (energiaGenerada > 0) {
            vueltasParaCarga = CAPACIDAD_BATERIA / energiaGenerada;
        }

        datos.put("energiaVuelta", Math.round(energiaGenerada * 1000.0) / 1000.0);
        datos.put("vueltasCarga", Math.ceil(vueltasParaCarga)); // Redondear hacia arriba (vueltas completas)

        return datos;
    }
}