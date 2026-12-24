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

// [START bigqueryreservation_v1_reservationservice_assignment_delete]
import com.google.cloud.bigquery.reservation.v1.AssignmentName;
import com.google.cloud.bigquery.reservation.v1.ReservationServiceClient;
import java.io.IOException;

public class DeleteAssignment {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String reservationId = "example-reservation-id";
    String assignmentId = "example-assignment-id";
    deleteAssignment(projectId, locationId, reservationId, assignmentId);
  }

  public static void deleteAssignment(
      String projectId, String locationId, String reservationId, String assignmentId)
      throws IOException {
    // Initialize client that will be automatically closed at the end of the block.
    try (ReservationServiceClient client = ReservationServiceClient.create()) {
      String name =
          AssignmentName.of(projectId, locationId, reservationId, assignmentId).toString();

      client.deleteAssignment(name);
      System.out.println("Assignment deleted successfully: " + name);
    }
  }
}
// [END bigqueryreservation_v1_reservationservice_assignment_delete]