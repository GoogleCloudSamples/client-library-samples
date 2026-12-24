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

// [START bigqueryreservation_v1_reservationservice_test_iam_permissions]
import com.google.cloud.bigquery.reservation.v1.ReservationName;
import com.google.cloud.bigquery.reservation.v1.ReservationServiceClient;
import com.google.iam.v1.TestIamPermissionsRequest;
import com.google.iam.v1.TestIamPermissionsResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestIamPermissions {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String reservationId = "example-reservation-id";
    testIamPermissions(projectId, locationId, reservationId);
  }

  public static void testIamPermissions(String projectId, String locationId, String reservationId)
      throws IOException {
    try (ReservationServiceClient client = ReservationServiceClient.create()) {
      String resource = ReservationName.of(projectId, locationId, reservationId).toString();
      List<String> permissions =
          Arrays.asList(
              "bigquery.reservations.get",
              "bigquery.reservations.update");

      TestIamPermissionsRequest request =
          TestIamPermissionsRequest.newBuilder()
              .setResource(resource)
              .addAllPermissions(permissions)
              .build();

      TestIamPermissionsResponse response = client.testIamPermissions(request);
      for (String permission : response.getPermissionsList()) {
        System.out.println("Granted permission: " + permission);
      }
    }
  }
}
// [END bigqueryreservation_v1_reservationservice_test_iam_permissions]