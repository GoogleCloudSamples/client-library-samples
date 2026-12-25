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

package com.google.cloud.config;

// [START infra-manager_v1_config_terraformversions_list]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.TerraformVersion;
import java.io.IOException;

public class ListTerraformVersions {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location-id";
    String projectId = "example-project-id";
    listTerraformVersions(locationId, projectId);
  }

  public static void listTerraformVersions(String locationId, String projectId) throws IOException {
    String parent = String.format("projects/%s/locations/%s", projectId, locationId);
    try (ConfigClient client = ConfigClient.create()) {
      for (TerraformVersion version : client.listTerraformVersions(parent).iterateAll()) {
        System.out.println("Terraform Version: " + version.getName());
      }
    }
  }
}
// [END infra-manager_v1_config_terraformversions_list]