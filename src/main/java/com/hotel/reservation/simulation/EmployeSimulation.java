package com.hotel.reservation.simulation;

/**

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;
import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class EmployeSimulation extends Simulation {

    HttpProtocolBuilder http = http
        .baseUrl("http://localhost:8080")
        .acceptHeader("application/json");

    ScenarioBuilder scenario = scenario("Consultation employés")
        .exec(http("GET /api/employes")
            .get("/api/employes")
            .check(status().is(200)))
        .pause(1)
        .exec(http("GET /api/employes/1")
            .get("/api/employes/1")
            .check(status().is(200)));

    { setUp(
        scenario.injectOpen(rampUsers(30).during(10))
      ).protocols(http)
       .assertions(
           global().responseTime().percentile(95).lt(300),
           global().successfulRequests().percent().gt(99.0)
       );
    }
}
*/
public class EmployeSimulation {
    // Simulation Gatling — voir commentaire ci-dessus
}