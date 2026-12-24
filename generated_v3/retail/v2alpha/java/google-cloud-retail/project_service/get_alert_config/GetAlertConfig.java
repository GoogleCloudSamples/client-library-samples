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

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_projectservice_alertconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.AlertConfig;
import com.google.cloud.retail.v2alpha.AlertConfigName;
import com.google.cloud.retail.v2alpha.GetAlertConfigRequest;
import com.google.cloud.retail.v2alpha.ProjectServiceClient;
import java.io.IOException;

public class GetAlertConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    getAlertConfig(projectId);
  }

  public static void getAlertConfig(String projectId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ProjectServiceClient client = ProjectServiceClient.create()) {
      String name = AlertConfigName.of(projectId).toString();

      GetAlertConfigRequest request =
          GetAlertConfigRequest.newBuilder().setName(name).build();

      AlertConfig response = client.getAlertConfig(request);
      System.out.println("Alert config retrieved: " + response.getName());
      System.out.println("Alert policies count: " + response.getAlertPoliciesCount());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetAlertConfig request failed for alert config in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_projectservice_alertconfig_get]