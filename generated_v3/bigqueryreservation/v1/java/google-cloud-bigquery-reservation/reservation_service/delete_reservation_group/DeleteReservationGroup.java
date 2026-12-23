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

// [START bigqueryreservation_v1_reservationservice_reservationgroup_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.bigquery.reservation.v1.ReservationServiceClient;
import java.io.IOException;

public class DeleteReservationGroup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String reservationGroupId = "example-reservation_group_id";
    deleteReservationGroup(projectId, locationId, reservationGroupId);
  }

  public static void deleteReservationGroup(
      String projectId, String locationId, String reservationGroupId) throws Exception {
    try (ReservationServiceClient client = ReservationServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/reservationGroups/%s",
              projectId, locationId, reservationGroupId);
      // Ensure the reservation group has no child reservations or assignments before deletion.
      client.deleteReservationGroup(name);
      System.out.println("Reservation group deleted successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the reservation group exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteReservationGroup request failed for reservation group %s in location %s of project %s: %s",
              reservationGroupId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create ReservationServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END bigqueryreservation_v1_reservationservice_reservationgroup_delete]