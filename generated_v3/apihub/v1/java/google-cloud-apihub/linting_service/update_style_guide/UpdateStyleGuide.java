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

package com.google.cloud.apihub.v1;

// [START apihub_v1_lintingservice_styleguide_update]
import com.google.cloud.apihub.v1.Linter;
import com.google.cloud.apihub.v1.LintingServiceClient;
import com.google.cloud.apihub.v1.StyleGuide;
import com.google.cloud.apihub.v1.StyleGuideContents;
import com.google.protobuf.ByteString;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateStyleGuide {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String pluginId = "spectral";
    updateStyleGuide(projectId, locationId, pluginId);
  }

  /**
   * Updates the style guide contents for a plugin in API Hub.
   *
   * @param projectId Google Cloud project ID hosting the API Hub instance.
   * @param locationId Location of the API Hub instance.
   * @param pluginId Plugin ID hosting the style guide.
   */
  public static void updateStyleGuide(String projectId, String locationId, String pluginId)
      throws IOException {
    try (LintingServiceClient client = LintingServiceClient.create()) {
      String ruleset =
          "rules:\n"
              + "  info-title-required:\n"
              + "    description: API info must have a title.\n"
              + "    given: $.info\n"
              + "    severity: error\n"
              + "    then:\n"
              + "      field: title\n"
              + "      function: truthy\n";
      StyleGuideContents contents =
          StyleGuideContents.newBuilder()
              .setContents(ByteString.copyFromUtf8(ruleset))
              .setMimeType("application/yaml")
              .build();

      StyleGuide styleGuide =
          StyleGuide.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/plugins/%s/styleGuide",
                      projectId, locationId, pluginId))
              .setLinter(Linter.SPECTRAL)
              .setContents(contents)
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("contents").build();

      StyleGuide response = client.updateStyleGuide(styleGuide, updateMask);
      System.out.println("Linter: " + response.getLinter());
      System.out.println("Updated style guide: " + response.getName());
    }
  }
}
// [END apihub_v1_lintingservice_styleguide_update]