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

// [START apihub_v1_apihub_externalapi_delete]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.DeleteExternalApiRequest;
import com.google.cloud.apihub.v1.ExternalApiName;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteExternalApi {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String externalApiId = "example-external_api_id";
    deleteExternalApi(projectId, locationId, externalApiId);
  }

  public static void deleteExternalApi(String projectId, String locationId, String externalApiId)
      throws Exception {
    try (ApiHubClient client = ApiHubClient.create()) {
      String name = ExternalApiName.of(projectId, locationId, externalApiId).toString();
      DeleteExternalApiRequest request =
          DeleteExternalApiRequest.newBuilder().setName(name).build();

      client.deleteExternalApi(request);
      System.out.println("Deleted external API: " + name);
    }
  }
}
// [END apihub_v1_apihub_externalapi_delete]