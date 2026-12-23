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

// [START infra-manager_v1_config_terraformversion_get]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.TerraformVersion;
import java.io.IOException;

public class GetTerraformVersion {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location-id";
    String terraformVersionId = "example-terraform-version-id";
    String projectId = "example-project-id";
    getTerraformVersion(locationId, terraformVersionId, projectId);
  }

  public static void getTerraformVersion(
      String locationId, String terraformVersionId, String projectId) throws IOException {
    try (ConfigClient client = ConfigClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/terraformVersions/%s",
              projectId, locationId, terraformVersionId);

      TerraformVersion response = client.getTerraformVersion(name);

      System.out.println("Terraform Version name: " + response.getName());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END infra-manager_v1_config_terraformversion_get]