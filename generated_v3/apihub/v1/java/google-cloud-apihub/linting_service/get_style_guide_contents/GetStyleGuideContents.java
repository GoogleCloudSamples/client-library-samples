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

// [START apihub_v1_lintingservice_styleguidecontents_get]
import com.google.cloud.apihub.v1.LintingServiceClient;
import com.google.cloud.apihub.v1.StyleGuideContents;
import com.google.cloud.apihub.v1.StyleGuideName;
import java.io.IOException;

public class GetStyleGuideContents {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String pluginId = "example-plugin-id";
    getStyleGuideContents(projectId, locationId, pluginId);
  }

  /** Retrieves the style guide contents for an API Hub plugin. */
  public static void getStyleGuideContents(String projectId, String locationId, String pluginId)
      throws IOException {
    // Initialize the client using Application Default Credentials (ADC).
    try (LintingServiceClient lintingServiceClient = LintingServiceClient.create()) {
      String name = StyleGuideName.of(projectId, locationId, pluginId).toString();

      StyleGuideContents response = lintingServiceClient.getStyleGuideContents(name);
      System.out.println("MIME type: " + response.getMimeType());
      System.out.println("Contents: " + response.getContents().toStringUtf8());
    }
  }
}
// [END apihub_v1_lintingservice_styleguidecontents_get]