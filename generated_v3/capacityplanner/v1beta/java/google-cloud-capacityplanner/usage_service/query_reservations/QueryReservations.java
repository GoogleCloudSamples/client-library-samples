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

package com.google.cloud.capacityplanner.v1beta;

// [START capacityplanner_v1beta_usageservice_query_reservations]
import com.google.cloud.capacityplanner.v1beta.QueryReservationsRequest;
import com.google.cloud.capacityplanner.v1beta.QueryReservationsRequest.ReservationDataLevel;
import com.google.cloud.capacityplanner.v1beta.QueryReservationsRequest.ReservationType;
import com.google.cloud.capacityplanner.v1beta.QueryReservationsResponse;
import com.google.cloud.capacityplanner.v1beta.ReservationData;
import com.google.cloud.capacityplanner.v1beta.UsageServiceClient;
import java.io.IOException;
import java.util.List;

public class QueryReservations {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    queryReservations(projectId, locationId);
  }

  /** Queries compute reservations for a project and location. */
  public static void queryReservations(String projectId, String locationId) throws IOException {
    try (UsageServiceClient client = UsageServiceClient.create()) {
      ReservationType reservationType = ReservationType.RESERVATION_TYPE_ALLOCATION;
      ReservationDataLevel reservationDataLevel =
          ReservationDataLevel.RESERVATION_DATA_LEVEL_AGGREGATED;
      String cloudResourceType = "gce-vcpus";
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      QueryReservationsRequest request =
          QueryReservationsRequest.newBuilder()
              .setParent(parent)
              .setReservationType(reservationType)
              .setReservationDataLevel(reservationDataLevel)
              .setCloudResourceType(cloudResourceType)
              .build();

      QueryReservationsResponse response = client.queryReservations(request);
      List<ReservationData> reservations = response.getReservationsList();
      System.out.println("Reservation count: " + reservations.size());
      for (ReservationData reservation : reservations) {
        System.out.println("Reservation name: " + reservation.getName());
      }
    }
  }
}
// [END capacityplanner_v1beta_usageservice_query_reservations]