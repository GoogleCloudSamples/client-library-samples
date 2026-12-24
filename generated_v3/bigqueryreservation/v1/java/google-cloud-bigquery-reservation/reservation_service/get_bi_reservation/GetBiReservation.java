// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.bigquery.reservation.v1;

// [START bigqueryreservation_v1_reservationservice_bireservation_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.reservation.v1.BiReservation;
import com.google.cloud.bigquery.reservation.v1.ReservationServiceClient;
import java.io.IOException;

public class GetBiReservation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    getBiReservation(projectId, locationId);
  }

  public static void getBiReservation(String projectId, String locationId) throws Exception {
    try (ReservationServiceClient client = ReservationServiceClient.create()) {
      String name = String.format("projects/%s/locations/%s/biReservation", projectId, locationId);
      BiReservation response = client.getBiReservation(name);

      System.out.println("Retrieved BI reservation: " + response.getName());
      System.out.println("Size in bytes: " + response.getSize());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetBiReservation request failed for biReservation in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END bigqueryreservation_v1_reservationservice_bireservation_get]