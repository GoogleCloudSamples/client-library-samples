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

package com.google.cloud.bigqueryreservation.v1;

// [START bigqueryreservation_v1_reservationservice_assignment_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.reservation.v1.Assignment;
import com.google.cloud.bigquery.reservation.v1.ReservationServiceClient;
import java.io.IOException;

public class CreateAssignment {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String reservationId = "example-reservation-id";
    createAssignment(projectId, locationId, reservationId);
  }

  /** Creates a BigQuery reservation assignment for a project in a specified location. */
  public static void createAssignment(String projectId, String locationId, String reservationId)
      throws IOException {
    try (ReservationServiceClient client = ReservationServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/reservations/%s", projectId, locationId, reservationId);

      // Callers require bigquery.admin permissions on both assignee and reservation owner.
      Assignment assignment =
          Assignment.newBuilder()
              .setAssignee(String.format("projects/%s", projectId))
              .setJobType(Assignment.JobType.QUERY)
              .build();

      try {
        Assignment response = client.createAssignment(parent, assignment);
        System.out.printf("Created assignment: %s%n", response.getName());
        System.out.printf("Assignee: %s%n", response.getAssignee());
        System.out.printf("Job Type: %s%n", response.getJobType());
        System.out.printf("State: %s%n", response.getState());
      } catch (ApiException e) {
        System.err.printf(
            "error: createAssignment failed for project=%s location=%s reservation=%s: %s%n",
            projectId, locationId, reservationId, e.getMessage());
        throw e;
      }
    }
  }
}
// [END bigqueryreservation_v1_reservationservice_assignment_create]