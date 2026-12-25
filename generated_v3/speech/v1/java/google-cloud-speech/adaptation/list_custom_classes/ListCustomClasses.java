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

package com.google.cloud.speech.v1;

// [START speech_v1_adaptation_customclasses_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.speech.v1.AdaptationClient;
import com.google.cloud.speech.v1.AdaptationSettings;
import com.google.cloud.speech.v1.CustomClass;
import java.io.IOException;

public class ListCustomClasses {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // Speech-to-Text v1 supports 'global', 'us', and 'eu'.
    String locationId = "global";
    listCustomClasses(projectId, locationId);
  }

  public static void listCustomClasses(String projectId, String locationId) throws Exception {
    AdaptationSettings.Builder adaptationSettingsBuilder = AdaptationSettings.newBuilder();
    if (!"global".equalsIgnoreCase(locationId)) {
      adaptationSettingsBuilder.setEndpoint(
          String.format("%s-speech.googleapis.com:443", locationId));
    }

    try (AdaptationClient client = AdaptationClient.create(adaptationSettingsBuilder.build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (CustomClass customClass : client.listCustomClasses(parent).iterateAll()) {
        System.out.printf("Custom class name: %s%n", customClass.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListCustomClasses request failed for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create AdaptationClient for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END speech_v1_adaptation_customclasses_list]