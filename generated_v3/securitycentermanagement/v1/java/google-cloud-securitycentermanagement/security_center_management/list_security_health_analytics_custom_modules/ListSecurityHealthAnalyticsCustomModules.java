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

package com.google.cloud.securitycentermanagement.v1;

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodules_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import com.google.cloud.securitycentermanagement.v1.SecurityHealthAnalyticsCustomModule;
import java.io.IOException;

public class ListSecurityHealthAnalyticsCustomModules {

  public static void main(String[] args) throws Exception {
    // TODO(developer): Replace these variables before running the sample.
    String projectId = "example-project-id";
    String locationId = "global";
    listSecurityHealthAnalyticsCustomModules(projectId, locationId);
  }

  public static void listSecurityHealthAnalyticsCustomModules(String projectId, String locationId)
      throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (SecurityHealthAnalyticsCustomModule customModule :
          client.listSecurityHealthAnalyticsCustomModules(parent).iterateAll()) {
        System.out.println("Custom module name: " + customModule.getName());
        System.out.println("Display name: " + customModule.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListSecurityHealthAnalyticsCustomModules request failed for project %s in"
                  + " location %s: %s",
              projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize SecurityCenterManagementClient: %s", e.getMessage()));
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodules_list]