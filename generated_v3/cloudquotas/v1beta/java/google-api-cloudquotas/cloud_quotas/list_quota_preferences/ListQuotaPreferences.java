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

package com.google.api.cloudquotas.v1beta;

// [START cloudquotas_v1beta_cloudquotas_quotapreferences_list]
import com.google.api.cloudquotas.v1beta.CloudQuotasClient;
import com.google.api.cloudquotas.v1beta.ListQuotaPreferencesRequest;
import com.google.api.cloudquotas.v1beta.QuotaPreference;
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;

public class ListQuotaPreferences {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // The Cloud Quotas service requires quota preference requests under projects to use the global location.
    String locationId = "global";
    listQuotaPreferences(projectId, locationId);
  }

  public static void listQuotaPreferences(String projectId, String locationId) throws Exception {
    try (CloudQuotasClient client = CloudQuotasClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListQuotaPreferencesRequest request =
          ListQuotaPreferencesRequest.newBuilder().setParent(parent).build();

      for (QuotaPreference quotaPreference : client.listQuotaPreferences(request).iterateAll()) {
        System.out.println("Quota preference: " + quotaPreference.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListQuotaPreferences request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudquotas_v1beta_cloudquotas_quotapreferences_list]