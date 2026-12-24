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

// [START cloudquotas_v1_quotaadjustersettingsmanager_quotaadjustersettings_update]
import com.google.api.cloudquotas.v1.QuotaAdjusterSettings;
import com.google.api.cloudquotas.v1.QuotaAdjusterSettingsManagerClient;
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateQuotaAdjusterSettings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // Quota Adjuster settings are currently only supported in the global location.
    String locationId = "global";
    updateQuotaAdjusterSettings(projectId, locationId);
  }

  public static void updateQuotaAdjusterSettings(String projectId, String locationId)
      throws Exception {
    try (QuotaAdjusterSettingsManagerClient client = QuotaAdjusterSettingsManagerClient.create()) {
      QuotaAdjusterSettings quotaAdjusterSettings =
          QuotaAdjusterSettings.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/quotaAdjusterSettings", projectId, locationId))
              .setEnablement(QuotaAdjusterSettings.Enablement.ENABLED)
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("enablement").build();

      QuotaAdjusterSettings response =
          client.updateQuotaAdjusterSettings(quotaAdjusterSettings, updateMask);

      System.out.println("Updated Quota Adjuster Settings: " + response.getName());
      System.out.println("Enablement status: " + response.getEnablement());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateQuotaAdjusterSettings failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudquotas_v1_quotaadjustersettingsmanager_quotaadjustersettings_update]