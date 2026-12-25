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

// [START apihub_v1_apihub_apioperation_delete]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.ApiOperationName;
import java.io.IOException;

public class DeleteApiOperation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String apiId = "example-api_id";
    String versionId = "example-version_id";
    String operationId = "example-operation_id";
    deleteApiOperation(projectId, locationId, apiId, versionId, operationId);
  }

  public static void deleteApiOperation(
      String projectId,
      String locationId,
      String apiId,
      String versionId,
      String operationId)
      throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ApiHubClient client = ApiHubClient.create()) {
      String name =
          ApiOperationName.of(projectId, locationId, apiId, versionId, operationId).toString();

      client.deleteApiOperation(name);
      System.out.println("Deleted API operation: " + name);
    }
  }
}
// [END apihub_v1_apihub_apioperation_delete]