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

// [START apihub_v1_apihub_apioperation_create]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.ApiOperation;
import com.google.cloud.apihub.v1.HttpOperation;
import com.google.cloud.apihub.v1.OperationDetails;
import com.google.cloud.apihub.v1.Path;
import com.google.cloud.apihub.v1.VersionName;

public class CreateApiOperation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String apiId = "example-api-id";
    String versionId = "example-version-id";
    String apiOperationId = "example-api-operation-id";
    createApiOperation(projectId, locationId, apiId, versionId, apiOperationId);
  }

  public static void createApiOperation(
      String projectId,
      String locationId,
      String apiId,
      String versionId,
      String apiOperationId)
      throws Exception {
    try (ApiHubClient client = ApiHubClient.create()) {
      String parent = VersionName.of(projectId, locationId, apiId, versionId).toString();

      // ApiOperation requires details containing an HttpOperation with path and method.
      ApiOperation apiOperation =
          ApiOperation.newBuilder()
              .setDetails(
                  OperationDetails.newBuilder()
                      .setHttpOperation(
                          HttpOperation.newBuilder()
                              .setPath(Path.newBuilder().setPath("/users").build())
                              .setMethod(HttpOperation.Method.GET)
                              .build())
                      .setDescription("List users")
                      .build())
              .build();

      ApiOperation response = client.createApiOperation(parent, apiOperation, apiOperationId);
      System.out.println("Created API operation: " + response.getName());
    }
  }
}
// [END apihub_v1_apihub_apioperation_create]