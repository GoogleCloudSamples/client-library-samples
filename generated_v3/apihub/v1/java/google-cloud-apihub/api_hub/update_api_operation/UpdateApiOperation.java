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

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihub_apioperation_update]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.ApiOperation;
import com.google.cloud.apihub.v1.ApiOperationName;
import com.google.cloud.apihub.v1.OperationDetails;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateApiOperation {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String apiId = "example-api-id";
    String versionId = "example-version-id";
    String operationId = "example-operation-id";
    updateApiOperation(projectId, locationId, apiId, versionId, operationId);
  }

  /** Updates an existing API operation description in API Hub. */
  public static void updateApiOperation(
      String projectId,
      String locationId,
      String apiId,
      String versionId,
      String operationId)
      throws IOException {
    // Initialize the client that closes automatically after use.
    try (ApiHubClient client = ApiHubClient.create()) {
      // Build the target operation. Only operations created through CreateApiOperation can be updated.
      ApiOperation apiOperation =
          ApiOperation.newBuilder()
              .setName(
                  ApiOperationName.of(projectId, locationId, apiId, versionId, operationId)
                      .toString())
              .setDetails(
                  OperationDetails.newBuilder()
                      .setDescription("Updated operation description")
                      .build())
              .build();

      // Specify the fields to update to prevent overwriting other fields.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("details.description").build();

      ApiOperation response = client.updateApiOperation(apiOperation, updateMask);
      System.out.println("Updated operation: " + response.getName());
      System.out.println("Description: " + response.getDetails().getDescription());
    }
  }
}
// [END apihub_v1_apihub_apioperation_update]