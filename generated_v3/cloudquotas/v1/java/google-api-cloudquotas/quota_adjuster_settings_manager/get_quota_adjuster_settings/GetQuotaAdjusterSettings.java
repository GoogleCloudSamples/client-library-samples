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

package com.google.api.cloudquotas.v1;

// [START cloudquotas_v1_quotaadjustersettingsmanager_quotaadjustersettings_get]
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;

public class GetQuotaAdjusterSettings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    getQuotaAdjusterSettings(projectId, locationId);
  }

  public static void getQuotaAdjusterSettings(String projectId, String locationId) throws Exception {
    String name = String.format("projects/%s/locations/%s/quotaAdjusterSettings", projectId, locationId);

    try (QuotaAdjusterSettingsManagerClient client = QuotaAdjusterSettingsManagerClient.create()) {
      QuotaAdjusterSettings response = client.getQuotaAdjusterSettings(name);

      System.out.println("Quota Adjuster Settings retrieved successfully: " + response.getName());
      System.out.println("Enablement state: " + response.getEnablement());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetQuotaAdjusterSettings request failed for "
              + name
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create QuotaAdjusterSettingsManagerClient: " + e.getMessage());
    }
  }
}
// [END cloudquotas_v1_quotaadjustersettingsmanager_quotaadjustersettings_get]