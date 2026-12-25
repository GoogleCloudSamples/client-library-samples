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

// [START bigqueryreservation_v1_reservationservice_capacitycommitments_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.reservation.v1.CapacityCommitment;
import com.google.cloud.bigquery.reservation.v1.ReservationServiceClient;
import java.io.IOException;

public class ListCapacityCommitments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listCapacityCommitments(projectId, locationId);
  }

  public static void listCapacityCommitments(String projectId, String locationId) throws Exception {
    try (ReservationServiceClient client = ReservationServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (CapacityCommitment commitment : client.listCapacityCommitments(parent).iterateAll()) {
        System.out.printf(
            "Capacity Commitment: %s, Plan: %s, Slot Count: %d, State: %s%n",
            commitment.getName(),
            commitment.getPlan(),
            commitment.getSlotCount(),
            commitment.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListCapacityCommitments request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END bigqueryreservation_v1_reservationservice_capacitycommitments_list]