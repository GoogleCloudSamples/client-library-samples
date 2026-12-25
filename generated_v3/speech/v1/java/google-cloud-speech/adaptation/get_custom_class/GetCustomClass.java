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

// [START speech_v1_adaptation_customclass_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.speech.v1.AdaptationClient;
import com.google.cloud.speech.v1.CustomClass;
import com.google.cloud.speech.v1.CustomClassName;
import java.io.IOException;

public class GetCustomClass {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String customClassId = "example-custom-class-id";
    getCustomClass(projectId, locationId, customClassId);
  }

  public static void getCustomClass(String projectId, String locationId, String customClassId)
      throws Exception {
    try (AdaptationClient client = AdaptationClient.create()) {
      String name = CustomClassName.of(projectId, locationId, customClassId).toString();
      CustomClass customClass = client.getCustomClass(name);
      System.out.println("Retrieved custom class: " + customClass.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetCustomClass request failed for custom class %s in location %s and project %s: %s",
              customClassId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create AdaptationClient: " + e.getMessage());
    }
  }
}
// [END speech_v1_adaptation_customclass_get]