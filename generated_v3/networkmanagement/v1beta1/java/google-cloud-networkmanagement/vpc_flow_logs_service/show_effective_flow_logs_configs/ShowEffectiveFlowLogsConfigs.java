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

package com.google.cloud.networkmanagement.v1beta1;

// [START networkmanagement_v1beta1_vpcflowlogsservice_show_effective_flow_logs_configs]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkmanagement.v1beta1.EffectiveVpcFlowLogsConfig;
import com.google.cloud.networkmanagement.v1beta1.ShowEffectiveFlowLogsConfigsRequest;
import com.google.cloud.networkmanagement.v1beta1.VpcFlowLogsServiceClient;
import java.io.IOException;

public class ShowEffectiveFlowLogsConfigs {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String networkId = "example-network-id";
    showEffectiveFlowLogsConfigs(projectId, networkId);
  }

  public static void showEffectiveFlowLogsConfigs(String projectId, String networkId)
      throws IOException {
    try (VpcFlowLogsServiceClient client = VpcFlowLogsServiceClient.create()) {
      String resource = String.format("projects/%s/global/networks/%s", projectId, networkId);
      String parent = String.format("projects/%s/locations/global", projectId);

      ShowEffectiveFlowLogsConfigsRequest request =
          ShowEffectiveFlowLogsConfigsRequest.newBuilder()
              .setParent(parent)
              .setResource(resource)
              .build();

      for (EffectiveVpcFlowLogsConfig config :
          client.showEffectiveFlowLogsConfigs(request).iterateAll()) {
        System.out.println("Effective flow logs config: " + config.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ShowEffectiveFlowLogsConfigs request failed for network %s in location global"
                  + " and project %s: %s",
              networkId, projectId, e.getMessage()));
    }
  }
}
// [END networkmanagement_v1beta1_vpcflowlogsservice_show_effective_flow_logs_configs]