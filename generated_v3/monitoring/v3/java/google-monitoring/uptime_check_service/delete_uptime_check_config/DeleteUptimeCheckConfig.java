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

package com.google.cloud.monitoring.v3;

// [START monitoring_v3_uptimecheckservice_uptimecheckconfig_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.monitoring.v3.UptimeCheckServiceClient;
import com.google.monitoring.v3.UptimeCheckConfigName;
import java.io.IOException;

public class DeleteUptimeCheckConfig {

  public static void main(String[] args) throws Exception {
    // Specify the server-generated ID of an existing uptime check configuration to delete.
    String uptimeCheckConfigId = "example-uptime_check_config_id";
    // Specify the Google Cloud project ID containing the configuration.
    String projectId = "example-project_id";

    deleteUptimeCheckConfig(uptimeCheckConfigId, projectId);
  }

  public static void deleteUptimeCheckConfig(String uptimeCheckConfigId, String projectId)
      throws Exception {
    try (UptimeCheckServiceClient client = UptimeCheckServiceClient.create()) {
      String name = UptimeCheckConfigName.of(projectId, uptimeCheckConfigId).toString();

      client.deleteUptimeCheckConfig(name);
      System.out.println("Deleted uptime check config: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteUptimeCheckConfig request failed for uptime check config "
              + uptimeCheckConfigId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize UptimeCheckServiceClient: " + e.getMessage());
    }
  }
}
// [END monitoring_v3_uptimecheckservice_uptimecheckconfig_delete]