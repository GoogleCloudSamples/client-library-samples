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

package com.google.cloud.cloudsecuritycompliance.v1;

// [START cloudsecuritycompliance_v1_config_frameworks_list]
import com.google.cloud.cloudsecuritycompliance.v1.ConfigClient;
import com.google.cloud.cloudsecuritycompliance.v1.ConfigSettings;
import com.google.cloud.cloudsecuritycompliance.v1.Framework;
import java.io.IOException;

public class ListFrameworks {

  public static void main(String[] args) throws Exception {
    String projectNumber = "example-project-number";
    // The Config service only supports the 'global' location.
    String locationId = "global";
    listFrameworks(projectNumber, locationId);
  }

  /** Lists compliance frameworks for a Google Cloud project number and location. */
  public static void listFrameworks(String projectNumber, String locationId) throws Exception {
    // Initialize client using REST (HTTP/JSON) transport to avoid gRPC HTTP/2 header size limits.
    try (ConfigClient client = ConfigClient.create(ConfigSettings.newHttpJsonBuilder().build())) {
      String parent = String.format("projects/%s/locations/%s", projectNumber, locationId);

      for (Framework framework : client.listFrameworks(parent).iterateAll()) {
        System.out.println("Framework Name: " + framework.getName());
        System.out.println("  Display Name: " + framework.getDisplayName());
        System.out.println("  Major Revision ID: " + framework.getMajorRevisionId());
        System.out.println("  Type: " + framework.getType());
      }
    }
  }
}
// [END cloudsecuritycompliance_v1_config_frameworks_list]