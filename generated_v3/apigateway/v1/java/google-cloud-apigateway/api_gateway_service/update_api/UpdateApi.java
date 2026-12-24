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

package com.google.cloud.apigateway.v1;

// [START apigateway_v1_apigatewayservice_api_update]
import com.google.cloud.apigateway.v1.ApiGatewayServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateApi {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String apiId = "example-api-id";
    updateApi(projectId, apiId);
  }

  public static void updateApi(String projectId, String apiId) throws Exception {
    try (ApiGatewayServiceClient client = ApiGatewayServiceClient.create()) {
      Api api =
          Api.newBuilder()
              .setName(String.format("projects/%s/locations/global/apis/%s", projectId, apiId))
              .setDisplayName("Updated Sample API")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      // UpdateApi is a long-running operation; wait for the operation to complete.
      Api response = client.updateApiAsync(api, updateMask).get();
      System.out.println("Updated API: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END apigateway_v1_apigatewayservice_api_update]