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

// [START infra-manager_v1_config_resourcedrift_get]
import com.google.cloud.config.v1.ConfigClient;
import com.google.cloud.config.v1.ConfigSettings;
import com.google.cloud.config.v1.ResourceDrift;
import java.io.IOException;

public class GetResourceDrift {

  public static void main(String[] args) throws IOException {
    String previewId = "example-preview-id";
    String locationId = "example-location-id";
    String projectId = "example-project-id";
    String resourceDriftId = "example-resource-drift-id";
    getResourceDrift(previewId, locationId, projectId, resourceDriftId);
  }

  public static void getResourceDrift(
      String previewId, String locationId, String projectId, String resourceDriftId)
      throws IOException {
    try (ConfigClient client = ConfigClient.create(ConfigSettings.newHttpJsonBuilder().build())) {
      String name =
          String.format(
              "projects/%s/locations/%s/previews/%s/resourceDrifts/%s",
              projectId, locationId, previewId, resourceDriftId);

      ResourceDrift resourceDrift = client.getResourceDrift(name);
      System.out.println("Resource drift name: " + resourceDrift.getName());
    }
  }
}
// [END infra-manager_v1_config_resourcedrift_get]