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

// [START apihub_v1_apihub_api_delete]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.ApiName;

public class DeleteApi {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String apiId = "example-api-id";
    deleteApi(projectId, locationId, apiId);
  }

  public static void deleteApi(String projectId, String locationId, String apiId) throws Exception {
    // Initialize client that will be closed when the block terminates.
    try (ApiHubClient client = ApiHubClient.create()) {
      String name = ApiName.of(projectId, locationId, apiId).toString();
      client.deleteApi(name);
      System.out.println("API deleted successfully: " + name);
    }
  }
}
// [END apihub_v1_apihub_api_delete]